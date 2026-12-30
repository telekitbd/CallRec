#!/bin/sh
# Run inside Termux, from this folder: sh make.sh
set -e
cd "$(dirname "$0")"
command -v d8 >/dev/null || pkg install -y d8
command -v zip >/dev/null || pkg install -y zip
d8 --min-api 33 --output module/recorder.jar classes.jar
rm -f ../CallRec-Root-v0.1.zip
(cd module && zip -r ../../CallRec-Root-v0.1.zip module.prop service.sh recorder.jar)
cp ../CallRec-Root-v0.1.zip /sdcard/Download/
echo "Done: Download/CallRec-Root-v0.1.zip"
