public class MyStr extends Object implements IString {

    private Elm value;
    private static final int LEN = 4;

    public MyStr(char[] str) {
        value = new Elm(LEN);
        Elm e = value;
        for (char c : str) {
            e.set(c);
            if (e.isFull())
                e = buildNextElm(e);
        }
    }

    public MyStr() {
        value = new Elm(LEN);
    }

    public MyStr(CharSequence str) {
        value = new Elm(LEN);
        Elm e = value;
        for (int i = 0; i < str.length(); i++) {
            if (e.isFull())
                e = buildNextElm(e);
            e.set(str.charAt(i));
        }
    }

    @Override
    public String toString() {
        return new String(toCharArray());
    }

    @Override
    public int length() {
        return length(value);
    }

    @Override
    public char charAt(int index) throws IndexOutOfBoundsException {
        if (index >= length() || index < 0)
            throw new IndexOutOfBoundsException();

        return charAt(value, index);
    }

    @Override
    public IString subString(int beginIndex) throws IndexOutOfBoundsException {
        if (beginIndex >= length() || beginIndex < 0)
            throw new IndexOutOfBoundsException();

        return subString(value, beginIndex, length() - 1);
    }

    @Override
    public IString subString(int beginIndex, int endIndex) throws IndexOutOfBoundsException {
        if (beginIndex >= length() || beginIndex < 0 || endIndex >= length() || endIndex < 0)
            throw new IndexOutOfBoundsException();

        return subString(value, beginIndex, endIndex);
    }

    @Override
    public Boolean contains(CharSequence s) {
        return contains(value, s);
    }

    @Override
    public char[] toCharArray() {
        return toCharArray(value);
    }

    @Override
    public boolean isEmpty() {
        return value.isEmpty();
    }

    @Override
    public IString concat(IString str) {
        return concat(value, (MyStr) str);
    }

    @Override
    public IString replace(char old, char newChar) {
        return replace(value, old, newChar);
    }

    @Override
    public IString replace(CharSequence old, CharSequence newChar) {
        return replace(value, old, newChar);
    }

    @Override
    public IString[] split(IString regex) {
        return split(value, (MyStr) regex);
    }

    @Override
    public IString[] split(IString regex, int limit) {
        return split(value, (MyStr) regex, limit);
    }

    @Override
    public void append(char ch) {
        append(value, ch);
    }

    @Override
    public void append(CharSequence ch) {
        append(value, ch);
    }

    @Override
    public int indexOf(IString substring) {
        return indexOf(value, (MyStr) substring, 0);
    }

    @Override
    public int indexOf(IString substring, int fromIndex) {
        return indexOf(value, (MyStr) substring, fromIndex);
    }

    @Override
    public IString toLowerCase() {
        return toLowerCase(value);
    }

    @Override
    public IString toUpperCase() {
        return toUpperCase(value);
    }

    @Override
    public IString trim() {
        return trim(value);
    }

    @Override
    public boolean equal(CharSequence ch) {
        return equal(value, ch);
    }

    @Override
    public void clear() {
        value = new Elm(LEN);
    }

    @Override
    public IString remove(CharSequence ch) {
        return remove(value, ch);
    }

    private Elm whichElm(Elm value, int index) {
        for (int i = 0; i < index / 4; i++) {
            if (!value.hasNext())
                return value;
            value = value.getNext();
        }
        return value;
    }

    private int elmIndex(int index) {
        return index % 4;
    }

    private boolean isEndElm(int index) {
        return elmIndex(index + 1) == 0;
    }

    private Elm buildNextElm(Elm value) {
        value.setNext(new Elm(LEN));
        value = value.getNext();
        return value;
    }

    private int length(Elm value) {
        int length = 0;
        while (value.hasNext()) {
            length += 4;
            value = value.getNext();
        }
        return length + value.getIndex();
    }

    private char charAt(Elm value, int index) {
        value = whichElm(value, index);
        return value.get(elmIndex(index));
    }

    private MyStr subString(Elm value, int beginIndex, int endIndex) {
        MyStr subValue = new MyStr();
        Elm newValue = subValue.value;

        value = whichElm(value, beginIndex);

        for (; beginIndex <= endIndex; beginIndex++) {
            newValue.set(value.get(elmIndex(beginIndex)));

            if (isEndElm(beginIndex))
                value = value.getNext();
            if (newValue.isFull())
                newValue = buildNextElm(newValue);
        }
        return subValue;
    }

    private Boolean contains(Elm value, CharSequence s) {
        for (int i = 0; i < length(); i++) {
            if (contains(new MyStr(s), value, i))
                return true;
            if (isEndElm(i))
                value = value.getNext();
        }
        return false;
    }

    private boolean contains(MyStr regex, Elm value, int index) {
        int length = regex.length();
        for (int i = 0; i < length; i++, index++) {
            if (value.get(elmIndex(index)) != regex.value.get(elmIndex(i)))
                break;
            if (isEndElm(index))
                value = value.getNext();
            if (isEndElm(i))
                regex.value = regex.value.getNext();
            if (i == length - 1)
                return true;
        }
        return false;
    }

