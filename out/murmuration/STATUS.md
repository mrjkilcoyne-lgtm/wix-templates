# murmuration — STATUS

**Reference**: Birds — V-formation flight, plumage iridescence,
song-as-territory, peacock / kingfisher / kestrel / magpie / hummingbird
palettes, starling murmurations.

**Status**: `spec` — vocabulary written, HTML deliberately not built.

## Why this is spec, not built

The Bird vocabulary leans hard on **CSS Anchor Positioning** (`anchor-name`,
`position-anchor`) so trailing lines of typography can pursue a "lead bird"
at consistent angles, forming a true V. Anchor Positioning is still
uneven across browsers: Chrome 125+ and Safari 26+ ship it; Firefox does
not yet. The fixed-rotation fallback works, but it loses half the design's
argument — the V is no longer reactive to the lead.

Better to spec it richly and build either when Firefox lands anchor
positioning, or when a real event commissions the template (then a JS
anchor polyfill is justified, because there's a real cause to design
around).

See `templates/murmuration.edn` for the full vocabulary — five plumage
palettes, layered-wing parallax via View Timeline scroll-driven
animations, SVG `<animateMotion>` flight paths along bezier curves,
sonogram-glyph section markers, splayed-feather CTA.

## When to build

When a real protest / conservation rally / AGM / dawn-chorus walk
commissions this template, or when Firefox ships anchor positioning. The
flight needs somewhere real to be going.
