# Interactive Gen AI Timeline Visualization

An immersive, interactive timeline of Gen AI developments (Aug 2025 – Feb 2026) for use in a live presentation. Built browser-only with ClojureScript via Scittle + Reagent.

## Design Philosophy

Three aesthetic pillars:

| Pillar | Inspiration | Applied How |
|--------|-------------|-------------|
| **Swiss Brutalist** | 1-bit-wonder.net | Space Grotesk font, rigid 2px borders, monochrome palette, dark mode with acid green accents |
| **Data Storytelling** | Information is Beautiful | Color-coded theme lanes, styled data tables, proportional visual elements |
| **Immersive Narrative** | NYT Snowfall | Full-bleed cinematic intro/conclusion with large typography, parallax-like scroll feel within slides |

## Proposed Changes

### Project Structure

```
~/common/projects/gen-ai-report-2026-II/
├── index.html          # Entry point, loads Scittle + Reagent
├── style.css           # Full design system
└── src/
    ├── data.cljs       # All timeline events, tables, categories
    ├── state.cljs      # App state (current slide, view mode, etc.)
    ├── views/
    │   ├── intro.cljs      # Snowfall-style immersive intro
    │   ├── timeline.cljs   # Overview timeline (outline view)
    │   ├── slide.cljs      # Individual event detail slide
    │   ├── tables.cljs     # Styled data comparison tables
    │   └── conclusion.cljs # Snowfall-style immersive conclusion
    ├── nav.cljs        # Dark mode toggle, keyboard nav
    └── main.cljs       # App root, routing between views
```

---

### Data Layer

#### [NEW] [data.cljs](file:///Users/samikallinen/common/projects/gen-ai-report-2026-II/src/data.cljs)

All content lives in ClojureScript data structures:

- **Events vector** — each event is a map with `:date`, `:title`, `:category`, `:tagline`, `:detail` (long text), `:hover-extra` (additional context for hover)
- **Categories** — `:coding`, `:analytics`, `:product`, `:design`, `:strategy`, `:infrastructure`, `:market` — each with a color
- **Tables** — maps of comparison data (Frontier Models, November Convergence, AI Coding Platforms, etc.) rendered as styled grids
- Total: ~20 timeline events + 6 data tables from the report

---

### Core UI Components

#### [NEW] [intro.cljs](file:///Users/samikallinen/common/projects/gen-ai-report-2026-II/src/views/intro.cljs)

**Snowfall-style intro** — a full-viewport slide with:
- Large cinematic title: *"The Agentic Shift"*
- Subtitle: *"Aug 2025 – Feb 2026"*
- A brief atmospheric paragraph from the report's opening
- Subtle animated vertical line drawing downward (timeline teaser)
- Click/arrow to proceed

#### [NEW] [timeline.cljs](file:///Users/samikallinen/common/projects/gen-ai-report-2026-II/src/views/timeline.cljs)

**Timeline overview** — the "outline" view:
- Vertical timeline with date markers on the left
- Event nodes as circles, **color-coded by category**
- Each node shows: date + title only (compact)
- Category legend at top with colored indicators
- Clicking a node navigates to its detail slide
- This is the "map" view you return to between deep dives

#### [NEW] [slide.cljs](file:///Users/samikallinen/common/projects/gen-ai-report-2026-II/src/views/slide.cljs)

**Detail slide** — entered by clicking a timeline event:
- Full-viewport card with event title, date, category badge
- Body text with the strategic analysis
- Embedded data table if the event has one
- Hover zones for extra context (`:hover-extra` data)
- Navigation: ← → arrows to adjacent events, Escape/back to timeline overview

#### [NEW] [conclusion.cljs](file:///Users/samikallinen/common/projects/gen-ai-report-2026-II/src/views/conclusion.cljs)

**Snowfall-style conclusion** — after the last event:
- "Tactical Synthesis" section with the four discipline summaries
- Full-bleed typography
- Key stat callouts as large data viz numbers

---

### Navigation & State

#### [NEW] [state.cljs](file:///Users/samikallinen/common/projects/gen-ai-report-2026-II/src/state.cljs)

Reagent atoms for:
- `:view` — `:intro` | `:timeline` | `:slide` | `:conclusion`
- `:current-slide` — index into events vector
- `:dark-mode` — boolean

#### [NEW] [nav.cljs](file:///Users/samikallinen/common/projects/gen-ai-report-2026-II/src/nav.cljs)

- Keyboard listener: `ArrowRight`/`ArrowLeft` for slide navigation, `Escape` for back to timeline
- Dark mode toggle button (top-right)
- Minimal progress indicator (e.g., `3 / 20`) in bottom corner

---

### Styling

#### [NEW] [style.css](file:///Users/samikallinen/common/projects/gen-ai-report-2026-II/style.css)

Design system with CSS custom properties:

```css
/* Theme color-coding for categories */
--cat-coding:         #39FF14;  /* acid green */
--cat-analytics:      #00D4FF;  /* cyan */
--cat-product:        #FF6B35;  /* orange */
--cat-design:         #BD00FF;  /* acid purple */
--cat-strategy:       #FFD700;  /* gold */
--cat-infrastructure: #FF1744;  /* red */
--cat-market:         #FFFFFF;  /* white (or inverted in light mode) */
```

Key CSS features:
- Full-viewport slides with `100vh` height
- Smooth CSS transitions between views
- Hover tooltips with CSS + reagent state
- Responsive: works on projector resolution (1920×1080) but also laptop screens
- Grayscale-to-color transitions on hover (1-bit-wonder style)

---

### Entry Point

#### [NEW] [index.html](file:///Users/samikallinen/common/projects/gen-ai-report-2026-II/index.html)

Loads:
- Scittle 0.6.15 + Reagent + React 18 from CDN
- `style.css`
- All `.cljs` files via `<script type="application/x-scittle">`

#### [NEW] [main.cljs](file:///Users/samikallinen/common/projects/gen-ai-report-2026-II/src/main.cljs)

Root component that dispatches to intro/timeline/slide/conclusion based on `:view` state.

---

## Interaction Flow

```mermaid
graph LR
    A["🎬 Intro<br/>(Snowfall)"] -->|click/→| B["📋 Timeline<br/>(Overview)"]
    B -->|click event| C["📄 Detail Slide"]
    C -->|←/→| C
    C -->|Esc/back| B
    C -->|→ past last| D["📊 Conclusion<br/>(Snowfall)"]
    D -->|←| C
    B -->|→ past end| D
```

## Verification Plan

### Manual Verification (Browser)

Since this is a browser-only static site, verification is visual:

1. **Serve locally** — `python3 -m http.server 8080` from project root
2. **Open in browser** — navigate to `http://localhost:8080`
3. **Check intro** — full-bleed Snowfall-style opening loads correctly
4. **Navigate** — arrow keys and clicks move through slides
5. **Timeline overview** — all ~20 events visible with correct color-coding
6. **Detail slides** — click an event → detail view appears with full text
7. **Hover tooltips** — hovering on detail elements shows extra context
8. **Data tables** — at least 3 comparison tables render correctly
9. **Dark mode** — toggle works, acid green accents appear
10. **Conclusion** — final Snowfall-style synthesis slide renders
11. **Keyboard nav** — `←` `→` `Escape` all function correctly
