package Queue;

import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class DemoQueue {
    static void main(){

        Queue<Integer> q1 = new ArrayBlockingQueue<>(4);
        q1.add(1);
        q1.add(2);
        q1.add(3);
        q1.add(4);
        try{
            q1.add(6);
        } catch(Exception e){
        System.out.println(e);
    }
        System.out.println(q1);


    }
}
