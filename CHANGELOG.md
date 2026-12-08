# Changelog

## [0.1.2](https://github.com/pcvolkmer/dnpm-to-fhir/compare/v0.1.1...v0.1.2) (2026-12-07)


### Features

* add genomic study analysis mapping ([#22](https://github.com/pcvolkmer/dnpm-to-fhir/issues/22)) ([dabc1d7](https://github.com/pcvolkmer/dnpm-to-fhir/commit/dabc1d741a23b24cae23330b08627bd130a771e1))
* initial support for genomic study mapping ([#20](https://github.com/pcvolkmer/dnpm-to-fhir/issues/20)) ([529e7d9](https://github.com/pcvolkmer/dnpm-to-fhir/commit/529e7d9110f36d138a760f38ece3a6d21d9f361d))

## [0.1.1](https://github.com/pcvolkmer/dnpm-to-fhir/compare/v0.1.0...v0.1.1) (2026-11-18)


### Features

* add generic NGS report profile ([#16](https://github.com/pcvolkmer/dnpm-to-fhir/issues/16)) ([af2186b](https://github.com/pcvolkmer/dnpm-to-fhir/commit/af2186b1ccf444c2e5d464ce34cfe0cc1a439b67))
* add mtb-only option to PatientRecordMapper ([#18](https://github.com/pcvolkmer/dnpm-to-fhir/issues/18)) ([165f103](https://github.com/pcvolkmer/dnpm-to-fhir/commit/165f10345cd6b872333e2d50ce536e5c97272aef))

## [0.1.0](https://github.com/pcvolkmer/dnpm-to-fhir/compare/v0.1.0...v0.1.0) (2026-09-10)


### Features

* add ATC code filter to MappingApplication ([e9666c7](https://github.com/pcvolkmer/dnpm-to-fhir/commit/e9666c7492b38c07b86cd763d0572b686a78d19e))
* add CNV mapping ([#204](https://github.com/pcvolkmer/dnpm-to-fhir/issues/204)) ([8d3382b](https://github.com/pcvolkmer/dnpm-to-fhir/commit/8d3382ba03002bccf2932461bcfc8cbed645c988))
* add DnaFusionMapper ([#2](https://github.com/pcvolkmer/dnpm-to-fhir/issues/2)) ([9a2d03a](https://github.com/pcvolkmer/dnpm-to-fhir/commit/9a2d03a5f4b9895b1afc53c487a420b371be7855))
* add filter for ATC codes ([#9](https://github.com/pcvolkmer/dnpm-to-fhir/issues/9)) ([0d84f41](https://github.com/pcvolkmer/dnpm-to-fhir/commit/0d84f414e179a284d417878654950271d81e6086))
* Add IhcMapper and MolekularPathologieBefundMapper ([#5](https://github.com/pcvolkmer/dnpm-to-fhir/issues/5)) ([804b818](https://github.com/pcvolkmer/dnpm-to-fhir/commit/804b81878d5f3a47022a42804e2193f036ad578a))
* add reference builders ([#7](https://github.com/pcvolkmer/dnpm-to-fhir/issues/7)) ([ccba13e](https://github.com/pcvolkmer/dnpm-to-fhir/commit/ccba13ead43a375f3010bd1492d8babd935b5642))
* add RnaFusionMapper ([#1](https://github.com/pcvolkmer/dnpm-to-fhir/issues/1)) ([0c37d97](https://github.com/pcvolkmer/dnpm-to-fhir/commit/0c37d970393cfd296ad3312d2567300143ac930d))
* **dnpm-to-fhir:** add onco TNM ([#219](https://github.com/pcvolkmer/dnpm-to-fhir/issues/219)) ([5137fb8](https://github.com/pcvolkmer/dnpm-to-fhir/commit/5137fb8d28c1f86c01f8682eddc4df81cd77a67b))
* **dnpm-to-fhir:** check for possible null values ([fd38d59](https://github.com/pcvolkmer/dnpm-to-fhir/commit/fd38d59712a021f9659383e3ddfd157b1b01c3d4))
* example for simpla variants mapping ([#203](https://github.com/pcvolkmer/dnpm-to-fhir/issues/203)) ([09d9c3c](https://github.com/pcvolkmer/dnpm-to-fhir/commit/09d9c3c2f60d45807eb70c951c01641ca10e532d))
* extract bundle mapping into PatientRecordMapper ([#6](https://github.com/pcvolkmer/dnpm-to-fhir/issues/6)) ([08e86c5](https://github.com/pcvolkmer/dnpm-to-fhir/commit/08e86c557fdc1a44c762ab6da5852aebe5e58f4f))
* use UTC timezone for MappingApplication ([8671107](https://github.com/pcvolkmer/dnpm-to-fhir/commit/8671107c82a5b92e1f3343fb12c1d775f394450e))


### Bug Fixes

* correct allelic read depth coding ([#3](https://github.com/pcvolkmer/dnpm-to-fhir/issues/3)) ([3628a46](https://github.com/pcvolkmer/dnpm-to-fhir/commit/3628a46660a689651c6e046b783898f9b12c749f))
* correct fusion method coding ([#4](https://github.com/pcvolkmer/dnpm-to-fhir/issues/4)) ([362d080](https://github.com/pcvolkmer/dnpm-to-fhir/commit/362d0801e94de6ab5f18bdb999228a9b12e9e83b))
* possible NPE in level of evidence access ([#8](https://github.com/pcvolkmer/dnpm-to-fhir/issues/8)) ([27fe29d](https://github.com/pcvolkmer/dnpm-to-fhir/commit/27fe29dcb58b7b08951569a67bc39bb7d458715e))
* use correct main class for executable JAR ([807456f](https://github.com/pcvolkmer/dnpm-to-fhir/commit/807456f2b329e9c2cfd3dfe69a569637bd48cd93))
* use other system for HGVS coding ([b3dd3b3](https://github.com/pcvolkmer/dnpm-to-fhir/commit/b3dd3b35cf82de1729d4b7b30b93d541da22e7b7))


### Continuous Integration

* add release configuration ([#11](https://github.com/pcvolkmer/dnpm-to-fhir/issues/11)) ([bb0df77](https://github.com/pcvolkmer/dnpm-to-fhir/commit/bb0df77c2bce73856729ff3fd35231457c7257d6))
