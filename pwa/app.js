// BITE BUDDY PWA — Good food. Better company.
// Zero emojis. Pure SVG icons & consistent Swiggy-inspired campus branding.

if ('serviceWorker' in navigator) {
  window.addEventListener('load', () => {
    navigator.serviceWorker.register('./sw.js').catch(() => {});
  });
}

const SVG = {
  logo: (size = 24) => `<svg width="${size}" height="${size}" viewBox="0 0 128 128"><path d="M64 24 C44 24 30 39 30 57 C30 80 64 106 64 106 C64 106 98 80 98 57 C98 39 84 24 64 24 Z" fill="none" stroke="#FFFFFF" stroke-width="9" stroke-linejoin="round"/><path d="M47 59 C47 49 54.5 42 64 42 C73.5 42 81 49 81 59 Z" fill="#FFFFFF"/><rect x="44" y="63" width="40" height="5.5" rx="2.75" fill="#FFFFFF"/></svg>`,
  home: `<svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M3 9l9-7 9 7v11a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2z"/><polyline points="9 22 9 12 15 12 15 22"/></svg>`,
  discover: `<svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><circle cx="12" cy="12" r="10"/><polygon points="16.24 7.76 14.12 14.12 7.76 16.24 9.88 9.88 16.24 7.76"/></svg>`,
  plus: `<svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5" stroke-linecap="round"><line x1="12" y1="5" x2="12" y2="19"/><line x1="5" y1="12" x2="19" y2="12"/></svg>`,
  bites: `<svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M3 2v7c0 1.1.9 2 2 2h4a2 2 0 0 0 2-2V2"/><path d="M7 2v20"/><path d="M21 15V2a5 5 0 0 0-5 5v6c0 1.1.9 2 2 2h3zm0 0v7"/></svg>`,
  profile: `<svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M20 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2"/><circle cx="12" cy="7" r="4"/></svg>`,
  shield: `<svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>`,
  verified: `<svg width="14" height="14" viewBox="0 0 24 24" fill="currentColor"><path d="M12 2l2.4 2.4 3.4-.5.9 3.3 3 1.7-1.2 3.2 1.2 3.2-3 1.7-.9 3.3-3.4-.5L12 22l-2.4-2.4-3.4.5-.9-3.3-3-1.7 1.2-3.2-1.2-3.2 3-1.7.9-3.3 3.4.5L12 2zm-1.2 13.2l5.2-5.2-1.4-1.4-3.8 3.8-1.6-1.6-1.4 1.4 3 3z"/></svg>`,
  search: `<svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round"><circle cx="11" cy="11" r="8"/><line x1="21" y1="21" x2="16.65" y2="16.65"/></svg>`,
  clock: `<svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round"><circle cx="12" cy="12" r="10"/><polyline points="12 6 12 12 16 14"/></svg>`,
  pin: `<svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round"><path d="M21 10c0 7-9 13-9 13s-9-6-9-13a9 9 0 0 1 18 0z"/><circle cx="12" cy="10" r="3"/></svg>`,
  back: `<svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round"><line x1="19" y1="12" x2="5" y2="12"/><polyline points="12 19 5 12 12 5"/></svg>`,
  send: `<svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round"><line x1="22" y1="2" x2="11" y2="13"/><polygon points="22 2 15 22 11 13 2 9 22 2"/></svg>`,
  school: `<svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M22 10v6M2 10l10-5 10 5-10 5z"/><path d="M6 12v5c3 3 9 3 12 0v-5"/></svg>`,
  flag: `<svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M4 15s1-1 4-1 5 2 8 2 4-1 4-1V3s-1 1-4 1-5-2-8-2-4 1-4 1z"/><line x1="4" y1="22" x2="4" y2="15"/></svg>`,
  check: `<svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5" stroke-linecap="round" stroke-linejoin="round"><polyline points="20 6 9 17 4 12"/></svg>`,
  star: `<svg width="16" height="16" viewBox="0 0 24 24" fill="currentColor"><polygon points="12 2 15.09 8.26 22 9.27 17 14.14 18.18 21.02 12 17.77 5.82 21.02 7 14.14 2 9.27 8.91 8.26 12 2"/></svg>`,
  bell: `<svg width="19" height="19" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.1" stroke-linecap="round" stroke-linejoin="round"><path d="M18 8A6 6 0 0 0 6 8c0 7-3 9-3 9h18s-3-2-3-9"/><path d="M13.73 21a2 2 0 0 1-3.46 0"/></svg>`,
  food: (color) => `<svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="${color}" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round"><path d="M3 2v7c0 1.1.9 2 2 2h4a2 2 0 0 0 2-2V2"/><path d="M7 2v20"/><path d="M21 15V2a5 5 0 0 0-5 5v6c0 1.1.9 2 2 2h3zm0 0v7"/></svg>`
};

const CATEGORIES = [
  { id: 'MOMOS', name: 'Momos', tagline: 'Steamed & tandoori', dish: 'Kurkure Veg Momos', color: '#FC8019', bg: '#FFF0E2', img: 'https://images.unsplash.com/photo-1534422298391-e4f8c172dddb?auto=format&fit=crop&w=500&q=80' },
  { id: 'PIZZA', name: 'Pizza', tagline: 'Thin crust & cheesy', dish: 'Farmhouse Thin Crust', color: '#E0523C', bg: '#FEECE9', img: 'https://images.unsplash.com/photo-1513104890138-7c749659a591?auto=format&fit=crop&w=500&q=80' },
  { id: 'BURGERS', name: 'Burgers', tagline: 'Crispy & loaded', dish: 'Peri-Peri Crunch Burger', color: '#D97706', bg: '#FEF3C7', img: 'https://images.unsplash.com/photo-1568901346375-23c9450c58cd?auto=format&fit=crop&w=500&q=80' },
  { id: 'SANDWICHES', name: 'Sandwiches', tagline: 'Grilled & fresh', dish: 'Bombay Masala Grill', color: '#159B75', bg: '#E6F6F0', img: 'https://images.unsplash.com/photo-1528735602780-2552fd46c7af?auto=format&fit=crop&w=500&q=80' },
  { id: 'BIRYANI', name: 'Biryani', tagline: 'Slow-cooked & spiced', dish: 'Hyderabadi Dum Biryani', color: '#B45309', bg: '#FEF0DC', img: 'https://images.unsplash.com/photo-1563379091339-03b21ab4a4f8?auto=format&fit=crop&w=500&q=80' },
  { id: 'CHINESE', name: 'Chinese', tagline: 'Wok-tossed bowls', dish: 'Chilli Paneer & Noodles', color: '#14213D', bg: '#EDF0F7', img: 'https://images.unsplash.com/photo-1585032226651-759b368d7246?auto=format&fit=crop&w=500&q=80' },
  { id: 'SOUTH_INDIAN', name: 'South Indian', tagline: 'Crisp dosa & coffee', dish: 'Mysore Masala Dosa', color: '#0D9488', bg: '#E6F7F5', img: 'https://images.unsplash.com/photo-1630383249896-424e482df921?auto=format&fit=crop&w=500&q=80' }
];

const LOCATIONS = [
  { id: 'loc_canteen', name: 'PIET Central Canteen', area: 'Main Academic Lawn', meta: '60+ tables · CCTV covered' },
  { id: 'loc_nescafe', name: 'Nescafe Kiosk Courtyard', area: 'Near Block A', meta: 'Open-air benches · High footfall' },
  { id: 'loc_library', name: 'Central Library Plaza', area: 'Library Steps', meta: 'Shaded seating · Public zone' },
  { id: 'loc_maingate', name: 'Main Gate Food Plaza', area: 'Campus Entrance', meta: 'Verified vendor zone' },
  { id: 'loc_blockb', name: 'Academic Block B Atrium', area: 'Ground Floor Lounge', meta: 'Student common area' },
  { id: 'loc_sports', name: 'Sports Complex Juice Corner', area: 'Beside Basketball Court', meta: 'Evening hangout spot' }
];

