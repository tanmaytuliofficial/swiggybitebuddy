const http = require('http');
const fs = require('fs');
const path = require('path');

const PORT = 8080;
const ROOT = __dirname;
const DB_PATH = path.join(ROOT, 'db.json');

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

const INITIAL_DB = {
  students: [
    { id: 'stu_tanmay', firstName: 'Tanmay', branch: 'CSE', year: '3rd Year', campus: 'PIET', initials: 'TN', color: '#FC8019', bio: 'Always down for steamed momos or a quick masala dosa break between lectures.', cravings: ['MOMOS', 'PIZZA', 'CHINESE'], availability: 'Available Now', now: true, spot: 'PIET Central Canteen' },
    { id: 'stu_ansh', firstName: 'Ansh', branch: 'IT', year: '3rd Year', campus: 'PIET', initials: 'AN', color: '#159B75', bio: 'Post-lab tandoori momos or peri-peri burgers at Nescafe Courtyard.', cravings: ['BURGERS', 'MOMOS', 'SANDWICHES'], availability: 'Available Now', now: true, spot: 'Nescafe Kiosk Courtyard' },
    { id: 'stu_akshay', firstName: 'Akshay', branch: 'CSE', year: '3rd Year', campus: 'PIET', initials: 'AK', color: '#14213D', bio: 'Thin-crust pizza or biryani after coding sessions. Quick 25-minute bite.', cravings: ['PIZZA', 'BIRYANI', 'MOMOS'], availability: '5:00 PM Today', now: false, spot: 'Main Gate Food Plaza' },
    { id: 'stu_aarav', firstName: 'Aarav', branch: 'CSE', year: '3rd Year', campus: 'PIET', initials: 'AA', color: '#FC8019', bio: 'Post-lab tandoori momos enthusiast. Always down for a 20-minute bite.', cravings: ['MOMOS', 'CHINESE', 'BURGERS'], availability: 'Available Now', now: true, spot: 'PIET Central Canteen' },
    { id: 'stu_diya', firstName: 'Diya', branch: 'IT', year: '2nd Year', campus: 'PIET', initials: 'DY', color: '#159B75', bio: 'Craving thin-crust pizza or grilled sandwiches between afternoon lectures.', cravings: ['PIZZA', 'SANDWICHES', 'MOMOS'], availability: '5:00 PM Today', now: false, spot: 'Nescafe Kiosk Courtyard' },
    { id: 'stu_rohan', firstName: 'Rohan', branch: 'ECE', year: '4th Year', campus: 'PIET', initials: 'RH', color: '#14213D', bio: 'Biryani hunter and filter coffee regular. Placement prep needs good fuel.', cravings: ['BIRYANI', 'SOUTH_INDIAN', 'CHINESE'], availability: 'Available Now', now: true, spot: 'Main Gate Food Plaza' },
    { id: 'stu_ananya', firstName: 'Ananya', branch: 'AI & DS', year: '2nd Year', campus: 'PIET', initials: 'AN', color: '#E0523C', bio: 'Looking for a laid-back buddy for evening momos or chilli paneer.', cravings: ['MOMOS', 'CHINESE', 'SOUTH_INDIAN'], availability: '5:00 PM Today', now: false, spot: 'PIET Central Canteen' },
    { id: 'stu_kabir', firstName: 'Kabir', branch: 'ME', year: '3rd Year', campus: 'PIET', initials: 'KB', color: '#D97706', bio: 'Post-workshop burger cravings hit different. Quick 30-minute meetup.', cravings: ['BURGERS', 'PIZZA', 'SANDWICHES'], availability: 'Available Now', now: true, spot: 'Sports Complex Juice Corner' }
  ],
  bites: [
    { id: 'bite_1', food: 'PIZZA', time: '5:00 PM Today', locId: 'loc_nescafe', note: 'Splitting a medium thin-crust after DBMS lecture.', status: 'UPCOMING', creatorId: 'stu_tanmay', buddyId: 'stu_diya' },
    { id: 'bite_2', food: 'MOMOS', time: 'Yesterday, 5:15 PM', locId: 'loc_canteen', note: 'Kurkure momos and mint chutney at Central Canteen.', status: 'COMPLETED', creatorId: 'stu_tanmay', buddyId: 'stu_aarav', rating: 5, review: 'Great conversation about hackathons and awesome momos.' },
    { id: 'bite_3', food: 'SOUTH_INDIAN', time: 'Mon, 1:15 PM', locId: 'loc_maingate', note: 'Quick Mysore masala dosa lunch break.', status: 'COMPLETED', creatorId: 'stu_tanmay', buddyId: 'stu_rohan', rating: 5, review: 'Easygoing lunch meetup, right on time.' }
  ],
  chats: {
    bite_1: [
      { id: 's1', sys: true, text: 'Safety Reminder: Meet only at PIET approved public spots. Personal phone numbers and hostel details are never exposed.', time: '4:02 PM' },
      { id: 'm1', senderId: 'stu_diya', text: 'Hey! Excited for pizza at 5:00 PM near Nescafe Kiosk Courtyard.', time: '4:03 PM' },
      { id: 'm2', senderId: 'stu_tanmay', text: 'Same here. My lab wraps up at 4:50, I will head straight there.', time: '4:05 PM' }
    ]
  },
  notifications: [],
  reports: []
};

