import java.util.HashMap;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        HashMap<String,Double> map=new HashMap<>();
        map.put("Apple",0.5);
        map.put("Orange",0.75);
        map.put("Coconut",0.80);
        map.put("Banana",0.25);
        System.out.println(map.get("Banana"));
        System.out.println(map.containsValue(0.5));

        System.out.println(map);
        for (String keba:map.keySet()){
            System.out.println(keba + " $" + map.get(keba));
        }


        }
    }