public class Queue_ {
    public static void main(String[] args) {
        
        Queue<Integer> queue = new Queue<>();

        System.out.println("Size: "+queue.size());
        queue.add(12);
        queue.add(67);
        queue.add(32);
        queue.add(69);
        queue.add(54);
        System.out.println(queue);
        System.out.println("Size: "+queue.size());

        System.out.println("Contains: "+queue.contains(12));
        System.out.println(queue.peek());

        queue.poll();
        System.out.println(queue);
        System.out.println("Size: "+queue.size());

        System.out.println("Contains: "+queue.contains(12));

        queue.add(101);
        System.out.println(queue);

        queue.clear();
        System.out.println(queue);
        System.out.println("Size: "+queue.size());

     
    }

    public static class Queue<T>
    {
        private static class Node<T>
        {
            T data;
            Node<T> next;

            Node(T data)
            {
                this.data = data;
                this.next = null;
            }

            @Override
            public String toString() {
                
                return ""+data;
            }
        }

        Node<T> front = null;
        Node<T> rear = null;

        public void add(T data) {
            
            Node<T> newNode = new Node<T>(data);

            if(front==null)
            {
                front   = newNode;
                rear    = front;
            }
            else
            {
                rear.next   = newNode;
                rear        = rear.next;
            }

            // return newNode;
        }

        public void enQueue(T data)
        {
            add(data);
        }

        public boolean contains(T data) {
            
            Node<T> current = front;
            while (current != null) {

                if (current.data == data)   return true;

                current = current.next;
            }

            return false;
        }
        
        public synchronized String poll() {
            
            String peek = null;

            
            if(front != null)
            {
                peek    = peek();
                front   = front.next;
            }

            return peek;
        }
        
        public synchronized String deQueue()     
        {
            return poll();
        }
        
        public String peek() {
            
            return front.toString();
        }

        public int size()
        {
            int size = 0;
            
            Node<T> current = front;
            while (current != null) {

                size++;
                current = current.next;

            }

            return size;
        }
        
        public void clear() {

            front   = null;
            rear    = null;
        }

        @Override
        public String toString() {
            
            String str = "";
            Node<T> current = front;
            while (current != null) {
                
                str += current;
                if (current.next != null)   str += ", ";
                
                current = current.next;
            }
            

            return "["+str+"]";
        }
    }
}