    private char[] toCharArray(Elm value) {
        char[] chars = new char[length()];

        for (int i = 0; i < length(); i++) {
            chars[i] = value.get(elmIndex(i));
            if (isEndElm(i))
                value = value.getNext();
        }
        return chars;
    }

    private MyStr concat(Elm value, MyStr str) {
        MyStr concatValue = new MyStr();
        Elm newValue = value.clone();
        concatValue.value = newValue;

        newValue = whichElm(newValue, length());
        concat(str, newValue);

        return concatValue;
    }

    private void concat(MyStr str, Elm concatValue) {
        for (int i = 0; i < str.length(); i++) {
            if (concatValue.isFull())
                concatValue = buildNextElm(concatValue);
            concatValue.set(str.charAt(i));
        }
    }

    private MyStr replace(Elm value, char old, char newChar) {
        Elm e = value.clone();
        MyStr newValue = new MyStr();
        newValue.value = e;

        for (int i = 0; i < length(); i++) {
            if (e.get(elmIndex(i)) == old)
                e.replace(elmIndex(i), newChar);
            if (isEndElm(i))
                e = e.getNext();
        }
        return newValue;
    }

    private MyStr replace(Elm value, CharSequence old, CharSequence newChar) {
        Elm e = new Elm(LEN);
        MyStr newValue = new MyStr();
        newValue.value = e;

        for (int i = 0; i < length(); i++) {
            if (contains(new MyStr(old), value, i)) {
                set(newChar, e);
                i += old.length() - 1;

                value = this.value;
                value = whichElm(value, i);

                if (e.isFull())
                    e = buildNextElm(e);
            } else {
                e.set(value.get(elmIndex(i)));
                if (e.isFull())
                    e = buildNextElm(e);
                if (isEndElm(i))
                    value = value.getNext();
            }
        }

        newValue = (MyStr) newValue.trim();
        return newValue;
    }

    private void set(CharSequence newChar, Elm value) {
        for (int i = 0; i < newChar.length(); i++) {
            value.set(newChar.charAt(i));
            if (value.isFull())
                value = buildNextElm(value);
        }
    }

    private MyStr[] split(Elm value, MyStr regex) {
        MyStr temp;
        Elm elmTemp;
        int index = 0;
        int count = countRegex(value, regex);
        MyStr[] splitStr = new MyStr[count];

        if (count == 0)
            return splitStr;
        count = 0;

        while (index < length()) {
            elmTemp = new Elm(LEN);
            temp = new MyStr();
            temp.value = elmTemp;

            while (charIsNotRegex(regex, value, index)) {
                elmTemp.set(value.get(elmIndex(index)));

                if (isEndElm(index))
                    value = value.getNext();
                if (elmTemp.isFull())
                    elmTemp = buildNextElm(elmTemp);
                index++;
            }
            for (int i = 0; i < regex.length(); i++) {
                if (isEndElm(index))
                    value = value.getNext();
                index++;
            }
            splitStr[count] = temp;
            count++;
        }
        return splitStr;
    }

    private MyStr[] split(Elm value, MyStr regex, int limit) {
        int count = countRegex(value, regex), index = 0;
        if (limit <= 0 || limit >= count)
            return split(value, regex);
        MyStr[] splitStr = new MyStr[limit];
        MyStr temp;
        Elm elmTemp;
        count = 0;

        while (limit != 1) {
            elmTemp = new Elm(LEN);
            temp = new MyStr();
            temp.value = elmTemp;

            while (charIsNotRegex(regex, value, index)) {
                elmTemp.set(value.get(elmIndex(index)));
                if (isEndElm(index))
                    value = value.getNext();
                if (elmTemp.isFull())
                    elmTemp = buildNextElm(elmTemp);
                index++;
            }

            for (int i = 0; i < regex.length(); i++) {
                if (isEndElm(index))
                    value = value.getNext();
                index++;
            }

            limit--;
            splitStr[count++] = temp;
        }
        elmTemp = new Elm(LEN);
        temp = new MyStr();
        temp.value = elmTemp;

        if (isEndElm(index) && index < length())
            value = value.getNext();

        while (index < length()) {
            elmTemp.set(value.get(elmIndex(index)));
            if (isEndElm(index))
                value = value.getNext();
            if (elmTemp.isFull())
                elmTemp = buildNextElm(elmTemp);
            index++;
        }

        splitStr[count] = temp;
        return splitStr;
    }

    private int countRegex(Elm value, MyStr regex) {
        int count = 0, indexCount = 0;

        for (int i = 0; i < length(); i++) {
            if (contains(regex, value, i)) {
                count++;
                indexCount = i;
            }
            if (isEndElm(i))
                value = value.getNext();
        }
        value = this.value;
        value = whichElm(value, indexCount);
        if (isEndElm(indexCount) && value.hasNext())
            count++;
        else if (!value.isIndexNull(elmIndex(indexCount + 1)))
            count++;
        else if (indexCount == 0 && value.isIndexNull(elmIndex(indexCount + 1)))
            count--;

        return count;
    }

    private boolean charIsNotRegex(MyStr regex, Elm e, int index) {
        return index < length() && !contains(regex, e, index);
    }

