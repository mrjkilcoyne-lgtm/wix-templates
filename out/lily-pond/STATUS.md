# lily-pond — STATUS

**Reference**: Claude Monet, *Water Lilies grands décorations* (1914–26),
Giverny series, Impressionist atmospheric studies.

**Status**: `spec` — vocabulary written, HTML deliberately not built.

## Why this is spec, not built

The Monet vocabulary is *light and time*. Same composition under three
palettes — dawn-violet, midday-emerald, dusk-coral — switching via the
View Transitions API in a 1200ms cross-fade as the reader chooses the
hour. The View Transitions API still has uneven browser support (Safari
18+ / Chrome 111+, Firefox not yet shipping at time of writing). The
soft-edged Voronoi-style portfolio layout demands authoring discipline
that earns its place over a session of design iteration with the artist
whose work would fill the pond.

Building it on a synthetic dataset of fake portfolio items would
reproduce the original failure mode (skeleton plus colour-swap), so we
spec it richly and build when a real portfolio commissions it.

See `templates/lily-pond.edn` for the full design vocabulary — palette
trios, SVG filter chain for water-surface ripple, atmospheric-layer
construction, time-of-day transition mechanism, brushwork-grain recipe.

## When to build

When a real fine-art photographer / ceramicist / perfumer / wine importer
/ landscape architect commissions this template with a real archive of
work to populate. The next session brings the artist; the EDN is the
brief.
