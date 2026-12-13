//şimdi simplequeue.java dosyasını düzenleyeceğiz
public interface SimpleQueue<T> {

    void enqueue(T item); // kuyruğa ekleme yapar
    T dequeue(); // kuyruk boşsa NoSuchElementException fırlatır
    T peek(); // kuyruk boşsa NoSuchElementException fırlatır
    boolean isEmpty(); // kuyruk boşmu diye kontrol eder
    int size(); // kuyruğun eleman sayısını döndürür

}