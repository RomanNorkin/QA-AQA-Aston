package Task_2;

import java.util.ArrayList;
import java.util.HashMap;

public class phonebook {
    private HashMap<String, ArrayList<String>> phoneNumbers;


    public phonebook() {

        this.phoneNumbers = new HashMap<>();

    }


    public void add(String lastName, String number) {

        if (phoneNumbers.containsKey(lastName)) {

            phoneNumbers.get(lastName).add(number);

        } else {

            ArrayList<String> numbers = new ArrayList<>();

            numbers.add(number);

            phoneNumbers.put(lastName, numbers);

        }

    }


    public ArrayList<String> get(String lastName) {

        return phoneNumbers.get(lastName);

    }

}
