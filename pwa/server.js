const http = require('http');
const fs = require('fs');
const path = require('path');
const { DatabaseSync } = require('node:sqlite');

const PORT = 8080;
const ROOT = __dirname;
const DB_FILE = path.join(ROOT, 'bitebuddy.sqlite');

const MIME = {
  '.html': 'text/html; charset=utf-8',
  '.css': 'text/css; charset=utf-8',
  '.js': 'application/javascript; charset=utf-8',
  '.json': 'application/json; charset=utf-8',
  '.webmanifest': 'application/manifest+json; charset=utf-8',
  '.svg': 'image/svg+xml',
  '.jpg': 'image/jpeg',
  '.png': 'image/png'
};

const db = new DatabaseSync(DB_FILE);

db.exec(`
  PRAGMA journal_mode = WAL;
  CREATE TABLE IF NOT EXISTS students (
    id TEXT PRIMARY KEY,
    first_name TEXT NOT NULL,
    branch TEXT NOT NULL,
    year TEXT NOT NULL,
    campus TEXT NOT NULL,
    initials TEXT NOT NULL,
    color TEXT NOT NULL,
    bio TEXT NOT NULL,
    cravings_json TEXT NOT NULL,
    availability TEXT NOT NULL,
    is_available_now INTEGER NOT NULL,
    spot TEXT NOT NULL
  );
  CREATE TABLE IF NOT EXISTS bites (
    id TEXT PRIMARY KEY,
    creator_id TEXT NOT NULL,
    buddy_id TEXT,
    food TEXT NOT NULL,
    time_slot TEXT NOT NULL,
    loc_id TEXT NOT NULL,
    note TEXT NOT NULL,
    status TEXT NOT NULL,
    rating INTEGER,
    review TEXT,
    checked_in_json TEXT NOT NULL DEFAULT '[]',
    expires_at INTEGER,
    created_at INTEGER NOT NULL
  );
  CREATE TABLE IF NOT EXISTS join_requests (
    id TEXT PRIMARY KEY,
    bite_id TEXT NOT NULL,
    requester_id TEXT NOT NULL,
    status TEXT NOT NULL,
    created_at INTEGER NOT NULL
  );
  CREATE TABLE IF NOT EXISTS messages (
    id TEXT PRIMARY KEY,
    bite_id TEXT NOT NULL,
    sender_id TEXT,
    text TEXT NOT NULL,
    is_system INTEGER NOT NULL DEFAULT 0,
    time_label TEXT NOT NULL,
    created_at INTEGER NOT NULL
  );
  CREATE TABLE IF NOT EXISTS notifications (
    id TEXT PRIMARY KEY,
    target_user_id TEXT NOT NULL,
    title TEXT NOT NULL,
    body TEXT NOT NULL,
    bite_id TEXT,
    is_read INTEGER NOT NULL DEFAULT 0,
    time_label TEXT NOT NULL,
    created_at INTEGER NOT NULL
  );
  CREATE TABLE IF NOT EXISTS blocks (
    blocker_id TEXT NOT NULL,
    blocked_id TEXT NOT NULL,
    created_at INTEGER NOT NULL,
    PRIMARY KEY (blocker_id, blocked_id)
  );
  CREATE TABLE IF NOT EXISTS reports (
    id TEXT PRIMARY KEY,
    reporter_id TEXT NOT NULL,
    target_id TEXT NOT NULL,
    reason TEXT NOT NULL,
    created_at INTEGER NOT NULL
  );
`);

