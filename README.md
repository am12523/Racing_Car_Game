# Lane Dodger

A small driving game. Steer around traffic that keeps getting faster.

**[Play it in the browser](https://am12523.github.io/Racing_Car_Game/)** · arrow keys on a laptop, hold the left or right side on a phone

[![A few seconds of the game](docs/demo.gif)](https://am12523.github.io/Racing_Car_Game/)

This was my first Java game, made with Processing in an intro course. In December 2026 I fixed the Java version and rewrote the game for the browser so people can play it without installing anything.

## A bug worth writing down

The class version had two copies of the game, because the one split into classes didn't work and the one-file version did. The reason was one line:

```java
public int[] getCarLocation () {
    return this.oppLocation;      // should be carLocation
}
```

The player's car was drawn at the other car's position. It also loaded its pictures in field initialisers, before the sketch had started. Fixing both let me delete the duplicate.

## What the browser version adds

- **Same speed on every screen.** Movement is measured in pixels per second, not per frame, so a 120 Hz display doesn't make the game harder.
- **Real overlap checks.** The old version compared the distance between the pictures' corners with 50 pixels, so cars could visibly touch without a crash.
- **It can always be survived.** Traffic never blocks every lane at once. One test runs a driver that looks 1.5 seconds ahead and checks it lasts a full minute on eight different random seeds.
- Score, best score and restart.

The rules are in `docs/game.js` with no drawing code, which is what makes them testable.

## Run it

```bash
python3 -m http.server -d docs    # then open localhost:8000
node --test test/game.test.mjs    # tests for the rules
mvn compile exec:java             # the desktop Java version
```
