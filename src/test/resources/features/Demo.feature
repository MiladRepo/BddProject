Feature: Register

  Scenario Outline: Register successfully all details
    Given I have started <browser> browser
    And I am on "C:\Users\Milad Anaee\IdeaProjects\BddProject\src\Register\Register.html"
    When I add all the details
    Then I should be registered

    Examples:
    |browser|
    |Chrome |
    |Edge   |

  Scenario: Register with passwords not matching
    Given I have started Chrome browser
    And I am on "C:\Users\Milad Anaee\IdeaProjects\BddProject\src\Register\Register.html"
    When I add details but not same password
    Then I should get an error message on password

  Scenario: Register without checking terms
    Given I have started Chrome browser
    And I am on "C:\Users\Milad Anaee\IdeaProjects\BddProject\src\Register\Register.html"
    When I add details but dont check terms
    Then I should get an error message on terms

  Scenario: Register without lastname
    Given I have started Chrome browser
    And I am on "C:\Users\Milad Anaee\IdeaProjects\BddProject\src\Register\Register.html"
    When I add details without lastname
    Then I should get an error message on lastname

