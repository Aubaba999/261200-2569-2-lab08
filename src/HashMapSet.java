import java.util.HashMap;      // คลาสเดียวที่ import ได้
import java.util.Set;          // interface import ได้ไม่จำกัด
import java.util.Collection;
import java.util.Iterator;

/**
 * Set ที่เก็บสมาชิกเป็น key ของ HashMap
 * ค่า (value) ไม่ได้ใช้ จึงใส่ Boolean.TRUE ไว้เฉยๆ
 */
public class HashMapSet<E> implements Set<E> {
    private final HashMap<E, Boolean> map;

    public HashMapSet() {
        map = new HashMap<>();
    }

    @Override
    public int size() {
        return map.size();
    }

    @Override
    public boolean isEmpty() {
        return map.isEmpty();
    }

    @Override
    public boolean contains(Object o) {
        return map.containsKey(o);
    }

    /** คืน true ถ้า e ยังไม่อยู่ใน set (set เปลี่ยน) */
    @Override
    public boolean add(E e) {
        return map.put(e, Boolean.TRUE) == null;
    }

    /** คืน true ถ้า o อยู่ใน set และถูกลบออก */
    @Override
    public boolean remove(Object o) {
        return map.remove(o) != null;
    }

    @Override
    public void clear() {
        map.clear();
    }

    @Override
    public Iterator<E> iterator() {
        return map.keySet().iterator();
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        for (Object o : c) {
            if (!contains(o)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean addAll(Collection<? extends E> c) {//Union
        boolean changed = false;
        for (E e : c) {
            if (add(e)) {
                changed = true;
            }
        }
        return changed;
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        boolean changed = false;
        for (Object o : c) {
            if (remove(o)) {
                changed = true;
            }
        }
        return changed;
    }

    /** เก็บไว้เฉพาะสมาชิกที่อยู่ใน c ด้วย (intersection) */
    @Override
    public boolean retainAll(Collection<?> c) {
        boolean changed = false;
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            if (!c.contains(it.next())) {
                it.remove();          // ลบผ่าน iterator จึงไม่เกิด ConcurrentModificationException
                changed = true;
            }
        }
        return changed;
    }

    // ----- lab08 -----

    /**
     * เท่ากันเมื่ออีกฝั่งเป็น Set (ชนิดใดก็ได้) ที่มีสมาชิกเหมือนกัน
     * เช็คกับ Set ไม่ใช่ HashMapSet เพื่อให้เทียบกับ HashSet/TreeSet ได้ทั้งสองทิศทาง
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Set<?> other)) {   // null ก็ตกเงื่อนไขนี้
            return false;
        }
        // ขนาดเท่ากัน และมีสมาชิกของอีกฝั่งครบ แปลว่าสมาชิกเหมือนกันทั้งหมด
        return size() == other.size() && containsAll(other);
    }

    /**
     * ผลรวม hashCode ของสมาชิก (null นับเป็น 0) ตามข้อกำหนดของ interface Set
     * การบวกไม่ขึ้นกับลำดับ set ที่เท่ากันจึงได้ค่าเท่ากันแม้ implement คนละแบบ
     */
    @Override
    public int hashCode() {
        int sum = 0;
        for (E e : this) {
            if (e != null) {
                sum += e.hashCode();
            }
        }
        return sum;
    }

    @Override
    public Object[] toArray() {
        Object[] result = new Object[size()];
        int i = 0;
        for (E e : this) {
            result[i++] = e;
        }
        return result;
    }

    /** ถ้า a เล็กไป keySet จะสร้าง array ใหม่ชนิดเดียวกับ a ให้ */
    @Override
    public <T> T[] toArray(T[] a) {
        return map.keySet().toArray(a);
    }

    @Override
    public String toString() {
        return map.keySet().toString();
    }
}