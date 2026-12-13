# John Tunnel demo

This repository builds a demo Android APK with a configurable server-host field.
The VPN engine is intentionally not included: the connection control is disabled,
and this app does not open a VPN tunnel or send data to the displayed host.

The debug APK is built by the `Build demo APK` GitHub Actions workflow and is
available as the `john-tunnel-demo-apk` workflow artifact.
