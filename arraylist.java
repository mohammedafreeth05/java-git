// package practise;
import java.util.ArrayList;

public class arraylist {
    public static void main(String[] args) {
         ArrayList<Integer> list=new ArrayList<>();
         ArrayList<Integer> list2=new ArrayList<>();
         System.out.println(list);
         int ele=1;
         for(int i=0;i<5;i++){
            list.add(ele++);
         }
         for(int j=0;j<list.size();j++){
            System.out.print(list.get(j));
         }
         System.out.println();
         for(int k:list){
            System.out.print(k);
         }
         System.out.println();
        //  System.out.println(list);
        System.out.println(list.get(2));
        list.set(1, 8);
        System.out.println(list);
        list.remove(1);
        System.out.println(list);
        list.remove((Integer)4);
        System.out.println(list);
        System.out.println(list.isEmpty());
        for(int k:list){
            list2.add(k);
         }
         System.out.println(list2);
         list.clear();
         System.out.println(list);
         list.addFirst(3);
         System.out.println(list);
    }
   
    
}
