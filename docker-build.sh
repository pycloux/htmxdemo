#!/bin/sh
set -eu

cd "$(dirname "$0")"
docker build -t htmxdemo:local .
