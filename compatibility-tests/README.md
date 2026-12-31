# Compatibility tests

Fixtures verifying `pitest-junit5-plugin` 1.2.3 with JUnit 6 and Spring Boot 4
on Maven, JDK 17 and JDK 25.

The GitHub Actions workflow `junit6-compatibility` runs:

- `maven/plain-junit6`: minimal JUnit 6.1.3 + PIT 1.31.1 fixture without Spring
- `maven/spring-boot4`: minimal Spring Boot 4 fixture with `@SpringBootTest`,
  run against Spring Boot 4.0.11 and 4.2.1

Each run uses `verify_pit_report.py` to assert the PIT XML report contains
killed mutations, not just that Maven exited successfully.

## Local run

With JDK 17 or JDK 25 and Maven 3.9+:

```bash
mvn -B -f compatibility-tests/maven/plain-junit6/pom.xml \
  verify org.pitest:pitest-maven:mutationCoverage
python3 compatibility-tests/verify_pit_report.py \
  compatibility-tests/maven/plain-junit6/target/pit-reports/mutations.xml

mvn -B -f compatibility-tests/maven/spring-boot4/pom.xml \
  -Dspring-boot.version=4.2.1 \
  verify org.pitest:pitest-maven:mutationCoverage
python3 compatibility-tests/verify_pit_report.py \
  compatibility-tests/maven/spring-boot4/target/pit-reports/mutations.xml
```

## Gradle compatibility note

For Gradle with Spring's `io.spring.dependency-management`, use
`gradle-pitest-plugin` 1.20.0+ (launcher auto-detection fix from
[#404](https://github.com/szpak/gradle-pitest-plugin/pull/404)). With 1.19.0,
add `testRuntimeOnly 'org.junit.platform:junit-platform-launcher'` explicitly
or set `addJUnitPlatformLauncher = false` and add the launcher manually.
