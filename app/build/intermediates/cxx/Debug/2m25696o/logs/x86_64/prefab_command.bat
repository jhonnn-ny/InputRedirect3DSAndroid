@echo off
"C:\\Program Files\\Android\\Android Studio\\jbr\\bin\\java" ^
  --class-path ^
  "C:\\Users\\vanes\\.gradle\\caches\\modules-2\\files-2.1\\com.google.prefab\\cli\\2.1.0\\aa32fec809c44fa531f01dcfb739b5b3304d3050\\cli-2.1.0-all.jar" ^
  com.google.prefab.cli.AppKt ^
  --build-system ^
  cmake ^
  --platform ^
  android ^
  --abi ^
  x86_64 ^
  --os-version ^
  34 ^
  --stl ^
  c++_static ^
  --ndk-version ^
  27 ^
  --output ^
  "C:\\Users\\vanes\\AppData\\Local\\Temp\\agp-prefab-staging12841986376511217349\\staged-cli-output" ^
  "C:\\Users\\vanes\\.gradle\\caches\\8.13\\transforms\\06c59d5179e98b3d45fed5a81e7ddab4\\transformed\\games-activity-4.0.0\\prefab"
