# Release

Releases are cut by CI. Nothing is pushed from a workstation, and no release needs a
review approval: the generated pull request is merged by Tide once the repository
checks pass.

`VERSION` in the Makefile always names the version being built. While a patch line is
in flight it carries the alpha suffix (`0.26.3-alpha.2`); it only loses it when a
stable release promotes that line.

## Alpha

Every merge to `main` publishes an alpha of the patch line `main` is on.

| Step | What runs |
|---|---|
| 1 | `alpha-release.yaml` on the merged pull request computes the next version with `hack/next-release-version.sh alpha` |
| 2 | `release.yaml` bumps `VERSION`, regenerates the bundle, builds and pushes the operator and bundle images |
| 3 | the catalog is updated with the rendered CSV and a new alpha entry |
| 4 | a pull request labelled `automated/release` is opened; Tide merges it |
| 5 | `catalog.yaml` builds and pushes the catalog image and creates a prerelease |

Staging follows the `alpha` channel with `Automatic` approval, so it upgrades on its
own. Production follows `stable` with `Manual` approval: the alphas never reach it.

An alpha is discardable. If a later merge supersedes its pull request, the version
simply never appears in the catalog; the images stay in the registry, unreferenced.

## Stable

Two workflows, both `workflow_dispatch` only:

| Workflow | Version | Use |
|---|---|---|
| `new-stable-patch-release` | promotes the alpha line in progress (`0.26.3-alpha.2` → `0.26.3`), or the next patch when `main` is already stable | ship what staging has been running |
| `new-stable-minor-release` | next minor (`0.26.2` → `0.27.0`) | ship a new feature line |

Both accept:

- `version_override` — release an exact `X.Y.Z` instead of the computed one.
- `dry_run` — print the computed version and stop, touching nothing. Use it first when
  you are unsure when a version will be consumed; a released version number cannot be
  reused.

The run is unattended after dispatch: same steps as alpha, except the entry goes to both
the alpha and stable channels, and `catalog.yaml` publishes a final release plus the
`api/vX.Y.Z` module tag.

A stable dispatch supersedes any alpha pull request in flight. An alpha that merges
while a stable release is open is skipped, and the next merge picks it up.

## Recovering a failed run

Every stage is idempotent:

- the release pull request is reopened on re-run; images are pushed again under the same
  tags;
- `catalog.yaml` skips tagging when the GitHub release already exists, and can be
  re-run from the Actions tab with `workflow_dispatch`;
- `catalog-add-entry` refuses to add an entry that is already present.

## Local equivalents

`make prepare-alpha-release` and `make prepare-stable-release` still work for
inspecting the generated files, but they always need an explicit `VERSION` and nothing
publishes on their behalf:

```bash
make prepare-alpha-release VERSION=0.26.3-alpha.1
make bundle-publish VERSION=0.26.3-alpha.1
make catalog-add-bundle-to-alpha VERSION=0.26.3-alpha.1
```

Do not push the result by hand: it bypasses the checks and the catalog image stage.
