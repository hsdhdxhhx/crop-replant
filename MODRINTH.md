CropReplant lets players right-click mature crops to harvest their natural drops and reset them to age 0 automatically.

## Features

- Works with wheat, carrots, potatoes, beetroots, nether wart, and cocoa beans.
- Respects Fortune on the held item and protection plugins.
- Uses 1 matching seed or crop from the harvested drops so seeds are never duplicated.
- Optional hoe requirement, direct inventory auto-pickup, replant sound, and per-world disable list.
- Includes `/cropreplant toggle` for players and `/cropreplant reload` for administrators.

## Commands and Permissions

| Command | Description | Permission | Default |
| --- | --- | --- | --- |
| `/cropreplant toggle` | Toggle right-click replanting for yourself | `cropreplant.use` | `true` |
| `/cropreplant reload` | Reload `config.yml` | `cropreplant.admin` | `op` |

Alias: `/cr`

## Default config.yml

```yaml
# CropReplant configuration
require-hoe: false
auto-pickup: false
play-sound: true
disabled-worlds: []
```

## Requirements

- Paper / Purpur 1.21+
- Java 21+

## Support

If this plugin is useful to your server, you can donate via Bitcoin:
`bc1qs80pt6h38dfefuq058tmclzxmm9fmlzqqzmyqy`
