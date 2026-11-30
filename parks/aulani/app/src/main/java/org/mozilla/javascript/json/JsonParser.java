package org.mozilla.javascript.json;

import java.util.ArrayList;
import kotlin.text.Typography;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.CharUtils;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class JsonParser {
    private Context cx;
    private int length;
    private int pos;
    private Scriptable scope;
    private String src;

    public JsonParser(Context context, Scriptable scriptable) {
        this.cx = context;
        this.scope = scriptable;
    }

    public synchronized Object parseValue(String str) throws ParseException {
        Object value;
        try {
            if (str == null) {
                throw new ParseException("Input string may not be null");
            }
            this.pos = 0;
            this.length = str.length();
            this.src = str;
            value = readValue();
            consumeWhitespace();
            if (this.pos < this.length) {
                throw new ParseException("Expected end of stream at char " + this.pos);
            }
        } catch (Throwable th) {
            throw th;
        }
        return value;
    }

    private Object readValue() throws ParseException {
        consumeWhitespace();
        int i = this.pos;
        if (i < this.length) {
            String str = this.src;
            this.pos = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt == '\"') {
                return readString();
            }
            if (cCharAt != '-') {
                if (cCharAt == '[') {
                    return readArray();
                }
                if (cCharAt == 'f') {
                    return readFalse();
                }
                if (cCharAt == 'n') {
                    return readNull();
                }
                if (cCharAt == 't') {
                    return readTrue();
                }
                if (cCharAt == '{') {
                    return readObject();
                }
                switch (cCharAt) {
                    case '0':
                    case '1':
                    case '2':
                    case '3':
                    case '4':
                    case '5':
                    case '6':
                    case '7':
                    case '8':
                    case '9':
                        break;
                    default:
                        throw new ParseException("Unexpected token: " + cCharAt);
                }
            }
            return readNumber(cCharAt);
        }
        throw new ParseException("Empty JSON string");
    }

    private Object readObject() throws ParseException {
        Scriptable scriptableNewObject = this.cx.newObject(this.scope);
        consumeWhitespace();
        boolean z = false;
        while (true) {
            int i = this.pos;
            if (i < this.length) {
                String str = this.src;
                this.pos = i + 1;
                char cCharAt = str.charAt(i);
                if (cCharAt != '\"') {
                    if (cCharAt != ',') {
                        if (cCharAt == '}') {
                            return scriptableNewObject;
                        }
                        throw new ParseException("Unexpected token in object literal");
                    }
                    if (!z) {
                        throw new ParseException("Unexpected comma in object literal");
                    }
                    z = false;
                } else {
                    if (z) {
                        throw new ParseException("Missing comma in object literal");
                    }
                    String string = readString();
                    consume(':');
                    Object value = readValue();
                    long jIndexFromString = ScriptRuntime.indexFromString(string);
                    if (jIndexFromString < 0) {
                        scriptableNewObject.put(string, scriptableNewObject, value);
                    } else {
                        scriptableNewObject.put((int) jIndexFromString, scriptableNewObject, value);
                    }
                    z = true;
                }
                consumeWhitespace();
            } else {
                throw new ParseException("Unterminated object literal");
            }
        }
    }

    private Object readArray() throws ParseException {
        ArrayList arrayList = new ArrayList();
        consumeWhitespace();
        boolean z = false;
        while (true) {
            int i = this.pos;
            if (i < this.length) {
                char cCharAt = this.src.charAt(i);
                if (cCharAt != ',') {
                    if (cCharAt == ']') {
                        this.pos++;
                        return this.cx.newArray(this.scope, arrayList.toArray());
                    }
                    if (z) {
                        throw new ParseException("Missing comma in array literal");
                    }
                    arrayList.add(readValue());
                    z = true;
                } else {
                    if (!z) {
                        throw new ParseException("Unexpected comma in array literal");
                    }
                    this.pos++;
                    z = false;
                }
                consumeWhitespace();
            } else {
                throw new ParseException("Unterminated array literal");
            }
        }
    }

    private String readString() throws ParseException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i = this.pos;
            if (i < this.length) {
                String str = this.src;
                this.pos = i + 1;
                char cCharAt = str.charAt(i);
                if (cCharAt <= 31) {
                    throw new ParseException("String contains control character");
                }
                if (cCharAt == '\"') {
                    return sb.toString();
                }
                if (cCharAt == '\\') {
                    int i2 = this.pos;
                    if (i2 >= this.length) {
                        throw new ParseException("Unterminated string");
                    }
                    String str2 = this.src;
                    this.pos = i2 + 1;
                    char cCharAt2 = str2.charAt(i2);
                    if (cCharAt2 == '\"') {
                        sb.append(Typography.quote);
                    } else if (cCharAt2 == '/') {
                        sb.append(IOUtils.DIR_SEPARATOR_UNIX);
                    } else if (cCharAt2 == '\\') {
                        sb.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                    } else if (cCharAt2 == 'b') {
                        sb.append('\b');
                    } else if (cCharAt2 == 'f') {
                        sb.append('\f');
                    } else if (cCharAt2 == 'n') {
                        sb.append('\n');
                    } else if (cCharAt2 == 'r') {
                        sb.append(CharUtils.CR);
                    } else if (cCharAt2 == 't') {
                        sb.append('\t');
                    } else if (cCharAt2 == 'u') {
                        int i3 = this.length;
                        int i4 = this.pos;
                        if (i3 - i4 < 5) {
                            throw new ParseException("Invalid character code: \\u" + this.src.substring(this.pos));
                        }
                        try {
                            sb.append((char) Integer.parseInt(this.src.substring(i4, i4 + 4), 16));
                            this.pos += 4;
                        } catch (NumberFormatException unused) {
                            StringBuilder sb2 = new StringBuilder("Invalid character code: ");
                            String str3 = this.src;
                            int i5 = this.pos;
                            throw new ParseException(sb2.append(str3.substring(i5, i5 + 4)).toString());
                        }
                    } else {
                        throw new ParseException("Unexcpected character in string: '\\" + cCharAt2 + "'");
                    }
                } else {
                    sb.append(cCharAt);
                }
            } else {
                throw new ParseException("Unterminated string literal");
            }
        }
    }

    private Number readNumber(char c) throws ParseException {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(c);
        while (true) {
            int i2 = this.pos;
            if (i2 >= this.length) {
                break;
            }
            char cCharAt = this.src.charAt(i2);
            if (!Character.isDigit(cCharAt) && cCharAt != '-' && cCharAt != '+' && cCharAt != '.' && cCharAt != 'e' && cCharAt != 'E') {
                break;
            }
            this.pos++;
            sb.append(cCharAt);
        }
        String string = sb.toString();
        int length = string.length();
        for (int i3 = 0; i3 < length; i3++) {
            try {
                char cCharAt2 = string.charAt(i3);
                if (Character.isDigit(cCharAt2)) {
                    if (cCharAt2 != '0' || length <= (i = i3 + 1) || !Character.isDigit(string.charAt(i))) {
                        break;
                        break;
                        break;
                    }
                    throw new ParseException("Unsupported number format: " + string);
                }
            } catch (NumberFormatException unused) {
                throw new ParseException("Unsupported number format: " + string);
            }
        }
        double d = Double.parseDouble(string);
        int i4 = (int) d;
        if (i4 == d) {
            return Integer.valueOf(i4);
        }
        return Double.valueOf(d);
    }

    private Boolean readTrue() throws ParseException {
        int i = this.length;
        int i2 = this.pos;
        if (i - i2 < 3 || this.src.charAt(i2) != 'r' || this.src.charAt(this.pos + 1) != 'u' || this.src.charAt(this.pos + 2) != 'e') {
            throw new ParseException("Unexpected token: t");
        }
        this.pos += 3;
        return Boolean.TRUE;
    }

    private Boolean readFalse() throws ParseException {
        int i = this.length;
        int i2 = this.pos;
        if (i - i2 < 4 || this.src.charAt(i2) != 'a' || this.src.charAt(this.pos + 1) != 'l' || this.src.charAt(this.pos + 2) != 's' || this.src.charAt(this.pos + 3) != 'e') {
            throw new ParseException("Unexpected token: f");
        }
        this.pos += 4;
        return Boolean.FALSE;
    }

    private Object readNull() throws ParseException {
        int i = this.length;
        int i2 = this.pos;
        if (i - i2 < 3 || this.src.charAt(i2) != 'u' || this.src.charAt(this.pos + 1) != 'l' || this.src.charAt(this.pos + 2) != 'l') {
            throw new ParseException("Unexpected token: n");
        }
        this.pos += 3;
        return null;
    }

    private void consumeWhitespace() {
        while (true) {
            int i = this.pos;
            if (i >= this.length) {
                return;
            }
            char cCharAt = this.src.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                return;
            } else {
                this.pos++;
            }
        }
    }

    private void consume(char c) throws ParseException {
        consumeWhitespace();
        int i = this.pos;
        if (i >= this.length) {
            throw new ParseException("Expected " + c + " but reached end of stream");
        }
        String str = this.src;
        this.pos = i + 1;
        char cCharAt = str.charAt(i);
        if (cCharAt != c) {
            throw new ParseException("Expected " + c + " found " + cCharAt);
        }
    }

    public static class ParseException extends Exception {
        static final long serialVersionUID = 4804542791749920772L;

        ParseException(String str) {
            super(str);
        }

        ParseException(Exception exc) {
            super(exc);
        }
    }
}
