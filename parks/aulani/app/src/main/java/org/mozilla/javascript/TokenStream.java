package org.mozilla.javascript;

import java.io.IOException;
import java.io.Reader;
import org.antlr.v4.runtime.TokenStreamRewriter;
import org.apache.tika.metadata.TikaCoreProperties;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
class TokenStream {
    private static final char BYTE_ORDER_MARK = 65279;
    private static final int EOF_CHAR = -1;
    Token.CommentType commentType;
    int cursor;
    private boolean dirtyLine;
    private boolean isOctal;
    int lineno;
    private double number;
    private Parser parser;
    private int quoteChar;
    String regExpFlags;
    private char[] sourceBuffer;
    int sourceCursor;
    private int sourceEnd;
    private Reader sourceReader;
    private String sourceString;
    private int stringBufferTop;
    int tokenBeg;
    int tokenEnd;
    private int ungetCursor;
    private boolean xmlIsAttribute;
    private boolean xmlIsTagContent;
    private int xmlOpenTagsCount;
    private String string = "";
    private char[] stringBuffer = new char[128];
    private ObjToIntMap allStrings = new ObjToIntMap(50);
    private final int[] ungetBuffer = new int[3];
    private boolean hitEOF = false;
    private int lineStart = 0;
    private int lineEndChar = -1;
    private String commentPrefix = "";
    private int commentCursor = -1;

    private static boolean isAlpha(int i) {
        if (i <= 90) {
            return 65 <= i;
        }
        return 97 <= i && i <= 122;
    }

    static boolean isDigit(int i) {
        return 48 <= i && i <= 57;
    }

    TokenStream(Parser parser, Reader reader, String str, int i) {
        this.parser = parser;
        this.lineno = i;
        if (reader != null) {
            if (str != null) {
                Kit.codeBug();
            }
            this.sourceReader = reader;
            this.sourceBuffer = new char[512];
            this.sourceEnd = 0;
        } else {
            if (str == null) {
                Kit.codeBug();
            }
            this.sourceString = str;
            this.sourceEnd = str.length();
        }
        this.cursor = 0;
        this.sourceCursor = 0;
    }

    String tokenToString(int i) {
        return "";
    }

