#!/bin/bash
(cd "$(dirname "$0")/backend" && mvn spring-boot:run) & (cd "$(dirname "$0")/frontend" && npm install && npm start)
