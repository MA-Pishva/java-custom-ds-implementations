public interface IHashTable<K, V> {
    public V add(K key, V value);

    public V add(Entry<K, V> entry);

    public V remove(K key);

    public V getValue(K key);

    public int getIndex(K key);
}
