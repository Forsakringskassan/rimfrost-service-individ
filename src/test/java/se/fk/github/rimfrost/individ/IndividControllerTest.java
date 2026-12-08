package se.fk.github.rimfrost.individ;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

@QuarkusTest
class IndividControllerTest
{
   private static final String TYP_ID = "4c34906c-03d9-425f-9a1a-062ef6eb88c7";

   @Test
   void testSokIndivid()
   {
      given()
            .contentType(ContentType.JSON)
            .body("""
                  {"typId": "%s", "varde": "19900101-1234"}
                  """.formatted(TYP_ID))
            .when().post("/individ/sok")
            .then()
            .statusCode(200)
            .body("id", equalTo("8d1aee11-1b02-4655-bad9-3891073bb40b"));
   }

   @Test
   void testSokIndividWithoutDash()
   {
      given()
            .contentType(ContentType.JSON)
            .body("""
                  {"typId": "%s", "varde": "199001019999"}
                  """.formatted(TYP_ID))
            .when().post("/individ/sok")
            .then()
            .statusCode(200)
            .body("id", equalTo("8d1aee11-1b02-4655-bad9-3891073bb40b"));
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
