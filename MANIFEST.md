# Wix Template Library — Manifest (v2)

_v2: outside the box — painters and nature as design vocabulary._

| # | Slug | Reference | Status | Use case | EDN |
|---|------|-----------|--------|----------|-----|
| I | `composition-vii` | Kandinsky, *Composition VII* (1913) | `built` | Manifesto / argument page where rhythm matters more than scroll | `composition-vii.edn` |
| II | `seagram` | Rothko, *Seagram Murals* (1958–59) | `built` | High-conviction landing where the offer is felt before it's read | `seagram.edn` |
| III | `compound-eye` | Insect compound eyes, beetle iridescence | `built` | Specimen catalogue / scientific instrument / data dashboard | `compound-eye.edn` |
| IV | `pressure-front` | Synoptic meteorology — fronts, isobars | `built` | Process / journey / longread with natural drama | `pressure-front.edn` |
| V | `lily-pond` | Monet, *Water Lilies* (1914–26) | `spec` | Ambient portfolio / archive | `lily-pond.edn` |
| VI | `factory-grid` | Warhol, *Marilyn / Soup Cans* (1962) | `spec` | Repetition catalogue | `factory-grid.edn` |
| VII | `murmuration` | Bird V-formations, plumage iridescence | `built` | Movement / event / flock-arrival page | `murmuration.edn` |

## Status meanings

- `built` — gallery-grade. Ships at full conviction. Each unmistakably its
  reference applied to a website, not "modern web design".
- `spec` — EDN written with full design vocabulary; HTML deliberately not
  built. See per-template `STATUS.md` for the specific reason (browser
  support gate, or the design discipline requires real content to honour).

## Sovereign's standing rule

> Structural variation is the test. Two slugs that can be made identical
> by swapping fonts and colours are one slug. If the answer to "what's
> this template?" is "modern web design" rather than "the Kandinsky one"
> / "the Rothko one" — it doesn't ship.

v2 honours this rule. See `STATUS.md` for the honest assessment.

## Chrome-targeted templates

`murmuration` ships Chrome-native (CSS Anchor Positioning + scroll-driven animations). It carries an `@supports not (anchor-name: --x)` block that serves a calmer, honest fallback to non-Chrome browsers — no faked V — with a small recommendation to use Chrome / Edge / Brave / Antigravity. Matt's stack is Chromium, so this was the right gate; the earlier "wait for Firefox" framing was retired.

## v1 → v2

v1 shipped eight slugs (`manifesto-spread`, `landing-protocol`,
`data-room`, `event-grid`, `portfolio-shelf`, `longread-journal`,
`policy-brief`, `console-card`). All were structurally distinct in DOM
terms but lived in shared web-design vocabulary — which is "one template
in eight palettes" failure mode. v2 replaces them entirely with seven
references drawn from painting and nature; four built, three honestly spec.