    private void append(Elm value, char ch) {
        if (ch == '\0')
            return;

        value = whichElm(value, length());

        if (value.getIndex() == 3)
            value = buildNextElm(value);

        value.set(ch);
    }

    private void append(Elm value, CharSequence ch) {
        if (ch.length() == 0)
            return;

        value = whichElm(value, length());

        for (int j = 0; j < ch.length(); j++) {
            if (value.isFull())
                value = buildNextElm(value);
            value.set(ch.charAt(j));
        }
    }

    private int indexOf(Elm value, MyStr substring, int fromIndex) {
        value = whichElm(value, fromIndex);
        for (int i = fromIndex; i < length(); i++) {
            if (contains(substring, value, i))
                return i;
            if (isEndElm(elmIndex(i)))
                value = value.getNext();
        }
        return -1;
    }

    private MyStr toLowerCase(Elm value) {
        Elm e = value.clone();
        MyStr lowerStr = new MyStr();
        lowerStr.value = e;
        for (int i = 0; i < length(); i++) {
            if (isUpperChar(e, i))
                e.replace(elmIndex(i), lowerCharIndex(e, i));
            if (isEndElm(elmIndex(i)))
                e = e.getNext();
        }
        return lowerStr;
    }

    private char lowerCharIndex(Elm value, int index) {
        return (char) ((int) value.get(elmIndex(index)) + 32);
    }

    private boolean isUpperChar(Elm value, int index) {
        return (int) value.get(elmIndex(index)) >= 65 && (int) value.get(elmIndex(index)) <= 90;
    }

    private MyStr toUpperCase(Elm value) {
        Elm e = value.clone();
        MyStr upperStr = new MyStr();
        upperStr.value = e;
        for (int i = 0; i < length(); i++) {
            if (isLowerChar(e, i))
                e.replace(elmIndex(i), upperCharIndex(e, i));
            if (isEndElm(elmIndex(i)))
                e = e.getNext();
        }
        return upperStr;
    }

    private char upperCharIndex(Elm value, int index) {
        return (char) ((int) value.get(elmIndex(index)) - 32);
    }

    private boolean isLowerChar(Elm value, int index) {
        return (int) value.get(elmIndex(index)) >= 97 && (int) value.get(elmIndex(index)) <= 122;
    }

    private MyStr trim(Elm value) {
        Elm trimValue = new Elm(LEN);
        MyStr trimStr = new MyStr();
        trimStr.value = trimValue;
        int index;

        index = removeBeginSpaces(value);
        removeEndSpaces(value, trimValue, index);

        return trimStr;
    }

    private int removeBeginSpaces(Elm value) {
        int index;
        for (index = 0; index < length(); index++) {
            if (value.get(elmIndex(index)) != ' ')
                break;

            if (isEndElm(index))
                value = value.getNext();
        }
        return index;
    }

    private void removeEndSpaces(Elm value, Elm trimValue, int index) {
        Elm spaces = new Elm(LEN);
        if (isEndElm(index))
            value = value.getNext();

        for (; index < length(); index++) {
            if (value.get(elmIndex(index)) != ' ') {
                add(spaces, trimValue);
                if (trimValue.isFull())
                    trimValue = buildNextElm(trimValue);
                trimValue.set(value.get(elmIndex(index)));
                spaces = new Elm(LEN);
            } else {
                if (spaces.isFull())
                    spaces = buildNextElm(spaces);
                spaces.set(value.get(elmIndex(index)));
            }

            if (isEndElm(index))
                value = value.getNext();
        }
    }

    private void add(Elm spaces, Elm trimValue) {
        if (spaces.isEmpty())
            return;
        while (true) {
            for (int i = 0; i < 4; i++) {
                if (trimValue.isFull())
                    trimValue = buildNextElm(trimValue);
                if (!spaces.isIndexNull(elmIndex(i)))
                    trimValue.set(spaces.get(elmIndex(i)));
            }
            if (spaces.hasNext())
                spaces = spaces.getNext();
            else
                break;
        }
    }

    private boolean equal(Elm value, CharSequence ch) {
        if (length() != ch.length())
            return false;
        if (length() == ch.length() && length() == 0)
            return true;
        return contains(new MyStr(ch), value, 0);
    }

    private MyStr remove(Elm value, CharSequence ch) {
        Elm e = value.clone();
        MyStr removeStr = new MyStr();
        Elm newValue = new Elm(LEN);
        removeStr.value = newValue;

        for (int i = 0; i < length(); i++) {
            if (contains(new MyStr(ch), e, i))
                i = changeIndex(e, i, ch.length() + i);
            e = value.clone();
            e = whichElm(e, i);
            if (i < length())
                newValue.set(e.get(elmIndex(i)));

            if (isEndElm(i))
                e = e.getNext();
            if (newValue.isFull())
                newValue = buildNextElm(newValue);
        }
        return removeStr;
    }

    private int changeIndex(Elm value, int index, int length) {
        for (; index < length; index++)
            if (isEndElm(index))
                value = value.getNext();

        return index;
    }
}