const STUDENTS = [
  { id: 'stu_tanmay', firstName: 'Tanmay', branch: 'CSE', year: '3rd Year', campus: 'PIET', initials: 'TN', color: '#FC8019', bio: 'Always down for steamed momos or a quick masala dosa break between lectures.', cravings: ['MOMOS', 'PIZZA', 'CHINESE'], availability: 'Available Now', now: true, spot: 'PIET Central Canteen' },
  { id: 'stu_ansh', firstName: 'Ansh', branch: 'IT', year: '3rd Year', campus: 'PIET', initials: 'AN', color: '#159B75', bio: 'Post-lab tandoori momos or peri-peri burgers at Nescafe Courtyard.', cravings: ['BURGERS', 'MOMOS', 'SANDWICHES'], availability: 'Available Now', now: true, spot: 'Nescafe Kiosk Courtyard' },
  { id: 'stu_akshay', firstName: 'Akshay', branch: 'CSE', year: '3rd Year', campus: 'PIET', initials: 'AK', color: '#14213D', bio: 'Thin-crust pizza or biryani after coding sessions. Quick 25-minute bite.', cravings: ['PIZZA', 'BIRYANI', 'MOMOS'], availability: '5:00 PM Today', now: false, spot: 'Main Gate Food Plaza' },
  { id: 'stu_aarav', firstName: 'Aarav', branch: 'CSE', year: '3rd Year', campus: 'PIET', initials: 'AA', color: '#FC8019', bio: 'Post-lab tandoori momos enthusiast. Always down for a 20-minute bite.', cravings: ['MOMOS', 'CHINESE', 'BURGERS'], availability: 'Available Now', now: true, spot: 'PIET Central Canteen' },
  { id: 'stu_diya', firstName: 'Diya', branch: 'IT', year: '2nd Year', campus: 'PIET', initials: 'DY', color: '#159B75', bio: 'Craving thin-crust pizza or grilled sandwiches between afternoon lectures.', cravings: ['PIZZA', 'SANDWICHES', 'MOMOS'], availability: '5:00 PM Today', now: false, spot: 'Nescafe Kiosk Courtyard' },
  { id: 'stu_rohan', firstName: 'Rohan', branch: 'ECE', year: '4th Year', campus: 'PIET', initials: 'RH', color: '#14213D', bio: 'Biryani hunter and filter coffee regular. Placement prep needs good fuel.', cravings: ['BIRYANI', 'SOUTH_INDIAN', 'CHINESE'], availability: 'Available Now', now: true, spot: 'Main Gate Food Plaza' },
  { id: 'stu_ananya', firstName: 'Ananya', branch: 'AI & DS', year: '2nd Year', campus: 'PIET', initials: 'AN', color: '#E0523C', bio: 'Looking for a laid-back buddy for evening momos or chilli paneer.', cravings: ['MOMOS', 'CHINESE', 'SOUTH_INDIAN'], availability: '5:00 PM Today', now: false, spot: 'PIET Central Canteen' },
  { id: 'stu_kabir', firstName: 'Kabir', branch: 'ME', year: '3rd Year', campus: 'PIET', initials: 'KB', color: '#D97706', bio: 'Post-workshop burger cravings hit different. Quick 30-minute meetup.', cravings: ['BURGERS', 'PIZZA', 'SANDWICHES'], availability: 'Available Now', now: true, spot: 'Sports Complex Juice Corner' },
  { id: 'stu_meera', firstName: 'Meera', branch: 'CSE', year: '1st Year', campus: 'PIET', initials: 'MR', color: '#0D9488', bio: 'New to PIET. Would love company for masala dosa or grilled sandwiches.', cravings: ['SOUTH_INDIAN', 'SANDWICHES', 'MOMOS'], availability: '6:30 PM Today', now: false, spot: 'Central Library Plaza' },
  { id: 'stu_vihaan', firstName: 'Vihaan', branch: 'Civil', year: '3rd Year', campus: 'PIET', initials: 'VH', color: '#14213D', bio: 'After basketball practice, biryani or loaded burgers are mandatory.', cravings: ['BIRYANI', 'BURGERS', 'CHINESE'], availability: '6:30 PM Today', now: false, spot: 'Sports Complex Juice Corner' },
  { id: 'stu_ishita', firstName: 'Ishita', branch: 'MBA', year: '1st Year', campus: 'PIET', initials: 'IS', color: '#FC8019', bio: 'Case study break means grilled sandwiches and cold coffee at Nescafe.', cravings: ['SANDWICHES', 'PIZZA', 'MOMOS'], availability: 'Available Now', now: true, spot: 'Nescafe Kiosk Courtyard' }
];

const STARTERS = [
  'Still on for this meetup?',
  'I am near the main entrance of the spot.',
  'Should we grab a table first?',
  'Running 5 mins late, see you soon.',
  'What is your go-to order here?'
];

const DEFAULT_STATE = {
  route: 'splash',
  onboardingStep: 0,
  onboardingDone: false,
  verifiedDemo: false,
  activeDemoId: 'stu_tanmay',
  user: {
    firstName: 'Tanmay',
    branch: 'CSE',
    year: '3rd Year',
    college: 'PIET',
    foods: ['MOMOS', 'PIZZA', 'CHINESE'],
    bio: 'Always down for steamed momos or a quick masala dosa break between lectures.',
    privacy: { campusOnly: true, hideLastName: true, autoExpire: true }
  },
  searchQuery: '',
  categoryFilter: null,
  availFilter: 'ALL',
  blockedIds: [],
  draft: { food: 'MOMOS', now: true, time: '5:00 PM', locId: 'loc_canteen', note: '' },
  matching: { loading: false, candidates: [], index: 0 },
  confirmedMatch: null,
  activeChatBiteId: null,
  bites: [],
  joinRequests: [],
  chats: {},
  notifications: [],
  metrics: { verifiedStudents: 240, activeCravings: 1, meetupsToday: 3 },
  typingByBite: {}
};

let state = loadState();
let sseSource = null;

async function syncFromBackend() {
  try {
    const res = await fetch(`/api/state?userId=${encodeURIComponent(state.activeDemoId)}`);
    if (!res.ok) return;
    const data = await res.json();
    state.bites = data.bites || [];
    state.joinRequests = data.joinRequests || [];
    state.chats = data.chats || {};
    state.notifications = data.notifications || [];
    state.blockedIds = data.blockedIds || [];
    if (data.metrics) state.metrics = data.metrics;
    render();
  } catch (_) {}
}

function connectRealtime() {
  if (sseSource) sseSource.close();
  sseSource = new EventSource(`/api/events?userId=${encodeURIComponent(state.activeDemoId)}`);

  sseSource.addEventListener('notification', (ev) => {
    try {
      const notif = JSON.parse(ev.data);
      state.notifications.unshift(notif);
      showBrowserNotification(notif.title, notif.body, notif.biteId);
      toast(`${notif.title}: ${notif.body}`);
      render();
    } catch (_) {}
  });

  sseSource.addEventListener('chat_message', (ev) => {
    try {
      const { biteId, msg } = JSON.parse(ev.data);
      if (!state.chats[biteId]) state.chats[biteId] = [];
      if (!state.chats[biteId].some((m) => m.id === msg.id)) {
        state.chats[biteId].push(msg);
      }
      if (state.route === 'chat' && state.activeChatBiteId === biteId) {
        render();
        const box = document.getElementById('chat-scroll');
        if (box) box.scrollTop = box.scrollHeight;
      }
    } catch (_) {}
  });

  sseSource.addEventListener('state_sync', () => {
    syncFromBackend();
  });

  sseSource.addEventListener('typing', (ev) => {
    try {
      const { biteId, senderId, firstName } = JSON.parse(ev.data);
      if (senderId === state.activeDemoId) return;
      state.typingByBite[biteId] = firstName;
      if (state.route === 'chat' && state.activeChatBiteId === biteId) render();
      clearTimeout(window._typingClear);
      window._typingClear = setTimeout(() => {
        delete state.typingByBite[biteId];
        if (state.route === 'chat' && state.activeChatBiteId === biteId) render();
      }, 2200);
    } catch (_) {}
  });
}

function requestNotifPermission() {
  if ('Notification' in window && Notification.permission === 'default') {
    Notification.requestPermission().then((perm) => {
      if (perm === 'granted') {
        toast('Real-time notifications enabled!');
        render();
      }
    });
  }
}

function showBrowserNotification(title, body, biteId) {
  if (!('Notification' in window) || Notification.permission !== 'granted') return;
  try {
    const n = new Notification(title, { body, icon: './icon.svg', badge: './icon.svg' });
    n.onclick = () => {
      window.focus();
      if (biteId) openChat(biteId);
    };
  } catch (_) {}
}

function loadState() {
  try {
    const saved = localStorage.getItem('bite_buddy_pwa_v1');
    if (saved) {
      const parsed = JSON.parse(saved);
      return { ...DEFAULT_STATE, ...parsed, route: 'splash' };
    }
  } catch (_) {}
  return structuredClone(DEFAULT_STATE);
}

function saveState() {
  try {
    localStorage.setItem('bite_buddy_pwa_v1', JSON.stringify(state));
  } catch (_) {}
}

function toast(msg) {
  const el = document.getElementById('toast');
  el.textContent = msg;
  el.classList.remove('hidden');
  clearTimeout(window._toastTimer);
  window._toastTimer = setTimeout(() => el.classList.add('hidden'), 2600);
}

function catById(id) { return CATEGORIES.find(c => c.id === id) || CATEGORIES[0]; }
function locById(id) { return LOCATIONS.find(l => l.id === id) || LOCATIONS[0]; }
function stuById(id) { return STUDENTS.find(s => s.id === id); }

function scoreStudent(stu, food, now, time) {
  let score = 55;
  if (stu.cravings.includes(food)) score += 28;
  if (stu.cravings[0] === food) score += 7;
  if (now && stu.now) score += 8;
  else if (!now && stu.availability.toLowerCase().includes(time.split(' ')[0].toLowerCase())) score += 8;
  else if (!now && !stu.now) score += 4;
  return Math.min(99, score);
}

