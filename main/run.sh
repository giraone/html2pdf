#!/bin/bash

java -Xms256M -Xmx256M -jar target/html2pdf-main.jar "$@"
