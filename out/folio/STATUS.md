# Folio — STATUS

**Status**: built · 21.5 KB · single self-contained HTML file (Google Fonts only). Verified at 1440px and 420px viewports in Chrome 147.
**Reference**: Wired magazine homepage, Boston Globe magazine, Financial Times life&arts (the warm pink-cream paper feed); CNN Style; New Yorker. The shipped magazine-homepage convention.
**Use case**: a magazine, a journal, a literary review, a personal essay-blog with editorial pretensions, an internal newsletter that is treated as a publication. Drop-in: replace the four leaves' content; the architecture handles whatever you put in.

## Distinctive move

The shipped magazine convention is a multi-column masonry of image-led cards — Wired, FT, Boston Globe all do it. This template **refuses the masonry** and lays out each story as a *leaf*: a single centred column (max 78ch) flanked by a marginal *running head* on the left (writing-mode-perpendicular not used; just narrow-column right-aligned typography with a hairline divider) and a *folio number* on the right (italic Roman numeral with old-style figures).

The "crown" of every story is the printed-journal hierarchy: kicker (small-caps press-red), headline (`Fraunces` variable axes — `opsz` 144, `SOFT` 100 for the masthead, smaller `opsz` for body heads), byline (sans tabular date), dek (italic standfirst). The lead essay carries a true initial-letter drop-cap (`initial-letter: 3` where supported, CSS float fallback) on its first body paragraph in press-red.

The "press" is everywhere as typographic restraint:
- `font-variation-settings: "WONK" 1` on the masthead and drop-cap to slightly distort glyphs the way letterpress over-inks would
- `text-wrap: balance` on every headline so they break the way an editor would set them
- `font-feature-settings: "onum"` and `"ss01"` for old-style and stylistic figures
- A coloured `plate-bar` (the press-bed) above feature stories — like the inked register-mark a print press leaves
- Each leaf reveals on scroll via `animation-timeline: view()` (Chrome-only) — a soft fade and 14px slide

The "press-mark" footer at the foot of every leaf is filed-under metadata + folio counter (`Folio iii of vii`). Subgrid keeps the running-head and folio-number perfectly aligned to the body column.

## References (Lazyweb)

| Company | siteId | pageUrl | What it contributed |
|---|---|---|---|
| financial-times | 12163 | https://www.ft.com/life-arts | The warm pink-cream paper background — visually inspected; established the FT Pink as the right colour for "magazine that knows it's printed" |
| wired | 17880 | https://www.wired.com/magazine/ | Single-column scrolling feed with rule-divided story rows — visually inspected; closest neighbour to the architecture this template uses, then taken further with running heads + folios |
| boston-globe | 13547 | https://www.bostonglobe.com/magazine/ | Lead-story + categorised-feed pattern; confirms the lead-essay-then-rest-of-leaf rhythm |
| cnn | 11816 | https://www.cnn.com/style | Magazine-style hero + grid below — the common case |
| la-times | 13792 | https://www.latimes.com/lifestyle/image | Lifestyle/image grid — the failure mode (every story is a card, no hierarchy) |
| epoch-times | 5395 | https://www.theepochtimes.com/bright/radiant-life | Lifestyle magazine homepage with hero + sectioned content — confirms the hero-then-leaves rhythm is universal |
| ssense | (shopping/editorial) | — | Magazine-style multi-col image-led editorial — the high-fashion take that this template explicitly does NOT emulate |
| new-yorker | (magazine browse) | — | Magazine cover thumbnails grid — counter-reference for "what a magazine homepage *can* be when it isn't a feed" |
| hollywood-reporter | (covers) | — | The covers-grid pattern; useful counter-reference |
| are:na | 14269 | (changelog/feed) | Editorial dated cards in a grid — adjacent pattern, more curatorial than magazine |
| scroll-in | 65381 | https://scroll.in/magazine/ | Art-focused homepage with hero + grid — confirms regional press uses the same convention |

## CSS techniques used

