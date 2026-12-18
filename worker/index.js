import { DurableObject } from "cloudflare:workers";

export class BiteBuddyRoom extends DurableObject {
  constructor(ctx, env) {
    super(ctx, env);
    this.clients = new Set();
    this.encoder = new TextEncoder();
    this.sql = ctx.storage.sql;
    this.initSchema();
  }

  initSchema() {
    this.sql.exec(`
      CREATE TABLE IF NOT EXISTS students (
        id TEXT PRIMARY KEY, first_name TEXT NOT NULL, branch TEXT NOT NULL,
        year TEXT NOT NULL, campus TEXT NOT NULL, initials TEXT NOT NULL,
        color TEXT NOT NULL, bio TEXT NOT NULL, cravings_json TEXT NOT NULL,
        availability TEXT NOT NULL, is_available_now INTEGER NOT NULL, spot TEXT NOT NULL
      );
      CREATE TABLE IF NOT EXISTS bites (
        id TEXT PRIMARY KEY, creator_id TEXT NOT NULL, buddy_id TEXT,
        food TEXT NOT NULL, time_slot TEXT NOT NULL, loc_id TEXT NOT NULL,
        note TEXT NOT NULL, status TEXT NOT NULL, rating INTEGER,
        review TEXT, checked_in_json TEXT NOT NULL DEFAULT '[]',
        expires_at INTEGER, created_at INTEGER NOT NULL
      );
      CREATE TABLE IF NOT EXISTS join_requests (
        id TEXT PRIMARY KEY, bite_id TEXT NOT NULL, requester_id TEXT NOT NULL,
        status TEXT NOT NULL, created_at INTEGER NOT NULL
      );
      CREATE TABLE IF NOT EXISTS messages (
        id TEXT PRIMARY KEY, bite_id TEXT NOT NULL, sender_id TEXT,
        text TEXT NOT NULL, is_system INTEGER NOT NULL DEFAULT 0,
        time_label TEXT NOT NULL, created_at INTEGER NOT NULL
      );
      CREATE TABLE IF NOT EXISTS notifications (
        id TEXT PRIMARY KEY, target_user_id TEXT NOT NULL, title TEXT NOT NULL,
        body TEXT NOT NULL, bite_id TEXT, is_read INTEGER NOT NULL DEFAULT 0,
        time_label TEXT NOT NULL, created_at INTEGER NOT NULL
      );
      CREATE TABLE IF NOT EXISTS blocks (
        blocker_id TEXT NOT NULL, blocked_id TEXT NOT NULL, created_at INTEGER NOT NULL,
        PRIMARY KEY (blocker_id, blocked_id)
      );
      CREATE TABLE IF NOT EXISTS reports (
        id TEXT PRIMARY KEY, reporter_id TEXT NOT NULL, target_id TEXT NOT NULL,
        reason TEXT NOT NULL, created_at INTEGER NOT NULL
      );
    `);

    const count = this.sql.exec("SELECT COUNT(*) AS c FROM students").one().c;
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
    for (const s of students) {
      this.sql.exec("INSERT INTO students VALUES (?,?,?,?,?,?,?,?,?,?,?,?)", ...s);
    }

    const now = Date.now();
    this.sql.exec("INSERT INTO bites VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)", 'bite_live_1', 'stu_akshay', null, 'MOMOS', '5:00 PM Today', 'loc_canteen', 'Steamed + Kurkure momos after DBMS lab. Join in!', 'ACTIVE', null, null, '[]', now + 7200000, now - 300000);
    this.sql.exec("INSERT INTO bites VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)", 'bite_1', 'stu_tanmay', 'stu_diya', 'PIZZA', '5:00 PM Today', 'loc_nescafe', 'Splitting a medium thin-crust after DBMS lecture.', 'UPCOMING', null, null, '[]', now + 7200000, now - 1800000);
    this.sql.exec("INSERT INTO bites VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)", 'bite_2', 'stu_tanmay', 'stu_aarav', 'MOMOS', 'Yesterday, 5:15 PM', 'loc_canteen', 'Kurkure momos and mint chutney at Central Canteen.', 'COMPLETED', 5, 'Great conversation about hackathons and awesome momos.', '["stu_tanmay","stu_aarav"]', null, now - 86400000);
    this.sql.exec("INSERT INTO bites VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)", 'bite_3', 'stu_tanmay', 'stu_rohan', 'SOUTH_INDIAN', 'Mon, 1:15 PM', 'loc_maingate', 'Quick Mysore masala dosa lunch break.', 'COMPLETED', 5, 'Easygoing lunch meetup, right on time.', '["stu_tanmay","stu_rohan"]', null, now - 172800000);

    this.sql.exec("INSERT INTO messages VALUES (?,?,?,?,?,?,?)", 's1', 'bite_1', null, 'Safety Reminder: Meet only at PIET approved public spots. Personal phone numbers and hostel details are never exposed.', 1, '4:02 PM', now - 1700000);
    this.sql.exec("INSERT INTO messages VALUES (?,?,?,?,?,?,?)", 'm1', 'bite_1', 'stu_diya', 'Hey! Excited for pizza at 5:00 PM near Nescafe Kiosk Courtyard.', 0, '4:03 PM', now - 1600000);
    this.sql.exec("INSERT INTO messages VALUES (?,?,?,?,?,?,?)", 'm2', 'bite_1', 'stu_tanmay', 'Same here. My lab wraps up at 4:50, I will head straight there.', 0, '4:05 PM', now - 1500000);
  }