function avatarHtml(stu, lg = false) {
  return `<div class="avatar-wrap">
    <div class="avatar ${lg ? 'avatar-lg' : ''}" style="background:${stu.color}1F;border:1.5px solid ${stu.color}99;color:${stu.color}">${stu.initials}</div>
    ${stu.now ? '<span class="online-dot"></span>' : ''}
  </div>`;
}

function navTo(route) {
  state.route = route;
  render();
}

async function quickInvite(stuId) {
  const stu = stuById(stuId);
  if (!stu) return;
  const food = stu.cravings[0] || 'MOMOS';
  const loc = LOCATIONS.find(l => l.name === stu.spot) || LOCATIONS[0];
  const res = await fetch('/api/bites', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({
      food,
      foodName: catById(food).name,
      time: stu.now ? 'Right Now' : stu.availability,
      locId: loc.id,
      locName: loc.name,
      note: `Quick invite for ${catById(food).name}.`,
      creatorId: state.activeDemoId,
      buddyId: stu.id
    })
  });
  const data = await res.json();
  await syncFromBackend();
  state.confirmedMatch = { biteId: data.biteId, buddyId: stu.id };
  saveState();
  navTo('match_confirmation');
}

async function requestToJoinBite(biteId) {
  const res = await fetch(`/api/bites/${encodeURIComponent(biteId)}/request`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ requesterId: state.activeDemoId })
  });
  const data = await res.json();
  toast(data.alreadyRequested ? 'Already requested! Waiting for reply.' : 'Join request sent! Buddy notified.');
  await syncFromBackend();
}

async function respondJoinRequest(reqId, action) {
  await fetch(`/api/requests/${encodeURIComponent(reqId)}/respond`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ action })
  });
  toast(action === 'accept' ? 'Match confirmed! Chat unlocked.' : 'Request declined.');
  await syncFromBackend();
}

function render() {
  const root = document.getElementById('app');
  const r = state.route;
  const showNav = ['home', 'discover', 'post_bite', 'my_bites', 'profile'].includes(r);

  let html = '';
  if (r === 'splash') html = renderSplash();
  else if (r === 'onboarding') html = renderOnboarding();
  else if (r === 'home') html = renderHome();
  else if (r === 'discover') html = renderDiscover();
  else if (r === 'post_bite') html = renderPostBite();
  else if (r === 'matching') html = renderMatching();
  else if (r === 'match_confirmation') html = renderMatchConfirmation();
  else if (r === 'chat') html = renderChat();
  else if (r === 'my_bites') html = renderMyBites();
  else if (r === 'profile') html = renderProfile();
  else if (r === 'safety') html = renderSafety();

  if (showNav) html += renderBottomNav(r);
  root.innerHTML = html;
}

function renderBottomNav(active) {
  return `<nav class="bottom-nav">
    <button class="nav-item ${active === 'home' ? 'active' : ''}" onclick="navTo('home')">${SVG.home}<span>HOME</span></button>
    <button class="nav-item ${active === 'discover' ? 'active' : ''}" onclick="navTo('discover')">${SVG.discover}<span>DISCOVER</span></button>
    <button class="nav-post-wrap ${active === 'post_bite' ? 'active' : ''}" onclick="navTo('post_bite')"><div class="nav-post-fab">${SVG.plus}</div><span>POST A BITE</span></button>
    <button class="nav-item ${active === 'my_bites' ? 'active' : ''}" onclick="navTo('my_bites')">${SVG.bites}<span>MY BITES</span></button>
    <button class="nav-item ${active === 'profile' ? 'active' : ''}" onclick="navTo('profile')">${SVG.profile}<span>PROFILE</span></button>
  </nav>`;
}

function renderSplash() {
  return `<div class="splash-screen">
    <img src="./bite-buddy-logo.svg" alt="Bite Buddy by Swiggy" style="width:290px;max-width:86%;height:auto" />
    <div style="color:var(--navy);font-weight:700;font-size:15px;margin-top:12px">Good food. Better company.</div>
    <div style="margin-top:20px">
      <span class="badge-verified" style="background:var(--orange-soft);color:var(--orange-dark);border-color:rgba(252,128,25,0.3);padding:7px 14px;font-size:11px;letter-spacing:0.6px">${SVG.school} SWIGGY CAMPUS PILOT · PIET</span>
    </div>
    <div class="muted" style="position:absolute;bottom:32px">Food-first campus discovery · Verified students only</div>
  </div>`;
}

function renderOnboarding() {
  const s = state.onboardingStep;
  const branches = ['CSE', 'IT', 'AI & DS', 'ECE', 'ME', 'Civil', 'MBA'];
  const years = ['1st Year', '2nd Year', '3rd Year', '4th Year'];
  let body = '';
  if (s === 0) {
    body = `
      <div class="ob-collage">
        <div class="ob-photo" style="background-image:url('${CATEGORIES[0].img}')"><span class="ob-photo-tag">5:00 PM · Central Canteen</span></div>
        <div class="col-gap" style="gap:10px">
          <div class="ob-photo" style="flex:1;background-image:url('${CATEGORIES[1].img}')"><span class="ob-photo-tag">Thin-Crust</span></div>
          <div class="ob-photo" style="flex:1;background-image:url('${CATEGORIES[6].img}')"><span class="ob-photo-tag">Masala Dosa</span></div>
        </div>
      </div>
      <div>
        <div class="eyebrow">SWIGGY CAMPUS PILOT · PIET</div>
        <div class="h1" style="margin-top:4px">Good food. Better company.</div>
        <div class="muted" style="margin-top:5px">A food-first campus companion platform connecting verified college students with shared cravings.</div>
      </div>
      <div class="card" style="padding:6px 14px">
        <div class="ob-feature-row">
          <div class="ob-feature-icon">${SVG.food('#FC8019')}</div>
          <div><div class="h3">Food-First Discovery</div><div class="muted">Find campus buddies craving the exact same dish at your time.</div></div>
        </div>
        <div class="ob-feature-row">
          <div class="ob-feature-icon" style="background:var(--green-soft);color:var(--green)">${SVG.shield}</div>
          <div><div class="h3">Not Dating. Not Group Ordering.</div><div class="muted">Meetups happen strictly at approved public PIET spots.</div></div>
        </div>
        <div class="ob-feature-row">
          <div class="ob-feature-icon" style="background:#EDF0F7;color:var(--navy)">${SVG.verified}</div>
          <div><div class="h3">Verified Campus Circle</div><div class="muted">Student ID verified. Personal contact details stay private.</div></div>
        </div>
      </div>
    `;
  } else if (s === 1) {
    const demoUsers = STUDENTS.slice(0, 3);
    body = `
      <div>
        <div class="eyebrow">STEP 2 · SELECT DEMO PROFILE</div>
        <div class="h1" style="margin-top:4px">Who is signing in?</div>
        <div class="muted" style="margin-top:4px">Choose one of our 3 PIET demo profiles to personalize your feed, matches, and chat.</div>
      </div>
      <div class="col-gap" style="gap:10px">
        ${demoUsers.map(u => {
          const sel = state.activeDemoId === u.id;
          return `<div class="card row-between" style="cursor:pointer;${sel ? 'border:1.5px solid var(--orange);background:var(--orange-soft)' : ''}" onclick="selectDemoUser('${u.id}')">
            <div class="row-gap" style="gap:12px">
              ${avatarHtml(u)}
              <div>
                <div class="h3">${u.firstName}</div>
                <div class="muted">${u.branch} · ${u.year} · ${u.campus}</div>
                <div class="muted" style="font-size:11.5px;margin-top:2px">Craves: ${u.cravings.map(c => catById(c).name).join(', ')}</div>
              </div>
            </div>
            ${sel ? `<span style="color:var(--orange)">${SVG.check}</span>` : ''}
          </div>`;
        }).join('')}
      </div>
    `;
  } else if (s === 2) {
    body = `
      <div>
        <div class="eyebrow">STEP 3 · CAMPUS VERIFICATION</div>
        <div class="h1" style="margin-top:4px">Select & Verify College</div>
        <div class="muted" style="margin-top:4px">Confirm your PIET student status to unlock verified campus discovery.</div>
      </div>
      <div class="card" style="border:1.5px solid var(--orange);background:var(--orange-soft);cursor:pointer" onclick="state.user.college='PIET';render()">
        <div class="row-between">
          <div>
            <div class="h3">PIET (Panipat Institute of Engineering & Technology)</div>
            <div class="muted" style="color:var(--green);font-weight:700">Active Pilot Campus · 240+ Verified Students</div>
          </div>
          <span style="color:var(--orange)">${SVG.check}</span>
        </div>
      </div>
      <div class="card muted" style="opacity:0.75">DTU, NSUT, VIT Vellore · Expanding Soon</div>
      <input class="input" id="ob-id" value="PIET22CS048" placeholder="PIET Roll Number / College Email" />
      ${state.verifiedDemo
        ? `<div class="safety-banner">${SVG.verified}<div><strong>PIET Student Status Verified</strong><div class="muted">${state.user.firstName} confirmed via campus directory.</div></div></div>`
        : `<button class="btn btn-outline-green btn-full" onclick="state.verifiedDemo=true;render()">${SVG.shield} Verify College ID (Demo)</button>`
      }
    `;
  } else {
    body = `
      <div>
        <div class="eyebrow">STEP 4 · FOOD PREFERENCES</div>
        <div class="h1" style="margin-top:4px">What do you crave?</div>
        <div class="muted" style="margin-top:4px">Pick at least 2 favorites so we can match you with compatible PIET food buddies.</div>
      </div>
      <div class="food-grid">${CATEGORIES.map(c => {
        const sel = state.user.foods.includes(c.id);
        return `<div class="food-select-card ${sel?'active':''}" onclick="toggleObFood('${c.id}')">
          <img class="food-select-img" src="${c.img}" alt="${c.name}" loading="lazy" />
          <div class="food-select-label"><span class="h3" style="font-size:13.5px">${c.name}</span>${sel?`<span style="color:var(--orange)">${SVG.check}</span>`:''}</div>
        </div>`;
      }).join('')}</div>
    `;
  }

  return `<div class="screen-no-pad">
    <div class="screen">
      <div class="row-between">
        ${s > 0 ? `<button class="icon-btn" style="background:none;color:var(--navy)" onclick="state.onboardingStep--;render()">${SVG.back}</button>` : `<div class="row-gap"><img src="./bite-buddy-logo.svg" alt="Bite Buddy" style="height:36px;width:auto" /></div>`}
        <span class="muted" style="font-weight:700;font-size:11px">STEP ${s + 1} OF 4</span>
        <span class="eyebrow">PIET PILOT</span>
      </div>
      <div style="height:4px;background:var(--border);border-radius:99px;overflow:hidden;flex-shrink:0"><div style="width:${(s+1)*25}%;height:100%;background:var(--orange);transition:width 0.25s ease"></div></div>
      <div class="col-gap" style="gap:14px">${body}</div>
    </div>
    <div class="sticky-footer">
      <button class="btn btn-primary btn-full" onclick="nextOnboarding()">${s === 0 ? 'Get Started' : s === 1 ? 'Continue as ' + state.user.firstName : s === 3 ? 'Launch Bite Buddy' : 'Continue'}</button>
    </div>
  </div>`;
}

