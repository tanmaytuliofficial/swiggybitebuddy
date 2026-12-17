import { DurableObject } from "cloudflare:workers";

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

export class BiteBuddyRoom extends DurableObject {
  constructor(ctx, env) {
    super(ctx, env);
    this.clients = new Set();
    this.encoder = new TextEncoder();
  }

  async getDb() {
    let db = await this.ctx.storage.get('db');
    if (!db) {
      db = structuredClone(INITIAL_DB);
      await this.ctx.storage.put('db', db);
    }
    return db;
  }

  async saveDb(db) {
    await this.ctx.storage.put('db', db);
  }

  pushEvent(targetUserIds, eventName, payload) {
    const chunk = this.encoder.encode(`event: ${eventName}\ndata: ${JSON.stringify(payload)}\n\n`);
    for (const client of this.clients) {
      if (!targetUserIds || targetUserIds.includes(client.userId)) {
        try {
          client.controller.enqueue(chunk);
        } catch (_) {
          this.clients.delete(client);
        }
      }
    }
  }

  async addNotification(db, targetUserId, title, body, biteId = null) {
    const notif = {
      id: 'n_' + Date.now() + '_' + Math.random().toString(36).slice(2, 6),
      targetUserId,
      title,
      body,
      biteId,
      read: false,
      time: new Date().toLocaleTimeString('en-IN', { hour: '2-digit', minute: '2-digit' })
    };
    db.notifications.unshift(notif);
    if (db.notifications.length > 60) db.notifications.length = 60;
    await this.saveDb(db);
    this.pushEvent([targetUserId], 'notification', notif);
    return notif;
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
        cancel: () => {
          if (clientObj) this.clients.delete(clientObj);
        }
      });
      return new Response(stream, {
        headers: {
          'Content-Type': 'text/event-stream',
          'Cache-Control': 'no-cache',
          'Connection': 'keep-alive'
        }
      });
    }

    const db = await this.getDb();

    if (p === '/api/state' && request.method === 'GET') {
      const userId = url.searchParams.get('userId') || 'stu_tanmay';
      return Response.json({
        students: db.students,
        bites: db.bites,
        chats: db.chats,
        notifications: db.notifications.filter((n) => n.targetUserId === userId)
      });
    }

    if (p === '/api/bites' && request.method === 'POST') {
      const body = await request.json().catch(() => ({}));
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
        await this.saveDb(db);
        await this.addNotification(db, buddy.id, `New Bite Invite from ${creator?.firstName || 'Student'}`, `${creator?.firstName || 'A student'} wants ${body.foodName || newBite.food} (${newBite.time}) at ${body.locName || 'PIET'}.`, biteId);
        await this.addNotification(db, newBite.creatorId, `Match Confirmed with ${buddy.firstName}`, `Temporary chat unlocked for ${body.foodName || newBite.food} at ${body.locName || 'PIET'}.`, biteId);
      } else {
        await this.saveDb(db);
        const others = db.students.filter((s) => s.id !== newBite.creatorId).map((s) => s.id);
        for (const uid of others) {
          await this.addNotification(db, uid, `New Campus Bite: ${body.foodName || newBite.food}`, `${creator?.firstName || 'Someone'} posted a bite for ${newBite.time} at ${body.locName || 'PIET'}.`, biteId);
        }
      }

      this.pushEvent(null, 'state_sync', { type: 'bite_created', bite: newBite });
      return Response.json({ bite: newBite, chat: db.chats[biteId] || [] }, { status: 201 });
    }

    const chatMatch = p.match(/^\/api\/chats\/([^/]+)\/messages$/);
    if (chatMatch && request.method === 'POST') {
      const biteId = chatMatch[1];
      const body = await request.json().catch(() => ({}));
      const senderId = body.senderId || 'stu_tanmay';
      const text = (body.text || '').trim();
      if (!text) return Response.json({ error: 'Empty message' }, { status: 400 });

      if (!db.chats[biteId]) db.chats[biteId] = [];
      const msg = {
        id: 'm_' + Date.now() + '_' + Math.random().toString(36).slice(2, 5),
        senderId,
        text,
        time: new Date().toLocaleTimeString('en-IN', { hour: '2-digit', minute: '2-digit' })
      };
      db.chats[biteId].push(msg);
      await this.saveDb(db);

      const bite = db.bites.find((b) => b.id === biteId);
      const sender = db.students.find((s) => s.id === senderId);
      const recipientId = bite ? (bite.creatorId === senderId ? bite.buddyId : bite.creatorId) : null;

      this.pushEvent(null, 'chat_message', { biteId, msg });
      if (recipientId) {
        await this.addNotification(db, recipientId, `Message from ${sender?.firstName || 'Buddy'}`, text, biteId);
      }

      const recipientOnline = recipientId && Array.from(this.clients).some((c) => c.userId === recipientId);
      if (recipientId && !recipientOnline) {
        const lower = text.toLowerCase();
        const replyText = lower.includes('late')
          ? 'No worries! I will grab a spot near the entrance.'
          : lower.includes('table')
          ? 'Yes, grabbing a table in the shaded seating area right now.'
          : 'Sounds good! Heading to the meetup spot now.';
        const replyMsg = {
          id: 'r_' + (Date.now() + 1),
          senderId: recipientId,
          text: replyText,
          time: new Date().toLocaleTimeString('en-IN', { hour: '2-digit', minute: '2-digit' })
        };
        db.chats[biteId].push(replyMsg);
        await this.saveDb(db);
        const buddy = db.students.find((s) => s.id === recipientId);
        this.pushEvent(null, 'chat_message', { biteId, msg: replyMsg });
        await this.addNotification(db, senderId, `${buddy?.firstName || 'Buddy'} replied`, replyText, biteId);
      }

      return Response.json({ msg }, { status: 201 });
    }

    const completeMatch = p.match(/^\/api\/bites\/([^/]+)\/complete$/);
    if (completeMatch && request.method === 'POST') {
      const biteId = completeMatch[1];
      const body = await request.json().catch(() => ({}));
      const bite = db.bites.find((b) => b.id === biteId);
      if (!bite) return Response.json({ error: 'Not found' }, { status: 404 });
      bite.status = 'COMPLETED';
      bite.rating = body.rating || 5;
      bite.review = body.review || 'Great campus food meetup.';
      await this.saveDb(db);
      this.pushEvent(null, 'state_sync', { type: 'bite_completed', biteId });
      return Response.json({ bite });
    }

    if (p === '/api/notifications/read' && request.method === 'POST') {
      const body = await request.json().catch(() => ({}));
      const userId = body.userId || 'stu_tanmay';
      db.notifications.forEach((n) => { if (n.targetUserId === userId) n.read = true; });
      await this.saveDb(db);
      return Response.json({ ok: true });
    }

    if (p === '/api/safety/report' && request.method === 'POST') {
      const body = await request.json().catch(() => ({}));
      db.reports.push({ ...body, at: new Date().toISOString() });
      await this.saveDb(db);
      return Response.json({ ok: true }, { status: 201 });
    }

    return Response.json({ error: 'Not found' }, { status: 404 });
  }
}

export default {
  async fetch(request, env) {
    const url = new URL(request.url);
    if (url.pathname.startsWith('/api/')) {
      const id = env.BITE_ROOM.idFromName('piet-pilot-room');
      const stub = env.BITE_ROOM.get(id);
      return stub.fetch(request);
    }
    return env.ASSETS.fetch(request);
  }
};
