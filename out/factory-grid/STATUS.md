# factory-grid — STATUS

**Reference**: Andy Warhol, *Marilyn Diptych* (1962), *Campbell's Soup Cans*
(1962), the Factory, mechanical reproduction, screen-print misregistration.

**Status**: `spec` — vocabulary written, HTML deliberately not built.

## Why this is spec, not built

Warhol's discipline is repetition without disguise. A 4×4 grid of
identical product cards in deliberately different colourways, with halftone
dot patterns and intentionally misregistered colour separation. The
discipline only earns its place when the underlying product range is
*real*. Sixteen fake product cards is colour-swap-Warhol — the very
failure mode this brief was written to repudiate.

Better to spec it richly and build when a real product range exists. The
spec is sufficient: hot-pink / electric-yellow / cyan / mint / coral /
magenta / orange / violet palette, halftone via `radial-gradient` dots in
`mix-blend-mode: multiply`, misregistration via a 2px-offset `::before`
duplicate, hue-rotate per cell, outlined typography via `-webkit-text-stroke`.

See `templates/factory-grid.edn` for the full vocabulary.

## When to build

When a real drop-ship merch / record-label / sticker-shop / political-merch
client commissions this template with a real product range. The repetition
must be of something real, or the joke is on the designer.
