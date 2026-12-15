---
name: actions-matrix
description: Створює .github/workflows/ci.yml з однією job і матрицею ubuntu / windows / macOS, яка лише викликає ci.sh / ci.bat. Використовуй для налаштування CI.
---

# actions-matrix

## Призначення
Налаштувати GitHub Actions так, щоб збірка й тести виконувались на трьох ОС, а уся логіка складання жила в `ci.sh` / `ci.bat`.

## Коли застосовувати
Команда `create-actions` або відповідний крок `init`.

## Входи
| Параметр | За замовчуванням | Опис |
|---|---|---|
| `branches` | `develop, master` | гілки для `push` і `pull_request` |
| `java_version` | `17` | версія JDK (Temurin) |

## Дії
1. Тригери: `push` і `pull_request` для гілок `develop`, `master`; `permissions: contents: read`.
2. Одна job `build-and-test` з `strategy.matrix.os: [ubuntu-latest, windows-latest, macos-15]`, `fail-fast: false`.
3. Кроки: `actions/checkout`, `actions/setup-java` (Temurin 17), `./ci.sh` (Linux/macOS) або `ci.bat` (Windows), публікація `target/hello.jar` як артефакту.
4. У workflow немає командних рядків збірки й секретів — лише виклики скриптів.

## Виходи (файли)
`.github/workflows/ci.yml`.

## Перевірки
- файл — валідний YAML;
- містить `ubuntu-latest`, `windows-latest`, `macos-NN`, `ci.sh` і `ci.bat`;
- не містить `secrets.`.

## Приклад
Вхід: `branches=develop,master` → вихід: після PR у `develop` у вкладці Actions три job: ubuntu, windows, macos.

## Типові помилки
- Runner `macos-latest` довго стоїть у черзі → зафіксуй конкретну версію (наприклад, `macos-15`).
- Знято з підтримки конкретний образ (`macos-14`) → заміни на актуальний.
