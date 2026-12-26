#!/bin/sh
set -eu

docker run --rm -p 127.0.0.1:8080:8080 htmxdemo:local "$@"
