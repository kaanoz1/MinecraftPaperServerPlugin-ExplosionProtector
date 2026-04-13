# ExplosionProtector

A plugin implementation for the server that is dedicated to my beloved brother, **KeremPRO**.

ExplosionProtector is a plugin that has the purpose of protect the server worlds by replacing exploded blocks their
place before explosion.

## Config:

- **startDelaySeconds**: Indicates the second that replacing process start after explosion occurs.
- **intervalSeconds**: Indicates the second between two replacement processes.

Config can be changed in YAML file that plugin automatically creates.

## Folder Structure

- **Config and ConfigReader**: [src/main/java/org/prag/mc/plugins/explosionProtector/Config](./src/main/java/org/prag/mc/plugins/explosionProtector/Config)
- **Constants**: [src/main/java/org/prag/mc/plugins/explosionProtector/Constants](./src/main/java/org/prag/mc/plugins/explosionProtector/Constants)
- **Listener**: [src/main/java/org/prag/mc/plugins/explosionProtector/Listeners](./src/main/java/org/prag/mc/plugins/explosionProtector/Listeners)

## License

This project is released under the **MIT License**. The full legal text is available in the [LICENSE](LICENSE) path.