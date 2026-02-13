<p align="center"><img src="src/main/resources/assets/mwmusic/icon.png" alt="Mod icon"></p>

# Missile Wars Music (`mwmusic`)

This is a Fabric client-side cosmetic mod whose purpose is to enhance your Missile Wars gameplay on [CubeKrowd](https://cubekrowd.net/) with music from one or more custom resource packs you provide!

This way you'll no longer have to manually start your music when you want to play Missile Wars and then stop it when you're done, but there's more! You can also add tracks or sound effects to play on any of these events:

- when the game is starting in 10 seconds (to create a buildup, for example);
- when your team wins the match (possibly to celebrate);
- when the game ends but you weren't on the winning team (so either you lost, or you were spectating, or you were in the lobby).

## Making it work :jigsaw:

The tedious part about this mod is that it doesn't magically know by itself the music you want to listen to while playing Missile Wars. Since it can't read your mind, **you have to provide the music** in the form of a resource pack with a specific structure, so there are some steps to it.

Firstly, you have to somehow obtain sound files for the tracks you wish to be played, so either you already have them, or you have to download them in some way. I won't be the one teaching you how to do this and I won't be responsible for how you do it.

Secondly, Minecraft [requires](https://minecraft.wiki/w/Resource_pack#Directory_structure) that sound files be in the [Ogg](https://en.wikipedia.org/wiki/Ogg) [Vorbis](https://en.wikipedia.org/wiki/Vorbis) format, usually recognized by the file extension `.ogg`. If your files have another extension, they're most likely in another format (`.mp3` for [MP3](https://en.wikipedia.org/wiki/MP3), as an example) and you have to convert them to Ogg somehow; this is another task I won't teach you how to do in general, but if you have the [FFmpeg](https://www.ffmpeg.org/) library installed, you can simply run the command `ffmpeg -i "<your file with the non-ogg extension>" -vn "<a different filename>.ogg"`.

Note that Minecraft also requires that the filename be a [valid identifier](https://minecraft.wiki/w/Identifier#Java_Edition), so make sure that the filename before `.ogg` doesn't contain characters like spaces and uppercase letters and rename it if necessary. (I recommend taking only the letters and numbers of the track name and making everything lowercase)

Now that you have all your sound files ready, you have to create the following folder structure for the resource pack:

- `assets`
  - `mwmusic`
    - `lang`
      - `en_us.json`: This [JSON](https://minecraft.wiki/w/JSON) file must contain, for each song in the following `sounds/music` folder, how it will be shown in the music [toast](https://minecraft.wiki/w/Toasts#Description) whenever it starts playing. It consists of a single object (curly braces) whose comma-separated entries are of the form `"mwmusic.music.<song>": "<title>"`, where `<song>` is the filename without the `.ogg` extension of a file in the `sounds/music` folder and `<title>` is what you want to be displayed in the toast; I recommend using the format `Author - Title` or `Resource Pack Name - Title`.
    - `sounds`
      - `music`
        - The sound files you want to be played as _music during the game_
      - (Optional) The other sound files, for the tracks or sound effects you want to be played _on any of the events described in the [introduction](#missile-wars-music-mwmusic)_
    - `sounds.json`: This JSON file must follow Minecraft's [`sounds.json` format](https://minecraft.wiki/w/Sounds.json#Java_Edition) to define the following sound events:
      - `"ingame"` must refer to all the files in the `sounds/music` directory;
      - (Optional) `"start"` must refer to the file(s) in the `sounds` folder among which you would like a random one to be played when the game is starting in 10 seconds;
      - (Optional) `"win"` must refer to the file(s) in the `sounds` folder among which you would like a random one to be played when your team wins the match;
      - (Optional) `"end"` must refer to the file(s) in the `sounds` folder among which you would like a random one to be played when the game ends but you weren't on the winning team.
- `pack.mcmeta`: This JSON file must follow Minecraft's [`pack.mcmeta` format](https://minecraft.wiki/w/Pack.mcmeta#Format); you just need an object with a `"pack"` subobject with a `"description"`, a `"min_format"` and a `"max_format"`.
- (Optional) `pack.png`: An icon for your resource pack.

Finally, you can compress `assets`, `pack.mcmeta` and `pack.png` (not the folder containing them!) into a single zip file and that's your resource pack: you can load it in Minecraft and with this mod you'll have the provided music automatically played when you're in Missile Wars, as if you had a randomized playlist!

If you haven't understood part of this explanation, you can take a look at two example resource packs I've made, [Kevin MacLeod Music for Missile Wars](examples/Kevin%20MacLeod%20Music%20for%20Missile%20Wars.zip) and [Kevin MacLeod Music for Missile Wars EXTRA](examples/Kevin%20MacLeod%20Music%20for%20Missile%20Wars%20EXTRA.zip), and learn from them. I hope they help you in making your own!

Are you wondering how two or more resource packs can work together with this mod? Thanks to Minecraft's sound event system, they're simply merged, so the music (or the sound effect) is chosen from all of the loaded packs. It's as if you combined a few playlists and then randomized the result!

**Legal reminder:** If you want to _share_ with others a resource pack you've created, make sure that by doing so you don't violate any copyrights or licenses of the assets that it contains! For example, the two packs I've provided contain music that is royalty-free, but that requires attribution and has a "No downstream restrictions" requirement, so each one of them includes a CREDITS file with the necessary information and repeats the [CC BY 4.0 license](http://creativecommons.org/licenses/by/4.0/) with a LICENSE file. I won't be responsible for your violations!

## Dependencies :package:

- `fabric-registry-sync-v0` (bundled in the jar, it's a part of [Fabric API](https://modrinth.com/mod/fabric-api) that allows modifying registries while mods are loading, in this case to register the sound events)
  - `fabric-networking-api-v1` (bundled)
  - `fabric-api-base` (bundled)

## TODOs :clipboard:

None. (For now!)