  nowLabel() {
    return new Date().toLocaleTimeString('en-IN', { hour: '2-digit', minute: '2-digit' });
  }

  pushEvent(targetUserIds, eventName, payload) {
    const chunk = this.encoder.encode(`event: ${eventName}\ndata: ${JSON.stringify(payload)}\n\n`);
    for (const c of this.clients) {
      if (!targetUserIds || targetUserIds.includes(c.userId)) {
        try { c.controller.enqueue(chunk); } catch (_) { this.clients.delete(c); }
      }
    }
  }

  createNotification(targetUserId, title, body, biteId = null) {
    const id = 'n_' + Date.now() + '_' + Math.random().toString(36).slice(2, 6);
    const timeLabel = this.nowLabel();
    this.sql.exec("INSERT INTO notifications VALUES (?,?,?,?,?,0,?,?)", id, targetUserId, title, body, biteId, timeLabel, Date.now());
    const notif = { id, targetUserId, title, body, biteId, read: false, time: timeLabel };
    this.pushEvent([targetUserId], 'notification', notif);
    return notif;
  }

  getFullState(userId) {
    const blockedIds = this.sql.exec("SELECT blocked_id FROM blocks WHERE blocker_id = ?", userId).toArray().map((r) => r.blocked_id);
    const students = this.sql.exec("SELECT * FROM students").toArray().map((r) => ({
      id: r.id, firstName: r.first_name, branch: r.branch, year: r.year, campus: r.campus,
      initials: r.initials, color: r.color, bio: r.bio, cravings: JSON.parse(r.cravings_json),
      availability: r.availability, now: !!r.is_available_now, spot: r.spot
    }));
    const bites = this.sql.exec("SELECT * FROM bites ORDER BY created_at DESC").toArray().map((r) => ({
      id: r.id, creatorId: r.creator_id, buddyId: r.buddy_id, food: r.food, time: r.time_slot,
      locId: r.loc_id, note: r.note, status: r.status, rating: r.rating, review: r.review,
      checkedInIds: JSON.parse(r.checked_in_json || '[]'), expiresAt: r.expires_at
    }));
    const joinRequests = this.sql.exec("SELECT * FROM join_requests WHERE status = 'PENDING' ORDER BY created_at DESC").toArray().map((r) => ({
      id: r.id, biteId: r.bite_id, requesterId: r.requester_id, status: r.status
    }));
    const chats = {};
    for (const m of this.sql.exec("SELECT * FROM messages ORDER BY created_at ASC").toArray()) {
      if (!chats[m.bite_id]) chats[m.bite_id] = [];
      chats[m.bite_id].push({ id: m.id, senderId: m.sender_id, text: m.text, sys: !!m.is_system, time: m.time_label });
    }
    const notifications = this.sql.exec("SELECT * FROM notifications WHERE target_user_id = ? ORDER BY created_at DESC LIMIT 40", userId).toArray().map((n) => ({
      id: n.id, targetUserId: n.target_user_id, title: n.title, body: n.body, biteId: n.bite_id, read: !!n.is_read, time: n.time_label
    }));
    const metrics = {
      verifiedStudents: students.length * 30,
      activeCravings: bites.filter((b) => b.status === 'ACTIVE').length,
      meetupsToday: bites.filter((b) => b.status !== 'ACTIVE').length
    };
    return { students, bites, joinRequests, chats, notifications, blockedIds, metrics };
  }

