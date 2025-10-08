package arraylist;

import java.util.HashSet;

public class HashSetEmeliyyati {


    public static void main(String[] args) {

        HashSet<String> telebeler = new HashSet<>();

        telebeler.add("Elvin");
        telebeler.add("Aynur");
        telebeler.add("Samir");
        telebeler.add("Elvin");
        telebeler.add("Leyla");

        System.out.println(telebeler);
        System.out.println("HashSet unik oldugu ucun ve Hashsetde ardicilliq olmadigi ucun netice bele oldu");


    }


}
