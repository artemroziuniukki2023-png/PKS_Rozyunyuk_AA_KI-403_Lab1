---
mode: agent
agent: maven-builder
description: Налаштовує Maven, тест BasicAddition (JUnit 5) і скрипти ci.sh / ci.bat (skill maven-test).
---

# Command: create-build

## Передумови
Виконано `create-project` (існують `Main.java` і `MathLib.java`).

## Дії
Виконай skill **maven-test** з параметрами `java_release=17`, `junit_version=5.10.2`.

## Очікувані файли
`pom.xml`, `src/test/java/ua/lpnu/hello/MathLibTest.java`, `ci.sh`, `ci.bat`.

## Перевірка
`bash ci.sh` завершується з кодом 0; існує `target/hello.jar`; у виводі Maven є `BasicAddition` або `Tests run:` без `Failures`.

## При помилці
`mvn` або `java` не знайдено — зупинись із повідомленням `create-build: prerequisites missing`; не вигадуй шляхів до інструментів.
