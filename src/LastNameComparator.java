import java.util.Comparator;

//This method is for putting making your own arrangement not at the default arrangement for TreeMap
//Customizing
public class LastNameComparator implements Comparator {

    public int compare(Object o1, Object o2) {
        String fullname_1 = (String) o1;
        String fullname_2 = (String) o2;

        //Extract last names from both full names
        String lastName_1 = lastName(fullname_1);
        String lastName_2 = lastName(fullname_2);
        //Compare last names lexicographically and return the result
        return lastName_1.compareTo(lastName_2);
    }

    //Method to extract the last name from a full name
    private String lastName(String fullName){
        //Find the position of the last space in the full name
        int lastSpaceIndex = fullName.lastIndexOf(' ');
        //if no space is found, return the full name( for single-word names
        if (lastSpaceIndex == -1)
            return fullName;
        //Extract and return the last name (substring after the last space
        return fullName.substring(lastSpaceIndex + 1);
    }
}