package shomin.algoritm.practice.pr16;

public class Main {
    static void main(String[] args) {
        List myVec = new List();

        myVec.add("пуки как");
        myVec.add("каки пуки");
        System.out.println("элементов: " + myVec.getSize());
        System.out.println("в буфере: " + myVec.getCapacity());
    }
}