    static boolean isKeyword(String str) {
        return stringToKeyword(str) != 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:200:0x029c  */
    /* JADX WARN: Code duplicated, block: B:219:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:221:0x02d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:225:0x02e1 A[PHI: r2
  0x02e1: PHI (r2v39 int) = (r2v2 int), (r2v6 int), (r2v40 int), (r2v40 int), (r2v40 int) binds: [B:204:0x02ac, B:158:0x021a, B:220:0x02d5, B:221:0x02d7, B:223:0x02dd] A[DONT_GENERATE, DONT_INLINE]] */
    private static int stringToKeyword(String str) {
        String str2;
        int i;
        int i2 = 116;
        switch (str.length()) {
            case 2:
                char cCharAt = str.charAt(1);
                if (cCharAt != 'f') {
                    if (cCharAt == 'n') {
                        if (str.charAt(0) != 'i') {
                            str2 = null;
                            i2 = 0;
                            if (str2 != null) {
                                i = i2;
                            } else {
                                i = i2;
                            }
                        } else {
                            i = 52;
                        }
                    } else if (cCharAt == 'o' && str.charAt(0) == 'd') {
                        i = 118;
                    } else {
                        str2 = null;
                        i2 = 0;
                        if (str2 != null) {
                            i = i2;
                        } else {
                            i = i2;
                        }
                    }
                } else if (str.charAt(0) != 'i') {
                    str2 = null;
                    i2 = 0;
                    if (str2 != null || str2 == str || str2.equals(str)) {
                        i = i2;
                    } else {
                        i = 0;
                    }
                } else {
                    i = 112;
                }
                break;
            case 3:
                char cCharAt2 = str.charAt(0);
                if (cCharAt2 != 'f') {
                    if (cCharAt2 != 'i') {
                        if (cCharAt2 != 'l') {
                            if (cCharAt2 != 'n') {
                                if (cCharAt2 == 't') {
                                    if (str.charAt(2) == 'y' && str.charAt(1) == 'r') {
                                        i = 81;
                                        break;
                                    }
                                } else {
                                    if (cCharAt2 == 'v' && str.charAt(2) == 'r' && str.charAt(1) == 'a') {
                                        i = 122;
                                    }
                                    break;
                                }
                            } else if (str.charAt(2) == 'w' && str.charAt(1) == 'e') {
                                i = 30;
                                break;
                            }
                        } else if (str.charAt(2) == 't' && str.charAt(1) == 'e') {
                            i = 153;
                            break;
                        }
                    } else if (str.charAt(2) == 't' && str.charAt(1) == 'n') {
                        i = 127;
                        break;
                    }
                } else {
                    i2 = 119;
                    if (str.charAt(2) == 'r' && str.charAt(1) == 'o') {
                        i = i2;
                        break;
                    }
                }
                str2 = null;
                i2 = 0;
                if (str2 != null) {
                    i = i2;
                } else {
                    i = i2;
                }
                break;
            case 4:
                char cCharAt3 = str.charAt(0);
                if (cCharAt3 == 'b') {
                    str2 = "byte";
                } else if (cCharAt3 == 'c') {
                    char cCharAt4 = str.charAt(3);
                    if (cCharAt4 == 'e') {
                        i2 = 115;
                        if (str.charAt(2) == 's' && str.charAt(1) == 'a') {
                            i = i2;
                            break;
                        }
                    } else if (cCharAt4 == 'r' && str.charAt(2) == 'a' && str.charAt(1) == 'h') {
                        i = 127;
                        break;
                    }
                    str2 = null;
                    i2 = 0;
                    if (str2 != null) {
                        i = i2;
                    } else {
                        i = i2;
                    }
                } else if (cCharAt3 == 'e') {
                    char cCharAt5 = str.charAt(3);
                    if (cCharAt5 == 'e') {
                        if (str.charAt(2) == 's' && str.charAt(1) == 'l') {
                            i = 113;
                            break;
                        }
                    } else if (cCharAt5 == 'm' && str.charAt(2) == 'u' && str.charAt(1) == 'n') {
                        i = 127;
                        break;
                    }
                    str2 = null;
                    i2 = 0;
                    if (str2 != null) {
                        i = i2;
                    } else {
                        i = i2;
                    }
                } else if (cCharAt3 == 'g') {
                    str2 = "goto";
                } else if (cCharAt3 != 'l') {
                    if (cCharAt3 != 'n') {
                        if (cCharAt3 == 't') {
                            char cCharAt6 = str.charAt(3);
                            if (cCharAt6 == 'e') {
                                if (str.charAt(2) == 'u' && str.charAt(1) == 'r') {
                                    i = 45;
                                    break;
                                }
                            } else if (cCharAt6 == 's' && str.charAt(2) == 'i' && str.charAt(1) == 'h') {
                                i = 43;
                                break;
                            }
                        } else if (cCharAt3 == 'v') {
                            str2 = "void";
                            i2 = 126;
                        } else if (cCharAt3 == 'w') {
                            str2 = "with";
                            i2 = 123;
                        }
                        str2 = null;
                        i2 = 0;
                    } else {
                        str2 = "null";
                        i2 = 42;
                    }
                    if (str2 != null) {
                        i = i2;
                    } else {
                        i = i2;
                    }
                } else {
                    str2 = "long";
                }
                i2 = 127;
                if (str2 != null) {
                    i = i2;
                } else {
                    i = i2;
                }
                break;
            case 5:
                char cCharAt7 = str.charAt(2);
                if (cCharAt7 != 'a') {
                    if (cCharAt7 == 'e') {
                        char cCharAt8 = str.charAt(0);
                        if (cCharAt8 == 'b') {
                            str2 = "break";
                            i2 = 120;
                        } else if (cCharAt8 == 'y') {
                            str2 = "yield";
                            i2 = 72;
                        } else {
                            str2 = null;
                            i2 = 0;
                        }
                    } else if (cCharAt7 == 'i') {
                        str2 = "while";
                        i2 = 117;
                    } else if (cCharAt7 == 'l') {
                        str2 = "false";
                        i2 = 44;
                    } else if (cCharAt7 == 'r') {
                        str2 = "throw";
                        i2 = 50;
                    } else if (cCharAt7 != 't') {
                        switch (cCharAt7) {
                            case 'n':
                                char cCharAt9 = str.charAt(0);
                                if (cCharAt9 == 'c') {
                                    str2 = "const";
                                    i2 = 154;
                                } else if (cCharAt9 != 'f') {
                                    str2 = null;
                                    i2 = 0;
                                } else {
                                    str2 = "final";
                                }
                                break;
                            case 'o':
                                char cCharAt10 = str.charAt(0);
                                if (cCharAt10 == 'f') {
                                    str2 = "float";
                                } else if (cCharAt10 != 's') {
                                    str2 = null;
                                    i2 = 0;
                                } else {
                                    str2 = "short";
                                }
                                break;
                            case 'p':
                                str2 = "super";
                                break;
                            default:
                                str2 = null;
                                i2 = 0;
                                break;
                        }
                    } else {
                        str2 = "catch";
                        i2 = 124;
                    }
                    if (str2 != null) {
                        i = i2;
                    } else {
                        i = i2;
                    }
                } else {
                    str2 = "class";
                }
                i2 = 127;
                if (str2 != null) {
                    i = i2;
                } else {
                    i = i2;
                }
                break;
            case 6:
                char cCharAt11 = str.charAt(1);
                if (cCharAt11 != 'a') {
                    if (cCharAt11 != 'e') {
                        if (cCharAt11 != 'h') {
                            if (cCharAt11 != 'm') {
                                if (cCharAt11 != 'o') {
                                    if (cCharAt11 != 't') {
                                        if (cCharAt11 == 'u') {
                                            str2 = "public";
                                        } else {
                                            switch (cCharAt11) {
                                                case 'w':
                                                    str2 = "switch";
                                                    i2 = 114;
                                                    break;
                                                case 'x':
                                                    str2 = "export";
                                                    break;
                                                case 'y':
                                                    str2 = "typeof";
                                                    i2 = 32;
                                                    break;
                                                default:
                                                    str2 = null;
                                                    i2 = 0;
                                                    break;
                                            }
                                        }
                                    } else {
                                        str2 = "static";
                                    }
                                } else {
                                    str2 = "double";
                                }
                            } else {
                                str2 = "import";
                            }
                        } else {
                            str2 = "throws";
                        }
                    } else {
                        char cCharAt12 = str.charAt(0);
                        if (cCharAt12 == 'd') {
                            str2 = "delete";
                            i2 = 31;
                        } else if (cCharAt12 == 'r') {
                            str2 = "return";
                            i2 = 4;
                        } else {
                            str2 = null;
                            i2 = 0;
                        }
                    }
                    if (str2 != null) {
                        i = i2;
                    } else {
                        i = i2;
                    }
                } else {
                    str2 = "native";
                }
                i2 = 127;
                if (str2 != null) {
                    i = i2;
                } else {
                    i = i2;
                }
                break;
            case 7:
                char cCharAt13 = str.charAt(1);
                if (cCharAt13 != 'a') {
                    if (cCharAt13 == 'e') {
                        str2 = TokenStreamRewriter.DEFAULT_PROGRAM_NAME;
                    } else if (cCharAt13 == 'i') {
                        str2 = "finally";
                        i2 = 125;
                    } else if (cCharAt13 == 'o') {
                        str2 = "boolean";
                    } else if (cCharAt13 == 'r') {
                        str2 = "private";
                    } else if (cCharAt13 != 'x') {
                        str2 = null;
                        i2 = 0;
                    } else {
                        str2 = "extends";
                    }
                    if (str2 != null) {
                        i = i2;
                    } else {
                        i = i2;
                    }
                } else {
                    str2 = "package";
                }
                i2 = 127;
                if (str2 != null) {
                    i = i2;
                } else {
                    i = i2;
                }
                break;
            case 8:
                char cCharAt14 = str.charAt(0);
                if (cCharAt14 != 'a') {
                    if (cCharAt14 == 'f') {
                        str2 = "function";
                        i2 = 109;
                    } else if (cCharAt14 == 'v') {
                        str2 = "volatile";
                    } else if (cCharAt14 == 'c') {
                        str2 = "continue";
                        i2 = 121;
                    } else if (cCharAt14 != 'd') {
                        str2 = null;
                        i2 = 0;
                    } else {
                        str2 = "debugger";
                        i2 = 160;
                    }
                    if (str2 != null) {
                        i = i2;
                    } else {
                        i = i2;
                    }
                } else {
                    str2 = "abstract";
                }
                i2 = 127;
                if (str2 != null) {
                    i = i2;
                } else {
                    i = i2;
                }
                break;
            case 9:
                char cCharAt15 = str.charAt(0);
                if (cCharAt15 == 'i') {
                    str2 = "interface";
                } else if (cCharAt15 != 'p') {
                    if (cCharAt15 == 't') {
                        str2 = "transient";
                    } else {
                        str2 = null;
                        i2 = 0;
                    }
                    if (str2 != null) {
                        i = i2;
                    } else {
                        i = i2;
                    }
                } else {
                    str2 = TikaCoreProperties.PROTECTED;
                }
                i2 = 127;
                if (str2 != null) {
                    i = i2;
                } else {
                    i = i2;
                }
                break;
            case 10:
                char cCharAt16 = str.charAt(1);
                if (cCharAt16 == 'm') {
                    str2 = "implements";
                    i2 = 127;
                } else if (cCharAt16 == 'n') {
                    str2 = "instanceof";
                    i2 = 53;
                } else {
                    str2 = null;
                    i2 = 0;
                }
                if (str2 != null) {
                    i = i2;
                } else {
                    i = i2;
                }
                break;
            case 11:
            default:
                str2 = null;
                i2 = 0;
                if (str2 != null) {
                    i = i2;
                } else {
                    i = i2;
                }
                break;
            case 12:
                str2 = "synchronized";
                i2 = 127;
                if (str2 != null) {
                    i = i2;
                } else {
                    i = i2;
                }
                break;
        }
        if (i == 0) {
            return 0;
        }
        return i & 255;
    }

    final String getSourceString() {
        return this.sourceString;
    }

    final int getLineno() {
        return this.lineno;
    }

    final String getString() {
        return this.string;
    }

    final char getQuoteChar() {
        return (char) this.quoteChar;
    }

    final double getNumber() {
        return this.number;
    }

    final boolean isNumberOctal() {
        return this.isOctal;
    }

    final boolean eof() {
        return this.hitEOF;
    }

    /* JADX WARN: Code duplicated, block: B:208:0x0270 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:210:0x0273 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:444:0x0256 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:445:0x027c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:446:0x0277 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:448:0x0275 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:451:0x025d A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:208:0x0270 -> B:201:0x0256). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    final int getToken() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.javascript.TokenStream.getToken():int");
    }

    static boolean isJSSpace(int i) {
        if (i <= 127) {
            return i == 32 || i == 9 || i == 12 || i == 11;
        }
        return i == 160 || i == 65279 || Character.getType((char) i) == 12;
    }

    private static boolean isJSFormatChar(int i) {
        return i > 127 && Character.getType((char) i) == 16;
    }

    void readRegExp(int i) throws IOException {
        int i2;
        int i3 = this.tokenBeg;
        this.stringBufferTop = 0;
        if (i == 100) {
            addToString(61);
        } else if (i != 24) {
            Kit.codeBug();
        }
        boolean z = false;
        while (true) {
            i2 = getChar();
            if (i2 == 47 && !z) {
                int i4 = this.stringBufferTop;
                while (true) {
                    if (matchChar(103)) {
                        addToString(103);
                    } else if (matchChar(105)) {
                        addToString(105);
                    } else if (matchChar(109)) {
                        addToString(109);
                    } else if (!matchChar(121)) {
                        break;
                    } else {
                        addToString(121);
                    }
                }
                this.tokenEnd = i3 + this.stringBufferTop + 2;
                if (isAlpha(peekChar())) {
                    this.parser.reportError("msg.invalid.re.flag");
                }
                this.string = new String(this.stringBuffer, 0, i4);
                this.regExpFlags = new String(this.stringBuffer, i4, this.stringBufferTop - i4);
                return;
            }
            if (i2 == 10 || i2 == -1) {
                break;
            }
            if (i2 == 92) {
                addToString(i2);
                i2 = getChar();
            } else if (i2 == 91) {
                z = true;
            } else if (i2 == 93) {
                z = false;
            }
            addToString(i2);
        }
        ungetChar(i2);
        this.tokenEnd = this.cursor - 1;
        this.string = new String(this.stringBuffer, 0, this.stringBufferTop);
        this.parser.reportError("msg.unterminated.re.lit");
    }

    String readAndClearRegExpFlags() {
        String str = this.regExpFlags;
        this.regExpFlags = null;
        return str;
    }

    boolean isXMLAttribute() {
        return this.xmlIsAttribute;
    }

    int getFirstXMLToken() throws IOException {
        this.xmlOpenTagsCount = 0;
        this.xmlIsAttribute = false;
        this.xmlIsTagContent = false;
        if (!canUngetChar()) {
            return -1;
        }
        ungetChar(60);
        return getNextXMLToken();
    }

    int getNextXMLToken() throws IOException {
        this.tokenBeg = this.cursor;
        this.stringBufferTop = 0;
        while (true) {
            int i = getChar();
            if (i != -1) {
                if (this.xmlIsTagContent) {
                    if (i == 9 || i == 10 || i == 13 || i == 32) {
                        addToString(i);
                    } else if (i == 34 || i == 39) {
                        addToString(i);
                        if (!readQuotedString(i)) {
                            return -1;
                        }
                    } else if (i == 47) {
                        addToString(i);
                        if (peekChar() == 62) {
                            addToString(getChar());
                            this.xmlIsTagContent = false;
                            this.xmlOpenTagsCount--;
                        }
                    } else {
                        if (i == 123) {
                            ungetChar(i);
                            this.string = getStringFromBuffer();
                            return 145;
                        }
                        if (i == 61) {
                            addToString(i);
                            this.xmlIsAttribute = true;
                        } else if (i == 62) {
                            addToString(i);
                            this.xmlIsTagContent = false;
                            this.xmlIsAttribute = false;
                        } else {
                            addToString(i);
                            this.xmlIsAttribute = false;
                        }
                    }
                    if (!this.xmlIsTagContent && this.xmlOpenTagsCount == 0) {
                        this.string = getStringFromBuffer();
                        return 148;
                    }
                } else if (i == 60) {
                    addToString(i);
                    int iPeekChar = peekChar();
                    if (iPeekChar == 33) {
                        addToString(getChar());
                        int iPeekChar2 = peekChar();
                        if (iPeekChar2 == 45) {
                            addToString(getChar());
                            int i2 = getChar();
                            if (i2 == 45) {
                                addToString(i2);
                                if (!readXmlComment()) {
                                    return -1;
                                }
                            } else {
                                this.stringBufferTop = 0;
                                this.string = null;
                                this.parser.addError("msg.XML.bad.form");
                                return -1;
                            }
                        } else if (iPeekChar2 == 91) {
                            addToString(getChar());
                            if (getChar() == 67 && getChar() == 68 && getChar() == 65 && getChar() == 84 && getChar() == 65 && getChar() == 91) {
                                addToString(67);
                                addToString(68);
                                addToString(65);
                                addToString(84);
                                addToString(65);
                                addToString(91);
                                if (!readCDATA()) {
                                    return -1;
                                }
                            } else {
                                this.stringBufferTop = 0;
                                this.string = null;
                                this.parser.addError("msg.XML.bad.form");
                                return -1;
                            }
                        } else if (!readEntity()) {
                            return -1;
                        }
                    } else if (iPeekChar == 47) {
                        addToString(getChar());
                        int i3 = this.xmlOpenTagsCount;
                        if (i3 == 0) {
                            this.stringBufferTop = 0;
                            this.string = null;
                            this.parser.addError("msg.XML.bad.form");
                            return -1;
                        }
                        this.xmlIsTagContent = true;
                        this.xmlOpenTagsCount = i3 - 1;
                    } else if (iPeekChar == 63) {
                        addToString(getChar());
                        if (!readPI()) {
                            return -1;
                        }
                    } else {
                        this.xmlIsTagContent = true;
                        this.xmlOpenTagsCount++;
                    }
                } else {
                    if (i == 123) {
                        ungetChar(i);
                        this.string = getStringFromBuffer();
                        return 145;
                    }
                    addToString(i);
                }
            } else {
                this.tokenEnd = this.cursor;
                this.stringBufferTop = 0;
                this.string = null;
                this.parser.addError("msg.XML.bad.form");
                return -1;
            }
        }
    }

    private boolean readQuotedString(int i) throws IOException {
        int i2;
        do {
            i2 = getChar();
            if (i2 != -1) {
                addToString(i2);
            } else {
                this.stringBufferTop = 0;
                this.string = null;
                this.parser.addError("msg.XML.bad.form");
                return false;
            }
        } while (i2 != i);
        return true;
    }

    private boolean readXmlComment() throws IOException {
        int i = getChar();
        while (i != -1) {
            addToString(i);
            if (i == 45 && peekChar() == 45) {
                i = getChar();
                addToString(i);
                if (peekChar() == 62) {
                    addToString(getChar());
                    return true;
                }
            } else {
                i = getChar();
            }
        }
        this.stringBufferTop = 0;
        this.string = null;
        this.parser.addError("msg.XML.bad.form");
        return false;
    }

    private boolean readCDATA() throws IOException {
        int i = getChar();
        while (i != -1) {
            addToString(i);
            if (i == 93 && peekChar() == 93) {
                i = getChar();
                addToString(i);
                if (peekChar() == 62) {
                    addToString(getChar());
                    return true;
                }
            } else {
                i = getChar();
            }
        }
        this.stringBufferTop = 0;
        this.string = null;
        this.parser.addError("msg.XML.bad.form");
        return false;
    }

    private boolean readEntity() throws IOException {
        int i = getChar();
        int i2 = 1;
        while (i != -1) {
            addToString(i);
            if (i == 60) {
                i2++;
            } else if (i == 62 && (i2 = i2 - 1) == 0) {
                return true;
            }
            i = getChar();
        }
        this.stringBufferTop = 0;
        this.string = null;
        this.parser.addError("msg.XML.bad.form");
        return false;
    }

    private boolean readPI() throws IOException {
        while (true) {
            int i = getChar();
            if (i != -1) {
                addToString(i);
                if (i == 63 && peekChar() == 62) {
                    addToString(getChar());
                    return true;
                }
            } else {
                this.stringBufferTop = 0;
                this.string = null;
                this.parser.addError("msg.XML.bad.form");
                return false;
            }
        }
    }

    private String getStringFromBuffer() {
        this.tokenEnd = this.cursor;
        return new String(this.stringBuffer, 0, this.stringBufferTop);
    }

    private void addToString(int i) {
        int i2 = this.stringBufferTop;
        char[] cArr = this.stringBuffer;
        if (i2 == cArr.length) {
            char[] cArr2 = new char[cArr.length * 2];
            System.arraycopy(cArr, 0, cArr2, 0, i2);
            this.stringBuffer = cArr2;
        }
        this.stringBuffer[i2] = (char) i;
        this.stringBufferTop = i2 + 1;
    }

    private boolean canUngetChar() {
        int i = this.ungetCursor;
        return i == 0 || this.ungetBuffer[i - 1] != 10;
    }

    private void ungetChar(int i) {
        int i2 = this.ungetCursor;
        if (i2 != 0 && this.ungetBuffer[i2 - 1] == 10) {
            Kit.codeBug();
        }
        int[] iArr = this.ungetBuffer;
        int i3 = this.ungetCursor;
        this.ungetCursor = i3 + 1;
        iArr[i3] = i;
        this.cursor--;
    }

    private boolean matchChar(int i) throws IOException {
        int charIgnoreLineEnd = getCharIgnoreLineEnd();
        if (charIgnoreLineEnd == i) {
            this.tokenEnd = this.cursor;
            return true;
        }
        ungetCharIgnoreLineEnd(charIgnoreLineEnd);
        return false;
    }

    private int peekChar() throws IOException {
        int i = getChar();
        ungetChar(i);
        return i;
    }

    private int getChar() throws IOException {
        return getChar(true);
    }

    private int getChar(boolean z) throws IOException {
        char cCharAt;
        int i = this.ungetCursor;
        if (i != 0) {
            this.cursor++;
            int[] iArr = this.ungetBuffer;
            int i2 = i - 1;
            this.ungetCursor = i2;
            return iArr[i2];
        }
        while (true) {
            String str = this.sourceString;
            if (str != null) {
                int i3 = this.sourceCursor;
                if (i3 == this.sourceEnd) {
                    this.hitEOF = true;
                    return -1;
                }
                this.cursor++;
                this.sourceCursor = i3 + 1;
                cCharAt = str.charAt(i3);
            } else {
                if (this.sourceCursor == this.sourceEnd && !fillSourceBuffer()) {
                    this.hitEOF = true;
                    return -1;
                }
                this.cursor++;
                char[] cArr = this.sourceBuffer;
                int i4 = this.sourceCursor;
                this.sourceCursor = i4 + 1;
                cCharAt = cArr[i4];
            }
            int i5 = this.lineEndChar;
            if (i5 >= 0) {
                if (i5 == 13 && cCharAt == '\n') {
                    this.lineEndChar = 10;
                } else {
                    this.lineEndChar = -1;
                    this.lineStart = this.sourceCursor - 1;
                    this.lineno++;
                }
            }
            if (cCharAt <= 127) {
                if (cCharAt == '\n' || cCharAt == '\r') {
                    this.lineEndChar = cCharAt;
                    return 10;
                }
            } else if (cCharAt != 65279) {
                if (!z || !isJSFormatChar(cCharAt)) {
                    if (ScriptRuntime.isJSLineTerminator(cCharAt)) {
                        this.lineEndChar = cCharAt;
                        return 10;
                    }
                }
            }
            return cCharAt;
        }
    }

    private int getCharIgnoreLineEnd() throws IOException {
        char cCharAt;
        int i = this.ungetCursor;
        if (i != 0) {
            this.cursor++;
            int[] iArr = this.ungetBuffer;
            int i2 = i - 1;
            this.ungetCursor = i2;
            return iArr[i2];
        }
        do {
            String str = this.sourceString;
            if (str != null) {
                int i3 = this.sourceCursor;
                if (i3 == this.sourceEnd) {
                    this.hitEOF = true;
                    return -1;
                }
                this.cursor++;
                this.sourceCursor = i3 + 1;
                cCharAt = str.charAt(i3);
            } else {
                if (this.sourceCursor == this.sourceEnd && !fillSourceBuffer()) {
                    this.hitEOF = true;
                    return -1;
                }
                this.cursor++;
                char[] cArr = this.sourceBuffer;
                int i4 = this.sourceCursor;
                this.sourceCursor = i4 + 1;
                cCharAt = cArr[i4];
            }
            if (cCharAt <= 127) {
                if (cCharAt == '\n' || cCharAt == '\r') {
                    this.lineEndChar = cCharAt;
                    return 10;
                }
            } else if (cCharAt == 65279) {
            }
            return cCharAt;
        } while (isJSFormatChar(cCharAt));
        if (ScriptRuntime.isJSLineTerminator(cCharAt)) {
            this.lineEndChar = cCharAt;
            return 10;
        }
        return cCharAt;
    }

    private void ungetCharIgnoreLineEnd(int i) {
        int[] iArr = this.ungetBuffer;
        int i2 = this.ungetCursor;
        this.ungetCursor = i2 + 1;
        iArr[i2] = i;
        this.cursor--;
    }

    private void skipLine() throws IOException {
        int i;
        do {
            i = getChar();
            if (i == -1) {
                break;
            }
        } while (i != 10);
        ungetChar(i);
        this.tokenEnd = this.cursor;
    }

    final int getOffset() {
        int i = this.sourceCursor - this.lineStart;
        return this.lineEndChar >= 0 ? i - 1 : i;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005b A[LOOP:1: B:18:0x0036->B:28:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x0051 A[EDGE_INSN: B:35:0x0051->B:26:0x0051 BREAK  A[LOOP:1: B:18:0x0036->B:28:0x005b], SYNTHETIC] */
    final String getLine() {
        if (this.sourceString != null) {
            int i = this.sourceCursor;
            if (this.lineEndChar >= 0) {
                i--;
            } else {
                while (i != this.sourceEnd && !ScriptRuntime.isJSLineTerminator(this.sourceString.charAt(i))) {
                    i++;
                }
            }
            return this.sourceString.substring(this.lineStart, i);
        }
        int i2 = this.sourceCursor - this.lineStart;
        if (this.lineEndChar >= 0) {
            i2--;
        } else {
            while (true) {
                int i3 = this.lineStart + i2;
                if (i3 == this.sourceEnd) {
                    try {
                        if (!fillSourceBuffer()) {
                            break;
                        }
                        i3 = this.lineStart + i2;
                        if (ScriptRuntime.isJSLineTerminator(this.sourceBuffer[i3])) {
                            break;
                        }
                        i2++;
                    } catch (IOException unused) {
                    }
                } else {
                    if (ScriptRuntime.isJSLineTerminator(this.sourceBuffer[i3])) {
                        break;
                        break;
                    }
                    i2++;
                }
            }
        }
        return new String(this.sourceBuffer, this.lineStart, i2);
    }

    private boolean fillSourceBuffer() throws IOException {
        if (this.sourceString != null) {
            Kit.codeBug();
        }
        if (this.sourceEnd == this.sourceBuffer.length) {
            if (this.lineStart != 0 && !isMarkingComment()) {
                char[] cArr = this.sourceBuffer;
                int i = this.lineStart;
                System.arraycopy(cArr, i, cArr, 0, this.sourceEnd - i);
                int i2 = this.sourceEnd;
                int i3 = this.lineStart;
                this.sourceEnd = i2 - i3;
                this.sourceCursor -= i3;
                this.lineStart = 0;
            } else {
                char[] cArr2 = this.sourceBuffer;
                char[] cArr3 = new char[cArr2.length * 2];
                System.arraycopy(cArr2, 0, cArr3, 0, this.sourceEnd);
                this.sourceBuffer = cArr3;
            }
        }
        Reader reader = this.sourceReader;
        char[] cArr4 = this.sourceBuffer;
        int i4 = this.sourceEnd;
        int i5 = reader.read(cArr4, i4, cArr4.length - i4);
        if (i5 < 0) {
            return false;
        }
        this.sourceEnd += i5;
        return true;
    }

    public int getCursor() {
        return this.cursor;
    }

    public int getTokenBeg() {
        return this.tokenBeg;
    }

    public int getTokenEnd() {
        return this.tokenEnd;
    }

    public int getTokenLength() {
        return this.tokenEnd - this.tokenBeg;
    }

    public Token.CommentType getCommentType() {
        return this.commentType;
    }

    private void markCommentStart() {
        markCommentStart("");
    }

    private void markCommentStart(String str) {
        if (!this.parser.compilerEnv.isRecordingComments() || this.sourceReader == null) {
            return;
        }
        this.commentPrefix = str;
        this.commentCursor = this.sourceCursor - 1;
    }

    private boolean isMarkingComment() {
        return this.commentCursor != -1;
    }

    final String getAndResetCurrentComment() {
        if (this.sourceString != null) {
            if (isMarkingComment()) {
                Kit.codeBug();
            }
            return this.sourceString.substring(this.tokenBeg, this.tokenEnd);
        }
        if (!isMarkingComment()) {
            Kit.codeBug();
        }
        StringBuilder sb = new StringBuilder(this.commentPrefix);
        sb.append(this.sourceBuffer, this.commentCursor, getTokenLength() - this.commentPrefix.length());
        this.commentCursor = -1;
        return sb.toString();
    }

    private String convertLastCharToHex(String str) {
        int length = str.length() - 1;
        StringBuffer stringBuffer = new StringBuffer(str.substring(0, length));
        stringBuffer.append("\\u");
        String hexString = Integer.toHexString(str.charAt(length));
        for (int i = 0; i < 4 - hexString.length(); i++) {
            stringBuffer.append('0');
        }
        stringBuffer.append(hexString);
        return stringBuffer.toString();
    }
}
