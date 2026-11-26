public class Elm {
    private final char[] chars;
    private Elm next;
    private int index;

    public Elm(int len) {
        index = 0;
        chars = new char[len];
    }

    public Elm getNext() {
        return next;
    }

    public char get(int i) {
        return chars[i];
    }

    public Boolean isEmpty() {
        return chars[0] == '\0';
    }

    public boolean isFull() {
        return chars[3] != '\0';
    }

    public boolean hasNext() {
        return next != null;
    }

    public void set(char c) {
        chars[index++] = c;
    }

    public boolean isIndexNull(int index) {
        return chars[index] == '\0';
    }

    public void setNext(Elm next) {
        this.next = next;
    }

    public int getIndex() {
        return index;
    }

    public void replace(int index, char c) {
        chars[index] = c;
    }

    public Elm clone() {
        Elm newValue = new Elm(4);
        Elm temp = newValue;

        for (int i = 0; i < getIndex(); i++)
            temp.set(chars[i]);
        if (next == null)
            return newValue;
        Elm e = next;

        while (e != null) {
            temp.setNext(new Elm(4));
            temp = temp.getNext();

            for (int i = 0; i < e.getIndex(); i++)
                temp.set(e.get(i));
            e = e.getNext();
        }
        return newValue;
    }
}
