//linkedStack.java dosyasını düzenleyeceğiz
import java.util.NoSuchElementException;

public class LinkedStack<T> implements SimpleStack<T> {
    private Node<T> topNode;
    private int stackSize;

    // yapıcı metot
    public LinkedStack() {
        this.topNode = null;
        this.stackSize = 0;
    }
    // yeni bir düğüm ekler ve yığının boyutunu artırır
    @Override
    public void push(T item) {
        topNode = new Node<>(item,  topNode);
        stackSize++;
    }
    // yığının en üstündeki düğümü kaldırır ve değerini döndürür
    @Override
    public T pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Yığın Boş!");
        }
        T poppedValue = topNode.value;
        topNode = topNode.next;
        stackSize--;
        return poppedValue;
    }
    // yığının en üstündeki düğümün değerini döndürür, yığını değiştirmez
    @Override
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Yığın Boş!");
        }
        return topNode.value;
    }
    // yığının boş olup olmadığını kontrol eder
    @Override
    public boolean isEmpty() {
        return stackSize == 0;
    }
    // yığının boyutunu döndürür
    @Override
    public int size() {
        return stackSize;
    }
    // yığını boşaltır
    public void clear() {
        topNode = null;
        stackSize = 0;
    }
    // yığının içeriğini string olarak döndürür
    @Override
    public String toString() {
        if (isEmpty()) {
            return "[]";
        }
        String result = "[";
        Node<T> current = topNode;
        while (current != null) {
            result += current.value;
            if (current.next != null) {
                result += ", ";
            }
            current = current.next;
        }
        result += "]";
        return result;
    }
}