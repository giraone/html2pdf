# HTML to PDF using PD4ML

## Build

See https://pd4ml.com/docs/features/using-pd4ml-with-apache-maven.html

Maven `settings.xml`

```
<settings>
  ...
  <profiles>
    <profile>
      <id>pd4ml</id>
      <repositories>
        <repository>
          <id>pd4ml</id>
          <name>PD4ML Repository</name>
          <url>https://pd4ml.tech/maven2/</url>
          <snapshots>
            <enabled>true</enabled>
          </snapshots>
        </repository>
      </repositories>
    </profile>
  </profiles>
  ...
<activeprofiles>
    <activeprofile>pd4ml</activeprofile>
</activeprofiles>
```