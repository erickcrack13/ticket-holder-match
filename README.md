# ticket-holder-match

Compares a live capture with one reference photo for the attendee and says pass or fail, with the reason.

Still being filled in. The roadmap below is what I intend to do next.

## Recipes

### 1. Run it

`app/libs/` needs the FaceOnLive aar; it comes from https://github.com/FaceOnLive/Face-Recognition-SDK-Android. Licence: ask FaceOnLive for a key for your machine code, then set `face.license=` in `local.properties`. Import the project in Android Studio. It builds with compileSdk 34 and minSdk 24. Run it on a real arm64 phone. The emulator camera is not good enough for liveness. Pick a reference photo and a live photo; the result shows up under the buttons.

### 2. Change the threshold

Edit `Policy.kt`. The match limit is 0.78 and liveness is 0.50. Move them in small steps and re-test with the same photos each time.

### 3. Adapt it to your own attendee flow

Matches ticket holders to the photo they registered with at the gate. Change the strings and the decision callback; the engine calls stay the same. Gates peak in bursts. Throughput beats perfection, so keep the frame gap low and always have a manual lane.

### 4. Hook it up to something

The decision comes back as plain Kotlin, so wiring it to a door, a server or another screen is a few lines. For a complete verification service with documents, see https://github.com/faceonlive/idv-agent.

## Credit

Uses the FaceOnLive Android SDK for detection, templates, liveness and the on-device gallery. SDK repo: https://github.com/FaceOnLive/Face-Recognition-SDK-Android
