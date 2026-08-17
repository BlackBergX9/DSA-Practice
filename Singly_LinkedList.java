import java.util.ArrayList;
import java.util.List;

class Singly_LinkedList<T> 
{

    private static class Node<T> {

        T data;
        Node<T> next;

        Node(T data) {
            
            this.data = data;
            this.next = null;
        }

        @Override
        public String toString() {
            return ""+data;
        }
    }
    // -----------

    Node<T> head = null;

    public void add(T data) {

        Node<T> newNode = new Node<T>(data);

        Node<T> current = head;

        if (head == null)
        {
            head = newNode;
        }
        else 
        {
            while (current.next != null) 
            {
                current = current.next;
            }
            current.next = newNode;
        }

    }

    
    public void add(T data, int index)
    {
        if (head != null && isIndexValid(index) )
        {
            Node<T> newNode = new Node<T>(data);
    
            if(index == 0)
            {
                Node<T> temp = head;
                head = newNode;
                head.next = temp;
            }
            else
            {
                Node<T> currNode = head; 
                
                int j = 0;
                while (j<index-1) {
                    
                    currNode = currNode.next;
                    j++;
                    
                }
                
                Node<T> indexedNode = currNode.next;

                currNode.next = newNode;
                newNode.next = indexedNode;
            }
        }
        else
        {
            // head = newNode;
            throw new NullPointerException("List is Empty");
        }
    }
 

    public void addFirst(T data) {
    
        Node<T> newNode = new Node<T>(data);
    
        // Node<T> temp = head;
        // head = newNode;
        // head.next = temp;

        newNode.next = head;
        head = newNode;
    }
    
/*  public void addLast(T data) {
        add(data);   
    } */
    

    public void update(T data, int index)
    {
        if (head != null && isIndexValid(index))
        {
            Node<T> current = head;

            int j = 0;
            while(j<index)
            {
                current = current.next;
                j++;
            }

            current.data = data;
        }
        else
        {
            // head = newNode;
            throw new NullPointerException("List is Empty");
        }
    }


    public String peek() {
        return head.toString();
    }

    
    public T get(int index) {
        
        Node<T> currNode = head;

        int j = 0;
        while (j<index) {
            currNode = currNode.next;
            j++;
        }

        return currNode.data;
    }


    public void remove(int index) {
        
        if (isIndexValid(index)) {
            if(index == 0) head = head.next;
            else
            {
                Node<T> prevNode = head; 
                
                int j = 0;
                while (j<index-1) {
                    
                    prevNode = prevNode.next;
                    j++;   
                }
                prevNode.next = prevNode.next.next;
            }
        }
    }
    

    public int size() {
        
        int size = 0;
        
        if(head == null)
        {
            return size;
        }
            
        Node<T> current = head;
        size++;

        while (current.next != null) {

            current = current.next;
            size++;
        }

        return size;
    }

   /*  public List<T> sorted()  // Not Possible.. because of Generics.
    {
        List<T> arr = toArrayList();

        for(int i = 1 ; i<arr.size() ; i++)
        {
            T key = arr.get(i);

            int j = i-1;

            while (j>=0 && key<arr.get(j)) {
                
            }
        }
        return null;   
    }

 */
    

    public List<T> toArrayList()
    {
        Node<T> count = head;

        List<T> arr = new ArrayList<>();    // TODO: Make UserDefined List.

        while (count != null) {

            arr.add(count.data);
            count = count.next;
        }
        
        return arr;
    }


    @Override
    public String toString() {

        

        return toArrayList().toString();
    }
    

    private boolean isIndexValid(int index)
    {
        if(index<size())
        {
            
            return true;
        }
        
        throw new IndexOutOfBoundsException(index);
        // return false;


    }

}
