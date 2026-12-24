import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Lab08 {
    private static int failed = 0;

    private static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS  " : "FAIL  ") + name);
        if (!ok) {
            failed++;
        }
    }

    @SafeVarargs
    private static <E> Set<E> setOf(E... items) {
        Set<E> s = new HashMapSet<>();
        for (E e : items) {
            s.add(e);
        }
        return s;
    }

    public static void main(String[] args) {
        testEquality();
        testToArray();
        testShortlex();
        testSetComparator();
        System.out.println(failed == 0 ? "All tests passed" : failed + " test(s) failed");
    }

    private static void testEquality() {
        Set<String> mine = setOf("a", "bb", "ccc");
        Set<String> hash = new HashSet<>(List.of("ccc", "a", "bb"));
        Set<String> tree = new TreeSet<>(hash);

        check("mine.equals(HashSet)", mine.equals(hash));
        check("HashSet.equals(mine)", hash.equals(mine));
        check("mine.equals(TreeSet)", mine.equals(tree));
        check("TreeSet.equals(mine)", tree.equals(mine));
        check("reflexive", mine.equals(mine));
        check("insertion order does not matter", mine.equals(setOf("ccc", "bb", "a")));
        check("not equal: different size", !mine.equals(setOf("a", "bb")));
        check("not equal: same size, different element", !mine.equals(setOf("a", "bb", "x")));
        check("not equal: null", !mine.equals(null));
        check("not equal: List", !mine.equals(List.of("a", "bb", "ccc")));
        check("empty sets are equal", setOf().equals(new HashSet<>()));

        check("hashCode same as HashSet", mine.hashCode() == hash.hashCode());
        check("hashCode same as TreeSet", mine.hashCode() == tree.hashCode());

        Set<String> withNull = setOf("a", null);
        Set<String> hashNull = new HashSet<>();
        hashNull.add(null);
        hashNull.add("a");
        check("null element: equals and hashCode",
                withNull.equals(hashNull) && hashNull.equals(withNull)
                        && withNull.hashCode() == hashNull.hashCode());
    }

    private static void testToArray() {
        Set<String> s = setOf("a", "bb", "ccc");
        check("toArray()", s.toArray().length == 3 && s.equals(new HashSet<>(List.of(s.toArray()))));
        String[] small = s.toArray(new String[0]);
        check("toArray(T[]) too small", small.length == 3 && s.equals(new HashSet<>(List.of(small))));
        String[] big = {"x", "x", "x", "x", "x"};
        check("toArray(T[]) large enough", s.toArray(big) == big && big[3] == null);
    }

    private static void testShortlex() {
        List<String> words = new ArrayList<>(List.of("banana", "fig", "Apple", "kiwi", "", "Egg", "grape"));
        Collections.sort(words, new ShortlexComparator());
        System.out.println("shortlex: " + words);
        check("shortlex sort", words.equals(List.of("", "Egg", "fig", "kiwi", "Apple", "grape", "banana")));
        check("shortlex ignores case", new ShortlexComparator().compare("ABC", "abc") == 0);
    }

    private static void testSetComparator() {
        Set<String> empty = setOf();
        Set<String> z = setOf("z");
        Set<String> aaZ = setOf("aa", "z");
        Set<String> bC = setOf("b", "c");
        Set<String> three = setOf("a", "b", "c");
        List<Set<String>> sets = new ArrayList<>(List.of(three, aaZ, z, bC, empty));

        // shortlex: {z, aa} เทียบ {b, c} -> z > b ดังนั้น {b, c} มาก่อน
        Collections.sort(sets, SetComparators.setComparator(new ShortlexComparator()));
        System.out.println("by shortlex:      " + sets);
        check("sort sets by shortlex", sets.equals(List.of(empty, z, bC, aaZ, three)));

        // natural order: {aa, z} เทียบ {b, c} -> aa < b ดังนั้น {aa, z} มาก่อน
        Collections.sort(sets, SetComparators.setComparator(Comparator.<String>naturalOrder()));
        System.out.println("by natural order: " + sets);
        check("sort sets by natural order", sets.equals(List.of(empty, z, aaZ, bC, three)));

        // ใช้กับสมาชิกชนิดอื่นได้ด้วย
        Comparator<Set<Integer>> desc = SetComparators.setComparator(Comparator.<Integer>reverseOrder());
        check("integer sets, reverse order", desc.compare(setOf(1, 9), setOf(5, 8)) < 0);
        check("equal sets compare to 0", desc.compare(setOf(1, 2), new HashSet<>(List.of(2, 1))) == 0);
    }
}