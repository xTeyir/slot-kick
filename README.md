# Tuff Utilities

A Meteor Client addon for server pentesting. Provides the `.testpacket` command which allows sending arbitrary serverbound packets with custom data.


## Usage

```
.testpacket <packet_name>           - show usage for a specific packet
.testpacket <packet_name> <args...> - send a packet with given arguments
```

Example: kick yourself via invalid slot:
```
.testpacket select_slot 99
```

## Building

```bash
./gradlew build
```

## License

CC0
