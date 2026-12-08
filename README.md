# CropReplant

CropReplant allows players to right-click mature crops to harvest their natural drops and automatically replant them.

## Features

- Supports wheat, carrots, potatoes, beetroots, nether wart, and cocoa beans.
- Respects Fortune enchantments on the held item and protection plugins via `BlockBreakEvent`.
- Consumes 1 matching seed or crop from the drops to replant, canceling cleanly if none dropped.
- Configurable hoe requirement, auto-pickup to inventory, replant sound, and disabled worlds.
- Per-player toggle command and live configuration reload.

## Commands and Permissions

| Command | Description | Permission | Default |
| --- | --- | --- | --- |
| `/cropreplant toggle` | Toggle right-click replanting for yourself | `cropreplant.use` | `true` |
| `/cropreplant reload` | Reload `config.yml` | `cropreplant.admin` | `op` |

Alias: `/cr`

## Configuration

```yaml
# CropReplant configuration
require-hoe: false
auto-pickup: false
play-sound: true
disabled-worlds: []
```

## Requirements

- Paper or Purpur 1.21+
- Java 21+

## Support

If this plugin is useful to your server, you can donate via Bitcoin:
`bc1qs80pt6h38dfefuq058tmclzxmm9fmlzqqzmyqy`
