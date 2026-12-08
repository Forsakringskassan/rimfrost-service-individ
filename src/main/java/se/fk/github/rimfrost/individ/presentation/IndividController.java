package se.fk.github.rimfrost.individ.presentation;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.Path;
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

      SokIndividResponse response = new SokIndividResponse();
      response.setId(UUID.fromString("8d1aee11-1b02-4655-bad9-3891073bb40b"));
      return response;
   }
}