function selectDemoUser(id) {
  const u = stuById(id);
  if (!u) return;
  state.activeDemoId = u.id;
  state.user.firstName = u.firstName;
  state.user.branch = u.branch;
  state.user.year = u.year;
  state.user.college = u.campus;
  state.user.foods = [...u.cravings];
  state.user.bio = u.bio;
  connectRealtime();
  syncFromBackend();
  render();
}

function toggleObFood(id) {
  const idx = state.user.foods.indexOf(id);
  if (idx >= 0 && state.user.foods.length > 1) state.user.foods.splice(idx, 1);
  else if (idx < 0) state.user.foods.push(id);
  render();
}

function nextOnboarding() {
  if (state.onboardingStep < 3) {
    if (state.onboardingStep === 2) state.verifiedDemo = true;
    state.onboardingStep++;
    render();
  } else {
    state.user.firstName = state.user.firstName.trim() || 'Tanmay';
    state.onboardingDone = true;
    state.draft.food = state.user.foods[0] || 'MOMOS';
    saveState();
    requestNotifPermission();
    connectRealtime();
    syncFromBackend();
    navTo('home');
  }
}

function renderHome() {
  const buddies = STUDENTS.filter(s => s.id !== state.activeDemoId && !state.blockedIds.includes(s.id));
  const upcoming = state.bites.filter(b => b.status === 'UPCOMING' && (b.creatorId === state.activeDemoId || b.buddyId === state.activeDemoId));
  const liveOpenBites = state.bites.filter(b => b.status === 'ACTIVE' && b.creatorId !== state.activeDemoId && !state.blockedIds.includes(b.creatorId));
  const incomingReqs = (state.joinRequests || []).filter(jr => {
    const b = state.bites.find(x => x.id === jr.biteId);
    return b && b.creatorId === state.activeDemoId;
  });
  const unreadCount = (state.notifications || []).filter(n => !n.read).length;
  const notifOff = 'Notification' in window && Notification.permission !== 'granted';
  return `<div class="screen">
    <div class="brand-bar">
      <div class="brand-left">
        <img src="./bite-buddy-logo.svg" alt="Bite Buddy by Swiggy" style="height:44px;width:auto" />
      </div>
      <div class="row-gap">
        <button class="icon-btn" style="background:var(--white);border:1px solid var(--border);color:var(--navy);position:relative" onclick="openNotificationsModal()" title="Notifications">
          ${SVG.bell}
          ${unreadCount > 0 ? `<span style="position:absolute;top:-3px;right:-3px;background:var(--orange);color:#fff;font-size:10px;font-weight:800;min-width:17px;height:17px;border-radius:99px;display:flex;align-items:center;justify-content:center;padding:0 4px">${unreadCount}</span>` : ''}
        </button>
        <span class="chip" style="padding:5px 11px;font-size:11px;cursor:default">${state.user.college}</span>
      </div>
    </div>
    ${notifOff ? `<div class="card row-between" style="background:var(--orange-soft);border-color:rgba(252,128,25,0.3);padding:10px 14px">
      <span style="font-size:12.5px;font-weight:600">Enable live match & chat notifications</span>
      <button class="btn btn-primary btn-sm" onclick="requestNotifPermission()">Enable</button>
    </div>` : ''}

    <div class="row-between" style="gap:8px">
      <div class="card" style="flex:1;padding:10px 12px;text-align:center"><div class="h3" style="color:var(--orange)">${state.metrics.verifiedStudents}+</div><div class="muted" style="font-size:11px">PIET Verified</div></div>
      <div class="card" style="flex:1;padding:10px 12px;text-align:center"><div class="h3" style="color:var(--green)">${state.metrics.activeCravings}</div><div class="muted" style="font-size:11px">Live Cravings</div></div>
      <div class="card" style="flex:1;padding:10px 12px;text-align:center"><div class="h3">${state.metrics.meetupsToday}</div><div class="muted" style="font-size:11px">Meetups</div></div>
    </div>

    ${incomingReqs.length > 0 ? `<div class="col-gap">
      <div class="eyebrow" style="color:var(--green)">INCOMING JOIN REQUESTS</div>
      ${incomingReqs.map(jr => {
        const reqStu = stuById(jr.requesterId);
        const bite = state.bites.find(x => x.id === jr.biteId);
        const food = catById(bite.food);
        return `<div class="card col-gap" style="border-color:var(--green);background:var(--green-soft)">
          <div class="row-between"><div><div class="h3">${reqStu ? reqStu.firstName : 'Student'} wants to join your ${food.name}</div><div class="muted">${reqStu ? reqStu.branch + ' · ' + reqStu.year : ''} · ${bite.time}</div></div></div>
          <div class="row-gap"><button class="btn btn-green btn-sm" style="flex:1" onclick="respondJoinRequest('${jr.id}','accept')">Accept & Chat</button><button class="btn btn-outline btn-sm" style="flex:1" onclick="respondJoinRequest('${jr.id}','decline')">Decline</button></div>
        </div>`;
      }).join('')}
    </div>` : ''}

    ${liveOpenBites.length > 0 ? `<div class="col-gap">
      <div class="eyebrow">LIVE CAMPUS BOARD</div>
      <div class="h2">Open Cravings Near You</div>
      ${liveOpenBites.map(b => {
        const c = catById(b.food);
        const s = stuById(b.creatorId);
        const l = locById(b.locId);
        const already = (state.joinRequests || []).some(jr => jr.biteId === b.id && jr.requesterId === state.activeDemoId);
        return `<div class="card row-between">
          <div class="row-gap" style="gap:12px">
            <img src="${c.img}" style="width:48px;height:48px;border-radius:12px;object-fit:cover" />
            <div><div class="h3">${s ? s.firstName : 'Student'} · ${c.name}</div><div class="muted">${b.time} · ${l.name}</div></div>
          </div>
          <button class="btn ${already?'btn-outline':'btn-primary'} btn-sm" onclick="requestToJoinBite('${b.id}')">${already?'Requested':'Join Bite'}</button>
        </div>`;
      }).join('')}
    </div>` : ''}

    <div>
      <div class="h1">Hey, hungry human!</div>
      <div class="muted" style="font-size:15px;margin-top:2px">What are we craving today?</div>
    </div>

    <div class="input row-gap" style="cursor:pointer;color:var(--navy-muted)" onclick="navTo('discover')">
      <span style="color:var(--orange)">${SVG.search}</span> Search food buddies, momos, pizza, CSE...
    </div>

    <div class="hero-banner" style="background-image:url('${CATEGORIES[0].img}')" onclick="navTo('post_bite')">
      <div class="row-between" style="width:100%;align-items:flex-end">
        <div class="col-gap" style="gap:4px;max-width:68%">
          <span class="eyebrow" style="color:var(--orange)">INSTANT CAMPUS MATCH</span>
          <div style="font-size:18px;font-weight:800;line-height:1.2">Friends busy? Find a bite buddy in 30s</div>
          <div style="font-size:12px;opacity:0.84">Pick your craving & approved PIET spot</div>
        </div>
        <button class="btn btn-primary btn-sm" style="flex-shrink:0">Post Bite</button>
      </div>
    </div>

    <div class="col-gap">
      <div class="row-between"><div><div class="eyebrow">CRAVINGS</div><div class="h2">Food Categories</div></div><button class="btn btn-sm" style="background:none;color:var(--orange)" onclick="navTo('discover')">Explore all</button></div>
      <div class="h-scroll">${CATEGORIES.map(c => `
        <div class="cat-photo-tile" onclick="state.categoryFilter='${c.id}';navTo('discover')">
          <img class="cat-photo-img" src="${c.img}" alt="${c.name}" loading="lazy" />
          <div class="cat-photo-body">
            <div class="h3" style="font-size:13.5px">${c.name}</div>
            <div class="muted" style="font-size:11px;white-space:nowrap;overflow:hidden;text-overflow:ellipsis">${c.tagline}</div>
          </div>
        </div>`).join('')}
      </div>
    </div>

    <div class="col-gap">
      <div><div class="eyebrow">TRENDING ON CAMPUS</div><div class="h2">Popular Cravings at PIET</div></div>
      <div class="h-scroll">
        ${[
          ['Steamed Momos', '18 craving', CATEGORIES[0].img, 'MOMOS'],
          ['Peri-Peri Burgers', '12 craving', CATEGORIES[2].img, 'BURGERS'],
          ['Thin-Crust Pizza', '14 craving', CATEGORIES[1].img, 'PIZZA'],
          ['Masala Dosa', '9 craving', CATEGORIES[6].img, 'SOUTH_INDIAN']
        ].map(([title, sub, img, id]) => `
          <div class="craving-photo-pill" style="background-image:url('${img}');cursor:pointer" onclick="state.categoryFilter='${id}';navTo('discover')">
            <div><div style="font-size:13.5px;font-weight:800">${title}</div><div style="font-size:11px;opacity:0.85">${sub}</div></div>
          </div>`).join('')}
      </div>
    </div>

    <div class="col-gap">
      <div class="row-between"><div><div class="eyebrow">VERIFIED STUDENTS</div><div class="h2">Available Campus Buddies</div></div><button class="btn btn-sm" style="background:none;color:var(--orange)" onclick="navTo('discover')">See all</button></div>
      <div class="h-scroll">${buddies.slice(0, 5).map(s => {
        const sc = scoreStudent(s, state.user.foods[0] || 'MOMOS', true, '5:00 PM');
        return `<div class="card col-gap" style="min-width:215px;gap:10px">
          <div class="row-gap">${avatarHtml(s)}<div><div class="h3">${s.firstName}</div><div class="muted">${s.branch} · ${s.year}</div></div></div>
          <div class="row-gap"><span class="badge-match ${sc>=90?'high':'mid'}">${sc}% Match</span><span class="badge-verified" style="${s.now?'':'background:var(--orange-soft);color:var(--orange-dark);border-color:transparent'}">${s.now?'Now':s.availability.split(' ')[0]}</span></div>
          <div class="muted">Craving: ${s.cravings.slice(0,2).map(id=>catById(id).name).join(' · ')}</div>
          <button class="btn btn-primary btn-sm btn-full" onclick="quickInvite('${s.id}')">Invite for Bite</button>
        </div>`;
      }).join('')}</div>
    </div>

    <div class="col-gap">
      <div class="row-between"><div><div class="eyebrow">YOUR SCHEDULE</div><div class="h2">Upcoming Bites</div></div><button class="btn btn-sm" style="background:none;color:var(--orange)" onclick="navTo('my_bites')">My Bites</button></div>
      ${upcoming.length === 0 ? `<div class="card row-between"><span class="muted">No upcoming meetups yet.</span><button class="btn btn-primary btn-sm" onclick="navTo('post_bite')">Post Bite</button></div>` :
        upcoming.slice(0, 2).map(b => {
          const c = catById(b.food);
          const s = stuById(b.buddyId);
          const l = locById(b.locId);
          return `<div class="card row-between" style="cursor:pointer" onclick="openChat('${b.id}')">
            <div class="row-gap" style="gap:12px">
              <div class="cat-icon-box" style="background:${c.bg}">${SVG.food(c.color)}</div>
              <div><div class="h3">${c.name} with ${s ? s.firstName : 'Buddy'}</div><div class="muted">${b.time} · ${l.name}</div></div>
            </div>
            <span class="btn btn-sm" style="background:var(--orange-soft);color:var(--orange-dark)">Chat</span>
          </div>`;
        }).join('')
      }
    </div>
  </div>`;
}

