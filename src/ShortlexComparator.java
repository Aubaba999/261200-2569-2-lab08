import java.util.Comparator;

/** string ที่สั้นกว่ามาก่อน ถ้ายาวเท่ากันเรียงตามตัวอักษรโดยไม่สนตัวพิมพ์เล็ก/ใหญ่ */
public class ShortlexComparator implements Comparator<String> {
    @Override
    public int compare(String a, String b) {
        if (a.length() != b.length()) {
            return Integer.compare(a.length(), b.length());
        }
        return a.compareToIgnoreCase(b);
    }
}
