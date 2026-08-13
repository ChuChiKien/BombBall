@echo off
cd /d "%~dp0"
java --module-path "out/production/BombIT" --patch-module BombIT=res -m BombIT/main.FrameScreen
