import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MyStrTest {

    private MyStr str;
    private char[] chars;

    @BeforeEach
    void setUp() {
        chars = "abcdefghij".toCharArray();
        str = new MyStr(chars);
    }

    @Test
    void length() {
        assertEquals(new MyStr("").length(), 0);
        assertEquals(new MyStr(" ").length(), 1);
        assertEquals(new MyStr("  ").length(), 2);
        assertEquals(new MyStr("Av").length(), 2);
        assertEquals(new MyStr("A v").length(), 3);
        assertEquals(new MyStr("A v ").length(), 4);
        assertEquals(new MyStr(" A v ").length(), 5);
    }

    @Test
    void charAt() {
        assertEquals('a', str.charAt(0));
        assertEquals('b', str.charAt(1));
        assertEquals('c', str.charAt(2));
        assertEquals('j', str.charAt(9));

        assertThrows(IndexOutOfBoundsException.class, () -> str.charAt(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> str.charAt(20));
    }

    @Test
    void subString() {
        assertEquals(new MyStr("abcdefghij").toString(), str.subString(0).toString());
        assertEquals(new MyStr("bcdefghij").toString(), str.subString(1).toString());
        assertEquals(new MyStr("cdefghij").toString(), str.subString(2).toString());
        assertEquals(new MyStr("efghij").toString(), str.subString(4).toString());
        assertThrows(IndexOutOfBoundsException.class, () -> str.subString(str.length()));

        assertEquals(new MyStr("a").toString(), str.subString(0, 0).toString());
        assertEquals(new MyStr("bcd").toString(), str.subString(1, 3).toString());
        assertEquals(new MyStr("defg").toString(), str.subString(3, 6).toString());
        assertEquals(new MyStr("efgh").toString(), str.subString(4, 7).toString());
        assertThrows(IndexOutOfBoundsException.class, () -> str.subString(str.length(), 0));
    }

    @Test
    void contains() {
        assertTrue(str.contains("a"));
        assertTrue(str.contains("ij"));
        assertTrue(str.contains("efg"));
        assertFalse(str.contains("w"));
        assertFalse(str.contains("wax"));
        assertFalse(str.contains(""));
    }

    @Test
    void concat() {
        MyStr s = new MyStr("AA");
        assertEquals(new MyStr("AAed").toString(), s.concat(new MyStr("ed")).toString());
        assertEquals(new MyStr("AA").toString(), s.toString());
        assertEquals(new MyStr("abcded").toString(), (new MyStr("abcd").concat(new MyStr("ed"))).toString());
        assertEquals(new MyStr("AA").toString(), new MyStr("").concat(new MyStr("AA")).toString());
    }

    @Test
    void replace() {
        assertEquals(new MyStr("zbcdefghij").toString(), str.replace('a', 'z').toString());
        assertEquals(new MyStr("abcdefghia").toString(), str.replace('j', 'a').toString());
        assertEquals(new MyStr("abcdefghij").toString(), str.replace('L', 'P').toString());
        assertEquals(new MyStr("AAfghij").toString(), str.replace("abcde", "AA").toString());
        assertEquals(new MyStr("zxydefghij").toString(), str.replace("abc", "zxy").toString());
    }

    @Test
    void caseAndTrim() {
        assertEquals("ABCDEFGHIJ", str.toUpperCase().toString());
        assertEquals("abcdefghij", new MyStr("ABCDEFGHIJ").toLowerCase().toString());
        assertEquals("hello world", new MyStr("   hello world   ").trim().toString());
        assertTrue(str.equal("abcdefghij"));
        assertFalse(str.equal("abcdef"));
    }
}
