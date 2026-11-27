package data_providers;

import dto.Contact;
import org.testng.annotations.DataProvider;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ContactDataProvider {
    private static final String DATA_DIR = "src/test/resources/test_data/contact/";

    @DataProvider
    public Iterator<Contact> dataProviderWrongEmail() {
        return readContacts("wrong_email.csv").iterator();
    }

    @DataProvider
    public Iterator<Contact> dataProviderWrongPassword() {
        return readContacts("wrong_phone.csv").iterator();
    }

    private List<Contact> readContacts(String fileName) {
        List<Contact> contactList = new ArrayList<>();
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader
                (DATA_DIR + fileName))) {
            String line = bufferedReader.readLine();
            while (line != null) {
                String[] parameters = line.split(",");
                contactList.add(Contact.builder()
                        .name(parameters[0])
                        .lastName(parameters[1])
                        .email(parameters[2])
                        .phone(parameters[3])
                        .address(parameters[4])
                        .description(parameters[5])
                        .build());
                line = bufferedReader.readLine();
            }
            return contactList;
        } catch (IOException e) {
            throw new RuntimeException("Cannot read test data file: " + fileName, e);
        }
    }
}
