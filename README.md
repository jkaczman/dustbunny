<img src="docs/icon.svg" width="96" />

# dustbunny

dustbunny is a completely free and open-source Android app that allows you to easily turn a spare Android phone into a private home security camera.

> **Status:** early-on in development, not available for use. The information below is a mock-up of the goals for the project, and most aren't implemented yet.

## How it works

![](docs/how-it-works.svg)

- Supports motion-detected short video clips. You can also request a video clip to be sent on-demand by clicking on a button. Livestreaming is not supported.
- Uses our completely free public instance (or your self-hosted) [Magic Wormhole](https://magic-wormhole.readthedocs.io/en/latest/) relay to pass end-to-end encrypted clips (using [OpenMLS](https://github.com/openmls/openmls)) between the two phones. Clips are not stored on this relay; rather, after an alert is received, the viewer phone (your personal device) downloads the encrypted clips in real time from the camera phone (using the relay as a transport).
- Motion alerts arrive through [UnifiedPush](https://unifiedpush.org), and are also end-to-end encrypted with OpenMLS.
- The camera phone regularly checks in with the viewer phone; if the camera phone hasn't checked in in a while (e.g., if it's unplugged, stolen, or loses its connection), the viewer phone is made aware via notification and in-app.

## Why dustbunny
- **Minimal, auditable codebase:** strictly under two thousand lines of code across the entire project, excluding dependencies
- **Minimal trust** (see [Supply chain](#supply-chain)):
  - No third-party libraries in the Android code
  - The Rust encryption core, which depends on OpenMLS, is isolated with no permissions, network access, or file access
  - [Reproducible builds](https://reproducible-builds.org) let anyone check that the published app matches the code here byte for byte
- **Secure** (see [Security](#security)): end-to-end encrypted with forward secrecy, post-compromise security, and post-quantum security
- **Written by hand:** every line of code is written and scrutinized by hand (AI strictly forbidden)
- **Open source (app and GrapheneOS combo):** when run on [GrapheneOS](https://grapheneos.org), nearly all of the software on the phone can be inspected, which is very hard to find in a home security camera
- **Free:** nothing to pay for aside from the phone used as a camera!
- **Accessible:** works on very-easy-to-get hardware, and it's very easy to get set up (see [Set up](#set-up))

## Screenshots

<img src="docs/screenshots/1.png" height="400" />

## Security

Clips and alerts are end-to-end encrypted between your two phones using [OpenMLS](https://github.com/openmls/openmls), an existing Rust implementation of the MLS standard ([RFC 9420](https://www.rfc-editor.org/rfc/rfc9420)). dustbunny does not implement its own cryptography.

- **Authentication:** both phones scan a QR code from the other phone (in-person) during pairing, which prevents man-in-the-middle attacks.
- **Forward secrecy:** keys used to encrypt past motion videos are deleted, ensuring that if the phone's current keys are compromised, they can't be used to decrypt previously intercepted traffic. Saved keys are encrypted with a key held in secure hardware, which is regularly replaced so that leftover copies are extremely difficult to recover. On Google Pixels (we recommend the 8a or newer), this uses the dedicated Titan security chip.
- **Post-compromise security**: keys are regularly replaced, so if a key is stolen, the phones can recover confidentiality for future clips once the attacker no longer has access.
- **Post-quantum security:** dustbunny uses a hybrid key exchange (ML-KEM-768 + X25519) and ML-DSA-44 signatures, which protect both past and future traffic from quantum computers.

### Supply chain

- **No third-party Java libraries:** the Android app itself only uses pre-existing libraries already on your Android phone (no third-party dependencies)
- **Sandboxed Rust core:** to perform end-to-end encryption, a third-party library is used (OpenMLS and its dependencies). To mitigate potential supply chain attacks, it runs in an [isolated process](https://developer.android.com/guide/topics/manifest/service-element#isolated) with no permissions, no network access, and no access to the app's files. This means that even if a dependency was compromised (or there was a vulnerability in the Rust code), the attacker would still need to escape Android's sandbox to directly access the network.
     - **Why not Android's built-in cryptography?** Android provides cryptographic primitives (e.g., AES-GCM, ECDH), but it does not provide a public API for a full end-to-end encryption protocol. Trying to design forward secrecy and post-compromise security for asynchronous messages on top of these primitives would be far riskier than using an existing implementation of a published standard.
- **Reproducible builds:** anyone can build the app from this source code and check that it matches the published one. This means that if there was a tampered release, it can be easily detected.

These measures limit the damage a supply chain attack could do, but they don't eliminate the risk. The Rust core still handles unencrypted clips and keys, so, in theory, if there was a compromised dependency, it could weaken the encryption or leak data by hiding it in the encrypted output. To make use of this, a theoretical attacker would also need access to the relay or UnifiedPush server, or a way to break the TLS connections to them (e.g., a vulnerability in Android's built-in TLS library). To send data anywhere else, they would need to escape Android's sandbox.

Also, the use of reproducible builds ensures the app matches the source code, but the dependencies or code may still have vulnerabilities.

### Limitations

- **A compromised viewer phone:**
  - If the viewer phone has malware, it can watch your clips, see your motion alerts, and request new clips.
  - If the viewer phone is stolen while unlocked, the thief can see your motion alerts. They can't open any clips without your fingerprint or PIN.
- **A compromised camera phone:**
  - If the camera phone has malware, it can watch through the camera, send fake motion alerts, or stop real ones from reaching the viewer phone. It can't watch past clips, since those are deleted once downloaded and their keys are erased.
  - If the camera phone is stolen, you lose any clips that weren't downloaded yet, but the thief can't watch them either since their keys are erased right after encrypting.
- **Jamming:** If someone jams the Wi-Fi or cuts the internet, they can stop alerts from the camera phone from reaching the viewer phone (or vice versa). This project utilizes frequent health checks to warn the viewer phone when this happens, but it cannot prevent it.
- **Metadata:** the relay and UnifiedPush server can see your IP address, the timing and size of what is sent. The timing of alerts can reveal when there is movement in your home, and dustbunny does not currently try to hide this. Using a VPN on both phones hides your IP address from these servers.

## Requirements

- **Two Android phones:** one to use as the camera, as well as your personal device (iOS is not supported)
- **A UnifiedPush distributor** such as [Sunup](https://unifiedpush.org/users/distributors/sunup/) for alerts on both the phones.

### Recommended hardware

Any Android phone works. For maximum security, we recommend a Google Pixel running [GrapheneOS](https://grapheneos.org).

If you don't have a spare one, the Pixel 8a is an affordable option that supports ARM memory tagging (a hardware feature that stops many memory-corruption exploits, which is one of the most common ways phones are compromised; GrapheneOS turns it on by default).

## Set up

1. Install dustbunny from F-Droid on both phones.
2. On both phones, choose your UnifiedPush distributor (when prompted)

TODO

## Other projects

[Haven](https://github.com/guardianproject/haven), from the Guardian Project, had similar capabilities, but used Tor instead of Magic Wormhole. It hasn't been maintained since 2022, and doesn't currently work on the latest Android version.

A few newer projects aim to fill the same gap, but the ones I've found are either not end-to-end encrypted or far too large to realistically audit (e.g., one I found had over 12k lines of code, and was very clearly AI written).

## Background

TODO

## Contributing

Issues and pull requests are welcome. Since every line here is written and reviewed by hand, please don't submit AI-generated code.

## Contact

Please contact dustbunnyapp@proton.me with any questions.

## Disclaimers

Some jurisdictions restrict the use of strong encryption. You are responsible for following the laws where you live.

dustbunny is provided as is. It is not a substitute for a professional security system, and comes with no promise of privacy or protection.

## License

[MIT](LICENSE)
