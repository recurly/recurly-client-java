# Changelog

## [6.8.0](https://github.com/recurly/recurly-client-java/tree/6.8.0) (2026-12-09)

[Full Changelog](https://github.com/recurly/recurly-client-java/compare/6.7.0...6.8.0)


**Merged Pull Requests**

- Generated Latest Changes for v2021-02-25 [#349](https://github.com/recurly/recurly-client-java/pull/349) ([recurly-integrations](https://github.com/recurly-integrations))



## [6.7.0](https://github.com/recurly/recurly-client-java/tree/6.7.0) (2026-10-30)

[Full Changelog](https://github.com/recurly/recurly-client-java/compare/6.6.0...6.7.0)


**Merged Pull Requests**

- Generated Latest Changes for v2021-02-25 [#347](https://github.com/recurly/recurly-client-java/pull/347) ([recurly-integrations](https://github.com/recurly-integrations))



## [6.6.0](https://github.com/recurly/recurly-client-java/tree/6.6.0) (2026-10-22)

[Full Changelog](https://github.com/recurly/recurly-client-java/compare/6.5.0...6.6.0)


**Merged Pull Requests**

- Generated Latest Changes for v2021-02-25 [#346](https://github.com/recurly/recurly-client-java/pull/346) ([recurly-integrations](https://github.com/recurly-integrations))
- Generated Latest Changes for v2021-02-25 [#344](https://github.com/recurly/recurly-client-java/pull/344) ([recurly-integrations](https://github.com/recurly-integrations))



## [6.5.0](https://github.com/recurly/recurly-client-java/tree/6.5.0) (2026-10-08)

[Full Changelog](https://github.com/recurly/recurly-client-java/compare/6.4.0...6.5.0)


**Merged Pull Requests**

- Generated Latest Changes for v2021-02-25 [#343](https://github.com/recurly/recurly-client-java/pull/343) ([recurly-integrations](https://github.com/recurly-integrations))
- Generated Latest Changes for v2021-02-25 [#342](https://github.com/recurly/recurly-client-java/pull/342) ([recurly-integrations](https://github.com/recurly-integrations))



## [6.4.0](https://github.com/recurly/recurly-client-java/tree/6.4.0) (2026-09-09)

[Full Changelog](https://github.com/recurly/recurly-client-java/compare/6.3.0...6.4.0)


**Merged Pull Requests**

- Generated Latest Changes for v2021-02-25 [#341](https://github.com/recurly/recurly-client-java/pull/341) ([recurly-integrations](https://github.com/recurly-integrations))



## [6.3.0](https://github.com/recurly/recurly-client-java/tree/6.3.0) (2026-08-11)

[Full Changelog](https://github.com/recurly/recurly-client-java/compare/6.2.0...6.3.0)





## [6.2.0](https://github.com/recurly/recurly-client-java/tree/6.2.0) (2026-07-27)

[Full Changelog](https://github.com/recurly/recurly-client-java/compare/6.1.0...6.2.0)


**Merged Pull Requests**

- Generated Latest Changes for v2021-02-25 [#337](https://github.com/recurly/recurly-client-java/pull/337) ([recurly-integrations](https://github.com/recurly-integrations))
- feat: add support for customer headers / idemptotency key [#335](https://github.com/recurly/recurly-client-java/pull/335) ([cbarton](https://github.com/cbarton))



## [6.1.0](https://github.com/recurly/recurly-client-java/tree/6.1.0) (2026-07-02)

[Full Changelog](https://github.com/recurly/recurly-client-java/compare/6.0.0...6.1.0)


**Merged Pull Requests**

- Generated Latest Changes for v2021-02-25 [#333](https://github.com/recurly/recurly-client-java/pull/333) ([recurly-integrations](https://github.com/recurly-integrations))



## [6.0.0](https://github.com/recurly/recurly-client-java/tree/6.0.0) (2026-06-18)


# Major Version Release

The 6.x major version of the client pairs with the `v2021-02-25` API version. While there are no breaking changes in the API, the client code does include breaking changes.

## Breaking Changes in the Client

- Replace the global `QueryParams` class with a per-operation class of optional parameters that extends `AbstractQueryParams`
- Replace `joda-time` dependency and updated other dependencies

## Additional Changes

- Added overloaded methods for any API operations that include optional parameters. It is no longer necessary to instantiate a `QueryParams` (now per-operation params class) if the request is not leveraging any of the optional parameters.


