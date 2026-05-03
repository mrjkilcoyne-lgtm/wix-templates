# Broken Window — STATUS

**Status**: built · 19.4 KB · single self-contained HTML file (Google Fonts only). Verified at 1440px and 420px viewports in Chrome 147.
**Reference**: 404 pages from real shipping apps (mojipop, blinkist, mint-mobile, robinhood); the conceit treats the 404 as a hung painting whose window-pane has been physically broken. Cobalt "outside" shows through the cracks; cursor steers the rake light.
**Use case**: HTTP 404 page for any site whose tone allows a moment of considered wit (museums, editorial publications, design studios, software with a personality). Drop-in: replace the wall-label `dd` strings and the recovery copy.

## Distinctive move

Real cracked geometry, not "creative typography". Each digit is an SVG with three named clip-paths that fracture it; one shard of the `0` slowly rotates and falls (`shard-loose`) on a long alternating animation, suggesting the equator of the zero only just gave way. A cobalt rectangle behind every glyph is the world we see through the cracks, with caustic ellipses drifting on `mix-blend-mode: screen`. The whole composition pulses on an 11-second `shudder` keyframe (sub-degree rotation, four steps) — once a cycle the broken frame settles a little further, but never returns to whole.

The cursor steers two registered custom properties (`--light-x`, `--light-y`) that move a radial wall-light across both the body and the painting; the result is that the page has *one* light source and the visitor controls it. There is no other interactive flourish — the page does one strong thing and stops. Wall-label typography under the painting (artist · title · medium · accession) reframes "Page Not Found" as an exhibit rather than an apology.

## References (Lazyweb)

| Company | siteId | pageUrl | What it contributed |
|---|---|---|---|
| mint-mobile | 10035 | https://www.mintmobile.com/us/en/plans | Highest-similarity match (0.74) for "404 broken playful illustration" — confirms the playful-but-restrained tone is the live convention |
| mojipop | 119943 | https://www.mojipop.com/us/en/exhibition.html | Chunky 3D-cut-out 404 numerals with offset two-tone fill (purple body, magenta cap, yellow base) — established that *the numerals themselves* are the design surface, not an illustration beside them |
| blinkist | 750 | https://www.blinkist.com/us/en/content/business/plans | Renaissance portrait full-bleed with overlaid line "Hello? Is it me you're looking for?" — taught me 404 can carry an art-history conceit instead of a cartoon |
| robinhood | 1411 | https://robinhood.com/en-us/support/articles/new-rh-app-experience | Minimal "Page not found" + Go Home button — confirms the recovery action should be one primary, one secondary, no more |
| robinhood-wallet | 18011 | https://robinhood.com/en-us/about/cash-management | Same minimal pattern on dark — proves the dark-mode 404 is a parallel, not the default |
| appatient | 5681 | https://www.modmed.com/us/en/specialties/orthopedics | Playful illustration + primary CTA — adds confirms the ubiquity of the pattern this template explicitly *departs from* |
| daily-wire | 12376 | https://www.dailywire.com/us/en/dwtv | Custom 404 in editorial voice — the closest neighbour to where this template aims |
| hackerrank | 215003 | https://www.hackerrank.com/us/en/access-account | Dark-themed creative 404 with humorous message — confirms developer-tool aesthetic is its own register |
| perplexity | 7247 | https://www.perplexity.ai/us/en/iphone | Minimal "Return home" — the bottom-of-class baseline this template raises |
| scoopz | 17483 | https://thescoopz.com/en-us | Dark 404 with illustration — shows the failure mode (illustration as decoration) |

## CSS techniques used

| Technique | Where |
|---|---|
| `@property` registered properties (`--light-x`, `--light-y`, `--shake`) | `:root`/`body`; animatable cursor-driven rake light |
| SVG `<clipPath>` with `<polygon>` | Three shards per glyph, all clip the same path so the glyph stays continuous when not animated |
| `mix-blend-mode: screen` | Caustic ellipses over cobalt for water-on-glass shimmer |
| `mix-blend-mode: multiply` | Canvas-weave grain over body |
| `radial-gradient` driven by registered property | Wall light moves with cursor |
| Multi-step `shudder` keyframes | Sub-degree rotation, four-step "settling" once per cycle |
| `clip-path: polygon()` | Implicitly via SVG `<clipPath>` (fracture geometry) |
| `color-mix(in oklab)` | Glyph-label `b` blends ink with cobalt — `@supports`-gated |
| `font-variant-caps`, `font-feature-settings` | Wall-label small-caps and old-style figures |
| `text-wrap: balance` | The single italic recovery headline |
| `:focus-visible` rings | Outside-cobalt double ring on outline buttons |

## Browser support gate

**Target**: Chrome / Edge / Brave / Antigravity 100+, Safari 16.4+, Firefox 128+ (full); older browsers degrade gracefully.

| Feature | Chrome | Safari | Firefox | Fallback |
|---|---|---|---|---|
| `@property` | 85+ ✓ | 16.4+ ✓ | 128+ ✓ | Without it, light stays at default 32%/18% — the painting still reads, the cursor just doesn't steer |
| SVG `<clipPath>` | universal | universal | universal | required |
| `mix-blend-mode` | universal | universal | universal | required |
| `radial-gradient` with var | universal | universal | universal | required |
| `color-mix()` | 111+ ✓ | 16.4+ ✓ | 113+ ✓ | `@supports`-gated; ink stays pure ink without it |
| Pointer Events | universal | universal | universal | required for cursor-steered light |

No Anchor Positioning, no scroll-driven animation — this template is universal-Chrome-aged friendly.

## `prefers-reduced-motion`

All animations clamped:
- The `shudder` of the broken window stops.
- The `shard-loose` falling shard freezes in its starting position.
- The `caustic` ellipses freeze (they sit at their starting position).
- The cursor-driven light is suppressed (no pointer-move listener bound).

The static composition still reads as intentional: cobalt-through-cracks, three painted glyphs, wall label, recovery copy.

## Honest gaps

1. **Recovery actions are illustrative.** The "Return to the entrance" link is `href="/"`; the "Search the collection" link is `href="/search"`. Replace with real routes.
2. **No analytics, no consent banner.** Left clean.
3. **The "outside" cobalt is not a real photograph.** It's a flat gradient; integrators who want a painted sky can replace `<rect>` with a `<image>` or change the `<linearGradient>` stops.
4. **Glyph SVGs are hand-drawn paths**, not derived from a font. Replacing the digits requires editing three SVG `<path d="...">` strings.
5. **Single error code only.** A real product needing 500 / 502 / 503 / 401 etc. would extend by swapping the path strings and the wall-label `dd` text.

## File size

| | |
|---|---|
| `index.html` | 19.4 KB |
| External | Google Fonts (Cormorant Garamond + JetBrains Mono) |
| Images | none |
| JS | 18 lines, vanilla, single rAF-throttled handler |

Well under the 100 KB ceiling.

## Why this isn't "another playful 404"

Every reference 404 in the database places an illustration *beside* the numerals or replaces the numerals with a stylised glyph. This template does the opposite: the numerals *are* the illustration, and the illustration is **broken** — clip-pathed into shards with one shard physically drifting away. The cobalt "outside" peeks through the gaps the way blue sky shows through a cracked windscreen. Strip the wall-label apparatus and you still have a broken window, not a Page Not Found message decorated with a cartoon.
