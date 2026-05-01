# Wix Template Library

A small, opinionated library of **structurally distinct** HTML templates that
drop into a Wix HTML embed. Generated from EDN data via a Babashka (Clojure)
pipeline.

The point: eight templates, eight different shapes. Not eight palettes of one
template.

## Quick start

```bash
# install babashka (once)
# https://github.com/babashka/babashka#installation

cd gen
bb gen-all          # render every template under templates/ into out/
bb gen-one --slug manifesto-spread
bb manifest         # refresh MANIFEST.md
bb preview          # serve out/ on http://localhost:8765
bb clean            # wipe out/
```

The generator emits **self-contained HTML** with an inline `<style>` block.
Drop it into Wix → Add → Embed → HTML iframe → Code mode. No build step on
the Wix side. No external runtime.

## Layout

```
wix-templates/
├── gen/                       # the generator
│   ├── bb.edn                 # bb tasks
│   ├── deps.edn               # deps (none yet, src-only)
│   └── src/tardai/
│       ├── core.clj           # entry: gen-all!, gen-one!, gen-manifest!
│       ├── grammar.clj        # EDN loader + minimal validation
│       ├── render.clj         # multimethod renderer (one defmethod per section type)
│       ├── tokens.clj         # tiny CSS helpers — *no* shared design system
│       └── types.clj          # docstring describing the grammar
├── templates/                 # one EDN per template; human-edited
│   ├── manifesto-spread.edn
│   ├── landing-protocol.edn
│   ├── data-room.edn
│   ├── event-grid.edn
│   ├── portfolio-shelf.edn
│   ├── longread-journal.edn
│   ├── policy-brief.edn
│   └── console-card.edn
├── out/                       # generated HTML (committed for convenience)
├── _meta/
│   ├── COORDINATION.md        # the standing rules; sovereign-ratified
│   ├── STATUS.md              # honesty pass: built / spec / scaffold
│   └── gaps.md                # what's missing, what didn't work
└── MANIFEST.md                # auto-generated catalogue
```

## Why Babashka?

Sovereign ratified the language pick. Reasoning:

- structural variation across N templates is a **data-shape problem**;
  Clojure with EDN is good at structural variation
- Babashka has fast startup, no JVM warmup, runs as a script
- output is plain HTML/CSS/JS that Wix accepts; the generator language is
  invisible to the end user

## The hard rule

> Structural variation is the test. If two templates can be made identical by
> swapping fonts and colours, they are the same template.

This lives in `_meta/COORDINATION.md` and is the first thing the manifest
reminds you of. See `STATUS.md` for the honesty pass.

## CI

Optional GitHub Actions workflow at `.github/workflows/gen.yml` runs
`bb gen-all` on push and commits regenerated `out/`.
