Feature: Register

  Scenario Outline: Register successfully all details
    Given I have started <browser> browser
    And I am on "C:\Users\Milad Anaee\IdeaProjects\BddProject\src\Register\Register.html"
    When I add all the details <lastname> <password2> <checked>
    Then I should <assert> be registered <reason>

    Examples:
    |browser| lastname | password2 | checked | assert | reason |
    |Chrome | "Hej"    | "123451234" | 1 |  successfully |   no      |
    |Edge   | "Hej"    | "123451234" | 0 | not      |     terms      |
    |Chrome   | "Hej"    | "12345" | 1 |  not      |      password      |
    |Edge   | ""    | "123451234" | 1 |   not      |     lastname         |

