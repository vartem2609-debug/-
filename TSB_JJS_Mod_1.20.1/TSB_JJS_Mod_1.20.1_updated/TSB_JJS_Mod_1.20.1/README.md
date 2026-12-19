# TSB x JJS Combat — Minecraft Forge 1.20.1

Standalone Java 17 / Forge 47.4.0 project.

## Implemented systems in this project snapshot
- Forge 1.20.1 project structure and Java 17 toolchain.
- Client/server combat channel with server-authoritative hit resolution.
- Four-hit M1 combo and ender knockback.
- Dedicated server-validated Uppercut (Z) and Downslam (X) attacks with launch/slam control, hit effects, and a shared special-move rate limit.
- Four server-side ability slots with per-player cooldown storage.
- Data-driven fighter registry, separate TSB and JJS labels, descriptions, passives, four base move names and four awakening move names.
- TSB roster entries: 10 public fighters, Monster Form, Undying Hero, Sorcerer and KJ.
- JJS roster entries: regular, base-only, early-access and special character entries listed in the December 2026 community roster.
- Character selection screen on V; selection is sent to the server.
- Awakening activation request on G; server checks the meter.
- GitHub Actions workflow for building and uploading the JAR artifact.

## Controls
- R: M1 combo
- Z: Uppercut
- X: Downslam
- 1–4: abilities
- V: character selection
- G: awakening (requires full meter)

## Build
Use JDK 17 and Gradle 8.8:
`gradle build --no-daemon`

GitHub: upload all repository contents, open Actions, run **Build Minecraft Mod**, then download the `tsb-jjs-mod` artifact.

## Important scope disclosure
Roster names and move labels are catalogued for selection and future implementation. The current snapshot does not yet contain a distinct authored 3D model, texture set, custom animation set, sound set, or bespoke fully implemented moveset for every roster entry. Some combat actions still share a generic gameplay implementation. Uppercut and Downslam are now implemented as distinct server-side special attacks, but they are not yet character-specific variants. Awakening meter gain and full awakened move switching are not yet fully integrated. The mod must not be described as a complete 1:1 port until these systems are implemented and tested. Only original or properly licensed assets should be added.


## Reference notes
The TSB move-name catalog was cross-checked against a community roster guide checked in November 2026:
https://gamingroute.com/the-strongest-battlegrounds-characters/

The JJS character categories and roster were cross-checked against the community character index updated December 16, 2026:
https://jujutsushenaniganswiki.com/wiki/characters/

These are fan-maintained sources, not official game data. Move names can change with updates.

JJS move labels cross-checked against the community character index and controls page:
https://jujutsushenaniganswiki.com/wiki/characters/
https://jjswiki.com/wiki/controls-mechanics/

Roster metadata now distinguishes characters with a full four-slot awakening kit from base-only/special entries. The selection screen labels those categories separately rather than presenting a duplicate awakening kit as a full transformation.
