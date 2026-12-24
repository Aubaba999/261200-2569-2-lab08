import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

public class SetComparators {
    /**
     * สร้าง comparator ของ set จาก comparator ของสมาชิก (แนวคิดเดียวกับ shortlex)
     * 1. set ที่เล็กกว่ามาก่อน
     * 2. ถ้าขนาดเท่ากัน เรียงสมาชิกด้วย cmp แล้วเทียบทีละคู่ คู่แรกที่ต่างกันเป็นตัวตัดสิน
     */
    public static <E> Comparator<Set<E>> setComparator(Comparator<E> cmp) {
        return (s1, s2) -> {
            if (s1.size() != s2.size()) {
                return Integer.compare(s1.size(), s2.size());
            }
            // set ไม่มีลำดับ ต้องเรียงก่อน ผลจึงไม่ขึ้นกับลำดับของ iterator
            List<E> a = new ArrayList<>(s1);
            List<E> b = new ArrayList<>(s2);
            a.sort(cmp);
            b.sort(cmp);
            for (int i = 0; i < a.size(); i++) {
                int c = cmp.compare(a.get(i), b.get(i));
                if (c != 0) {
                    return c;
                }
            }
            return 0;
        };
    }
}