function renderDiscover() {
  const q = state.searchQuery.toLowerCase();
  const list = STUDENTS.filter(s => {
    if (s.id === state.activeDemoId || state.blockedIds.includes(s.id)) return false;
    if (q && !s.firstName.toLowerCase().includes(q) && !s.branch.toLowerCase().includes(q) && !s.cravings.some(c => catById(c).name.toLowerCase().includes(q))) return false;
    if (state.categoryFilter && !s.cravings.includes(state.categoryFilter)) return false;
    if (state.availFilter === 'NOW' && !s.now) return false;
    if (state.availFilter === 'LATER' && s.now) return false;
    return true;
  });

  return `<div class="screen">
    <div>
      <div class="eyebrow">CAMPUS FEED</div>
      <div class="h1">Discover PIET Buddies</div>
      <div class="muted">${list.length} verified students match your filters</div>
    </div>

    <input class="input" value="${state.searchQuery}" oninput="state.searchQuery=this.value;render()" placeholder="Search name, branch, or craving..." />

    <div class="row-gap">
      ${[['ALL','All'],['NOW','Available Now'],['LATER','Later Today']].map(([k, lbl]) =>
        `<button class="chip ${state.availFilter===k?'active':''}" onclick="state.availFilter='${k}';render()">${lbl}</button>`
      ).join('')}
    </div>

    <div class="h-scroll">${CATEGORIES.map(c => {
      const sel = state.categoryFilter === c.id;
      return `<button class="chip ${sel?'active-orange':''}" onclick="state.categoryFilter=${sel?'null':`'${c.id}'`};render()">${sel?SVG.check:''} ${c.name}</button>`;
    }).join('')}</div>

    ${list.length === 0 ? `<div class="card col-gap" style="text-align:center;padding:32px">
      <div class="h3">No matching food buddies right now</div>
      <div class="muted">Try clearing a filter or post your own bite so others can find you.</div>
      <button class="btn btn-primary" onclick="state.searchQuery='';state.categoryFilter=null;state.availFilter='ALL';render()">Reset All Filters</button>
    </div>` : list.map(s => {
      const sc = scoreStudent(s, state.categoryFilter || state.user.foods[0] || 'MOMOS', state.availFilter === 'NOW', '5:00 PM');
      return `<div class="card col-gap" style="gap:12px">
        <div class="row-between">
          <div class="row-gap">${avatarHtml(s)}<div><div class="row-gap"><strong class="h3">${s.firstName}</strong><span style="color:var(--green)">${SVG.verified}</span></div><div class="muted">${s.branch} · ${s.year} · ${s.campus}</div></div></div>
          <span class="badge-match ${sc>=90?'high':'mid'}">${sc}% Match</span>
        </div>
        <div class="body">${s.bio}</div>
        <div class="chip-wrap">${s.cravings.map(id => {
          const c = catById(id);
          return `<span class="chip" style="background:${c.bg};border:none;padding:5px 11px;font-size:11.5px;color:var(--navy)">${c.name}</span>`;
        }).join('')}</div>
        <div class="row-between muted">
          <span class="row-gap" style="color:${s.now?'var(--green)':'var(--orange-dark)'};font-weight:700">${SVG.clock} ${s.availability}</span>
          <span class="row-gap">${SVG.pin} ${s.spot}</span>
        </div>
        <div class="row-gap">
          <button class="btn btn-primary" style="flex:1" onclick="quickInvite('${s.id}')">Invite for a Bite</button>
          <button class="btn btn-outline btn-sm" style="padding:12px" onclick="openSafetyModal('${s.id}')" title="Block or Report">${SVG.flag}</button>
        </div>
      </div>`;
    }).join('')}
  </div>`;
}

