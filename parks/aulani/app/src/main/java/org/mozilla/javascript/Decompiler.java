package org.mozilla.javascript;

import kotlin.text.Typography;
import okhttp3.internal.ws.WebSocketProtocol;
import org.antlr.v4.runtime.TokenStreamRewriter;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class Decompiler {
    public static final int CASE_GAP_PROP = 3;
    private static final int FUNCTION_END = 164;
    public static final int INDENT_GAP_PROP = 2;
    public static final int INITIAL_INDENT_PROP = 1;
    public static final int ONLY_BODY_FLAG = 1;
    public static final int TO_SOURCE_FLAG = 2;
    private static final boolean printSource = false;
    private char[] sourceBuffer = new char[128];
    private int sourceTop;

    String getEncodedSource() {
        return sourceToString(0);
    }

    int getCurrentOffset() {
        return this.sourceTop;
    }

    int markFunctionStart(int i) {
        int currentOffset = getCurrentOffset();
        addToken(109);
        append((char) i);
        return currentOffset;
    }

    int markFunctionEnd(int i) {
        int currentOffset = getCurrentOffset();
        append((char) 164);
        return currentOffset;
    }

    void addToken(int i) {
        if (i < 0 || i > 163) {
            throw new IllegalArgumentException();
        }
        append((char) i);
    }

    void addEOL(int i) {
        if (i < 0 || i > 163) {
            throw new IllegalArgumentException();
        }
        append((char) i);
        append((char) 1);
    }

    void addName(String str) {
        addToken(39);
        appendString(str);
    }

    void addString(String str) {
        addToken(41);
        appendString(str);
    }

    void addRegexp(String str, String str2) {
        addToken(48);
        appendString("/" + str + IOUtils.DIR_SEPARATOR_UNIX + str2);
    }

    void addNumber(double d) {
        addToken(40);
        long j = (long) d;
        if (j != d) {
            long jDoubleToLongBits = Double.doubleToLongBits(d);
            append('D');
            append((char) (jDoubleToLongBits >> 48));
            append((char) (jDoubleToLongBits >> 32));
            append((char) (jDoubleToLongBits >> 16));
            append((char) jDoubleToLongBits);
            return;
        }
        if (j < 0) {
            Kit.codeBug();
        }
        if (j <= WebSocketProtocol.PAYLOAD_SHORT_MAX) {
            append('S');
            append((char) j);
            return;
        }
        append('J');
        append((char) (j >> 48));
        append((char) (j >> 32));
        append((char) (j >> 16));
        append((char) j);
    }

    private void appendString(String str) {
        int length = str.length();
        int i = this.sourceTop + (length >= 32768 ? 2 : 1) + length;
        if (i > this.sourceBuffer.length) {
            increaseSourceCapacity(i);
        }
        if (length >= 32768) {
            char[] cArr = this.sourceBuffer;
            int i2 = this.sourceTop;
            cArr[i2] = (char) (32768 | (length >>> 16));
            this.sourceTop = i2 + 1;
        }
        char[] cArr2 = this.sourceBuffer;
        int i3 = this.sourceTop;
        cArr2[i3] = (char) length;
        int i4 = i3 + 1;
        this.sourceTop = i4;
        str.getChars(0, length, cArr2, i4);
        this.sourceTop = i;
    }

    private void append(char c) {
        int i = this.sourceTop;
        if (i == this.sourceBuffer.length) {
            increaseSourceCapacity(i + 1);
        }
        char[] cArr = this.sourceBuffer;
        int i2 = this.sourceTop;
        cArr[i2] = c;
        this.sourceTop = i2 + 1;
    }

    private void increaseSourceCapacity(int i) {
        if (i <= this.sourceBuffer.length) {
            Kit.codeBug();
        }
        char[] cArr = this.sourceBuffer;
        int length = cArr.length * 2;
        if (length >= i) {
            i = length;
        }
        char[] cArr2 = new char[i];
        System.arraycopy(cArr, 0, cArr2, 0, this.sourceTop);
        this.sourceBuffer = cArr2;
    }

    private String sourceToString(int i) {
        if (i < 0 || this.sourceTop < i) {
            Kit.codeBug();
        }
        return new String(this.sourceBuffer, i, this.sourceTop - i);
    }

    /* JADX WARN: Code duplicated, block: B:135:0x024a  */
    public static String decompile(String str, int i, UintMap uintMap) {
        byte bCharAt;
        int iPrintSourceString;
        char c;
        int i2;
        boolean z;
        int i3;
        char c2;
        char c3;
        int length = str.length();
        if (length == 0) {
            return "";
        }
        char c4 = 1;
        int i4 = uintMap.getInt(1, 0);
        if (i4 < 0) {
            throw new IllegalArgumentException();
        }
        char c5 = 4;
        int i5 = uintMap.getInt(2, 4);
        if (i5 < 0) {
            throw new IllegalArgumentException();
        }
        int i6 = uintMap.getInt(3, 2);
        if (i6 < 0) {
            throw new IllegalArgumentException();
        }
        StringBuffer stringBuffer = new StringBuffer();
        boolean z2 = (i & 1) != 0;
        boolean z3 = (i & 2) != 0;
        if (str.charAt(0) == 136) {
            bCharAt = -1;
            iPrintSourceString = 1;
        } else {
            bCharAt = str.charAt(1);
            iPrintSourceString = 0;
        }
        if (!z3) {
            stringBuffer.append('\n');
            for (int i7 = 0; i7 < i4; i7++) {
                stringBuffer.append(' ');
            }
        } else if (bCharAt == 2) {
            stringBuffer.append('(');
        }
        int i8 = 0;
        boolean z4 = false;
        while (iPrintSourceString < length) {
            char cCharAt = str.charAt(iPrintSourceString);
            if (cCharAt == c4) {
                c = '(';
                if (!z3) {
                    if (z4) {
                        i2 = i4;
                        z = true;
                    } else if (z2) {
                        stringBuffer.setLength(0);
                        i2 = i4 - i5;
                        z4 = true;
                        z = false;
                    } else {
                        i2 = i4;
                        z = true;
                        z4 = true;
                    }
                    if (z) {
                        stringBuffer.append('\n');
                    }
                    int i9 = iPrintSourceString + 1;
                    if (i9 < length) {
                        char cCharAt2 = str.charAt(i9);
                        if (cCharAt2 == 's' || cCharAt2 == 't') {
                            i3 = i5 - i6;
                        } else {
                            i3 = (cCharAt2 == 'V' || (cCharAt2 == '\'' && str.charAt(getSourceStringEnd(str, iPrintSourceString + 2)) == 'g')) ? i5 : 0;
                        }
                        while (i3 < i2) {
                            stringBuffer.append(' ');
                            i3++;
                        }
                    }
                    i4 = i2;
                }
            } else if (cCharAt == c5) {
                c = '(';
                stringBuffer.append("return");
                if (82 != getNext(str, length, iPrintSourceString)) {
                    stringBuffer.append(' ');
                }
            } else if (cCharAt != '2') {
                c2 = c4;
                if (cCharAt == 'B') {
                    c = '(';
                    stringBuffer.append(':');
                } else if (cCharAt == 'H') {
                    c = '(';
                    stringBuffer.append("yield ");
                } else if (cCharAt != 160) {
                    if (cCharAt == 164) {
                        c = '(';
                    } else if (cCharAt == '4') {
                        c = '(';
                        stringBuffer.append(" in ");
                    } else if (cCharAt == '5') {
                        c = '(';
                        stringBuffer.append(" instanceof ");
                    } else if (cCharAt == 143) {
                        c = '(';
                        stringBuffer.append("..");
                    } else if (cCharAt == 144) {
                        c = '(';
                        stringBuffer.append("::");
                    } else if (cCharAt == 146) {
                        c = '(';
                        stringBuffer.append(".(");
                    } else if (cCharAt != 147) {
                        switch (cCharAt) {
                            case '\t':
                                c = '(';
                                stringBuffer.append(" | ");
                                break;
                            case '\n':
                                c = '(';
                                stringBuffer.append(" ^ ");
                                break;
                            case 11:
                                c = '(';
                                stringBuffer.append(" & ");
                                break;
                            case '\f':
                                c = '(';
                                stringBuffer.append(" == ");
                                break;
                            case '\r':
                                c = '(';
                                stringBuffer.append(" != ");
                                break;
                            case 14:
                                c = '(';
                                stringBuffer.append(" < ");
                                break;
                            case 15:
                                c = '(';
                                stringBuffer.append(" <= ");
                                break;
                            case 16:
                                c = '(';
                                stringBuffer.append(" > ");
                                break;
                            case 17:
                                c = '(';
                                stringBuffer.append(" >= ");
                                break;
                            case 18:
                                c = '(';
                                stringBuffer.append(" << ");
                                break;
                            case 19:
                                c = '(';
                                stringBuffer.append(" >> ");
                                break;
                            case 20:
                                c = '(';
                                stringBuffer.append(" >>> ");
                                break;
                            case 21:
                                c = '(';
                                stringBuffer.append(" + ");
                                break;
                            case 22:
                                c = '(';
                                stringBuffer.append(" - ");
                                break;
                            case 23:
                                c = '(';
                                stringBuffer.append(" * ");
                                break;
                            case 24:
                                c = '(';
                                stringBuffer.append(" / ");
                                break;
                            case 25:
                                c = '(';
                                stringBuffer.append(" % ");
                                break;
                            case 26:
                                c = '(';
                                stringBuffer.append('!');
                                break;
                            case 27:
                                c = '(';
                                stringBuffer.append('~');
                                break;
                            case 28:
                                c = '(';
                                stringBuffer.append('+');
                                break;
                            case 29:
                                c = '(';
                                stringBuffer.append('-');
                                break;
                            case 30:
                                c = '(';
                                stringBuffer.append("new ");
                                break;
                            case 31:
                                c = '(';
                                stringBuffer.append("delete ");
                                break;
                            case ' ':
                                c = '(';
                                stringBuffer.append("typeof ");
                                break;
                            default:
                                switch (cCharAt) {
                                    case '\'':
                                    case '0':
                                        c3 = '(';
                                        iPrintSourceString = printSourceString(str, iPrintSourceString + 1, false, stringBuffer);
                                        c4 = 1;
                                        break;
                                    case '(':
                                        c3 = '(';
                                        iPrintSourceString = printSourceNumber(str, iPrintSourceString + 1, stringBuffer);
                                        c4 = 1;
                                        break;
                                    case ')':
                                        iPrintSourceString = printSourceString(str, iPrintSourceString + 1, true, stringBuffer);
                                        c4 = 1;
                                        break;
                                    case '*':
                                        c = '(';
                                        stringBuffer.append("null");
                                        break;
                                    case '+':
                                        c = '(';
                                        stringBuffer.append("this");
                                        break;
                                    case ',':
                                        c = '(';
                                        stringBuffer.append("false");
                                        break;
                                    case '-':
                                        c = '(';
                                        stringBuffer.append("true");
                                        break;
                                    case '.':
                                        c = '(';
                                        stringBuffer.append(" === ");
                                        break;
                                    case '/':
                                        c = '(';
                                        stringBuffer.append(" !== ");
                                        break;
                                    default:
                                        switch (cCharAt) {
                                            case 'Q':
                                                c = '(';
                                                stringBuffer.append("try ");
                                                break;
                                            case 'R':
                                                c = '(';
                                                stringBuffer.append(';');
                                                if (1 != getNext(str, length, iPrintSourceString)) {
                                                    stringBuffer.append(' ');
                                                }
                                                break;
                                            case 'S':
                                                c = '(';
                                                stringBuffer.append('[');
                                                break;
                                            case 'T':
                                                c = '(';
                                                stringBuffer.append(']');
                                                break;
                                            case 'U':
                                                c = '(';
                                                i8++;
                                                if (1 == getNext(str, length, iPrintSourceString)) {
                                                    i4 += i5;
                                                }
                                                stringBuffer.append('{');
                                                break;
                                            case 'V':
                                                c = '(';
                                                i8--;
                                                if (!z2 || i8 != 0) {
                                                    stringBuffer.append('}');
                                                    int next = getNext(str, length, iPrintSourceString);
                                                    if (next == 1) {
                                                        i4 -= i5;
                                                    } else if (next == 113 || next == 117) {
                                                        i4 -= i5;
                                                        stringBuffer.append(' ');
                                                    } else if (next == 164) {
                                                        i4 -= i5;
                                                    }
                                                }
                                                break;
                                            case 'W':
                                                c = '(';
                                                stringBuffer.append('(');
                                                break;
                                            case 'X':
                                                stringBuffer.append(')');
                                                if (85 == getNext(str, length, iPrintSourceString)) {
                                                    stringBuffer.append(' ');
                                                }
                                                c = '(';
                                                break;
                                            case 'Y':
                                                stringBuffer.append(", ");
                                                c = '(';
                                                break;
                                            case 'Z':
                                                stringBuffer.append(" = ");
                                                c = '(';
                                                break;
                                            case '[':
                                                stringBuffer.append(" |= ");
                                                c = '(';
                                                break;
                                            case '\\':
                                                stringBuffer.append(" ^= ");
                                                c = '(';
                                                break;
                                            case ']':
                                                stringBuffer.append(" &= ");
                                                c = '(';
                                                break;
                                            case '^':
                                                stringBuffer.append(" <<= ");
                                                c = '(';
                                                break;
                                            case '_':
                                                stringBuffer.append(" >>= ");
                                                c = '(';
                                                break;
                                            case '`':
                                                stringBuffer.append(" >>>= ");
                                                c = '(';
                                                break;
                                            case 'a':
                                                stringBuffer.append(" += ");
                                                c = '(';
                                                break;
                                            case 'b':
                                                stringBuffer.append(" -= ");
                                                c = '(';
                                                break;
                                            case 'c':
                                                stringBuffer.append(" *= ");
                                                c = '(';
                                                break;
                                            case 'd':
                                                stringBuffer.append(" /= ");
                                                c = '(';
                                                break;
                                            case 'e':
                                                stringBuffer.append(" %= ");
                                                c = '(';
                                                break;
                                            case 'f':
                                                stringBuffer.append(" ? ");
                                                c = '(';
                                                break;
                                            case 'g':
                                                if (c2 == getNext(str, length, iPrintSourceString)) {
                                                    stringBuffer.append(':');
                                                } else {
                                                    stringBuffer.append(" : ");
                                                }
                                                c = '(';
                                                break;
                                            case 'h':
                                                stringBuffer.append(" || ");
                                                c = '(';
                                                break;
                                            case 'i':
                                                stringBuffer.append(" && ");
                                                c = '(';
                                                break;
                                            case 'j':
                                                stringBuffer.append("++");
                                                c = '(';
                                                break;
                                            case 'k':
                                                stringBuffer.append("--");
                                                c = '(';
                                                break;
                                            case 'l':
                                                stringBuffer.append('.');
                                                c = '(';
                                                break;
                                            case 'm':
                                                iPrintSourceString++;
                                                stringBuffer.append("function ");
                                                c = '(';
                                                iPrintSourceString++;
                                                c4 = c2;
                                                break;
                                            default:
                                                switch (cCharAt) {
                                                    case 'p':
                                                        stringBuffer.append("if ");
                                                        c = '(';
                                                        break;
                                                    case 'q':
                                                        stringBuffer.append("else ");
                                                        c = '(';
                                                        break;
                                                    case 'r':
                                                        stringBuffer.append("switch ");
                                                        c = '(';
                                                        break;
                                                    case 's':
                                                        stringBuffer.append("case ");
                                                        c = '(';
                                                        break;
                                                    case 't':
                                                        stringBuffer.append(TokenStreamRewriter.DEFAULT_PROGRAM_NAME);
                                                        c = '(';
                                                        break;
                                                    case 'u':
                                                        stringBuffer.append("while ");
                                                        c = '(';
                                                        break;
                                                    case 'v':
                                                        stringBuffer.append("do ");
                                                        c = '(';
                                                        break;
                                                    case 'w':
                                                        stringBuffer.append("for ");
                                                        c = '(';
                                                        break;
                                                    case 'x':
                                                        stringBuffer.append("break");
                                                        if (39 == getNext(str, length, iPrintSourceString)) {
                                                            stringBuffer.append(' ');
                                                        }
                                                        c = '(';
                                                        break;
                                                    case 'y':
                                                        stringBuffer.append("continue");
                                                        if (39 == getNext(str, length, iPrintSourceString)) {
                                                            stringBuffer.append(' ');
                                                        }
                                                        c = '(';
                                                        break;
                                                    case 'z':
                                                        stringBuffer.append("var ");
                                                        c = '(';
                                                        break;
                                                    case '{':
                                                        stringBuffer.append("with ");
                                                        c = '(';
                                                        break;
                                                    case '|':
                                                        stringBuffer.append("catch ");
                                                        c = '(';
                                                        break;
                                                    case '}':
                                                        stringBuffer.append("finally ");
                                                        c = '(';
                                                        break;
                                                    case '~':
                                                        stringBuffer.append("void ");
                                                        c = '(';
                                                        break;
                                                    default:
                                                        switch (cCharAt) {
                                                            case 151:
                                                            case 152:
                                                                stringBuffer.append(str.charAt(iPrintSourceString) == 151 ? "get " : "set ");
                                                                iPrintSourceString = printSourceString(str, iPrintSourceString + 2, false, stringBuffer) + 1;
                                                                c = '(';
                                                                iPrintSourceString++;
                                                                c4 = c2;
                                                                break;
                                                            case 153:
                                                                stringBuffer.append("let ");
                                                                c = '(';
                                                                break;
                                                            case 154:
                                                                stringBuffer.append("const ");
                                                                c = '(';
                                                                break;
                                                            default:
                                                                throw new RuntimeException("Token: " + Token.name(str.charAt(iPrintSourceString)));
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                    } else {
                        c = '(';
                        stringBuffer.append('@');
                    }
                    c5 = 4;
                } else {
                    c = '(';
                    stringBuffer.append("debugger;\n");
                }
            } else {
                c = '(';
                stringBuffer.append("throw ");
            }
            c2 = 1;
            iPrintSourceString++;
            c4 = c2;
            c5 = 4;
        }
        if (z3) {
            if (bCharAt == 2) {
                stringBuffer.append(')');
            }
        } else if (!z2) {
            stringBuffer.append('\n');
        }
        return stringBuffer.toString();
    }

    private static int getNext(String str, int i, int i2) {
        int i3 = i2 + 1;
        if (i3 < i) {
            return str.charAt(i3);
        }
        return 0;
    }

    private static int getSourceStringEnd(String str, int i) {
        return printSourceString(str, i, false, null);
    }

    private static int printSourceString(String str, int i, boolean z, StringBuffer stringBuffer) {
        int iCharAt = str.charAt(i);
        int i2 = i + 1;
        if ((32768 & iCharAt) != 0) {
            iCharAt = ((iCharAt & 32767) << 16) | str.charAt(i2);
            i2 = i + 2;
        }
        if (stringBuffer != null) {
            String strSubstring = str.substring(i2, i2 + iCharAt);
            if (!z) {
                stringBuffer.append(strSubstring);
            } else {
                stringBuffer.append(Typography.quote);
                stringBuffer.append(ScriptRuntime.escapeString(strSubstring));
                stringBuffer.append(Typography.quote);
            }
        }
        return i2 + iCharAt;
    }

    private static int printSourceNumber(String str, int i, StringBuffer stringBuffer) {
        int i2;
        char cCharAt = str.charAt(i);
        int i3 = i + 1;
        double dLongBitsToDouble = 0.0d;
        if (cCharAt == 'S') {
            dLongBitsToDouble = stringBuffer != null ? str.charAt(i3) : 0.0d;
            i2 = i + 2;
        } else {
            if (cCharAt != 'J' && cCharAt != 'D') {
                throw new RuntimeException();
            }
            if (stringBuffer != null) {
                long jCharAt = (((long) str.charAt(i3)) << 48) | (((long) str.charAt(i + 2)) << 32) | (((long) str.charAt(i + 3)) << 16) | ((long) str.charAt(i + 4));
                dLongBitsToDouble = cCharAt == 'J' ? jCharAt : Double.longBitsToDouble(jCharAt);
            }
            i2 = i + 5;
        }
        if (stringBuffer != null) {
            stringBuffer.append(ScriptRuntime.numberToString(dLongBitsToDouble, 10));
        }
        return i2;
    }
}
