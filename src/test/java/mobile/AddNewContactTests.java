package mobile;

import data_providers.ContactDataProvider;
import dto.Contact;
import dto.User;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import screens.*;

import static utils.ContactFactory.*;

import static utils.PropertiesReader.getProperty;

public class AddNewContactTests extends TestBase {
    RegistrationLoginScreen registrationLoginScreen;
    ContactsScreen contactsScreen;
    AddNewContactScreen addNewContactScreen;
    Contact contact;

    @BeforeMethod
    public void setAddNewContactScreen() {
        new SplashScreen(driver).waitForRegistrationScreen();
        registrationLoginScreen = new RegistrationLoginScreen(driver);
        User user = User.builder()
                .username(getProperty("base.properties", "username"))
                .password(getProperty("base.properties", "password"))
                .build();
        registrationLoginScreen.typeForm(user);
        registrationLoginScreen.clickBtnLogin();
        contactsScreen = new ContactsScreen(driver);
        contactsScreen.clickAddContactBtn();
        addNewContactScreen = new AddNewContactScreen(driver);
    }

    @Test
    public void addNewContactPositiveTest() {
        contact = positiveContact();
        addNewContactScreen.typeContactForm(contact);
        addNewContactScreen.clickBtnCreate();
        Assert.assertTrue(contactsScreen.validateWidgetAddContactText
                ("Contact was added!"), "Has widget text Contact was added!");
    }

    @Test
    public void addNewContactEmptyFieldsNegativeTest() {
        addNewContactScreen.clickBtnCreate();
        Assert.assertTrue(new DialogScreen(driver).validateTextAlertTitle("Error"),
                "Alert Title is 'Error'");
    }

    @Test
    public void addNewContactWithDuplicateEmailNegativeTest() {
        SoftAssert softAssert = new SoftAssert();
        contact = positiveContact();
        String email = contact.getEmail();
        addNewContactScreen.typeContactFormWithLogger(contact);
        System.out.println(email);
        addNewContactScreen.clickBtnCreate();
        softAssert.assertTrue(contactsScreen.validateWidgetAddContactText
                ("Contact was added!"), "Has widget text Contact was added!");
        // another contact with same email
        contactsScreen.clickAddContactBtn();
        contact = positiveContact();
        contact.setEmail(email);
        addNewContactScreen.typeContactFormWithLogger(contact);
        System.out.println(email);
        addNewContactScreen.clickBtnCreate();
        softAssert.assertFalse(contactsScreen.validateWidgetAddContactText
                ("Contact was added!"), "Has widget text Contact was added!");
        softAssert.assertAll();
    }

    @Test
    public void addNewContactWithDuplicateNumberNegativeTest() {
        SoftAssert softAssert = new SoftAssert();
        contact = positiveContact();
        String phoneNumber = contact.getPhone();
        addNewContactScreen.typeContactFormWithLogger(contact);
        System.out.println(phoneNumber);
        addNewContactScreen.clickBtnCreate();
        softAssert.assertTrue(contactsScreen.validateWidgetAddContactText
                ("Contact was added!"), "Has widget text Contact was added!");
        // another contact with same phone
        contactsScreen.clickAddContactBtn();
        contact = positiveContact();
        contact.setPhone(phoneNumber);
        addNewContactScreen.typeContactFormWithLogger(contact);
        System.out.println(phoneNumber);
        addNewContactScreen.clickBtnCreate();
        softAssert.assertFalse(contactsScreen.validateWidgetAddContactText
                ("Contact was added!"), "Has widget text Contact was added!");
        softAssert.assertAll();
    }

    @Test
    public void addNewContactEmptyNameNegativeTest() {
        contact = positiveContact();
        contact.setName("");
        addNewContactScreen.typeContactForm(contact);
        addNewContactScreen.clickBtnCreate();
        Assert.assertTrue(new DialogScreen(driver).validateTextAlertMessage("{name=must not be blank}"),
                "Alert message is '{name=must not be blank}'");
    }

    @Test
    public void addNewContactEmptyLastNameNegativeTest() {
        contact = positiveContact();
        contact.setLastName("");
        System.out.println(contact);
        addNewContactScreen.typeContactForm(contact);
        addNewContactScreen.clickBtnCreate();
        Assert.assertTrue(new DialogScreen(driver).validateTextAlertMessage("{lastName=must not be blank}"),
                "Alert message is '{lastName=must not be blank}'");
    }

    @Test
    public void addNewContactEmptyEmailNegativeTest() {
        contact = positiveContact();
        contact.setEmail("");
        addNewContactScreen.typeContactForm(contact);
        addNewContactScreen.clickBtnCreate();
        Assert.assertTrue(new DialogScreen(driver).validateTextAlertMessage("{email=must not be blank}"),
                "Alert message is '{email=must not be blank}'");
    }

    @Test
    public void addNewContactEmptyPhoneNegativeTest() {
        contact = positiveContact();
        contact.setPhone("");
        addNewContactScreen.typeContactForm(contact);
        addNewContactScreen.clickBtnCreate();
        Assert.assertTrue(new DialogScreen(driver).validateTextAlertMessage
                        ("{phone=Phone number must contain only digits! And length min 10, max 15!}"),
                "Alert message is '{phone=Phone number must contain only digits! And length min 10, max 15!}'");
    }

    @Test
    public void addNewContactEmptyAddressNegativeTest() {
        contact = positiveContact();
        contact.setAddress("");
        addNewContactScreen.typeContactForm(contact);
        addNewContactScreen.clickBtnCreate();
        Assert.assertTrue(new DialogScreen(driver).validateTextAlertMessage
                        ("{address=must not be blank}"),
                "Alert message is '{address=must not be blank}'");
    }

    @Test(dataProvider = "dataProviderWrongEmail", dataProviderClass = ContactDataProvider.class)
    public void addNewContactWrongEmailFormatNegativeTest(Contact contact) {
        System.out.println(contact.getEmail());
        addNewContactScreen.typeContactForm(contact);
        addNewContactScreen.clickBtnCreate();
        Assert.assertTrue(new DialogScreen(driver).validateTextAlertMessage
                        ("{email=must be a well-formed email address}"),
                "Alert text is {email=must be a well-formed email address}");
    }
}
