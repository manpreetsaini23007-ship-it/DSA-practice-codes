// implementation of stack using array
public class stack_implementation{
    int stack[] = new int[5];
    int top = -1;

    void push(int x){
        if(top == 4){
            System.out.println("Stack overflow");
        }else{
            stack[++top] = x;
        }
    }

    void pop(){
        if(top == -1){
            System.out.println("Stack underflow");
        }else{
            top--;
        }
    }

    void display(){
        for(int i = top ; i >= 0 ; i--){
            System.out.println(stack[i]);
        }
    }

    public static void main(String[] args){
        stack_implementation s = new stack_implementation();

        s.push(10);
        s.push(20);
        s.push(30);

        s.pop();
        s.display();
    }
}