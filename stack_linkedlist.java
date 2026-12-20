public class stack_linkedlist {
    static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
        }
    }

    Node top = null;

    void push(int x){
        Node newNode = new Node(x);
        newNode.next = top;
        top = newNode;
    }

    void pop(){
        if(top == null){
            System.out.println("Stack is empty");
        }else{
            top = top.next;
        }
    }

    void display(){
        Node temp = top;

        while(temp != null){
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    public static void main(String [] args){
        stack_implementation s = new stack_implementation();

        s.push(10);
        s.push(20);
        s.push(30);

        s.pop();
        s.display();
    }
}
