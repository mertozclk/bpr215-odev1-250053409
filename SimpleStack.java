//simpleStack.java dosyasını düzenleyeceğiz
public interface SimpleStack<T> {
    void push(T item); // yığına ekleme yapar
    T pop(); // yığın boşsa NoSuchElementException fırlatır
    T peek(); // yığın boşsa NoSuchElementException fırlatır
    boolean isEmpty(); // yığın boşmu diye kontrol eder
    int size(); // yığının eleman sayısını döndürür
}