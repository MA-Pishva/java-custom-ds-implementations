import java.io.Serializable;

public interface IString extends Serializable {

    int length();

    char charAt(int index) throws IndexOutOfBoundsException;

    IString subString(int beginIndex) throws IndexOutOfBoundsException;

    IString subString(int beginIndex, int endIndex) throws IndexOutOfBoundsException;

    Boolean contains(CharSequence s);

    char[] toCharArray();

    boolean isEmpty();

    IString concat(IString str);

    IString replace(char old, char newChar);

    IString replace(CharSequence old, CharSequence newChar);

    IString[] split(IString regex);

    IString[] split(IString regex, int limit);

    void append(char ch);

    void append(CharSequence ch);

    int indexOf(IString substring);

    int indexOf(IString substring, int fromIndex);

    IString toLowerCase();

    IString toUpperCase();

    IString trim();

    boolean equal(CharSequence ch);

    void clear();

    IString remove(CharSequence ch);
}
