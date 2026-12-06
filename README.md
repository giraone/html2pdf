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
cd main

mvn -P Playwright clean package
./run.sh Playwright simple 10
./run.sh Playwright hamlet 10

mvn -P FlyingSaucer clean package
./run.sh FlyingSaucer simple 10
./run.sh FlyingSaucer hamlet 10
```

## Performance

| Solution     | Test   | Pages | Time (ms) | PDF Version |
|:-------------|:-------|------:|----------:|------------:|
| Playwright   | simple |     1 |      1035 |         1.4 |
| FlyingSaucer | simple |     1 |        87 |         2.0 |
| Playwright   | hamlet |   123 |      1000 |         1.4 |
| FlyingSaucer | hamlet |   110 |      1609 |         2.0 |
