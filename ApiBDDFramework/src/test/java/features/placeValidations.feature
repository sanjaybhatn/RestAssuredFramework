Feature: Validating Place API's

@AddPlace @Regression
  Scenario Outline: Verify if place is being succesffully added using AddPlaceAPI
    Given Add Place Payload with "<Name>" "<Language>" and "<Address>"
    When User Calls "AddPlaceApi" with "post" http request
    Then The API call is sucess with status code 200
    And "status" in response body is "OK"
    And "scope" in response body is "APP"
    And Verify place_Id created maps to "<Name>" using "GetPlaceApi"

    Examples: 
      | Name            | Language  | Address                   |
      | Frontline house | French-IN | 29, side layout, cohen 09 |
      | Bolta Street    | Spanish   | Sea Cross Centre          |
      
@DeletePlace @Regression
  Scenario: Verify if Delete place is being succesffully added using DeletePlaceAPI
    Given DeletePlace Payload
    When User Calls "DeletePlaceApi" with "Post" http request
    Then The API call is sucess with status code 200
    And "status" in response body is "OK"

    