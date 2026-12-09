package se.fk.github.rimfrost.individ;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

@QuarkusTest
class IndividControllerTest
{
   private static final String TYP_ID = "4c34906c-03d9-425f-9a1a-062ef6eb88c7";

   @ParameterizedTest
   @CsvSource(
   {
         "19900101-9999, 303a3559-4ff5-446d-836b-d5a8ed24794a",
         "19990101-9999, 2d2726c3-3dee-4ded-8aad-e5fdbddf1c64",
         "19900101-1234, 05126f30-0e6f-49d2-a5ec-d0aae148b24e",
         "19900101-4444, b64b6e18-d7c8-4cde-b3a1-e3346b04de8d",
         "19950101-9999, 70d09aca-d96f-4719-82b1-e2da8bb22550",
         "19901010-1234, 67d46ae5-fe73-4c43-9b9f-eee36a58a6fc",
         "19990101-1234, 8e991a3f-ef9c-45fb-a682-fc07fa1d35f9",
         "199001019999, 303a3559-4ff5-446d-836b-d5a8ed24794a"
   })
   void testSokIndivid(String varde, String expectedId)
   {
      given()
            .contentType(ContentType.JSON)
            .body("""
                  {"typId": "%s", "varde": "%s"}
                  """.formatted(TYP_ID, varde))
            .when().post("/individ/sok")
            .then()
            .statusCode(200)
            .body("id", equalTo(expectedId));
   }

   @Test
   void testSokIndividNotFound()
   {
      given()
            .contentType(ContentType.JSON)
            .body("""
                  {"typId": "%s", "varde": "20000101-0000"}
                  """.formatted(TYP_ID))
            .when().post("/individ/sok")
            .then()
            .statusCode(404);
   }

   @ParameterizedTest
   @ValueSource(strings =
   {
         "", "abc", "900101-1234", "19900101-12345"
   })
   void testSokIndividWithInvalidVarde(String varde)
   {
      given()
            .contentType(ContentType.JSON)
            .body("""
                  {"typId": "%s", "varde": "%s"}
                  """.formatted(TYP_ID, varde))
            .when().post("/individ/sok")
            .then()
            .statusCode(400);
   }

   @Test
   void testSokIndividWithMissingVarde()
   {
      given()
            .contentType(ContentType.JSON)
            .body("""
                  {"typId": "%s"}
                  """.formatted(TYP_ID))
            .when().post("/individ/sok")
            .then()
            .statusCode(400);
   }
}
