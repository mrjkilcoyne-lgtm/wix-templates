# Gaps

Things that didn't get done in the build window, things future agents (or
sovereign, or Antigravity) will need.

## Things that work but are not deep

- **`event-grid` past-date logic** uses `new Date()` — reflects the visitor's
  clock, not the site clock. Fine for now; a server-rendered date would be
  more honest.
- **`longread-journal` RSS** — the README claims "RSS by default" in the
  spec; the template emits an issue cover but the actual `<feed>` XML would
  need to be generated alongside the HTML. Out of scope for the static
  generator as written.
- **`data-room` gate** is presentational. There's no real auth. To make it
  real, Matt would wire the form to Wix Velo or Mailerlite and serve the
  three sections behind that, instead of as anchor sections on the same page.
  The current shape *is* the intent though: tabs as anchor sections, not JS.

## Things deliberately left as placeholders

- Per-template `preview.png` — the spec asked for a placeholder; we did not
  generate PNG screenshots. Matt regenerates these once he has Wix renders.
- `console-card` table data — labelled `PLACEHOLDER` in-document. Fake
  metrics is a sovereign rule violation; the placeholder banner is the
  honest path.

## Things tried that didn't work

- **First `bb gen-all` run failed** because `bb.edn` used `#(...)` reader
  macro. EDN doesn't support that. Fix: rewrote `bb.edn` to use named
  symbols and `(let [args *command-line-args*] ...)`.
- **Forward reference of `gen-manifest!`** in `core.clj` — Clojure analyses
  top-down. Added `(declare gen-manifest!)` above `gen-all!`.
- **`render.clj :issue-cover` had a stray `}`** in the destructuring vector.
  Fixed before first run.

## Things future work could add

- **A 9th template: pricing-only.** Pure pricing-table page with comparison.
  Distinctive from `console-card` (which is dashboard + pricing strip)
  because the structure is *the* table, not a strip.
- **A printable variant of `policy-brief`** that includes a header rule with
  publication metadata.
- **Test runner** — `bb test` that loads each EDN, renders, and asserts:
  inline style under 50KB, no `<base>`, all anchor refs resolve.
- **GHA workflow** for auto-regen on push (file at
  `.github/workflows/gen.yml`). Skipped to keep the first commit small;
  one-line task.

## Honesty notes

- Did NOT install Babashka via system package manager. Downloaded
  `babashka-1.12.197-windows-amd64.zip` directly to
  `C:\Users\mrjki\.local\bin\bb.exe`. Already in Matt's PATH per the
  global-instructions setup.
- Did NOT screenshot the rendered templates. The HTML renders correctly in
  Chrome based on inspection of the markup; full visual QA pass remains.
- Did NOT push a CI workflow. README mentions it; file not created.
