import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.HashMap;
import java.util.Map;

import static Utils.Constants.baseUrl;
import static Utils.Constants.endPoint;


public class ApiAutomation {

    /* Gherkin
    given() ..request specification (body,headers,parameters,auth)
    when () ..request Methods(post,get,put,batch,delete)
    then ()..response
     */

   String baseUrl="https://reqres.in/api/";
    String endPoint="users";
    String headerValue = "reqres-free-v1";
    String loginEndPoint="login";
    String headerKey="x-api-key";

    Map<String,String> headers= new HashMap<>();
    Map<String,Object> queryParameter=new HashMap<>();

    @Test
    public void getListOfUsers()
    {
        headers.put(headerKey,headerValue);
        RestAssured
                .given().headers(headers)
                .when().get() //query parameter //filter
                .then().statusCode(200);// validation

    }
    @Test
    public void getListOfUsers_response()
    {
        headers.put(headerKey,headerValue);
       Response response= RestAssured
               .given()
                .when().get(baseUrl+endPoint+"?page=2") //query parameter //filter
                .then().statusCode(200).extract().response();

     // response.prettyPrint();
        System.out.println(response);
        Assert.assertEquals(response.getStatusCode(),200);


    }

@Test
    public void getListOfUsers_queryParameter()
    {
        headers.put(headerKey,headerValue);
        queryParameter.put("page",2);

        Response response= RestAssured
                .given().headers(headers).queryParams("page","2")
                .when().get(baseUrl+endPoint) //query parameter //filter
                .then().statusCode(200).extract().response();

        // response.prettyPrint();
        System.out.println(response);
        Assert.assertEquals(response.getStatusCode(),200);

    }

    @Test
    public void getSingleUser()
    {
        headers.put(headerKey,headerValue);

        RestAssured
                .given().headers(headers)
                .when().get(baseUrl+endPoint+"/2") //path parameter
               .then().statusCode(200).extract().response().prettyPrint();
    }
    @Test
    public void getSingleUser_pathParameter()
    {
        headers.put(headerKey,headerValue);
        RestAssured
                .given().
                headers(headers).
                pathParam("id",2)
                .when().get(baseUrl+endPoint+"/"+"{id}") //path parameter
                .then().statusCode(200).extract().response().prettyPrint();
    }


    @Test
    public void createUser()
{
    Map<String, String> headers = new HashMap<>();
    headers.put("x-api-key",headerValue);

  RestAssured
          .given().contentType(ContentType.JSON).headers(headers).body("{\n" +
                  "    \"name\": \"morpheus\",\n" +
                  "    \"job\": \"leader\"\n" +
                  "}")
          .when().post(baseUrl+endPoint)
          .then().statusCode(201);
}

    @Test
    public void createUser_01()
    {
        Map<String, String> headers = new HashMap<>();
        headers.put("x-api-key",headerValue);
        Map<String, String> body = new HashMap<>();
        body.put( "name", "morpheus");
        body.put( "job","leader");

        RestAssured
                .given().contentType(ContentType.JSON).headers(headers).body(body)
                .when().post(baseUrl+endPoint)
                .then().statusCode(201);
    }


@Test
public void successLogin()
{

    SoftAssert softAssert =new SoftAssert();
    headers.put(headerKey,headerValue);

Response response=RestAssured
        .given().contentType(ContentType.JSON).headers(headers)
        .body("{\n" +
                "    \"email\": \"eve.holt@reqres.in\",\n" +
                "    \"password\": \"cityslicka\"\n" +
                "}")
        .when().post(baseUrl+loginEndPoint)
        .then().statusCode(200).extract().response();
response.getBody().prettyPrint();

    JsonPath jsonPath=response.jsonPath();
    String token = jsonPath.get("token");
    System.out.println(token);

    Assert.assertEquals(jsonPath.get("token"),"QpwL5tke4Pnpja7X4");
    softAssert.assertEquals(response.getStatusCode(),200);
    softAssert.assertAll();



}
@Test
 public void deleteUSer()
 {
     headers.put(headerKey,headerValue);

     RestAssured
             .given().headers(headers)
             .when().delete(baseUrl+endPoint+"/2")
             .then().statusCode(204);
 }
}