function renderPostBite() {
  const d = state.draft;
  const slots = ['5:00 PM', '5:30 PM', '6:30 PM', '7:30 PM', '8:15 PM'];
  return `<div class="screen-no-pad">
    <div class="screen">
      <div><div class="eyebrow">NEW BITE REQUEST</div><div class="h1">Post a Bite</div><div class="muted">Share what you are craving and match with a PIET student.</div></div>

      <div class="col-gap"><div class="h3">1. What are you craving?</div>
        <div class="food-grid">${CATEGORIES.map(c => {
          const sel = d.food === c.id;
          return `<div class="food-select-card ${sel?'active':''}" onclick="state.draft.food='${c.id}';render()">
            <img class="food-select-img" src="${c.img}" alt="${c.name}" loading="lazy" />
            <div class="food-select-label"><span class="h3" style="font-size:13.5px">${c.name}</span>${sel?`<span style="color:var(--orange)">${SVG.check}</span>`:''}</div>
          </div>`;
        }).join('')}</div>
      </div>

      <div class="col-gap"><div class="h3">2. When do you want to eat?</div>
        <div class="row-gap">
          <div class="card" style="flex:1;cursor:pointer;${d.now?'border-color:var(--green);background:var(--green-soft)':''}" onclick="state.draft.now=true;render()"><div class="h3">Available Now</div><div class="muted">Ready in 10-15 mins</div></div>
          <div class="card" style="flex:1;cursor:pointer;${!d.now?'border-color:var(--green);background:var(--green-soft)':''}" onclick="state.draft.now=false;render()"><div class="h3">Schedule Later</div><div class="muted">Pick a time today</div></div>
        </div>
        ${!d.now ? `<div class="chip-wrap">${slots.map(t => `<button class="chip ${d.time===t?'active':''}" onclick="state.draft.time='${t}';render()">${SVG.clock} ${t}</button>`).join('')}</div>` : ''}
      </div>

      <div class="col-gap"><div class="h3">3. Approved Public Meetup Spot</div>
        ${LOCATIONS.map(l => {
          const sel = d.locId === l.id;
          return `<div class="card row-between" style="cursor:pointer;${sel?'border-color:var(--orange);background:var(--orange-soft)':''}" onclick="state.draft.locId='${l.id}';render()">
            <div class="row-gap"><span style="color:${sel?'var(--orange)':'var(--green)'}">${SVG.pin}</span><div><div class="h3">${l.name}</div><div class="muted">${l.area} · ${l.meta}</div></div></div>
            ${sel ? `<span style="color:var(--orange)">${SVG.check}</span>` : ''}
          </div>`;
        }).join('')}
      </div>

      <div class="col-gap"><div class="h3">4. Add an optional note</div>
        <input class="input" value="${d.note}" oninput="state.draft.note=this.value" placeholder="e.g. Craving tandoori momos after OS lab" />
      </div>

      <div class="safety-banner">${SVG.shield}<span>Meetups are strictly in public PIET campus zones. Your personal contact details remain hidden.</span></div>
    </div>
    <div style="background:var(--white);border-top:1px solid var(--border);padding:12px 20px">
      <button class="btn btn-primary btn-full" onclick="startMatching()">${SVG.search} FIND MY FOOD BUDDY</button>
    </div>
  </div>`;
}

function startMatching() {
  state.matching = { loading: true, candidates: [], index: 0 };
  navTo('matching');
  setTimeout(() => {
    const d = state.draft;
    const cands = STUDENTS.filter(s => s.id !== state.activeDemoId && !state.blockedIds.includes(s.id))
      .map(s => ({ ...s, score: scoreStudent(s, d.food, d.now, d.time) }))
      .sort((a, b) => b.score - a.score);
    state.matching = { loading: false, candidates: cands, index: 0 };
    if (state.route === 'matching') render();
  }, 1300);
}

function renderMatching() {
  const m = state.matching;
  const food = catById(state.draft.food);
  const cand = m.candidates[m.index];
  let body = '';
  if (m.loading) {
    body = `<div style="flex:1;display:flex;flex-direction:column;align-items:center;justify-content:center;gap:18px;text-align:center">
      <div class="radar-wrap"><div class="radar-ring"></div><div class="radar-core">${SVG.food('#FC8019')}</div></div>
      <div class="h2">Matching your ${food.name} craving...</div>
      <div class="muted">Checking verified PIET students with compatible eating times.</div>
    </div>`;
  } else if (cand) {
    body = `<div style="flex:1;display:flex;align-items:center">
      <div class="card col-gap" style="width:100%;align-items:center;text-align:center;gap:12px;padding:22px">
        <span class="badge-verified">Suggestion ${m.index + 1} of ${m.candidates.length}</span>
        ${avatarHtml(cand, true)}
        <div><div class="row-gap" style="justify-content:center"><span class="h1">${cand.firstName}</span><span style="color:var(--green)">${SVG.verified}</span></div><div class="muted">${cand.branch} · ${cand.year} · ${cand.campus}</div></div>
        <span class="badge-match ${cand.score>=90?'high':'mid'}">${cand.score}% Match</span>
        <div class="body">"${cand.bio}"</div>
        <div class="chip-wrap" style="justify-content:center">${cand.cravings.map(id => {
          const c = catById(id);
          return `<span class="chip" style="background:${c.bg};${id===state.draft.food?'border-color:var(--orange)':''};padding:5px 10px;font-size:11px">${SVG.food(c.color)} ${c.name}</span>`;
        }).join('')}</div>
        <div class="card row-between muted" style="width:100%;background:var(--cream);padding:10px 12px">
          <span class="row-gap">${SVG.clock} ${cand.availability}</span>
          <span class="row-gap">${SVG.pin} ${cand.spot}</span>
        </div>
        <div class="row-gap" style="width:100%">
          <button class="btn btn-outline" style="flex:1" onclick="state.matching.index++;render()">Skip</button>
          <button class="btn btn-green" style="flex:1.4" onclick="acceptCandidate()">${SVG.check} Accept Match</button>
        </div>
      </div>
    </div>`;
  } else {
    body = `<div style="flex:1;display:flex;flex-direction:column;align-items:center;justify-content:center;gap:12px;text-align:center">
      <div class="h2">You have seen all current suggestions</div>
      <div class="muted">Post your bite to the PIET campus board so other students can request to join.</div>
      <button class="btn btn-primary btn-full" onclick="postToBoard()">Post to PIET Campus Board</button>
      <button class="btn btn-outline btn-full" onclick="startMatching()">Search Again</button>
    </div>`;
  }
  return `<div class="screen"><div class="row-gap"><button class="icon-btn" style="background:none;color:var(--navy)" onclick="navTo('post_bite')">${SVG.back}</button><div><div class="h2">Finding Food Buddy</div><div class="muted">${food.name} · PIET Campus</div></div></div>${body}</div>`;
}

async function acceptCandidate() {
  const cand = state.matching.candidates[state.matching.index];
  if (!cand) return;
  const d = state.draft;
  const loc = locById(d.locId);
  const res = await fetch('/api/bites', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({
      food: d.food,
      foodName: catById(d.food).name,
      time: d.now ? 'Right Now' : d.time,
      locId: loc.id,
      locName: loc.name,
      note: d.note || `Craving ${catById(d.food).name} at ${loc.name}.`,
      creatorId: state.activeDemoId,
      buddyId: cand.id
    })
  });
  const data = await res.json();
  await syncFromBackend();
  state.confirmedMatch = { biteId: data.biteId, buddyId: cand.id };
  saveState();
  navTo('match_confirmation');
}

async function postToBoard() {
  const d = state.draft;
  const loc = locById(d.locId);
  await fetch('/api/bites', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({
      food: d.food,
      foodName: catById(d.food).name,
      time: d.now ? 'Right Now' : d.time,
      locId: loc.id,
      locName: loc.name,
      note: d.note || `Open invite for ${catById(d.food).name}.`,
      creatorId: state.activeDemoId,
      buddyId: null
    })
  });
  await syncFromBackend();
  toast('Posted to PIET campus board & notified students!');
  navTo('my_bites');
}

function renderMatchConfirmation() {
  const cm = state.confirmedMatch;
  if (!cm) return `<div class="screen"><div class="muted">No match selected.</div></div>`;
  const bite = state.bites.find(b => b.id === cm.biteId);
  const stu = stuById(cm.buddyId);
  const food = catById(bite.food);
  const loc = locById(bite.locId);
  return `<div class="screen" style="align-items:center;text-align:center">
    <div style="width:68px;height:68px;border-radius:50%;background:var(--green-soft);color:var(--green);display:flex;align-items:center;justify-content:center;margin-top:12px">${SVG.check}</div>
    <div class="h1">Bite Match Confirmed</div>
    <div class="muted">You and ${stu.firstName} are all set to grab ${food.name} together.</div>
    <div class="card col-gap" style="width:100%;text-align:left;gap:12px">
      <div class="row-gap">${avatarHtml(stu)}<div><div class="h3">${stu.firstName} · ${stu.campus}</div><div class="muted">${stu.branch} · ${stu.year}</div></div></div>
      <div><div class="eyebrow" style="color:var(--navy-muted)">Selected Food</div><div class="h3">${food.name} (${food.dish})</div></div>
      <div><div class="eyebrow" style="color:var(--navy-muted)">Meetup Time</div><div class="h3">${bite.time}</div></div>
      <div><div class="eyebrow" style="color:var(--navy-muted)">Public Meetup Location</div><div class="h3">${loc.name} (${loc.area})</div></div>
    </div>
    <div class="safety-banner" style="text-align:left">${SVG.shield}<span>Temporary chat unlocked. Personal phone numbers and hostel details are never shared.</span></div>
    <button class="btn btn-primary btn-full" onclick="openChat('${bite.id}')">Open Temporary Chat</button>
    <button class="btn btn-outline btn-full" onclick="navTo('my_bites')">View in My Bites</button>
  </div>`;
}

function openChat(biteId) {
  state.activeChatBiteId = biteId;
  navTo('chat');
}

