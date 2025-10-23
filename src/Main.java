import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
       ArrayList<String> semanticVersions = new ArrayList<>
               (Arrays.asList("1.0.1", "2.1", "3.1.3", "10.1.101", "11.1", "1.10"));

        VersionSorter versionSorter = new VersionSorter();
        versionSorter.printList(semanticVersions);
        }

}