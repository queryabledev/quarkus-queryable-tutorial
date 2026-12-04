package dev.queryable.tutorial.service.rs;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.core.Response;

import dev.queryable.tutorial.model.Developer;
import io.quarkiverse.queryable.runtime.QRs;
import io.quarkiverse.queryable.runtime.QueryableContext;
import io.quarkiverse.queryable.runtime.QueryableResource;

@ApplicationScoped
@QRs("/api/developers")
public class DeveloperResource implements QueryableResource<Developer, String> {

    @Override
    public Response create(Developer developer, QueryableContext<Developer, String> context) {
        if (developer.name != null) {
            developer.name = developer.name.trim();
        }
        return Response.fromResponse(context.proceed())
                .header("X-Queryable-Example", "custom-create")
                .build();
    }
}
