public class _hashedDictionary<K, V> implements IHashTable<K, V> {

    private static final int DEFAULT_CAPACITY = 7;
    private static final int MAX_CAPACITY = 10000;
    private static final Double SHRINK_VALUE = 0.5;
    private static final Double EXPAND_VALUE = 2.0;
    private final Entry<K, V> DELETED = new Entry<>(null, null);

    private Entry<K, V>[] hashTable;
    private int numberOfEntries;
    private MODE Mode;

    public _hashedDictionary(MODE mode) {
        this(DEFAULT_CAPACITY, mode);
    }

    public _hashedDictionary(int capacity, MODE mode) {
        if (capacity > MAX_CAPACITY)
            throw new RuntimeException("The Max capacity is 10000 !");

        this.Mode = mode;
        hashTable = new Entry[capacity];
    }

    public boolean isEmpty() {
        return numberOfEntries == 0;
    }

    public int getSize() {
        return numberOfEntries;
    }

    public void clear() {
        numberOfEntries = 0;
        int capacity = getCapacity();
        hashTable = new Entry[capacity];
    }

    public int getCapacity() {
        return hashTable.length;
    }

    public int getHash(K input) {
        return hash(input);
    }

    private boolean indexIsDeleted(int index) {
        return hashTable[index] == DELETED;
    }

    private boolean indexIsNull(int index) {
        return hashTable[index] == null;
    }

    private boolean isRepetitive(int index, K key, V value) {
        return hashTable[index].getKey().equals(key) && hashTable[index].getValue().equals(value);
    }

    private boolean tableIsFull() {
        return MAX_CAPACITY == numberOfEntries;
    }

    private int hash(K key) {
        int hashIndex = key.hashCode() % hashTable.length;

        if (hashIndex < 0)
            hashIndex += hashTable.length;

        return solveCollision(hashIndex, key);
    }

    public boolean contains(int hash) {
        return !indexIsNull(hash) && !indexIsDeleted(hash);
    }

    private int solveCollision(int index, K key) {
        if (Mode == MODE.LINEAR)
            return linearProblem(index, key);
        return quadraticProbe(index, key);
    }

    private int linearProblem(int index, K key) {
        int availableIndex = -1;

        for (int i = 0; i < getCapacity(); i++) {
            int hash = linearHash(index, i);
            if (indexIsNull(hash)) {
                if (isFirstNull(availableIndex))
                    availableIndex = hash;
                break;
            } else {
                if (isFirstDeleted(availableIndex, hash))
                    availableIndex = hash;
                else if (isSameKey(key, hash)) {
                    availableIndex = hash;
                    break;
                }
            }
        }

        return availableIndex;
    }

    private boolean isFirstNull(int availableIndex) {
        return availableIndex == -1;
    }

    private boolean isFirstDeleted(int availableIndex, int hash) {
        return indexIsDeleted(hash) && availableIndex == -1;
    }

    private boolean isSameKey(K key, int hash) {
        return hashTable[hash].getKey().equals(key);
    }

    private int linearHash(int index, int i) {
        return (index + i) % getCapacity();
    }

    private int quadraticProbe(int index, K key) {
        int availableIndex = -1;

        for (int i = 0; i < getCapacity(); i++) {
            int hash = quadraticHash(index, i);
            if (indexIsNull(hash)) {
                if (isFirstNull(availableIndex))
                    availableIndex = hash;
                break;
            } else {
                if (isFirstDeleted(availableIndex, hash))
                    availableIndex = hash;
                else if (isSameKey(key, hash)) {
                    availableIndex = hash;
                    break;
                }
            }
        }

        return availableIndex;
    }

    private int quadraticHash(int index, int i) {
        return (index + i * i) % getCapacity();
    }

    public V remove(K key) {
        if (isEmpty())
            return null;

        int hash = hash(key);
        V value;
        if (contains(hash)) {
            value = hashTable[hash].getValue();
            hashTable[hash] = DELETED;
            numberOfEntries--;
        } else
            value = null;

        if (isEntriesLessHalfCapacity())
            reduce();

        return value;
    }

    private boolean isEntriesLessHalfCapacity() {
        return numberOfEntries < getCapacity() * SHRINK_VALUE;
    }

    private void reduce() {
        Entry<K, V>[] newHashTable = hashTable.clone();
        hashTable = new Entry[previousCapacity()];
        numberOfEntries = 0;

        for (Entry<K, V> kvEntry : newHashTable)
            if (isEntry(kvEntry))
                add(kvEntry.getKey(), kvEntry.getValue());
    }

    private int previousCapacity() {
        int previousCapacity = (int) (getCapacity() * SHRINK_VALUE);
        while (!isPrime(previousCapacity) && previousCapacity >= 2)
            previousCapacity--;

        return previousCapacity;
    }

    public V getValue(K key) {
        int hash = hash(key);
        if (contains(hash))
            return hashTable[hash].getValue();
        else
            return null;
    }

    @Override
    public int getIndex(K key) {
        int index = hash(key);
        if (contains(index))
            return index;
        else
            return -1;
    }

    public V add(Entry<K, V> entry) {
        return add(entry.getKey(), entry.getValue());
    }

    public V add(K key, V value) {
        if (tableIsFull())
            throw new RuntimeException("Table is full !");
        if (isEntriesMoreHalfCapacity())
            expand();

        int hash = hash(key);

        if (!contains(hash)) {
            hashTable[hash] = new Entry<>(key, value);
            numberOfEntries++;
        } else if (isRepetitive(hash, key, value))
            value = null;
        else
            hashTable[hash].setValue(value);

        return value;
    }

    private boolean isEntriesMoreHalfCapacity() {
        return numberOfEntries > getCapacity() * SHRINK_VALUE;
    }

    private void expand() {
        Entry<K, V>[] newHashTable = hashTable.clone();
        hashTable = new Entry[nextCapacity()];
        numberOfEntries = 0;

        for (Entry<K, V> kvEntry : newHashTable)
            if (isEntry(kvEntry))
                add(kvEntry.getKey(), kvEntry.getValue());
    }

    private boolean isEntry(Entry<K, V> kvEntry) {
        return kvEntry != null && kvEntry != DELETED;
    }

    private int nextCapacity() {
        int nextCapacity = (int) (getCapacity() * EXPAND_VALUE);
        while (!isPrime(nextCapacity) && nextCapacity <= MAX_CAPACITY)
            nextCapacity++;

        return nextCapacity;
    }

    private boolean isPrime(int number) {
        if (number <= 1)
            return false;
        else if (number == 2)
            return true;
        else if (number % 2 == 0)
            return false;

        for (int i = 3; i <= Math.sqrt(number); i += 2)
            if (number % i == 0)
                return false;

        return true;
    }
}