  async fetch(request) {
    const url = new URL(request.url);
    const p = url.pathname;

    if (p === '/api/events' && request.method === 'GET') {
      const userId = url.searchParams.get('userId') || 'stu_tanmay';
      let clientObj;
      const stream = new ReadableStream({
        start: (controller) => {
          clientObj = { controller, userId };
          this.clients.add(clientObj);
          controller.enqueue(this.encoder.encode(`event: connected\ndata: ${JSON.stringify({ userId })}\n\n`));
        },
        cancel: () => { if (clientObj) this.clients.delete(clientObj); }
      });
      return new Response(stream, { headers: { 'Content-Type': 'text/event-stream', 'Cache-Control': 'no-cache', Connection: 'keep-alive' } });
    }

    if (p === '/api/state' && request.method === 'GET') {
      return Response.json(this.getFullState(url.searchParams.get('userId') || 'stu_tanmay'));
    }

    if (p === '/api/profile' && request.method === 'PUT') {
      const b = await request.json().catch(() => ({}));
      this.sql.exec("UPDATE students SET first_name=?, branch=?, year=?, bio=?, cravings_json=? WHERE id=?", b.firstName, b.branch, b.year, b.bio, JSON.stringify(b.foods || []), b.id);
      this.pushEvent(null, 'state_sync', { type: 'profile_updated' });
      return Response.json({ ok: true });
    }

    if (p === '/api/bites' && request.method === 'POST') {
      const b = await request.json().catch(() => ({}));
      const biteId = 'bite_' + Date.now().toString(36);
      const creatorId = b.creatorId || 'stu_tanmay';
      const buddyId = b.buddyId || null;
      const status = buddyId ? 'UPCOMING' : 'ACTIVE';
      const now = Date.now();
      this.sql.exec("INSERT INTO bites VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)", biteId, creatorId, buddyId, b.food || 'MOMOS', b.time || 'Right Now', b.locId || 'loc_canteen', b.note || '', status, null, null, '[]', now + 7200000, now);

      const creator = this.sql.exec("SELECT first_name FROM students WHERE id = ?", creatorId).toArray()[0];
      if (buddyId) {
        const buddy = this.sql.exec("SELECT first_name FROM students WHERE id = ?", buddyId).toArray()[0];
        this.sql.exec("INSERT INTO messages VALUES (?,?,?,?,?,?,?)", 'sys_' + biteId, biteId, null, `Safety Reminder: Meet only at ${b.locName || 'approved PIET spot'}. Personal contact details are never exposed.`, 1, this.nowLabel(), now);
        this.createNotification(buddyId, `New Bite Invite from ${creator?.first_name || 'Student'}`, `${creator?.first_name || 'A student'} wants ${b.foodName || b.food} (${b.time}) at ${b.locName || 'PIET'}.`, biteId);
        this.createNotification(creatorId, `Match Confirmed with ${buddy?.first_name || 'Buddy'}`, `Temporary chat unlocked for ${b.foodName || b.food}.`, biteId);
      } else {
        for (const o of this.sql.exec("SELECT id FROM students WHERE id != ?", creatorId).toArray()) {
          this.createNotification(o.id, `Live Campus Craving: ${b.foodName || b.food}`, `${creator?.first_name || 'Someone'} posted a bite for ${b.time} at ${b.locName || 'PIET'}.`, null);
        }
      }
      this.pushEvent(null, 'state_sync', { type: 'bite_created', biteId });
      return Response.json({ biteId, status }, { status: 201 });
    }

    const reqJoinMatch = p.match(/^\/api\/bites\/([^/]+)\/request$/);
    if (reqJoinMatch && request.method === 'POST') {
      const biteId = reqJoinMatch[1];
      const b = await request.json().catch(() => ({}));
      const bite = this.sql.exec("SELECT * FROM bites WHERE id = ?", biteId).toArray()[0];
      if (!bite || bite.status !== 'ACTIVE') return Response.json({ error: 'Bite not open' }, { status: 400 });
      const existing = this.sql.exec("SELECT id FROM join_requests WHERE bite_id=? AND requester_id=? AND status='PENDING'", biteId, b.requesterId).toArray()[0];
      if (existing) return Response.json({ ok: true, alreadyRequested: true });
      const reqId = 'jr_' + Date.now().toString(36);
      this.sql.exec("INSERT INTO join_requests VALUES (?,?,?,?,?)", reqId, biteId, b.requesterId, 'PENDING', Date.now());
      const reqUser = this.sql.exec("SELECT first_name, branch FROM students WHERE id=?", b.requesterId).toArray()[0];
      this.createNotification(bite.creator_id, `Join Request from ${reqUser?.first_name || 'Student'}`, `${reqUser?.first_name} (${reqUser?.branch}) wants to join your ${bite.food} bite at ${bite.time_slot}.`, null);
      this.pushEvent(null, 'state_sync', { type: 'join_requested', biteId });
      return Response.json({ reqId }, { status: 201 });
    }

    const respMatch = p.match(/^\/api\/requests\/([^/]+)\/respond$/);
    if (respMatch && request.method === 'POST') {
      const reqId = respMatch[1];
      const b = await request.json().catch(() => ({}));
      const action = b.action === 'accept' ? 'ACCEPTED' : 'DECLINED';
      const jr = this.sql.exec("SELECT * FROM join_requests WHERE id=?", reqId).toArray()[0];
      if (!jr) return Response.json({ error: 'Not found' }, { status: 404 });
      this.sql.exec("UPDATE join_requests SET status=? WHERE id=?", action, reqId);
      const bite = this.sql.exec("SELECT * FROM bites WHERE id=?", jr.bite_id).toArray()[0];
      if (action === 'ACCEPTED' && bite) {
        this.sql.exec("UPDATE bites SET buddy_id=?, status='UPCOMING' WHERE id=?", jr.requester_id, bite.id);
        this.sql.exec("UPDATE join_requests SET status='DECLINED' WHERE bite_id=? AND id!=?", bite.id, reqId);
        this.sql.exec("INSERT INTO messages VALUES (?,?,?,?,?,?,?)", 'sys_' + bite.id, bite.id, null, 'Safety Reminder: Meet only at approved PIET public spots. Temporary chat expires after meetup.', 1, this.nowLabel(), Date.now());
        const creator = this.sql.exec("SELECT first_name FROM students WHERE id=?", bite.creator_id).toArray()[0];
        this.createNotification(jr.requester_id, `${creator?.first_name || 'Buddy'} accepted your request!`, `Temporary chat unlocked for ${bite.food} (${bite.time_slot}).`, bite.id);
      }
      this.pushEvent(null, 'state_sync', { type: 'request_responded', reqId, action });
      return Response.json({ ok: true });
    }

    const typingMatch = p.match(/^\/api\/chats\/([^/]+)\/typing$/);
    if (typingMatch && request.method === 'POST') {
      const b = await request.json().catch(() => ({}));
      this.pushEvent(null, 'typing', { biteId: typingMatch[1], senderId: b.senderId, firstName: b.firstName });
      return Response.json({ ok: true });
    }

    const chatMatch = p.match(/^\/api\/chats\/([^/]+)\/messages$/);
    if (chatMatch && request.method === 'POST') {
      const biteId = chatMatch[1];
      const b = await request.json().catch(() => ({}));
      const text = (b.text || '').trim();
      if (!text) return Response.json({ error: 'Empty message' }, { status: 400 });
      const msgId = 'm_' + Date.now() + '_' + Math.random().toString(36).slice(2, 5);
      const tLabel = this.nowLabel();
      this.sql.exec("INSERT INTO messages VALUES (?,?,?,?,?,?,?)", msgId, biteId, b.senderId, text, 0, tLabel, Date.now());
      const msg = { id: msgId, senderId: b.senderId, text, sys: false, time: tLabel };
      const bite = this.sql.exec("SELECT * FROM bites WHERE id=?", biteId).toArray()[0];
      const sender = this.sql.exec("SELECT first_name FROM students WHERE id=?", b.senderId).toArray()[0];
      const recipientId = bite ? (bite.creator_id === b.senderId ? bite.buddy_id : bite.creator_id) : null;
      this.pushEvent(null, 'chat_message', { biteId, msg });
      if (recipientId) this.createNotification(recipientId, `Message from ${sender?.first_name || 'Buddy'}`, text, biteId);
      return Response.json({ msg }, { status: 201 });
    }

    const checkinMatch = p.match(/^\/api\/bites\/([^/]+)\/checkin$/);
    if (checkinMatch && request.method === 'POST') {
      const biteId = checkinMatch[1];
      const b = await request.json().catch(() => ({}));
      const bite = this.sql.exec("SELECT * FROM bites WHERE id=?", biteId).toArray()[0];
      if (!bite) return Response.json({ error: 'Not found' }, { status: 404 });
      const list = JSON.parse(bite.checked_in_json || '[]');
      if (!list.includes(b.userId)) {
        list.push(b.userId);
        this.sql.exec("UPDATE bites SET checked_in_json=? WHERE id=?", JSON.stringify(list), biteId);
        const user = this.sql.exec("SELECT first_name FROM students WHERE id=?", b.userId).toArray()[0];
        const msgId = 'chk_' + Date.now();
        const sysText = `${user?.first_name || 'Buddy'} has arrived at the meetup spot!`;
        this.sql.exec("INSERT INTO messages VALUES (?,?,?,?,?,?,?)", msgId, biteId, null, sysText, 1, this.nowLabel(), Date.now());
        const recipientId = bite.creator_id === b.userId ? bite.buddy_id : bite.creator_id;
        if (recipientId) this.createNotification(recipientId, `${user?.first_name || 'Buddy'} arrived!`, sysText, biteId);
        this.pushEvent(null, 'chat_message', { biteId, msg: { id: msgId, sys: true, text: sysText, time: this.nowLabel() } });
        this.pushEvent(null, 'state_sync', { type: 'checkin', biteId });
      }
      return Response.json({ checkedInIds: list });
    }

    const completeMatch = p.match(/^\/api\/bites\/([^/]+)\/complete$/);
    if (completeMatch && request.method === 'POST') {
      const b = await request.json().catch(() => ({}));
      this.sql.exec("UPDATE bites SET status='COMPLETED', rating=?, review=? WHERE id=?", b.rating || 5, b.review || 'Great campus food meetup.', completeMatch[1]);
      this.pushEvent(null, 'state_sync', { type: 'bite_completed' });
      return Response.json({ ok: true });
    }

    if (p === '/api/notifications/read' && request.method === 'POST') {
      const b = await request.json().catch(() => ({}));
      this.sql.exec("UPDATE notifications SET is_read=1 WHERE target_user_id=?", b.userId || 'stu_tanmay');
      return Response.json({ ok: true });
    }

    if (p === '/api/safety/block' && request.method === 'POST') {
      const b = await request.json().catch(() => ({}));
      this.sql.exec("INSERT OR IGNORE INTO blocks VALUES (?,?,?)", b.blockerId, b.blockedId, Date.now());
      if (b.reason) this.sql.exec("INSERT INTO reports VALUES (?,?,?,?,?)", 'rep_' + Date.now(), b.blockerId, b.blockedId, b.reason, Date.now());
      this.pushEvent([b.blockerId], 'state_sync', { type: 'block_updated' });
      return Response.json({ ok: true }, { status: 201 });
    }

    if (p === '/api/safety/unblock' && request.method === 'POST') {
      const b = await request.json().catch(() => ({}));
      this.sql.exec("DELETE FROM blocks WHERE blocker_id=? AND blocked_id=?", b.blockerId, b.blockedId);
      this.pushEvent([b.blockerId], 'state_sync', { type: 'block_updated' });
      return Response.json({ ok: true });
    }

    return Response.json({ error: 'Not found' }, { status: 404 });
  }
}

export default {
  async fetch(request, env) {
    const url = new URL(request.url);
    if (url.pathname.startsWith('/api/')) {
      const id = env.BITE_ROOM.idFromName('piet-pilot-room-v2');
      return env.BITE_ROOM.get(id).fetch(request);
    }
    return env.ASSETS.fetch(request);
  }
};
