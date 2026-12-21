#!/bin/bash
set -euo pipefail
cd "$(dirname "$0")"
E=${DBEAVER_ECLIPSE:-/Applications/DBeaver.app/Contents/Eclipse}
J=${JAVA_HOME:?Set JAVA_HOME to JDK 25}
B=$(mktemp -d)
trap 'rm -rf "$B"' EXIT
mkdir -p "$B"/{repo,source/plugins,source/features,classes,home}
id=io.github.zuozh11.mist
ver=1.0.1
"$J/bin/javac" -encoding UTF-8 -proc:none -cp "$E/plugins/*" -d "$B/classes" src/*.java
"$J/bin/jar" cfm "$B/source/plugins/${id}_$ver.jar" plugin/META-INF/MANIFEST.MF -C plugin plugin.xml -C plugin css -C "$B/classes" .
"$J/bin/jar" cf "$B/source/features/${id}_$ver.jar" feature.xml
# Run Eclipse provisioning tools only in a disposable runtime.
ditto "$E" "$B/eclipse"
publish(){
  HOME="$B/home" "$B/eclipse/jre/Contents/Home/bin/java" -XstartOnFirstThread -Duser.home="$B/home" \
    -jar "$B"/eclipse/plugins/org.eclipse.equinox.launcher_*.jar -nosplash -install "$B/eclipse" \
    -configuration "$B/eclipse/configuration" -data "$B/ws" -user "$B/home" -nl en \
    -application "org.eclipse.equinox.p2.publisher.$1" -metadataRepository "file:$B/repo" \
    -artifactRepository "file:$B/repo" -compress "${@:2}"
}
publish FeaturesAndBundlesPublisher -source "$B/source" -publishArtifacts
publish CategoryPublisher -categoryQualifier io.github.zuozh11 -categoryDefinition "file:$PWD/category.xml"
mkdir -p dist
out="$PWD/dist/Mist-DBeaver-$ver.zip"
(cd "$B/repo"; /usr/bin/zip -qr "$B/site.zip" .)
mv "$B/site.zip" "$out"
shasum -a 256 "$out"
