# Murmuration — STATUS

**Status**: built · 32.6 KB · single self-contained HTML file (Google Fonts only).
**Reference**: a starling murmuration. Plumage palette: **peacock** (eye-of-feather teal, body cyan, crest emerald, iris gold).
**Use case**: an event / movement page for a coordinated arrival — the worked example is a conservation event series (dawn-chorus walks, dusk counts, reedbed work-parties).

## Design moves used

| Move | Technique | Where |
|---|---|---|
| **V-formation typography** | `anchor-name: --lead` on the headline; trailing lines use `position-anchor: --lead` + `top: anchor(bottom)` + `left: calc(anchor(right) + Nvw)` with rotation transforms | `.lead-bird` and `.trailing--*` |
| **Plumage iridescence** | Five-layer `text-shadow` chain in five plumage colours; `@property --plumage` registered angle interpolates on hover | `.lead-bird` |
| **Wing layering** | Three feather panes per section — bg / mg / fg — drawn with `clip-path: ellipse()` and `linear-gradient` plumage. `backdrop-filter: blur` on between-pane strips for depth-of-field | `.feather--bg/mg/fg`, `.between` |
| **Flight-on-scroll** | `animation-timeline: view()` per feather with three different keyframe rates (`drift-slow/mid/fast`) so panes parallax true-scroll, not via JS listener | `.feather` animations |
| **Flight-path SVG overlay** | Three `<animateMotion>` elements tracing real bezier `<path>`s across the header, with `rotate="auto"` so each bird banks along its curve | `<svg class="sky">` in header |
| **Bird-arrival on scroll** | Each event card's bird-glyph uses `animation-timeline: view()` on `entry 0% cover 30%` to fly in from off-card | `article.event .bird-mark` |
| **Container-query event grid** | Event articles are 1-col below 720px container, 3-col above — responds to actual pane width, not viewport | `@container pane (min-width: 720px)` |
| **Sonogram glyph** | Three rising bars per section, the "song" is the section number | `.sonogram` |
| **Feather-CTA** | `clip-path: ellipse(64% 48%)` widens to `ellipse(80% 56%)` on hover; rachis (keel) drawn via `linear-gradient` overlay | `button.feather-cta` |
| **Text-wrap balance** | Headlines and section titles use `text-wrap: balance`; body copy uses `text-wrap: pretty` | throughout |
| **Registered properties** | `@property --plumage` (angle), `--shimmer-pos` (percentage), `--bank` (angle) | `:root` |

## Browser support gate

**Target**: Chrome / Edge / Brave / Antigravity 125+.

| Feature | Chrome | Safari | Firefox | Fallback |
|---|---|---|---|---|
| CSS Anchor Positioning | 125+ ✓ | not yet | not yet | `@supports not (anchor-name: --x)` block stacks the trailing lines with subtle indents — honest, doesn't fake the V |
| Scroll-driven animations | 115+ ✓ | not yet | not yet | `@supports (animation-timeline: view())` gate; without it, feathers sit static |
| `@property` | 85+ ✓ | 16.4+ ✓ | 128+ ✓ | Without it, `--plumage` stays at `0deg`; iridescence is static (still composed) |
| `clip-path: ellipse()` | universal | universal | universal | required; no fallback |
| SVG `<animateMotion>` | universal | universal | universal | required for the three header birds |
| `backdrop-filter` | universal | 9+ ✓ | 103+ ✓ | between-pane strips lose the blur but stay visually subtle |
| `color-mix()` | 111+ ✓ | 16.4+ ✓ | 113+ ✓ | required for event-card hover state |
| `@container` | 105+ ✓ | 16.0+ ✓ | 110+ ✓ | event grid stays 1-col without it |

A small `.fallback-note` aside appears only inside `@supports not (anchor-name: --x)`, recommending Chrome / Edge / Brave / Antigravity. Non-Chrome users get a calmer, honest version of the composition rather than a faked V.

## `prefers-reduced-motion`

All animations clamped to `.001ms`. Specifically:
- The three header birds stop flying.
- Plumage shimmer freezes.
- Scroll-driven feather drift is removed; feathers sit at fixed opacity values per layer.
- The CTA button still highlights on hover, but the clip-path widening is instant.

The static composition still reads as intentional: V-formation typography, layered feathers, peacock palette, sonogram glyphs.

## Honest gaps

1. **Form action is `mailto:`** — no real backend. Replace with the integrator's endpoint.
2. **Three example events are placeholder** — Avalon Marshes, Aberystwyth Pier, Leighton Moss are real reedbed murmuration sites but the dates/times are illustrative. HTML comments mark each placeholder.
3. **No analytics / tracking / consent banner** — left clean for the integrator.
4. **The flight-path SVG covers the header viewport only** — extending birds across the full scroll length would require either much longer SVG paths or a JS bridge between scroll and `<animateMotion>` time. Header-only was the honest call.

## File size

| | |
|---|---|
| `index.html` | 32.6 KB |
| External | Google Fonts (`Fraunces` opsz/wght/SOFT/WONK + `Inter Tight`) |
| Images | none |
| JS | none |

Well under the 100 KB ceiling.

## Why this isn't "a normal landing page with bird copy"

- The headline is **structurally a flock**: one anchor element, four trailing elements pursuing it. Remove the bird vocabulary and the layout still doesn't look like any other page in the gallery — it reads as a V.
- The plumage iridescence is **layered text-shadow in five plumage colours**, sampled from peacock plumage and cited in the EDN.
- The flight paths are **real bezier curves** with `rotate="auto"` — birds bank as they turn.
- The feather panes **parallax independently on scroll** via View Timeline, not a JS scroll listener.
- The feather-CTA is **shaped like a feather** with a central keel, and **splays on hover**.

Strip any move and you lose part of the argument.
