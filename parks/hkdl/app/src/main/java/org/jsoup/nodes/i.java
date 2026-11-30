package org.jsoup.nodes;

import java.io.IOException;
import java.nio.charset.CharsetEncoder;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class i {
    private static final char[] a = {AbstractJsonLexerKt.COMMA, ';'};
    private static final HashMap<String, String> b = new HashMap<>();
    private static final f.a c = new f.a();

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.ascii.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.utf.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    enum b {
        ascii,
        utf,
        fallback;

        static b byName(String str) {
            if (str.equals("US-ASCII")) {
                return ascii;
            }
            return str.startsWith("UTF-") ? utf : fallback;
        }
    }

    public enum c {
        xhtml(j.a, 4),
        base(j.b, 106),
        extended(j.c, 2125);

        private int[] codeKeys;
        private int[] codeVals;
        private String[] nameKeys;
        private String[] nameVals;

        c(String str, int i) {
            i.h(this, str, i);
        }

        private int size() {
            return this.nameKeys.length;
        }

        int codepointForName(String str) {
            int iBinarySearch = Arrays.binarySearch(this.nameKeys, str);
            if (iBinarySearch >= 0) {
                return this.codeVals[iBinarySearch];
            }
            return -1;
        }

        String nameForCodepoint(int i) {
            int iBinarySearch = Arrays.binarySearch(this.codeKeys, i);
            if (iBinarySearch < 0) {
                return "";
            }
            String[] strArr = this.nameVals;
            if (iBinarySearch < strArr.length - 1) {
                int i2 = iBinarySearch + 1;
                if (this.codeKeys[i2] == i) {
                    return strArr[i2];
                }
            }
            return strArr[iBinarySearch];
        }
    }

    private static void b(Appendable appendable, c cVar, int i) throws IOException {
        String strNameForCodepoint = cVar.nameForCodepoint(i);
        if ("".equals(strNameForCodepoint)) {
            appendable.append("&#x").append(Integer.toHexString(i)).append(';');
        } else {
            appendable.append(Typography.amp).append(strNameForCodepoint).append(';');
        }
    }

    private static boolean c(b bVar, char c2, CharsetEncoder charsetEncoder) {
        int i = a.a[bVar.ordinal()];
        if (i == 1) {
            return c2 < 128;
        }
        if (i != 2) {
            return charsetEncoder.canEncode(c2);
        }
        return true;
    }

    public static int d(String str, int[] iArr) {
        String str2 = b.get(str);
        if (str2 != null) {
            iArr[0] = str2.codePointAt(0);
            iArr[1] = str2.codePointAt(1);
            return 2;
        }
        int iCodepointForName = c.extended.codepointForName(str);
        if (iCodepointForName == -1) {
            return 0;
        }
        iArr[0] = iCodepointForName;
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:18:0x003c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    /* JADX WARN: Code duplicated, block: B:22:0x0044  */
    /* JADX WARN: Code duplicated, block: B:24:0x0048  */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0064  */
    /* JADX WARN: Code duplicated, block: B:34:0x006a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0072  */
    /* JADX WARN: Code duplicated, block: B:37:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x0081  */
    /* JADX WARN: Code duplicated, block: B:43:0x0087  */
    /* JADX WARN: Code duplicated, block: B:44:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x008f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0095  */
    /* JADX WARN: Code duplicated, block: B:47:0x0099  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ac  */
    static void e(Appendable appendable, String str, f.a aVar, boolean z, boolean z2, boolean z3) throws IOException {
        String str2;
        char c2;
        c cVarE = aVar.e();
        CharsetEncoder charsetEncoderD = aVar.d();
        b bVar = aVar.d;
        int length = str.length();
        int iCharCount = 0;
        boolean z4 = false;
        boolean z5 = false;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (z2) {
                if (!aq0.b.i(iCodePointAt)) {
                    z5 = false;
                    z4 = true;
                    if (iCodePointAt < 65536) {
                        c2 = (char) iCodePointAt;
                        if (c2 != '\"') {
                            if (c2 != '&') {
                                appendable.append("&amp;");
                            } else if (c2 != '<') {
                                if (c2 != '>') {
                                    if (c2 != 160) {
                                        if (c(bVar, c2, charsetEncoderD)) {
                                            appendable.append(c2);
                                        } else {
                                            b(appendable, cVarE, iCodePointAt);
                                        }
                                    } else if (cVarE != c.xhtml) {
                                        appendable.append("&nbsp;");
                                    } else {
                                        appendable.append("&#xa0;");
                                    }
                                } else if (z) {
                                    appendable.append(c2);
                                } else {
                                    appendable.append("&gt;");
                                }
                            } else if (z) {
                                appendable.append("&lt;");
                            } else {
                                appendable.append("&lt;");
                            }
                        } else if (z) {
                            appendable.append("&quot;");
                        } else {
                            appendable.append(c2);
                        }
                    } else {
                        str2 = new String(Character.toChars(iCodePointAt));
                        if (charsetEncoderD.canEncode(str2)) {
                            appendable.append(str2);
                        } else {
                            b(appendable, cVarE, iCodePointAt);
                        }
                    }
                } else if ((!z3 || z4) && !z5) {
                    appendable.append(' ');
                    z5 = true;
                }
            } else if (iCodePointAt < 65536) {
                c2 = (char) iCodePointAt;
                if (c2 != '\"') {
                    if (c2 != '&') {
                        appendable.append("&amp;");
                    } else if (c2 != '<') {
                        if (c2 != '>') {
                            if (c2 != 160) {
                                if (c(bVar, c2, charsetEncoderD)) {
                                    appendable.append(c2);
                                } else {
                                    b(appendable, cVarE, iCodePointAt);
                                }
                            } else if (cVarE != c.xhtml) {
                                appendable.append("&nbsp;");
                            } else {
                                appendable.append("&#xa0;");
                            }
                        } else if (z) {
                            appendable.append("&gt;");
                        } else {
                            appendable.append(c2);
                        }
                    } else if (z || cVarE == c.xhtml) {
                        appendable.append("&lt;");
                    } else {
                        appendable.append(c2);
                    }
                } else if (z) {
                    appendable.append("&quot;");
                } else {
                    appendable.append(c2);
                }
            } else {
                str2 = new String(Character.toChars(iCodePointAt));
                if (charsetEncoderD.canEncode(str2)) {
                    appendable.append(str2);
                } else {
                    b(appendable, cVarE, iCodePointAt);
                }
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
    }

    public static boolean f(String str) {
        return c.base.codepointForName(str) != -1;
    }

    public static boolean g(String str) {
        return c.extended.codepointForName(str) != -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void h(c cVar, String str, int i) {
        int i2;
        cVar.nameKeys = new String[i];
        cVar.codeVals = new int[i];
        cVar.codeKeys = new int[i];
        cVar.nameVals = new String[i];
        org.jsoup.parser.a aVar = new org.jsoup.parser.a(str);
        int i3 = 0;
        while (!aVar.t()) {
            String strM = aVar.m('=');
            aVar.a();
            int i4 = Integer.parseInt(aVar.o(a), 36);
            char cS = aVar.s();
            aVar.a();
            if (cS == ',') {
                i2 = Integer.parseInt(aVar.m(';'), 36);
                aVar.a();
            } else {
                i2 = -1;
            }
            int i5 = Integer.parseInt(aVar.m(Typography.amp), 36);
            aVar.a();
            cVar.nameKeys[i3] = strM;
            cVar.codeVals[i3] = i4;
            cVar.codeKeys[i5] = i4;
            cVar.nameVals[i5] = strM;
            if (i2 != -1) {
                b.put(strM, new String(new int[]{i4, i2}, 0, 2));
            }
            i3++;
        }
        zp0.b.d(i3 == i, "Unexpected count of entities loaded");
    }
}
