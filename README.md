# dustbunny

dustbunny is a completely free and open-source Android app that allows you to easily turn a spare Android phone into a private home security camera.

> **Status:** early-on in development, not available for use. The information below is a mock-up of the goals for the project

## How it works

![How dustbunny works diagram](docs/how-it-works.svg)

- Supports motion-detected short video clips and live-streaming.
- Uses [Tailscale](https://tailscale.com) to connect the two phones for downloading clips and live-streaming.
- Clips and live video are end-to-end encrypted with [OpenMLS](https://github.com/openmls/openmls) on top of Tailscale's WireGuard encryption. The keys used are exchanged out-of-band (in person) by scanning a QR code to prevent man-in-the-middle attacks.
- Motion alerts arrive through [UnifiedPush](https://unifiedpush.org) even when your phone isn't connected to Tailscale. These are also end-to-end encrypted with OpenMLS.

## Why dustbunny
- **Minimal, auditable codebase:** strictly under two thousand lines of code across the entire project
- **Secure:** uses end-to-end encryption via well-studied standards (MLS, [RFC 9420](https://www.rfc-editor.org/rfc/rfc9420)) with the core written in memory-safe Rust code.
- **Written by hand:** every line of code is written and scrutinized by hand (AI strictly forbidden)
- **Verifiable:** uses reproducible builds, which means that anyone can provably verify that the public app matches the code here byte-for-byte.
- **Free:** nothing to pay for aside from the phone used as a camera! 
- **Accessible:** works on very-easy-to-get hardware, and it's very easy to get set up (see [Set up](#set-up)).

## Screenshots

<img src="docs/screenshots/1.png" height="400" />

## Security

TODO

## Requirements

- **Two Android phones:** one to use as the camera, as well as your personal device (iOS is not supported)
- **A Tailscale account:** free personal plan works!
- **A UnifiedPush distributor** such as [ntfy](https://ntfy.sh) for motion alerts

### Recommended hardware

Any Android phone works. For maximum security, we recommend a Google Pixel running [GrapheneOS](https://grapheneos.org).

If you don't have a spare one, the Pixel 8a is an affordable option that supports ARM memory tagging (a hardware feature that stops many memory-corruption exploits, which is one of the most common ways phones are compromised; GrapheneOS turns it on by default).

## Set up

1. Install dustbunny from F-Droid on both phones.
2. Sign both phones into the same Tailscale account.
3. On your phone, choose your UnifiedPush distributor (when prompted)

TODO

## Other projects

[Haven](https://github.com/guardianproject/haven), from the Guardian Project, had similar capabilities, but used Tor instead of Tailscale. It hasn't been maintained since 2022, and doesn't currently work on the latest Android version.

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
