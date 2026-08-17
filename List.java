

public class List {
    public static void main(String[] args) {

        Singly_LinkedList<Integer> list = new Singly_LinkedList<>();  // UserDefined LinkedList...
        
        System.out.println("Size: "+list.size());
        
        list.add(14);
        list.add(11);
        list.add(34);
        list.add(67);
        list.add(101);

        System.out.println("Size: "+list.size());

        System.out.println(list);

        System.out.println(list.get(3));

        list.addFirst(1);
        list.add(10000);
        System.out.println(list);

        System.out.println(list.peek());

        list.update(333, 4);
        System.out.println(list);

        list.add(666, 5);
        System.out.println(list);
        
        list.remove(3);
        System.out.println(list);
        
        list.remove(0);
        System.out.println(list);
    
        System.out.println("Size: "+list.size());
        list.remove(5);
        System.out.println(list);

    }  
}