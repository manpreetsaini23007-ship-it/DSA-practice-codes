class stack_queue {
    static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
        }
    }

    Node front = null;
    Node rear = null;

    void enqueue(int x){
        Node newNode = new Node(x);

        if(rear == null){
            front = rear = newNode;
        }else{
            rear.next = newNode;
            rear = newNode;
        }
    }

    void dequeue(){
        if(front == null){
            System.out.println("Stack empty");
        }else{
            front = front.next;

            if(front == null){
                rear = null;
            }
        }
    }

    void display(){
        Node temp = front;

        while(temp != null){
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    public static void main(String[] args){
        stack_queue q = new stack_queue();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        q.dequeue();
        q.display();
    }
}
