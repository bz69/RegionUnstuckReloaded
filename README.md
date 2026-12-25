# RegionUnstuckReloaded

Teleports players who are stuck inside WorldGuard regions to a safe location outside the region.

## Commands
* `/regionunstuck unstuck` — use unstuck
* `/stuck` — alias for unstuck
* `/regionunstuck reload` — reload config
* `/regionunstuck exclude add <world> <region>` — add excluded region
* `/regionunstuck exclude remove <world> <region>` — remove excluded region

## Permissions
* `regionunstuck.command` — use unstuck
* `regionunstuck.reload` — reload config
* `regionunstuck.exclude` — manage excluded regions
* `regionunstuck.nocooldown` — bypass cooldown set after teleport
* `regionunstuck.nodelay` — instant teleport without delay
* `regionunstuck.*` — full access

## Dependencies
* WorldGuard 7.x
* WorldEdit 7.x

## Installation
1. Install WorldGuard and WorldEdit.
2. Put the plugin jar into `plugins/`.
3. Restart the server and edit `config.yml`.
4. Use `/regionunstuck reload` after changes.

## Build
`./gradlew build`