function seedIfEmpty() {
  const count = db.prepare('SELECT COUNT(*) AS c FROM students').get().c;
  if (count > 0) return;

  const students = [
    ['stu_tanmay', 'Tanmay', 'CSE', '3rd Year', 'PIET', 'TN', '#FC8019', 'Always down for steamed momos or a quick masala dosa break between lectures.', '["MOMOS","PIZZA","CHINESE"]', 'Available Now', 1, 'PIET Central Canteen'],
    ['stu_ansh', 'Ansh', 'IT', '3rd Year', 'PIET', 'AN', '#159B75', 'Post-lab tandoori momos or peri-peri burgers at Nescafe Courtyard.', '["BURGERS","MOMOS","SANDWICHES"]', 'Available Now', 1, 'Nescafe Kiosk Courtyard'],
    ['stu_akshay', 'Akshay', 'CSE', '3rd Year', 'PIET', 'AK', '#14213D', 'Thin-crust pizza or biryani after coding sessions. Quick 25-minute bite.', '["PIZZA","BIRYANI","MOMOS"]', '5:00 PM Today', 0, 'Main Gate Food Plaza'],
    ['stu_aarav', 'Aarav', 'CSE', '3rd Year', 'PIET', 'AA', '#FC8019', 'Post-lab tandoori momos enthusiast. Always down for a 20-minute bite.', '["MOMOS","CHINESE","BURGERS"]', 'Available Now', 1, 'PIET Central Canteen'],
    ['stu_diya', 'Diya', 'IT', '2nd Year', 'PIET', 'DY', '#159B75', 'Craving thin-crust pizza or grilled sandwiches between afternoon lectures.', '["PIZZA","SANDWICHES","MOMOS"]', '5:00 PM Today', 0, 'Nescafe Kiosk Courtyard'],
    ['stu_rohan', 'Rohan', 'ECE', '4th Year', 'PIET', 'RH', '#14213D', 'Biryani hunter and filter coffee regular. Placement prep needs good fuel.', '["BIRYANI","SOUTH_INDIAN","CHINESE"]', 'Available Now', 1, 'Main Gate Food Plaza'],
    ['stu_ananya', 'Ananya', 'AI & DS', '2nd Year', 'PIET', 'AN', '#E0523C', 'Looking for a laid-back buddy for evening momos or chilli paneer.', '["MOMOS","CHINESE","SOUTH_INDIAN"]', '5:00 PM Today', 0, 'PIET Central Canteen'],
    ['stu_kabir', 'Kabir', 'ME', '3rd Year', 'PIET', 'KB', '#D97706', 'Post-workshop burger cravings hit different. Quick 30-minute meetup.', '["BURGERS","PIZZA","SANDWICHES"]', 'Available Now', 1, 'Sports Complex Juice Corner']
  ];
  const insStu = db.prepare('INSERT INTO students VALUES (?,?,?,?,?,?,?,?,?,?,?,?)');
  for (const s of students) insStu.run(...s);

  const now = Date.now();
  const insBite = db.prepare('INSERT INTO bites VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)');
  insBite.run('bite_live_1', 'stu_akshay', null, 'MOMOS', '5:00 PM Today', 'loc_canteen', 'Steamed + Kurkure momos after DBMS lab. Join in!', 'ACTIVE', null, null, '[]', now + 7200000, now - 300000);
  insBite.run('bite_1', 'stu_tanmay', 'stu_diya', 'PIZZA', '5:00 PM Today', 'loc_nescafe', 'Splitting a medium thin-crust after DBMS lecture.', 'UPCOMING', null, null, '[]', now + 7200000, now - 1800000);
  insBite.run('bite_2', 'stu_tanmay', 'stu_aarav', 'MOMOS', 'Yesterday, 5:15 PM', 'loc_canteen', 'Kurkure momos and mint chutney at Central Canteen.', 'COMPLETED', 5, 'Great conversation about hackathons and awesome momos.', '["stu_tanmay","stu_aarav"]', null, now - 86400000);
  insBite.run('bite_3', 'stu_tanmay', 'stu_rohan', 'SOUTH_INDIAN', 'Mon, 1:15 PM', 'loc_maingate', 'Quick Mysore masala dosa lunch break.', 'COMPLETED', 5, 'Easygoing lunch meetup, right on time.', '["stu_tanmay","stu_rohan"]', null, now - 172800000);

  const insMsg = db.prepare('INSERT INTO messages VALUES (?,?,?,?,?,?,?)');
  insMsg.run('s1', 'bite_1', null, 'Safety Reminder: Meet only at PIET approved public spots. Personal phone numbers and hostel details are never exposed.', 1, '4:02 PM', now - 1700000);
  insMsg.run('m1', 'bite_1', 'stu_diya', 'Hey! Excited for pizza at 5:00 PM near Nescafe Kiosk Courtyard.', 0, '4:03 PM', now - 1600000);
  insMsg.run('m2', 'bite_1', 'stu_tanmay', 'Same here. My lab wraps up at 4:50, I will head straight there.', 0, '4:05 PM', now - 1500000);
}

