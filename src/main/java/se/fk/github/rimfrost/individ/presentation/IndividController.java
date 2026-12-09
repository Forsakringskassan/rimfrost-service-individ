package se.fk.github.rimfrost.individ.presentation;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.Path;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Pattern;
import se.fk.rimfrost.api.individ.jaxrsspec.controllers.generatedsource.IndividControllerApi;
import se.fk.rimfrost.api.individ.jaxrsspec.controllers.generatedsource.model.Idtyp;
import se.fk.rimfrost.api.individ.jaxrsspec.controllers.generatedsource.model.SokIndividResponse;

@ApplicationScoped
@Path("/individ/sok")
public class IndividController implements IndividControllerApi
{
   private static final Pattern SSN_PATTERN = Pattern.compile("(\\d{8})-?(\\d{4})");

   // Test persons used across the rimfrost repos, mapped to fixed individ ids.
   // Keys are personnummer in the form YYYYMMDD-NNNN.
   private static final Map<String, UUID> INDIVID_IDS = Map.of(
         "19900101-9999", UUID.fromString("303a3559-4ff5-446d-836b-d5a8ed24794a"),
         "19990101-9999", UUID.fromString("2d2726c3-3dee-4ded-8aad-e5fdbddf1c64"),
         "19900101-1234", UUID.fromString("05126f30-0e6f-49d2-a5ec-d0aae148b24e"),
         "19900101-4444", UUID.fromString("b64b6e18-d7c8-4cde-b3a1-e3346b04de8d"),
         "19950101-9999", UUID.fromString("70d09aca-d96f-4719-82b1-e2da8bb22550"),
         "19901010-1234", UUID.fromString("67d46ae5-fe73-4c43-9b9f-eee36a58a6fc"),
         "19990101-1234", UUID.fromString("8e991a3f-ef9c-45fb-a682-fc07fa1d35f9"));

   @Override
   public SokIndividResponse searchIndivid(Idtyp idtyp)
   {
      if (idtyp == null || idtyp.getVarde() == null)
      {
         throw new BadRequestException("Identifierare saknas");
      }

      var matcher = SSN_PATTERN.matcher(idtyp.getVarde());
      if (!matcher.matches())
      {
         throw new BadRequestException("Felaktig identifierare");
      }

      var id = INDIVID_IDS.get(matcher.group(1) + "-" + matcher.group(2));
      if (id == null)
      {
         throw new NotFoundException("Individ hittades inte");
      }

      SokIndividResponse response = new SokIndividResponse();
      response.setId(id);
      return response;
   }
}
