# DLSync Changelog

This project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [3.3.1] - 2026-12-15
### Security
- Upgraded `jackson-dataformat-yaml` from 2.18.2 to 2.21.10 in Gradle and Maven (supersedes Snyk PRs #69, #74, #75, #76, #77, #80)
- Upgraded `snowflake-jdbc` from 3.28.0 to 4.0.2 in Gradle and Maven (supersedes Snyk PR #73)

## [3.3.0] - 2026-09-30
### Added
- Workload Identity Federation (WIF) JDBC auth: pass `token` and `workloadIdentityProvider` through to Snowflake JDBC
- Upgraded `snowflake-jdbc` from 3.25.1 to 3.28.0 (WIF authenticator support)
### Changed
- Updated GitHub Actions to supported versions: `actions/checkout` v7, `actions/setup-java` v6, `softprops/action-gh-release` v3
- Replaced deprecated `gradle/gradle-build-action` with `gradle/actions/setup-gradle` v6

## [3.2.0] - 2026-02-27
### Added
- Added PLAN command for deployment preview (dry-run without database modifications)
- Added support for TAGS object type
- Added support for ROW_ACCESS_POLICIES object type
## [3.1.0] - 2026-02-10
### Added
- Added support for AGENTS object type
- Added support for SEMANTIC_VIEWS object type
- Added support for CORTEX_SEARCH_SERVICES object type
- Added support for NOTEBOOKS object type
### Fixed
- Fixed rollback for undeployed declarative scripts
- Moved SESSION_POLICIES, PASSWORD_POLICIES and AUTHENTICATION_POLICIES from account-level to schema-level objects
- Fixed dependency override failure for unknown scripts not in the current changed scripts

## [3.0.1] - 2026-02-05
### Fixed
- Fixed session context issue when managing account-level objects (databases, schemas). DLSync metadata tables now use fully qualified names to prevent "table does not exist" errors after Snowflake automatically switches session context.
## [3.0.0] - 2026-01-15
### Added
- Added support for account level objects like database, schemas, roles, warehouses etc.
## [2.6.1] - 2026-01-06
### Fixed
- Fixed private key authentication issue with parameter names
## [2.6.0] - 2025-11-24
### Added
- Added support Masking Policy object type
- Fixed log message unsupported object types in create script
## [2.5.0] - 2025-11-06
### Added
- Added support for Dynamic Table object type
## [2.4.4] - 2025-10-27
### Fixed
- Fixed issue in create script with quoted object names 
## [2.4.3] - 2025-10-14
### Fixed
- Fixed dockerfile to build and copy jar file correctly
## [2.4.2] - 2025-09-03
### Updated
- Github action for release
- Updated readme for private key authentication
## [2.4.1] - 2025-08-22
### Fixed
- Fixed issue for encrypted private key files
## [2.4.0] - 2025-08-11
### Added
- Added support for 'PIPE' object type Deployment
- Added support for 'ALERT' object type Deployment
- Added feature toggle to configuration YAML to allow change to error disposition (fail deployment on first deployment tree error or continue after each error to try other items for deployment, logging and collecting all errors in the console.)
- Added support for private key authentication
### Fixed
- Fixed issue with dependency parsing in the form `@some_dependency`

This project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).
## [2.3.0] - 2025-03-31
### Added
- Added support to specify target schemas for creating script from database
- Added unit test for parsing object types

## [2.2.0] - 2025-03-24
### Added
- Added support streamlit object type
- Added github action for release

## [2.1.1] - 2025-03-21
### Fixed
- Fixed null pointer exception when database and schema are missing from script object

## [2.1.0] - 2025-01-28
### Added
- Add support connection properties in config file

## [2.0.0] - 2025-01-21
### Added
- Added antlr for parsing SQL scripts.
- Added test module for unit testing

## [1.5.0] - 2025-01-08
- Initial open source release
