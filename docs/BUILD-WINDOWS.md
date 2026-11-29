# First Windows build

Install JDK 25 and a Gradle version compatible with the selected Loom plugin. The existing dependency coordinates are provisional and have not been resolved against remote Maven repositories. No wrapper binary is present yet.

From PowerShell:

```powershell
git clone -b develop https://github.com/zzong-mee/Guerilla-vs-TaCZ.git
cd Guerilla-vs-TaCZ
java -version
gradle --version
powershell -ExecutionPolicy Bypass -File scripts/build.ps1 -TaczJar "C:\path\to\TACZ.jar"
```

The script copies the local TaCZ JAR into ignored libs/, builds, and saves build-output.log. Send the log if compilation fails. Do not upload the TaCZ binary. Once dependencies resolve, generate and commit the Gradle wrapper using the verified compatible version. A successful compilation is not a client or server runtime test.

Expected output: build/libs/guerilla-vs-tacz-0.1.0-alpha.1.jar.
