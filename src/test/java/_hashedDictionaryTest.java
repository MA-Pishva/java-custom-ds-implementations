import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class _hashedDictionaryTest {

    _hashedDictionary<String, String> hashTable;
    private Entry<String, String>[] names;

    @BeforeEach
    void setUp() {
        names = new Entry[14];
        names[0] = new Entry<>("hasan", "9811111");
        names[1] = new Entry<>("Ali", "982222222");
        names[2] = new Entry<>("NAser", "9833333");
        names[3] = new Entry<>("saeed", "9844444");
        names[4] = new Entry<>("alireza", "98555555");
        names[5] = new Entry<>("paria", "98666666");
        names[6] = new Entry<>("fateme", "98777777");
        names[7] = new Entry<>("golam", "98888888");
        names[8] = new Entry<>("ziba", "99999999");
        names[9] = new Entry<>("behnam", "98000000");
        names[10] = new Entry<>("pooria", "98547310");
        names[11] = new Entry<>("jafar", "9810103");
        names[12] = new Entry<>("Mohamad", "9839641");
        names[13] = new Entry<>("karim", "9991489");
    }

    @Test
    void addAndExpandLinear() {
        hashTable = new _hashedDictionary<>(11, MODE.LINEAR);

        assertEquals(hashTable.add(names[0]), names[0].getValue());
        assertEquals(hashTable.add(names[1]), names[1].getValue());
        assertEquals(hashTable.add(names[3]), names[3].getValue());
        assertEquals(3, hashTable.getSize());

        assertEquals(hashTable.add(names[4]), names[4].getValue());
        assertEquals(hashTable.add(names[5]), names[5].getValue());
        assertEquals(hashTable.add(names[6]), names[6].getValue());
        assertEquals(11, hashTable.getCapacity());

        // Triggers expansion to next prime capacity (23)
        assertEquals(hashTable.add(names[7]), names[7].getValue());
        assertEquals(23, hashTable.getCapacity());

        // Duplicate entry returns null
        assertNull(hashTable.add(names[7]));
    }

    @Test
    void quadraticProbingAndRemoveShrink() {
        hashTable = new _hashedDictionary<>(11, MODE.QUADRATIC);
        for (int i = 0; i < 8; i++) {
            hashTable.add(names[i]);
        }
        assertEquals(23, hashTable.getCapacity());
        assertEquals(names[2].getValue(), hashTable.getValue("NAser"));

        assertEquals(names[2].getValue(), hashTable.remove("NAser"));
        assertNull(hashTable.getValue("NAser"));
        assertEquals(-1, hashTable.getIndex("NAser"));
    }
}
