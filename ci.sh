#!/usr/bin/env bash
# Складання та тестування проєкту (Linux / macOS). Викликається з GitHub Actions.
set -euo pipefail
cd "$(dirname "$0")"

mvn -B -ntp verify
java -jar target/hello.jar
