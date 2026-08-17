
public class Stack_ {
    public static void main(String[] args) {
        
        Stack<Integer> numStack = new Stack<>(5);    // UserDefined LinkedList...

        System.out.println("Is Empty: "+numStack.isEmpty());

        numStack.push(12);
        numStack.push(15);

        System.out.println(numStack);
        System.out.println("Is Empty: "+numStack.isEmpty());

        numStack.pop();

        numStack.push(24);
        numStack.push(38);

        System.out.println(numStack.peek());

        System.out.println(numStack);
    }

    private static class Stack<E> {

        private int         size=5; // default 5.

        private Object[]    stack = new Object[size];

        private int         top = -1;


        Stack() { }

        Stack(int size)
        {
            this.size = size;
        }


        
        public void push(E data) {

            top++;
            if (top<size)   stack[top] = data;
            else 
            {
                top--;
                System.out.println("//--------- Stack Overflow ---------//");

            } 
        }

        public Object peek() {
            
            return stack[top];
        }

        public Object pop() {
             
            if (!isEmpty()) {
                Object data = stack[top];

                stack[top] = null;
                top--;
                return data;
            }
            else System.out.println("//--------- Stack Underflow ---------//");

            return null;
        }

        public boolean ifFull()
        {
            if(top == size-1)   return true;

            return false;
        }

        public boolean isEmpty()
        {
            if(top <= -1)       return true;

            return false;
        }

        @Override
        public String toString() {

            String str = "";

            for(int i=0 ; i<size ; i++) {
                
                str += stack[i];

                if(i+1<size)
                {
                    str+=", ";
                }
                
            }

            return "["+str+"]";
        }
    }
}