function loadDb() {
  try {
    if (fs.existsSync(DB_PATH)) {
      return JSON.parse(fs.readFileSync(DB_PATH, 'utf8'));
    }
  } catch (_) {}
  fs.writeFileSync(DB_PATH, JSON.stringify(INITIAL_DB, null, 2));
  return JSON.parse(JSON.stringify(INITIAL_DB));
}

function saveDb(db) {
  fs.writeFileSync(DB_PATH, JSON.stringify(db, null, 2));
}

let db = loadDb();
const clients = new Set(); // { res, userId }

function pushEvent(targetUserIds, eventName, payload) {
  const data = JSON.stringify(payload);
  for (const c of clients) {
    if (!targetUserIds || targetUserIds.includes(c.userId)) {
      c.res.write(`event: ${eventName}\ndata: ${data}\n\n`);
    }
  }
}

function addNotification(targetUserId, title, body, biteId = null) {
  const notif = {
    id: 'n_' + Date.now() + '_' + Math.random().toString(36).slice(2, 6),
    targetUserId,
    title,
    body,
    biteId,
    read: false,
    time: new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' })
  };
  db.notifications.unshift(notif);
  if (db.notifications.length > 60) db.notifications.length = 60;
  saveDb(db);
  pushEvent([targetUserId], 'notification', notif);
  return notif;
}

function readBody(req) {
  return new Promise((resolve) => {
    let raw = '';
    req.on('data', (chunk) => (raw += chunk));
    req.on('end', () => {
      try { resolve(raw ? JSON.parse(raw) : {}); }
      catch (_) { resolve({}); }
    });
  });
}

function sendJson(res, status, obj) {
  res.writeHead(status, {
    'Content-Type': 'application/json; charset=utf-8',
    'Cache-Control': 'no-store'
  });
  res.end(JSON.stringify(obj));
}

