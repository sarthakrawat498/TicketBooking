package com.example.apigateway.route;

import org.springframework.cloud.gateway.server.mvc.common.MvcUtils;
import org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions;
import org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions;
import org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.*;

@Configuration
public class InventoryServiceRoutes {
    @Bean
    public RouterFunction<ServerResponse> inventoryRoutes(){
        return GatewayRouterFunctions.route("inventory-service")
                //route 1
                .route(RequestPredicates.path("/api/v1/inventory/venue/{venueId}"),
                        request -> forwardWithPathVariable(request,"venueId",
                                "http://localhost:8081/api/v1/inventory/venue/"))
                //route 2
                .route(RequestPredicates.path("/api/v1/inventory/event/{eventId}"),
                        request -> forwardWithPathVariable(request,"eventId",
                                "http://localhost:8081/api/v1/inventory/event/"))
                .build();
    }
    @Bean
    public RouterFunction<ServerResponse> inventoryServiceApiDocs(){
        return GatewayRouterFunctions.route("inventory-service-api-docs")
                .route(RequestPredicates.path("/docs/inventoryservice/v3/api-docs"),
                        HandlerFunctions.http())
                .before(BeforeFilterFunctions.setPath("/v3/api-docs"))
                .before(BeforeFilterFunctions.uri("http://localhost:8081"))
                .build();
    }

    private static ServerResponse forwardWithPathVariable(ServerRequest request,
                                                          String pathVariable,
                                                          String baseUrl) throws Exception{
            String value = request.pathVariable(pathVariable);
//            String targetUrl = baseUrl + value;
//            return HandlerFunctions.http(targetUrl).handle(request);
            java.net.URI targetUri = java.net.URI.create(baseUrl + value);
            request.attributes().put(
                    MvcUtils.GATEWAY_REQUEST_URL_ATTR,targetUri
            );
            return HandlerFunctions.http().handle(request);
    }
}
