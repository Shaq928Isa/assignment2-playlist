# Assignment 2. Playlist

## 1. What the program does

This program is the core of a simple music app written in Java. It has three classes: `Artist`, `Song` and `Playlist`. An artist never changes after it is created, a song belongs to one artist and counts how many times it was played and liked, and a playlist keeps songs in a fixed order in an array. The same song object can be in several playlists at once, so its plays are shared between them. Every class keeps its fields private and checks its input, so bad values are stored as "unknown" instead of crashing the program.

![Class diagram](docs/classes.png)

## 2. How to compile and run

From the project folder:

```
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

Output of `Main`:

![Main output](docs/screenshots/main.png)

All tests passing:

![Tests](docs/screenshots/tests.png)

## 3. Questions

**Why may `getArtist()` return the object itself, while `getSongs()` must return a new array?**

`Artist` is immutable: all its fields are final and it has no setters, so even if someone gets the real object, they cannot change it. The array inside `Playlist` is different: if `getSongs()` returned the real array, someone outside could put `null` or another song into it and break the playlist without using `add()` or `remove()`. That is why `getSongs()` returns a new array with the same songs.

**Why is the link between Playlist and Song an aggregation?**

A song exists on its own, without any playlist. It can be created before the playlist, removed from it and still be used, and the same song can be in several playlists at the same time. The playlist only groups songs, it does not own them, so this is an aggregation, not a composition.

**One bug I met and how I fixed it**

When I pressed Run in IntelliJ, the project did not compile and the IDE kept showing old errors, even after I fixed the code. I decided to build it from the terminal instead. First I typed `java Main` and got "Could not find or load main class Main", because the compiled classes were not in the project folder but in `out/`. I fixed it by compiling with `javac -d out src/*.java` and running with `java -cp out Main`, where `-cp out` tells Java where to look for the classes. After that, Main and LabTests ran fine.

## 4. AI use

Tool: Claude (Anthropic).
Used for: writing the code of `Artist`, `Song`, `Playlist`, `Main` and `LabTests`, generating the class diagram and a first draft of this README. I went through the code, ran it, and can explain every part of it.

AI code completion in the IDE was turned off.


