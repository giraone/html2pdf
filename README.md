# HTML to PDF using different solutions

*Inspired by [Best Java PDF Libraries to Create & Generate PDFs](https://pdfbolt.com/blog/top-java-pdf-generation-libraries)*

## Build

```bash
cd base && \
mvn install && \
cd .. \
cd solution-playwright && \
mvn install && \
cd .. \
cd solution-flyingsaucer && \
mvn install && \
cd .. \
cd solution-pd4ml && \
mvn -P pd4ml install && \
cd .. \

cd main

mvn -P playwright clean package
./run.sh Playwright simple 10
./run.sh Playwright hamlet 10

mvn -P flying-saucer clean package
./run.sh FlyingSaucer simple 10
./run.sh FlyingSaucer hamlet 10

mvn -P pd4ml clean package
./run.sh Pd4ml simple 10
./run.sh Pd4ml hamlet 10
```

## Performance

Environment (1): Lenovo W541 (Intel i7-4910MQ @ 3.9GHz) under Windows 10

| Solution     | Test   | Environment | Pages | Time (ms) | PDF Version |
|:-------------|:-------|------------:|------:|----------:|------------:|
| Playwright   | simple |           1 |     1 |      1035 |         1.4 |
| FlyingSaucer | simple |           1 |     1 |        87 |         2.0 |
| Pd4ml        | simple |           2 |     1 |        94 |         1.5 |
| Playwright   | hamlet |           1 |   123 |      1000 |         1.4 |
| FlyingSaucer | hamlet |           1 |   110 |      1609 |         2.0 |
| Pd4ml        | hamlet |           2 |   121 |      1326 |         1.5 |

Environment (2): Mac Mini M6

| Solution     | Test   | Environment | Pages | Time (ms) | PDF Version |
|:-------------|:-------|------------:|------:|----------:|------------:|
| Playwright   | simple |           2 |     1 |       344 |         1.4 |
| FlyingSaucer | simple |           2 |     1 |        20 |         2.0 |
| Pd4ml        | simple |           2 |     1 |        35 |         1.5 |
| Playwright   | hamlet |           2 |   110 |       398 |         1.4 |
| FlyingSaucer | hamlet |           2 |   132 |       105 |         2.0 |
| Pd4ml        | hamlet |           2 |   121 |       195 |         1.5 |


