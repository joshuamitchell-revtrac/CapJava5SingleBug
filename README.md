In this version of CAP Java, when running a CqnStatement and calling .single() on it, when there is no matching entity
it throws an unexpected error.

To reproduce, run the project with `mvn spring-boot:run`

Then navigate to `http://localhost:8080/odata/v4/CatalogService/Books`

The handler in `customer.cds_single_bug.handlers.CatalogServiceHandler#selectMissingSingle` will try to select an entity
by id that does not exist and call .single() on it.

The expected result is it should throw an EmptyResultException. It throws a different exception instead
` com.sap.cds.services.utils.ErrorStatusException`

I have included a `shell.nix` file if you wish to install Java and Maven that way, otherwise Java 25, maven 3.9.16 and
node v24 are what I am running it with.
