# RegionUnstuckReloaded

Paper plugin that teleports players from foreign WorldGuard regions to a safe location outside the region.

## Features

- Movement cancellation during the teleport countdown
- Configurable teleport delay, cooldown and countdown
- Safe-location search outside the region
- Exclusions for regions where unstuck is disabled
- Configurable blocked materials and teleport sound
- Reloadable configuration and command aliases

## Commands

| Command | Description |
| --- | --- |
| `/regionunstuck unstuck` | Teleport out of a foreign WorldGuard region |
| `/stuck` | Alias for `/regionunstuck unstuck` |
| `/regionunstuck reload` | Reload the plugin configuration |
| `/regionunstuck exclude add <world> <region>` | Disable unstuck in a region |
| `/regionunstuck exclude remove <world> <region>` | Enable unstuck in a region |

## Permissions

| Permission | Description |
| --- | --- |
| `regionunstuck.command` | Use `/regionunstuck unstuck` |
| `regionunstuck.reload` | Reload the plugin configuration |
| `regionunstuck.exclude` | Manage excluded regions |
| `regionunstuck.nocooldown` | Bypass the teleport cooldown |
| `regionunstuck.nodelay` | Skip the teleport countdown |
| `regionunstuck.*` | Full access |

## Dependencies

- Paper 1.20+
- WorldGuard 7.x
- WorldEdit 7.x

## Installation

1. Install WorldGuard and WorldEdit.
2. Put `RegionUnstuckReloaded-1.0.2.jar` into `plugins/`.
3. Start the server and edit `plugins/RegionUnstuckReloaded/config.yml`.
4. Use `/regionunstuck reload` after changes.

## Build

`./gradlew build`
