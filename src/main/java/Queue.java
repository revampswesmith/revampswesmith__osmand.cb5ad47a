import java.util.Iterator;

public class Queue<E> implements Iterable<E>{
    private List<E> data;

    public Queue(){
        data = new List<>();
    }

    public boolean add(E e){
        data.add(e);
        return true;
    }

    public E element(){
        return (E)data.get(0);
    }

    public boolean offer(E e){
        return add(e);
    }

    public E remove() {
        if (data.size() == 0)
            return null;
        E val = (E)data.get(0);
        if(val == null){
            return null;
        }
        data.remove(0);
        return val;
    }

    public boolean contains(E e) {
        return data.contains(e);
    }

    public E poll(){
        return remove();
    }

    public E peek(){
        return (E)data.get(0);
    }

    public boolean isEmpty(){
        return data.size() == 0;
    }

    @Override
    public Iterator<E> iterator() {
        return data.iterator();
    }

    public int size(){
        return data.size();
    }

    public boolean object_equals(Object o1, Object o2) {
        if (o1 == null) return o2 == null;
        if (o2 == null) return o1 == null;
        return o1.equals(o2);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Queue)) return false;
        if (o == this) return true;
        Queue<E> other = (Queue<E>) o;
        return object_equals(data, other.data);
    }
}