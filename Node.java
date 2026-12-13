//şimdi node.java dosyasını düzenleyeceğiz
public class Node<T> {
    T value; // düğümün değeri
    Node<T> next; // bir sonraki düğüme referans
    public Node(T value) {
        this.value = value;
        this.next = null;
    }
    public Node(T value, Node<T> next) {
        this.value = value;
        this.next = next;
    }
}