seedIfEmpty();

const clients = new Set();

function nowLabel() {
  return new Date().toLocaleTimeString('en-IN', { hour: '2-digit', minute: '2-digit' });
}

function pushEvent(targetUserIds, eventName, payload) {
  const data = JSON.stringify(payload);
  for (const c of clients) {
    if (!targetUserIds || targetUserIds.includes(c.userId)) {
      c.res.write(`event: ${eventName}\ndata: ${data}\n\n`);
    }
  }
}

function createNotification(targetUserId, title, body, biteId = null) {
  const id = 'n_' + Date.now() + '_' + Math.random().toString(36).slice(2, 6);
  const timeLabel = nowLabel();
  db.prepare('INSERT INTO notifications (id, target_user_id, title, body, bite_id, is_read, time_label, created_at) VALUES (?,?,?,?,?,0,?,?)')
    .run(id, targetUserId, title, body, biteId, timeLabel, Date.now());
  const notif = { id, targetUserId, title, body, biteId, read: false, time: timeLabel };
  pushEvent([targetUserId], 'notification', notif);
  return notif;
}

function getFullState(userId) {
  const blockedRows = db.prepare('SELECT blocked_id FROM blocks WHERE blocker_id = ?').all(userId);
  const blockedIds = blockedRows.map((r) => r.blocked_id);

  const students = db.prepare('SELECT * FROM students').all().map((r) => ({
    id: r.id,
    firstName: r.first_name,
    branch: r.branch,
    year: r.year,
    campus: r.campus,
    initials: r.initials,
    color: r.color,
    bio: r.bio,
    cravings: JSON.parse(r.cravings_json),
    availability: r.availability,
    now: !!r.is_available_now,
    spot: r.spot
  }));

  const bites = db.prepare('SELECT * FROM bites ORDER BY created_at DESC').all().map((r) => ({
    id: r.id,
    creatorId: r.creator_id,
    buddyId: r.buddy_id,
    food: r.food,
    time: r.time_slot,
    locId: r.loc_id,
    note: r.note,
    status: r.status,
    rating: r.rating,
    review: r.review,
    checkedInIds: JSON.parse(r.checked_in_json || '[]'),
    expiresAt: r.expires_at
  }));

  const joinRequests = db.prepare('SELECT * FROM join_requests WHERE status = ? ORDER BY created_at DESC').all('PENDING').map((r) => ({
    id: r.id,
    biteId: r.bite_id,
    requesterId: r.requester_id,
    status: r.status
  }));

  const chats = {};
  const msgRows = db.prepare('SELECT * FROM messages ORDER BY created_at ASC').all();
  for (const m of msgRows) {
    if (!chats[m.bite_id]) chats[m.bite_id] = [];
    chats[m.bite_id].push({
      id: m.id,
      senderId: m.sender_id,
      text: m.text,
      sys: !!m.is_system,
      time: m.time_label
    });
  }

  const notifications = db.prepare('SELECT * FROM notifications WHERE target_user_id = ? ORDER BY created_at DESC LIMIT 40').all(userId).map((n) => ({
    id: n.id,
    targetUserId: n.target_user_id,
    title: n.title,
    body: n.body,
    biteId: n.bite_id,
    read: !!n.is_read,
    time: n.time_label
  }));

  const metrics = {
    verifiedStudents: students.length * 30,
    activeCravings: bites.filter((b) => b.status === 'ACTIVE').length,
    meetupsToday: bites.filter((b) => b.status !== 'ACTIVE').length
  };

  return { students, bites, joinRequests, chats, notifications, blockedIds, metrics };
}

function readBody(req) {
  return new Promise((resolve) => {
    let raw = '';
    req.on('data', (c) => (raw += c));
    req.on('end', () => {
      try { resolve(raw ? JSON.parse(raw) : {}); }
      catch (_) { resolve({}); }
    });
  });
}

function sendJson(res, status, obj) {
  res.writeHead(status, { 'Content-Type': 'application/json; charset=utf-8', 'Cache-Control': 'no-store' });
  res.end(JSON.stringify(obj));
}

