package collections;

public class LinkedList {
    static class Node {
        private int value;
        private Node reference;

        public int getValue(){
            return value;
        }
        public void setValue(int value){
            this.value = value;
        }
        public void setReference(Node node){
            reference = node;
        }
        public Node getReference(){
            return reference;
        }

    }
    public static void main(String[] args) {
        Node node1 = new Node();
        node1.setValue(10);
        Node node2 = new Node();
        node2.setValue(10);
        node1.setReference(node2);
    }
}