function renderChat() {
  const bite = state.bites.find(b => b.id === state.activeChatBiteId);
  if (!bite) return `<div class="screen"><div class="muted">Chat not found.</div></div>`;
  const otherId = bite.creatorId === state.activeDemoId ? bite.buddyId : bite.creatorId;
  const stu = stuById(otherId || bite.buddyId);
  const food = catById(bite.food);
  const loc = locById(bite.locId);
  const msgs = state.chats[bite.id] || [];
  const checkedIn = (bite.checkedInIds || []).includes(state.activeDemoId);
  const typingName = state.typingByBite[bite.id];

  return `<div class="screen-no-pad">
    <div style="background:var(--white);border-bottom:1px solid var(--border);padding:10px 14px">
      <div class="row-between">
        <div class="row-gap">
          <button class="icon-btn" style="background:none;color:var(--navy)" onclick="navTo('my_bites')">${SVG.back}</button>
          ${stu ? avatarHtml(stu) : ''}
          <div><div class="h3">${stu ? stu.firstName : 'Campus Buddy'}</div><div class="muted" style="color:var(--green);font-size:11px">${typingName ? typingName + ' is typing...' : 'Temporary Meetup Chat · Auto-expires'}</div></div>
        </div>
        <div class="row-gap">
          <button class="btn btn-sm ${checkedIn ? 'btn-green' : 'btn-outline-green'}" onclick="checkInBite('${bite.id}')">${checkedIn ? 'Checked In' : "I'm Here"}</button>
          <button class="icon-btn" onclick="openSafetyModal('${stu ? stu.id : ''}')">${SVG.shield}</button>
        </div>
      </div>
      <div class="row-between" style="background:var(--orange-soft);border-radius:10px;padding:7px 12px;margin-top:8px;font-size:12px;font-weight:700">
        <span class="row-gap">${SVG.food(food.color)} ${food.name}</span>
        <span class="row-gap">${SVG.clock} ${bite.time}</span>
        <span class="row-gap">${SVG.pin} ${loc.name.split(' ')[0]}</span>
      </div>
    </div>

    <div class="chat-messages" id="chat-scroll">
      ${msgs.map(m => {
        if (m.sys) return `<div class="safety-banner">${SVG.shield}<span>${m.text}</span></div>`;
        const isMe = m.senderId ? m.senderId === state.activeDemoId : !!m.me;
        return `<div class="msg-row ${isMe ? 'me' : ''}"><div class="msg-bubble ${isMe ? 'me' : 'them'}">${m.text}<div class="msg-time">${m.time}</div></div></div>`;
      }).join('')}
    </div>

    <div class="h-scroll" style="padding:6px 14px">${STARTERS.map(st => `<button class="chip" style="font-size:12px;padding:6px 11px" onclick="sendMsg('${st.replace(/'/g, "\\'")}')">${st}</button>`).join('')}</div>

    <div class="row-gap" style="background:var(--white);border-top:1px solid var(--border);padding:10px 12px">
      <input class="input" id="chat-in" placeholder="Message ${stu ? stu.firstName : 'buddy'}..." oninput="notifyTyping('${bite.id}')" onkeydown="if(event.key==='Enter')sendInputMsg()" />
      <button class="icon-btn" style="background:var(--orange);color:var(--white);width:44px;height:44px" onclick="sendInputMsg()">${SVG.send}</button>
    </div>
  </div>`;
}

function notifyTyping(biteId) {
  const now = Date.now();
  if (window._lastTypingSent && now - window._lastTypingSent < 1400) return;
  window._lastTypingSent = now;
  fetch(`/api/chats/${encodeURIComponent(biteId)}/typing`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ senderId: state.activeDemoId, firstName: state.user.firstName })
  }).catch(() => {});
}

async function checkInBite(biteId) {
  await fetch(`/api/bites/${encodeURIComponent(biteId)}/checkin`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ userId: state.activeDemoId })
  });
  toast('Checked in! Your buddy has been notified.');
  await syncFromBackend();
}

function sendInputMsg() {
  const inp = document.getElementById('chat-in');
  if (!inp || !inp.value.trim()) return;
  sendMsg(inp.value.trim());
}

async function sendMsg(text) {
  const id = state.activeChatBiteId;
  if (!id) return;
  const inp = document.getElementById('chat-in');
  if (inp) inp.value = '';
  try {
    const res = await fetch(`/api/chats/${encodeURIComponent(id)}/messages`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ senderId: state.activeDemoId, text })
    });
    const data = await res.json();
    if (!state.chats[id]) state.chats[id] = [];
    if (data.msg && !state.chats[id].some(m => m.id === data.msg.id)) {
      state.chats[id].push(data.msg);
    }
    render();
    const box = document.getElementById('chat-scroll');
    if (box) box.scrollTop = box.scrollHeight;
  } catch (_) {}
}

function renderMyBites() {
  const active = state.bites.filter(b => b.status === 'ACTIVE');
  const upcoming = state.bites.filter(b => b.status === 'UPCOMING');
  const completed = state.bites.filter(b => b.status === 'COMPLETED');

  const cardFor = (b, badge, bg, col, actions = '') => {
    const c = catById(b.food);
    const s = b.buddyId ? stuById(b.buddyId) : null;
    const l = locById(b.locId);
    return `<div class="card col-gap">
      <div class="row-between">
        <div class="row-gap"><div class="cat-icon-box" style="background:${c.bg}">${SVG.food(c.color)}</div><div><div class="h3">${c.name} ${s ? 'with ' + s.firstName : '· Open Invite'}</div><div class="muted">${s ? s.branch + ' · ' + s.year : 'Campus Board'}</div></div></div>
        <span class="badge-verified" style="background:${bg};color:${col};border:none">${badge}</span>
      </div>
      <div class="row-gap muted">${SVG.clock} ${b.time} &nbsp; ${SVG.pin} ${l.name}</div>
      <div class="muted">${b.note}</div>
      ${b.rating ? `<div class="card" style="background:var(--cream);padding:10px"><div class="row-gap" style="color:var(--gold)">${SVG.star.repeat(b.rating)}<span class="muted">· Experience Log</span></div><div class="body" style="margin-top:4px">"${b.review}"</div></div>` : ''}
      ${actions}
    </div>`;
  };

  return `<div class="screen">
    <div><div class="eyebrow">ACTIVITY LOG</div><div class="h1">My Bites</div><div class="muted">Active posts, upcoming meetups and past food experiences</div></div>
    <div class="h2">Active Bites (${active.length})</div>
    ${active.length === 0 ? `<div class="card row-between"><span class="muted">No open bite posts right now.</span><button class="btn btn-sm" style="background:none;color:var(--orange)" onclick="navTo('post_bite')">Post a Bite</button></div>` : active.map(b => cardFor(b, 'Waiting', 'var(--orange-soft)', 'var(--orange-dark)')).join('')}
    <div class="h2">Upcoming Meetups (${upcoming.length})</div>
    ${upcoming.length === 0 ? `<div class="card row-between"><span class="muted">No upcoming meetups scheduled yet.</span><button class="btn btn-sm" style="background:none;color:var(--orange)" onclick="navTo('post_bite')">Find a Buddy</button></div>` : upcoming.map(b => cardFor(b, 'Confirmed', 'var(--green-soft)', 'var(--green)', `<div class="row-gap"><button class="btn btn-primary btn-sm" style="flex:1" onclick="openChat('${b.id}')">Open Chat</button><button class="btn btn-outline-green btn-sm" style="flex:1" onclick="openRateModal('${b.id}')">Complete</button></div>`)).join('')}
    <div class="h2">Completed & Previous Experiences (${completed.length})</div>
    ${completed.map(b => cardFor(b, 'Completed', 'var(--green-soft)', 'var(--green)')).join('')}
  </div>`;
}

function renderProfile() {
  const u = state.user;
  const init = u.firstName.trim().slice(0, 2).toUpperCase() || 'BB';
  return `<div class="screen">
    <div class="row-between">
      <div><div class="eyebrow">STUDENT ACCOUNT</div><div class="h1">My Profile</div></div>
      <div class="row-gap">
        <button class="btn btn-sm btn-outline" onclick="state.onboardingDone=false;state.onboardingStep=1;navTo('onboarding')">Switch User</button>
        <button class="btn btn-sm" style="background:none;color:var(--orange)" onclick="openEditProfileModal()">Edit</button>
      </div>
    </div>

    <div class="card col-gap">
      <div class="row-gap" style="gap:14px">
        <div class="avatar" style="width:58px;height:58px;font-size:20px;background:var(--orange-soft);border:1.5px solid var(--orange);color:var(--orange-dark)">${init}</div>
        <div>
          <div class="row-gap"><span class="h2">${u.firstName}</span><span style="color:var(--green)">${SVG.verified}</span></div>
          <div class="muted">${u.branch} · ${u.year}</div>
          <span class="badge-verified" style="margin-top:4px">${SVG.verified} ${u.college} Verified</span>
        </div>
      </div>
      <div class="body">${u.bio}</div>
    </div>

    <div class="card col-gap">
      <div class="h3">Food Preferences</div>
      <div class="chip-wrap">${u.foods.map(id => { const c = catById(id); return `<span class="chip" style="background:${c.bg};border:none;color:var(--navy)"><span style="color:${c.color}">${SVG.check}</span> ${c.name}</span>`; }).join('')}</div>
    </div>

    <div class="card col-gap" style="gap:12px">
      <div class="h3">Settings & Privacy</div>
      ${privacyToggle('PIET Campus-Only Discovery', 'Only verified students from your campus see you', 'campusOnly')}
      ${privacyToggle('Hide Last Name & Contact Info', 'Phone number and email are never exposed', 'hideLastName')}
      ${privacyToggle('Auto-Expire Temporary Chats', 'Chats close automatically after meetup', 'autoExpire')}
    </div>

    <div class="safety-banner" style="cursor:pointer;justify-content:space-between;align-items:center" onclick="navTo('safety')">
      <div class="row-gap">${SVG.shield}<div><div class="h3">Campus Safety & Guidelines Center</div><div class="muted">Approved PIET spots, verification, block list (${state.blockedIds.length})</div></div></div>
      <span style="font-weight:800;color:var(--green)">&gt;</span>
    </div>
  </div>`;
}

function privacyToggle(title, sub, key) {
  const checked = state.user.privacy[key];
  return `<div class="row-between">
    <div><div class="h3" style="font-size:14px">${title}</div><div class="muted" style="font-size:12px">${sub}</div></div>
    <label class="switch"><input type="checkbox" ${checked?'checked':''} onchange="state.user.privacy['${key}']=this.checked;saveState()"><span class="slider"></span></label>
  </div>`;
}

function renderSafety() {
  const blocked = STUDENTS.filter(s => state.blockedIds.includes(s.id));
  return `<div class="screen">
    <div class="row-gap"><button class="icon-btn" style="background:none;color:var(--navy)" onclick="navTo('profile')">${SVG.back}</button><div><div class="h2">Safety & Trust Center</div><div class="muted">Built for safe, food-first campus meetups</div></div></div>
    <div class="safety-banner">${SVG.verified}<div><strong>Student Verification Active</strong><div class="muted">Verified ${state.user.college} student (${state.user.firstName}). Only verified students from your campus can discover you.</div></div></div>
    <div class="card col-gap">
      <div class="h3">Zero Personal Contact Exposure</div>
      <div class="muted">· Phone numbers, emails, and hostel rooms are never shown.</div>
      <div class="muted">· Chats are temporary and tied only to your active food meetup.</div>
      <div class="muted">· Meet strictly at approved, well-lit public campus locations.</div>
    </div>
    <div class="h3">Approved PIET Public Meetup Spots</div>
    ${LOCATIONS.map(l => `<div class="card row-between"><div><div class="h3">${l.name}</div><div class="muted">${l.area} · ${l.meta}</div></div><span style="color:var(--green)">${SVG.check}</span></div>`).join('')}
    <div class="h3">Blocked Users (${blocked.length})</div>
    ${blocked.length === 0 ? `<div class="card muted">You have not blocked anyone. You can block or report any user from Discover or Chat.</div>` :
      blocked.map(s => `<div class="card row-between"><strong>${s.firstName} (${s.branch})</strong><button class="btn btn-sm" style="color:var(--orange);background:none" onclick="unblock('${s.id}')">Unblock</button></div>`).join('')}
  </div>`;
}

async function unblock(id) {
  await fetch('/api/safety/unblock', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ blockerId: state.activeDemoId, blockedId: id })
  }).catch(() => {});
  await syncFromBackend();
  toast('User unblocked.');
}

function openSafetyModal(stuId) {
  const s = stuById(stuId);
  if (!s) return;
  const root = document.getElementById('modal-root');
  root.innerHTML = `<div class="modal-card">
    <div class="h2">Safety Actions · ${s.firstName}</div>
    <div class="muted">Personal contact info is never shared. If someone makes you uncomfortable, block or report them immediately.</div>
    <button class="btn btn-outline btn-full" style="color:var(--red);border-color:var(--red)" onclick="blockUser('${s.id}','${s.firstName}',false)">Block ${s.firstName}</button>
    <button class="btn btn-danger btn-full" onclick="blockUser('${s.id}','${s.firstName}',true)">Report & Block</button>
    <button class="btn btn-outline btn-full" onclick="closeModal()">Close</button>
  </div>`;
  root.classList.remove('hidden');
}

async function blockUser(id, name, isReport) {
  await fetch('/api/safety/block', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ blockerId: state.activeDemoId, blockedId: id, reason: isReport ? 'Reported by user' : null })
  }).catch(() => {});
  await syncFromBackend();
  closeModal();
  toast(isReport ? `Reported ${name}. Campus safety team notified.` : `${name} blocked from your campus feed.`);
  if (state.route === 'chat') navTo('my_bites'); else render();
}

function openRateModal(biteId) {
  window._rateVal = 5;
  const root = document.getElementById('modal-root');
  root.innerHTML = `<div class="modal-card">
    <div class="h2">Complete Meetup</div>
    <div class="muted">Rate your food meetup experience:</div>
    <div class="row-gap" id="star-row">${[1,2,3,4,5].map(n => `<button class="btn btn-sm" style="background:none;color:var(--gold)" onclick="setRating(${n})">${SVG.star}</button>`).join('')}</div>
    <input class="input" id="rate-note" placeholder="Share your experience (optional)" />
    <button class="btn btn-green btn-full" onclick="saveCompletion('${biteId}')">Save Experience</button>
    <button class="btn btn-outline btn-full" onclick="closeModal()">Cancel</button>
  </div>`;
  root.classList.remove('hidden');
}

function setRating(n) {
  window._rateVal = n;
  const row = document.getElementById('star-row');
  if (row) row.innerHTML = [1,2,3,4,5].map(i => `<button class="btn btn-sm" style="background:none;color:${i<=n?'var(--gold)':'var(--border)'}" onclick="setRating(${i})">${SVG.star}</button>`).join('');
}

async function saveCompletion(biteId) {
  const rating = window._rateVal || 5;
  const review = document.getElementById('rate-note')?.value.trim() || 'Great campus food meetup.';
  await fetch(`/api/bites/${encodeURIComponent(biteId)}/complete`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ rating, review })
  }).catch(() => {});
  const b = state.bites.find(x => x.id === biteId);
  if (b) { b.status = 'COMPLETED'; b.rating = rating; b.review = review; }
  closeModal();
  toast('Bite marked completed!');
  render();
}

async function openNotificationsModal() {
  const root = document.getElementById('modal-root');
  const notifs = state.notifications || [];
  root.innerHTML = `<div class="modal-card">
    <div class="row-between"><div class="h2">Notifications</div><button class="btn btn-sm btn-outline" onclick="closeModal()">Close</button></div>
    ${notifs.length === 0 ? `<div class="muted">No notifications yet. Invite a buddy or post a bite to see live alerts.</div>` :
      notifs.map(n => `<div class="card col-gap" style="padding:12px;cursor:pointer;${n.read?'':'border-color:var(--orange);background:var(--orange-soft)'}" onclick="${n.biteId?`closeModal();openChat('${n.biteId}')`:'closeModal()'}">
        <div class="row-between"><strong class="h3" style="font-size:13.5px">${n.title}</strong><span class="muted" style="font-size:11px">${n.time}</span></div>
        <div class="muted">${n.body}</div>
      </div>`).join('')}
  </div>`;
  root.classList.remove('hidden');
  fetch('/api/notifications/read', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ userId: state.activeDemoId })
  }).then(() => {
    (state.notifications || []).forEach(n => n.read = true);
    render();
  }).catch(() => {});
}

function openEditProfileModal() {
  const u = state.user;
  const root = document.getElementById('modal-root');
  root.innerHTML = `<div class="modal-card">
    <div class="h2">Edit Profile</div>
    <input class="input" id="ep-name" value="${u.firstName}" placeholder="First Name" />
    <input class="input" id="ep-branch" value="${u.branch}" placeholder="Branch" />
    <input class="input" id="ep-year" value="${u.year}" placeholder="Year" />
    <input class="input" id="ep-bio" value="${u.bio}" placeholder="Food Bio" />
    <button class="btn btn-primary btn-full" onclick="saveProfileEdit()">Save Changes</button>
    <button class="btn btn-outline btn-full" onclick="closeModal()">Cancel</button>
  </div>`;
  root.classList.remove('hidden');
}

async function saveProfileEdit() {
  state.user.firstName = document.getElementById('ep-name')?.value.trim() || state.user.firstName;
  state.user.branch = document.getElementById('ep-branch')?.value.trim() || state.user.branch;
  state.user.year = document.getElementById('ep-year')?.value.trim() || state.user.year;
  state.user.bio = document.getElementById('ep-bio')?.value.trim() || state.user.bio;
  await fetch('/api/profile', {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({
      id: state.activeDemoId,
      firstName: state.user.firstName,
      branch: state.user.branch,
      year: state.user.year,
      bio: state.user.bio,
      foods: state.user.foods
    })
  }).catch(() => {});
  saveState();
  closeModal();
  toast('Profile updated!');
  render();
}

function closeModal() {
  document.getElementById('modal-root').classList.add('hidden');
}

// Boot
render();
connectRealtime();
syncFromBackend();
setTimeout(() => {
  navTo(state.onboardingDone ? 'home' : 'onboarding');
}, 1400);