const server = http.createServer(async (req, res) => {
  const url = new URL(req.url, `http://localhost:${PORT}`);
  const p = url.pathname;

  if (p === '/api/events' && req.method === 'GET') {
    const userId = url.searchParams.get('userId') || 'stu_tanmay';
    res.writeHead(200, { 'Content-Type': 'text/event-stream', 'Cache-Control': 'no-cache', Connection: 'keep-alive' });
    res.write(`event: connected\ndata: ${JSON.stringify({ userId })}\n\n`);
    const client = { res, userId };
    clients.add(client);
    req.on('close', () => clients.delete(client));
    return;
  }

  if (p === '/api/state' && req.method === 'GET') {
    const userId = url.searchParams.get('userId') || 'stu_tanmay';
    return sendJson(res, 200, getFullState(userId));
  }

  if (p === '/api/profile' && req.method === 'PUT') {
    const body = await readBody(req);
    const id = body.id;
    if (!id) return sendJson(res, 400, { error: 'Missing id' });
    db.prepare('UPDATE students SET first_name = ?, branch = ?, year = ?, bio = ?, cravings_json = ? WHERE id = ?')
      .run(body.firstName, body.branch, body.year, body.bio, JSON.stringify(body.foods || []), id);
    pushEvent(null, 'state_sync', { type: 'profile_updated', id });
    return sendJson(res, 200, { ok: true });
  }

  if (p === '/api/bites' && req.method === 'POST') {
    const body = await readBody(req);
    const biteId = 'bite_' + Date.now().toString(36);
    const creatorId = body.creatorId || 'stu_tanmay';
    const buddyId = body.buddyId || null;
    const status = buddyId ? 'UPCOMING' : 'ACTIVE';
    const now = Date.now();
    const expiresAt = now + 2 * 60 * 60 * 1000;

    db.prepare('INSERT INTO bites VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)')
      .run(biteId, creatorId, buddyId, body.food || 'MOMOS', body.time || 'Right Now', body.locId || 'loc_canteen', body.note || '', status, null, null, '[]', expiresAt, now);

    const creator = db.prepare('SELECT first_name FROM students WHERE id = ?').get(creatorId);
    if (buddyId) {
      const buddy = db.prepare('SELECT first_name FROM students WHERE id = ?').get(buddyId);
      db.prepare('INSERT INTO messages VALUES (?,?,?,?,?,?,?)')
        .run('sys_' + biteId, biteId, null, `Safety Reminder: Meet only at ${body.locName || 'approved PIET spot'}. Personal contact details are never exposed.`, 1, nowLabel(), now);
      createNotification(buddyId, `New Bite Invite from ${creator?.first_name || 'Student'}`, `${creator?.first_name || 'A student'} wants ${body.foodName || body.food} (${body.time}) at ${body.locName || 'PIET'}.`, biteId);
      createNotification(creatorId, `Match Confirmed with ${buddy?.firstName || 'Buddy'}`, `Temporary chat unlocked for ${body.foodName || body.food}.`, biteId);
    } else {
      const others = db.prepare('SELECT id FROM students WHERE id != ?').all(creatorId);
      for (const o of others) {
        createNotification(o.id, `Live Campus Craving: ${body.foodName || body.food}`, `${creator?.first_name || 'Someone'} posted a bite for ${body.time} at ${body.locName || 'PIET'}.`, null);
      }
    }

    pushEvent(null, 'state_sync', { type: 'bite_created', biteId });
    return sendJson(res, 201, { biteId, status });
  }

  // Request to join an open ACTIVE bite
  const reqJoinMatch = p.match(/^\/api\/bites\/([^/]+)\/request$/);
  if (reqJoinMatch && req.method === 'POST') {
    const biteId = reqJoinMatch[1];
    const body = await readBody(req);
    const requesterId = body.requesterId;
    if (!requesterId) return sendJson(res, 400, { error: 'Missing requesterId' });
    const bite = db.prepare('SELECT * FROM bites WHERE id = ?').get(biteId);
    if (!bite || bite.status !== 'ACTIVE') return sendJson(res, 400, { error: 'Bite not open' });
    const existing = db.prepare('SELECT id FROM join_requests WHERE bite_id = ? AND requester_id = ? AND status = ?').get(biteId, requesterId, 'PENDING');
    if (existing) return sendJson(res, 200, { ok: true, alreadyRequested: true });

    const reqId = 'jr_' + Date.now().toString(36);
    db.prepare('INSERT INTO join_requests VALUES (?,?,?,?,?)').run(reqId, biteId, requesterId, 'PENDING', Date.now());
    const reqUser = db.prepare('SELECT first_name, branch FROM students WHERE id = ?').get(requesterId);
    createNotification(bite.creator_id, `Join Request from ${reqUser?.first_name || 'Student'}`, `${reqUser?.first_name} (${reqUser?.branch}) wants to join your ${bite.food} bite at ${bite.time_slot}.`, null);
    pushEvent(null, 'state_sync', { type: 'join_requested', biteId });
    return sendJson(res, 201, { reqId });
  }

  // Respond to join request (accept / decline)
  const respMatch = p.match(/^\/api\/requests\/([^/]+)\/respond$/);
  if (respMatch && req.method === 'POST') {
    const reqId = respMatch[1];
    const body = await readBody(req);
    const action = body.action === 'accept' ? 'ACCEPTED' : 'DECLINED';
    const jr = db.prepare('SELECT * FROM join_requests WHERE id = ?').get(reqId);
    if (!jr) return sendJson(res, 404, { error: 'Not found' });

    db.prepare('UPDATE join_requests SET status = ? WHERE id = ?').run(action, reqId);
    const bite = db.prepare('SELECT * FROM bites WHERE id = ?').get(jr.bite_id);
    if (action === 'ACCEPTED' && bite) {
      db.prepare('UPDATE bites SET buddy_id = ?, status = ? WHERE id = ?').run(jr.requester_id, 'UPCOMING', bite.id);
      db.prepare('UPDATE join_requests SET status = ? WHERE bite_id = ? AND id != ?').run('DECLINED', bite.id, reqId);
      db.prepare('INSERT INTO messages VALUES (?,?,?,?,?,?,?)')
        .run('sys_' + bite.id, bite.id, null, 'Safety Reminder: Meet only at approved PIET public spots. Temporary chat expires after meetup.', 1, nowLabel(), Date.now());
      const creator = db.prepare('SELECT first_name FROM students WHERE id = ?').get(bite.creator_id);
      createNotification(jr.requester_id, `${creator?.first_name || 'Buddy'} accepted your request!`, `Temporary chat unlocked for ${bite.food} (${bite.time_slot}).`, bite.id);
    }
    pushEvent(null, 'state_sync', { type: 'request_responded', reqId, action });
    return sendJson(res, 200, { ok: true });
  }

  // Typing indicator
  const typingMatch = p.match(/^\/api\/chats\/([^/]+)\/typing$/);
  if (typingMatch && req.method === 'POST') {
    const biteId = typingMatch[1];
    const body = await readBody(req);
    pushEvent(null, 'typing', { biteId, senderId: body.senderId, firstName: body.firstName });
    return sendJson(res, 200, { ok: true });
  }

  // Send chat message
  const chatMatch = p.match(/^\/api\/chats\/([^/]+)\/messages$/);
  if (chatMatch && req.method === 'POST') {
    const biteId = chatMatch[1];
    const body = await readBody(req);
    const senderId = body.senderId || 'stu_tanmay';
    const text = (body.text || '').trim();
    if (!text) return sendJson(res, 400, { error: 'Empty message' });

    const msgId = 'm_' + Date.now() + '_' + Math.random().toString(36).slice(2, 5);
    const tLabel = nowLabel();
    db.prepare('INSERT INTO messages VALUES (?,?,?,?,?,?,?)').run(msgId, biteId, senderId, text, 0, tLabel, Date.now());
    const msg = { id: msgId, senderId, text, sys: false, time: tLabel };

    const bite = db.prepare('SELECT * FROM bites WHERE id = ?').get(biteId);
    const sender = db.prepare('SELECT first_name FROM students WHERE id = ?').get(senderId);
    const recipientId = bite ? (bite.creator_id === senderId ? bite.buddy_id : bite.creator_id) : null;

    pushEvent(null, 'chat_message', { biteId, msg });
    if (recipientId) createNotification(recipientId, `Message from ${sender?.first_name || 'Buddy'}`, text, biteId);
    return sendJson(res, 201, { msg });
  }

  // Meetup check-in ("I'm at the spot")
  const checkinMatch = p.match(/^\/api\/bites\/([^/]+)\/checkin$/);
  if (checkinMatch && req.method === 'POST') {
    const biteId = checkinMatch[1];
    const body = await readBody(req);
    const userId = body.userId;
    const bite = db.prepare('SELECT * FROM bites WHERE id = ?').get(biteId);
    if (!bite) return sendJson(res, 404, { error: 'Not found' });
    const list = JSON.parse(bite.checked_in_json || '[]');
    if (!list.includes(userId)) {
      list.push(userId);
      db.prepare('UPDATE bites SET checked_in_json = ? WHERE id = ?').run(JSON.stringify(list), biteId);
      const user = db.prepare('SELECT first_name FROM students WHERE id = ?').get(userId);
      const msgId = 'chk_' + Date.now();
      const sysText = `${user?.first_name || 'Buddy'} has arrived at the meetup spot!`;
      db.prepare('INSERT INTO messages VALUES (?,?,?,?,?,?,?)').run(msgId, biteId, null, sysText, 1, nowLabel(), Date.now());
      const recipientId = bite.creator_id === userId ? bite.buddy_id : bite.creator_id;
      if (recipientId) createNotification(recipientId, `${user?.first_name || 'Buddy'} arrived!`, sysText, biteId);
      pushEvent(null, 'chat_message', { biteId, msg: { id: msgId, sys: true, text: sysText, time: nowLabel() } });
      pushEvent(null, 'state_sync', { type: 'checkin', biteId });
    }
    return sendJson(res, 200, { checkedInIds: list });
  }

  // Complete bite
  const completeMatch = p.match(/^\/api\/bites\/([^/]+)\/complete$/);
  if (completeMatch && req.method === 'POST') {
    const biteId = completeMatch[1];
    const body = await readBody(req);
    db.prepare('UPDATE bites SET status = ?, rating = ?, review = ? WHERE id = ?')
      .run('COMPLETED', body.rating || 5, body.review || 'Great campus food meetup.', biteId);
    pushEvent(null, 'state_sync', { type: 'bite_completed', biteId });
    return sendJson(res, 200, { ok: true });
  }

  if (p === '/api/notifications/read' && req.method === 'POST') {
    const body = await readBody(req);
    db.prepare('UPDATE notifications SET is_read = 1 WHERE target_user_id = ?').run(body.userId || 'stu_tanmay');
    return sendJson(res, 200, { ok: true });
  }

  if (p === '/api/safety/block' && req.method === 'POST') {
    const body = await readBody(req);
    db.prepare('INSERT OR IGNORE INTO blocks VALUES (?,?,?)').run(body.blockerId, body.blockedId, Date.now());
    if (body.reason) {
      db.prepare('INSERT INTO reports VALUES (?,?,?,?,?)').run('rep_' + Date.now(), body.blockerId, body.blockedId, body.reason, Date.now());
    }
    pushEvent([body.blockerId], 'state_sync', { type: 'block_updated' });
    return sendJson(res, 201, { ok: true });
  }

  if (p === '/api/safety/unblock' && req.method === 'POST') {
    const body = await readBody(req);
    db.prepare('DELETE FROM blocks WHERE blocker_id = ? AND blocked_id = ?').run(body.blockerId, body.blockedId);
    pushEvent([body.blockerId], 'state_sync', { type: 'block_updated' });
    return sendJson(res, 200, { ok: true });
  }

  let filePath = path.join(ROOT, p === '/' ? 'index.html' : p);
  if (!filePath.startsWith(ROOT) || !fs.existsSync(filePath) || fs.statSync(filePath).isDirectory()) {
    filePath = path.join(ROOT, 'index.html');
  }
  const ext = path.extname(filePath);
  res.writeHead(200, { 'Content-Type': MIME[ext] || 'application/octet-stream', 'Cache-Control': 'no-cache' });
  fs.createReadStream(filePath).pipe(res);
});

server.listen(PORT, () => {
  console.log(`Bite Buddy SQLite Backend + PWA running at http://localhost:${PORT}`);
});
