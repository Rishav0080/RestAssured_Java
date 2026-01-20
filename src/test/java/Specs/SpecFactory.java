package Specs;

import Auth.TokenManager;
import Config.ConfigReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class SpecFactory {

    public static RequestSpecification requestSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(ConfigReader.get("auth.base.uri"))
                .addHeader("Authorization", "Bearer " + TokenManager.getToken())
                .setContentType(ContentType.JSON)
                .build();
    }
}
