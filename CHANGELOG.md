# Изменения

## 1.0.0
- `hexagonal-architecture-core`: аннотации `@InboundAdapter`, `@OutboundAdapter`, `@InboundPort`, `@OutboundPort`
- `hexagonal-architecture-test`: готовые ArchUnit-правила для проверки гексагональной архитектуры
  - Домен не зависит от фреймворков (Spring, JPA, jOOQ, Kafka и др.)
  - Домен не зависит от адаптеров и application-слоя
  - Application-слой не зависит от адаптеров
  - Inbound-адаптеры не зависят от outbound-адаптеров (и наоборот)
  - `@OutboundPort` применяется только к интерфейсам
  - `@InboundAdapter`/`@OutboundAdapter` не могут находиться в domain-пакете
