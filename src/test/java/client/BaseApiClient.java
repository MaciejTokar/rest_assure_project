package client;

import io.restassured.http.ContentType;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.specification.RequestSpecification;

import static config.ConfigHelper.getBaseUrlV2;
import static config.ConfigHelper.getBaseUrlV3;

public class BaseApiClient {

//        TODO
//        switch case do baseUri (cos ala UAT/PROD)
    public static RequestSpecification getBaseRequestV2() {
        return new RequestSpecBuilder()
                .setBaseUri(getBaseUrlV2())
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addFilter(new RequestLoggingFilter())
                .addFilter(new ResponseLoggingFilter())
                .build();
    }

    protected static RequestSpecification getBaseRequestV3() {
        return new RequestSpecBuilder()
                .setBaseUri(getBaseUrlV3())
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addFilter(new RequestLoggingFilter())
                .addFilter(new ResponseLoggingFilter())
                .build();
    }
}