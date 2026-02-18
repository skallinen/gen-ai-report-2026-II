# Walkthrough: Gen AI Timeline Visualization

## What Was Built

An interactive timeline visualization of Gen AI developments (Aug 2025 – Feb 2026) for live presentation use. Built browser-only with **Scittle + Reagent** — no build step, no Node backend.

### Files

| File | Purpose |
|------|---------|
| [index.html](file:///Users/samikallinen/common/projects/gen-ai-report-2026-II/index.html) | Entry point — loads React 18, Scittle, Reagent from CDN |
| [style.css](file:///Users/samikallinen/common/projects/gen-ai-report-2026-II/style.css) | Full design system — Swiss brutalist, dark mode, category colors |
| [main.cljs](file:///Users/samikallinen/common/projects/gen-ai-report-2026-II/src/main.cljs) | Complete app — data, state, navigation, all 4 views |

---

## Latest Changes (v5)

### 1. Updated Workshop Agenda
The workshop agenda has been updated with the latest schedule:
- **9:30** Arrival / Coffee (3 min)
- **9:33** Ice Breaker (15 min)
- **9:48** AI Roundup (10 min)
- **9:58** Delta Experiment (15 min)
- **10:13** Presentations (10 min)
- **10:23** BREAK (5 min)
- **10:28** Solo Work (5 min)
- **10:33** Group Work (20 min)
- **10:53** Presentations (20 min)
- **11:13** Presentation (2 min)
- **11:15** END

### 2. Notion Booking Link
Added a direct link to the Notion booking page on the "The Logistics" slide.

![Notion Link on Workshop Slide](/Users/samikallinen/common/projects/gen-ai-report-2026-II/screenshots/v5-workshop-link.png)

### 3. Sheep Image (Slide 5)
Added `shearing-sheep.avif` to "The Vision: Sharing Knowledge" slide with the Guardian caption about the cruelty of not shearing.

![Sheep on Workshop Slide](/Users/samikallinen/common/projects/gen-ai-report-2026-II/screenshots/v5-sheep-image.png)

### 4. New Event: Spotify "Zero Code" (Feb 12, 2026)
Added a new timeline event (ID 18) detailing Spotify's announcement that top engineers have written 0% of code by hand since Dec 2025.

![Spotify Zero Code Event](/Users/samikallinen/common/projects/gen-ai-report-2026-II/screenshots/v4-spotify-event.png)

### 5. New Event: Gemini 3 Deep Think (Feb 12, 2026)
Added "Gemini 3 Deep Think" event (ID 19).
- **Details**: Major upgrade, Codeforces Elo 3455, IMO 2025 Gold, "Sycophancy" complaints.
- **Verification**: Confirmed ID 19 is distinct from Gemini 3 Pro (ID ~5).

![Gemini 3 Deep Think Event](/Users/samikallinen/common/projects/gen-ai-report-2026-II/screenshots/v6-gemini-event.png)

### 6. New Slide: Group Work (Slide 4b)
Added "Group Work: Best Practices" slide for the workshop session.
- **Content**: Phase 1 (Brain Dump), Phase 2 (Synthesis), Miro Tip.
- **Placement**: Last slide (after "The Logistics").

![Group Work Slide](/Users/samikallinen/common/projects/gen-ai-report-2026-II/screenshots/v6-group-work.png)

### 7. "Nordic Understated" Rewrite
Rewrote all application text to be direct, factual, and free of marketing fluff.
- **Intro**: Structured as clear **What / How / Why** columns.
- **Events**: Descriptions shortened to essential facts.
- **Tone**: Removed "most significant reorganization", "industrialization of code", etc. in favor of "A timeline of...".

![Nordic Style Intro Grid](/Users/samikallinen/common/projects/gen-ai-report-2026-II/screenshots/v3-01-nordic-intro.png)

### 4. Fixed Timeline Overlap
Added `calc(var(--space-xl) + 36px)` top padding to timeline and detail slides to ensure content clears the fixed breadcrumb bar.

## Verification (Playwright)

| Check | Result |
|-------|--------|
| Spotify Intro Event | ✅ |
| Intro Text ("Agentic Shift") | ✅ |
| Intro 3-Column Grid | ✅ |
| Breadcrumb Navigation | ✅ |
| Timeline Overlap Fixed | ✅ |
| Source Links Render | ✅ |
| Console Errors | **None** |

## v7: Link Verification Pass
Verified all external source links across the timeline and workshop.
- **Canonical AI Sources**: Updated links to official OpenAI, Google, and Anthropic blog posts for GPT-5, Gemini 3, and Claude 4.5.
- **Spotify Coverage**: Integrated TechCrunch and Hacker News links specifically requested by the user.
- **Steve Yegge Articles**: Corrected the Medium IDs for "Gas Town" and "Software Survival 3.0".
- **Notion Continuity**: Preserved the existing Notion workshop booking link.

---
*End of update log for Feb 18, 2026 session.*
