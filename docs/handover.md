# Handover Prompt: Gen AI Timeline Project (v4)

**Context**: You are continuing work on an interactive, browser-only timeline visualization of Gen AI developments (Aug 2025 – Feb 2026). The goal is to present this timeline live, so aesthetics and smooth navigation are critical.

## 1. Current State
- **Core Features**:  
  - Interactive timeline with persistent breadcrumbs (`INTRO / TIMELINE / EVENT N`).  
  - Source links for every event (canonical URLs).  
  - "Nordic Understated" copy style (factual, direct, no marketing fluff).  
  - Dark mode with distinct category colors.
- **Latest Addition**: Added "Spotify Zero Code", "Gemini 3 Deep Think", "Group Work" slide.
- **Fix**: Removed accidental navigation link on "Synthesis" slide.
- **Refinement**: Updated workshop references (Oct 2025). Added *Codeforces Elo 3455* stats.
- **Verification**: Verified with Playwright scripts. Zero console errors.
- **Known Fixes**:  
  - **Timeline Overlap**: Fixed by adding `calc(var(--space-xl) + 36px)` top padding to `.slide` elements to clear the fixed top bar. DO NOT REMOVE THIS PADDING.

## 2. Tech Stack (Strict Constraints)
- **Environment**: Browser-only. NO build step (no npm install, no webpack).
- **Libraries**: Scittle (ClojureScript in browser), Reagent (React wrapper), React 18 (CDN).
- **Server**: `python3 -m http.server 8088`.
- **Files**:
  - `src/main.cljs`: App logic, state, data.
  - `style.css`: Design system.
  - `index.html`: Entry point.

## 3. Design Guidelines
- **Aesthetic**: Swiss Brutalist / 1-bit-wonder.net vibes.
- **Copy**: "Nordic Understated". Avoid adjectives like "revolutionary", "game-changing". Stick to "What / How / Why".
- **Interaction**: Keyboard navigation (arrows) is primary.

## 4. Pending Tasks / Next Steps
- **Mobile Responsiveness**: The current layout is optimized for desktop presentation. Mobile view needs work (e.g., stacking the 3-column intro grid).
- **Performance**: As `main.cljs` grows, consider splitting if Scittle load time increases (unlikely for now, but keep in mind).
- **Data**: Review `docs/full-report.md` for any other critical events to add.

## 5. Development & Debugging
- **Run Server**: `python3 -m http.server 8088`
- **REPL-Driven Development**:
  1. Open the app in Chrome/Brave.
  2. Open DevTools Console.
  3. You can eval ClojureScript directly in the console via Scittle.
  4. To interact with state: `(in-ns 'main) @app-state`
  5. To swap views: `(swap! app-state assoc :view :intro)`
- **Debugging**:
  - **Playwright**: Run specific tests: `node test-sheep.js`
  - **Visuals**: Check `screenshots/` folder after test runs.
  - **Console**: No source maps, so errors point to compiled JS. Use `js/console.log` for tracing in `current` logic.