| Technique | Where |
|---|---|
| `Fraunces` variable font axes (`opsz`, `SOFT`, `WONK`) | Masthead, headline, drop-cap — letterpress-quality variation |
| `font-feature-settings: "onum","ss01","tnum"` | Old-style figures on folios, tabular figures on dates, stylistic alt on Roman numerals |
| `font-variant-caps` (implicit via small kicker text-transform) | Kicker treatment |
| **Scroll-driven animations** (`animation-timeline: view()`) | Each leaf opacity-pulses (.82 → 1) + small upward slide on entry (`entry 0% entry 100%`). Crucially the keyframes never drop opacity below .82 — view-timeline animations sit at the `from` state for arbitrary scroll positions, and we never want content to be hidden as a side-effect of a progressive enhancement. (This was caught during verification — first version used `from { opacity: 0 }` which left leaves below the fold invisible.) |
| `@supports (animation-timeline: view())` gate | Without it, leaves are statically visible — not faked |
| `initial-letter` (where supported) | True three-line drop-cap on first body paragraph |
| `float` fallback for drop-cap | `@supports`-gated alternate |
| `text-wrap: balance` | Every headline |
| `text-wrap: pretty` | Every body paragraph |
| Multi-layer `radial-gradient` paper | Warm pink-cream with corner washes |
| `mix-blend-mode: multiply` | Pigment grain over paper |
| Subgrid (implicit via `grid-template-columns: [outer-l] ... [outer-r]`) | Running head, body, folio number all bind to the same column |
| Custom `:focus-visible` rings | Headline links use a press-red underline grow + inset focus box |

## Browser support gate

**Target**: Chrome / Edge / Brave / Antigravity 115+ for scroll-driven leaf reveals; Safari 16.4+ and Firefox 128+ for the rest (full typography, drop-cap via `-webkit-initial-letter` on Safari, drop-cap via float on Firefox).

| Feature | Chrome | Safari | Firefox | Fallback |
|---|---|---|---|---|
| Scroll-driven animations (`animation-timeline: view()`) | 115+ ✓ | not yet | not yet | `@supports`-gated; leaves statically visible without animation — honest, no faked equivalent |
| `initial-letter` | not yet (CR) | 9+ ✓ (`-webkit-initial-letter`) | not yet | CSS float fallback gives a 3.6rem floated capital |
| `Fraunces` variable axes | universal where Fraunces loads | universal | universal | required |
| `font-feature-settings` | universal | universal | universal | required |
| `text-wrap: balance` | 114+ ✓ | 17.4+ ✓ | 121+ ✓ | Headlines wrap normally without it |
| `text-wrap: pretty` | 117+ ✓ | not yet | not yet | Paragraphs wrap normally without it |

## `prefers-reduced-motion`

- The scroll-driven leaf reveal is suppressed (`animation: none`); leaves are statically visible at full opacity from the start.
- The headline link underline-grow on hover/focus is forced to its end state (`background-size: 100% 100%`) — visible immediately rather than animating in.
- All other transitions are static.

The static composition still reads as the template intended: rule-divided leaves, running heads, folios, drop-cap, plate-bars.

## Honest gaps

1. **All copy is illustrative.** Four leaves of placeholder copy in editorial voice. Integrator rewrites; the architecture is the gift.
2. **Story links are `href="#read-N"`** (in-page anchors that go nowhere). Replace with real article URLs.
3. **Subscribe link is `mailto:`.** Replace with the integrator's signup endpoint.
4. **No analytics, no consent banner.** Left clean.
5. **The `plate-bar` press-bed colour bars are illustrative.** They suggest a printed register-mark but are not derived from any image.
6. **Drop-cap floats on Firefox.** The float version has slightly less precise baseline than `initial-letter`. Documented as honest fallback.
7. **No real images.** This template is text-led on purpose — the magazine convention of image-per-card is what it refuses. Integrators who need images per leaf can add `<figure>` blocks below the dek; the column width handles them.

## File size

| | |
|---|---|
| `index.html` | 21.5 KB |
| External | Google Fonts (Fraunces variable + Inter Tight) |
| Images | none |
| JS | none |

Well under the 100 KB ceiling.

## Why this isn't "a Substack-style blog homepage"

A Substack homepage is a vertical feed of card-based posts with thumbnails, a CTA banner above the fold, and recommended-stack panels. This template is a **journal**: every story is a *leaf* with running head, folio number, kicker-headline-byline-dek crown, body, and press-mark; the masthead carries the volume and issue numbers; the back-page is a colophon with editor and composition notes. The four leaves carry different contents (lead essay, letters with rest-of-leaf, dispatch, short notes) but bind to the same column, the same rule architecture, the same `Fraunces`-on-pink type stack. Strip the running heads, folios, plate-bars, drop-cap and the variable-font axes, and you have a Substack feed; with them, you have a folio.