const server = http.createServer(async (req, res) => {
  const url = new URL(req.url, `http://localhost:${PORT}`);
  const p = url.pathname;

  // SSE Real-time stream
  if (p === '/api/events' && req.method === 'GET') {
    const userId = url.searchParams.get('userId') || 'stu_tanmay';
    res.writeHead(200, {
      'Content-Type': 'text/event-stream',
      'Cache-Control': 'no-cache',
      Connection: 'keep-alive'
    });
    res.write(`event: connected\ndata: ${JSON.stringify({ userId })}\n\n`);
    const client = { res, userId };
    clients.add(client);
    req.on('close', () => clients.delete(client));
    return;
  }

  // Get full state for user
  if (p === '/api/state' && req.method === 'GET') {
    const userId = url.searchParams.get('userId') || 'stu_tanmay';
    const myNotifs = db.notifications.filter((n) => n.targetUserId === userId);
    return sendJson(res, 200, {
      students: db.students,
      bites: db.bites,
      chats: db.chats,
      notifications: myNotifs
    });
  }

  // Create bite or match
  if (p === '/api/bites' && req.method === 'POST') {
    const body = await readBody(req);
    const biteId = body.id || 'bite_' + Date.now().toString(36);
    const newBite = {
      id: biteId,
      food: body.food || 'MOMOS',
      time: body.time || 'Right Now',
      locId: body.locId || 'loc_canteen',
      note: body.note || '',
      status: body.buddyId ? 'UPCOMING' : 'ACTIVE',
      creatorId: body.creatorId || 'stu_tanmay',
      buddyId: body.buddyId || null
    };
    db.bites.unshift(newBite);

    const creator = db.students.find((s) => s.id === newBite.creatorId);
    const buddy = newBite.buddyId ? db.students.find((s) => s.id === newBite.buddyId) : null;

    if (buddy) {
      db.chats[biteId] = [
        { id: 'sys_' + biteId, sys: true, text: `Safety Reminder: Meet only at ${body.locName || 'approved PIET spot'}. Personal contact details are never exposed.`, time: 'Now' },
        { id: 'hi_' + biteId, senderId: buddy.id, text: `Hey ${creator?.firstName || ''}! Down for ${body.foodName || newBite.food} at ${body.locName || 'campus'}.`, time: 'Now' }
      ];
      saveDb(db);
      addNotification(
        buddy.id,
        `New Bite Invite from ${creator?.firstName || 'Student'}`,
        `${creator?.firstName || 'A student'} wants ${body.foodName || newBite.food} (${newBite.time}) at ${body.locName || 'PIET'}.`,
        biteId
      );
      addNotification(
        newBite.creatorId,
        `Match Confirmed with ${buddy.firstName}`,
        `Temporary chat unlocked for ${body.foodName || newBite.food} at ${body.locName || 'PIET'}.`,
        biteId
      );
    } else {
      saveDb(db);
      // Broadcast open campus bite to all other students
      const others = db.students.filter((s) => s.id !== newBite.creatorId).map((s) => s.id);
      others.forEach((uid) => {
        addNotification(
          uid,
          `New Campus Bite: ${body.foodName || newBite.food}`,
          `${creator?.firstName || 'Someone'} posted a bite for ${newBite.time} at ${body.locName || 'PIET'}.`,
          biteId
        );
      });
    }

    pushEvent(null, 'state_sync', { type: 'bite_created', bite: newBite });
    return sendJson(res, 201, { bite: newBite, chat: db.chats[biteId] || [] });
  }

  // Send chat message
  const chatMatch = p.match(/^\/api\/chats\/([^/]+)\/messages$/);
  if (chatMatch && req.method === 'POST') {
    const biteId = chatMatch[1];
    const body = await readBody(req);
    const senderId = body.senderId || 'stu_tanmay';
    const text = (body.text || '').trim();
    if (!text) return sendJson(res, 400, { error: 'Empty message' });

    if (!db.chats[biteId]) db.chats[biteId] = [];
    const msg = {
      id: 'm_' + Date.now() + '_' + Math.random().toString(36).slice(2, 5),
      senderId,
      text,
      time: new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' })
    };
    db.chats[biteId].push(msg);
    saveDb(db);

    const bite = db.bites.find((b) => b.id === biteId);
    const sender = db.students.find((s) => s.id === senderId);
    const recipientId = bite ? (bite.creatorId === senderId ? bite.buddyId : bite.creatorId) : null;

    pushEvent(null, 'chat_message', { biteId, msg });
    if (recipientId) {
      addNotification(recipientId, `Message from ${sender?.firstName || 'Buddy'}`, text, biteId);
    }

    // If recipient is not actively connected in another tab, simulate a smart demo reply
    const recipientOnline = recipientId && Array.from(clients).some((c) => c.userId === recipientId);
    if (recipientId && !recipientOnline) {
      setTimeout(() => {
        const lower = text.toLowerCase();
        const replyText = lower.includes('late')
          ? 'No worries! I will grab a spot near the entrance.'
          : lower.includes('table')
          ? 'Yes, grabbing a table in the shaded seating area right now.'
          : 'Sounds good! Heading to the meetup spot now.';
        const replyMsg = {
          id: 'r_' + Date.now(),
          senderId: recipientId,
          text: replyText,
          time: new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' })
        };
        db.chats[biteId].push(replyMsg);
        saveDb(db);
        const buddy = db.students.find((s) => s.id === recipientId);
        pushEvent(null, 'chat_message', { biteId, msg: replyMsg });
        addNotification(senderId, `${buddy?.firstName || 'Buddy'} replied`, replyText, biteId);
      }, 900);
    }

    return sendJson(res, 201, { msg });
  }

  // Complete bite
  const completeMatch = p.match(/^\/api\/bites\/([^/]+)\/complete$/);
  if (completeMatch && req.method === 'POST') {
    const biteId = completeMatch[1];
    const body = await readBody(req);
    const bite = db.bites.find((b) => b.id === biteId);
    if (!bite) return sendJson(res, 404, { error: 'Not found' });
    bite.status = 'COMPLETED';
    bite.rating = body.rating || 5;
    bite.review = body.review || 'Great campus food meetup.';
    saveDb(db);
    pushEvent(null, 'state_sync', { type: 'bite_completed', biteId });
    return sendJson(res, 200, { bite });
  }

  // Mark notifications read
  if (p === '/api/notifications/read' && req.method === 'POST') {
    const body = await readBody(req);
    const userId = body.userId || 'stu_tanmay';
    db.notifications.forEach((n) => {
      if (n.targetUserId === userId) n.read = true;
    });
    saveDb(db);
    return sendJson(res, 200, { ok: true });
  }

  // Report/block
  if (p === '/api/safety/report' && req.method === 'POST') {
    const body = await readBody(req);
    db.reports.push({ ...body, at: new Date().toISOString() });
    saveDb(db);
    return sendJson(res, 201, { ok: true });
  }

  // Static files
  let filePath = path.join(ROOT, p === '/' ? 'index.html' : p);
  if (!filePath.startsWith(ROOT) || !fs.existsSync(filePath) || fs.statSync(filePath).isDirectory()) {
    filePath = path.join(ROOT, 'index.html');
  }
  const ext = path.extname(filePath);
  res.writeHead(200, {
    'Content-Type': MIME[ext] || 'application/octet-stream',
    'Cache-Control': 'no-cache'
  });
  fs.createReadStream(filePath).pipe(res);
});

server.listen(PORT, () => {
  console.log(`Bite Buddy Backend + PWA running at http://localhost:${PORT}`);
});
