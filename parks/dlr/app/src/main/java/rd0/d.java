package rd0;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class d extends s {

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[c.a.values().length];
            b = iArr;
            try {
                iArr[c.a.A.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[c.a.B.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[c.a.C.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[c.b.values().length];
            a = iArr2;
            try {
                iArr2[c.b.A.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[c.b.B.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[c.b.C.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[c.b.SHIFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private enum b {
        UNCODABLE,
        ONE_DIGIT,
        TWO_DIGITS,
        FNC_1
    }

    private static final class c {
        private int[][] a;
        private b[][] b;

        private enum a {
            A,
            B,
            C,
            NONE
        }

        private enum b {
            A,
            B,
            C,
            SHIFT,
            NONE
        }

        private c() {
        }

        private static void b(Collection<int[]> collection, int i, int[] iArr, int[] iArr2, int i2) {
            collection.add(rd0.c.a[i]);
            if (i2 != 0) {
                iArr2[0] = iArr2[0] + 1;
            }
            iArr[0] = iArr[0] + (i * iArr2[0]);
        }

        private boolean c(CharSequence charSequence, a aVar, int i) {
            int i2;
            char cCharAt = charSequence.charAt(i);
            int i3 = a.b[aVar.ordinal()];
            if (i3 == 1) {
                return cCharAt == 241 || cCharAt == 242 || cCharAt == 243 || cCharAt == 244 || " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001fÿ".indexOf(cCharAt) >= 0;
            }
            if (i3 == 2) {
                return cCharAt == 241 || cCharAt == 242 || cCharAt == 243 || cCharAt == 244 || " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u007fÿ".indexOf(cCharAt) >= 0;
            }
            if (i3 != 3) {
                return false;
            }
            return cCharAt == 241 || ((i2 = i + 1) < charSequence.length() && f(cCharAt) && f(charSequence.charAt(i2)));
        }

        private int d(CharSequence charSequence, a aVar, int i) {
            int iD;
            int iD2;
            int i2 = this.a[aVar.ordinal()][i];
            if (i2 > 0) {
                return i2;
            }
            b bVar = b.NONE;
            int i3 = i + 1;
            int i4 = 0;
            boolean z = i3 >= charSequence.length();
            a[] aVarArr = {a.A, a.B};
            int i5 = Integer.MAX_VALUE;
            while (true) {
                if (i4 > 1) {
                    break;
                }
                if (c(charSequence, aVarArr[i4], i)) {
                    b bVarValueOf = b.NONE;
                    a aVar2 = aVarArr[i4];
                    if (aVar != aVar2) {
                        bVarValueOf = b.valueOf(aVar2.toString());
                        iD2 = 2;
                    } else {
                        iD2 = 1;
                    }
                    if (!z) {
                        iD2 += d(charSequence, aVarArr[i4], i3);
                    }
                    if (iD2 < i5) {
                        bVar = bVarValueOf;
                        i5 = iD2;
                    }
                    if (aVar == aVarArr[(i4 + 1) % 2]) {
                        b bVar2 = b.SHIFT;
                        int iD3 = z ? 2 : 2 + d(charSequence, aVar, i3);
                        if (iD3 < i5) {
                            i5 = iD3;
                            bVar = bVar2;
                        }
                    }
                }
                i4++;
            }
            a aVar3 = a.C;
            if (c(charSequence, aVar3, i)) {
                b bVar3 = b.NONE;
                if (aVar != aVar3) {
                    bVar3 = b.C;
                    iD = 2;
                } else {
                    iD = 1;
                }
                int i6 = (charSequence.charAt(i) != 241 ? 2 : 1) + i;
                if (i6 < charSequence.length()) {
                    iD += d(charSequence, aVar3, i6);
                }
                if (iD < i5) {
                    bVar = bVar3;
                    i5 = iD;
                }
            }
            if (i5 != Integer.MAX_VALUE) {
                this.a[aVar.ordinal()][i] = i5;
                this.b[aVar.ordinal()][i] = bVar;
                return i5;
            }
            throw new IllegalArgumentException("Bad character in input: ASCII value=" + ((int) charSequence.charAt(i)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:30:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:32:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:33:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:35:0x00be  */
        /* JADX WARN: Code duplicated, block: B:36:0x00c0  */
        /* JADX WARN: Code duplicated, block: B:38:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:39:0x00ce  */
        /* JADX WARN: Code duplicated, block: B:49:0x00e1  */
        /* JADX WARN: Code duplicated, block: B:50:0x00e4  */
        /* JADX WARN: Code duplicated, block: B:51:0x00e7  */
        /* JADX WARN: Code duplicated, block: B:69:0x00ff A[SYNTHETIC] */
        public boolean[] e(String str) {
            boolean z;
            a aVar;
            int i;
            boolean z2 = false;
            this.a = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 4, str.length());
            this.b = (b[][]) Array.newInstance((Class<?>) b.class, 4, str.length());
            a aVar2 = a.NONE;
            d(str, aVar2, 0);
            ArrayList arrayList = new ArrayList();
            int[] iArr = {0};
            int[] iArr2 = {1};
            int length = str.length();
            int i2 = 0;
            while (i2 < length) {
                b bVar = this.b[aVar2.ordinal()][i2];
                int i3 = a.a[bVar.ordinal()];
                int iCharAt = 101;
                if (i3 == 1) {
                    z = z2;
                    aVar = a.A;
                    b(arrayList, i2 == 0 ? 103 : 101, iArr, iArr2, i2);
                } else if (i3 != 2) {
                    z = z2;
                    if (i3 == 3) {
                        aVar = a.C;
                        b(arrayList, i2 == 0 ? 105 : 99, iArr, iArr2, i2);
                    } else if (i3 == 4) {
                        b(arrayList, 98, iArr, iArr2, i2);
                    }
                    if (aVar2 == a.C) {
                        switch (str.charAt(i2)) {
                            case 241:
                                iCharAt = 102;
                                break;
                            case 242:
                                iCharAt = 97;
                                break;
                            case 243:
                                iCharAt = 96;
                                break;
                            case 244:
                                if ((aVar2 != a.A || bVar == b.SHIFT) && (aVar2 != a.B || bVar != b.SHIFT)) {
                                }
                                break;
                            default:
                                iCharAt = str.charAt(i2) - ' ';
                                break;
                        }
                        if (((aVar2 != a.A && bVar != b.SHIFT) || (aVar2 == a.B && bVar == b.SHIFT)) && iCharAt < 0) {
                        }
                        b(arrayList, iCharAt, iArr, iArr2, i2);
                    } else if (str.charAt(i2) == 241) {
                        b(arrayList, 102, iArr, iArr2, i2);
                    } else {
                        b(arrayList, Integer.parseInt(str.substring(i2, i2 + 2)), iArr, iArr2, i2);
                        i = i2 + 1;
                        if (i < length) {
                            i2 = i;
                        }
                    }
                    i2++;
                    z2 = z;
                } else {
                    z = z2;
                    aVar = a.B;
                    b(arrayList, i2 == 0 ? 104 : 100, iArr, iArr2, i2);
                }
                aVar2 = aVar;
                if (aVar2 == a.C) {
                    switch (str.charAt(i2)) {
                        case 241:
                            iCharAt = 102;
                            break;
                        case 242:
                            iCharAt = 97;
                            break;
                        case 243:
                            iCharAt = 96;
                            break;
                        case 244:
                            iCharAt = aVar2 != a.A ? 100 : 100;
                            break;
                        default:
                            iCharAt = str.charAt(i2) - ' ';
                            break;
                    }
                    iCharAt = aVar2 != a.A ? iCharAt + 96 : iCharAt + 96;
                    b(arrayList, iCharAt, iArr, iArr2, i2);
                } else if (str.charAt(i2) == 241) {
                    b(arrayList, 102, iArr, iArr2, i2);
                } else {
                    b(arrayList, Integer.parseInt(str.substring(i2, i2 + 2)), iArr, iArr2, i2);
                    i = i2 + 1;
                    if (i < length) {
                        i2 = i;
                    }
                }
                i2++;
                z2 = z;
            }
            this.a = null;
            this.b = null;
            return d.m(arrayList, iArr[z2 ? 1 : 0]);
        }

        private static boolean f(char c) {
            return c >= '0' && c <= '9';
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    private static int i(String str, Map<com.google.zxing.g, ?> map) {
        int length = str.length();
        if (length < 1 || length > 80) {
            throw new IllegalArgumentException("Contents length should be between 1 and 80 characters, but got " + length);
        }
        int i = -1;
        if (map != null) {
            com.google.zxing.g gVar = com.google.zxing.g.FORCE_CODE_SET;
            if (map.containsKey(gVar)) {
                String string = map.get(gVar).toString();
                string.getClass();
                switch (string) {
                    case "A":
                        i = 101;
                        break;
                    case "B":
                        i = 100;
                        break;
                    case "C":
                        i = 99;
                        break;
                    default:
                        throw new IllegalArgumentException("Unsupported code set hint: " + string);
                }
            }
        }
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            switch (cCharAt) {
                case 241:
                case 242:
                case 243:
                case 244:
                    break;
                default:
                    if (cCharAt > 127) {
                        throw new IllegalArgumentException("Bad character in input: ASCII value=" + ((int) cCharAt));
                    }
                    break;
            }
            switch (i) {
                case 99:
                    if (cCharAt < '0' || ((cCharAt > '9' && cCharAt <= 127) || cCharAt == 242 || cCharAt == 243 || cCharAt == 244)) {
                        throw new IllegalArgumentException("Bad character in input for forced code set C: ASCII value=" + ((int) cCharAt));
                    }
                    break;
                    break;
                case ComposeSessionReplayConstants.Defaults.DEFAULT_PLACEHOLDER_SIZE /* 100 */:
                    if (cCharAt < ' ') {
                        throw new IllegalArgumentException("Bad character in input for forced code set B: ASCII value=" + ((int) cCharAt));
                    }
                    break;
                    break;
                case 101:
                    if (cCharAt > '_' && cCharAt <= 127) {
                        throw new IllegalArgumentException("Bad character in input for forced code set A: ASCII value=" + ((int) cCharAt));
                    }
                    break;
                    break;
            }
        }
        return i;
    }

    private static int j(CharSequence charSequence, int i, int i2) {
        b bVarL;
        b bVarL2;
        char cCharAt;
        b bVarL3 = l(charSequence, i);
        b bVar = b.ONE_DIGIT;
        if (bVarL3 == bVar) {
            return i2 == 101 ? 101 : 100;
        }
        b bVar2 = b.UNCODABLE;
        if (bVarL3 == bVar2) {
            return (i >= charSequence.length() || ((cCharAt = charSequence.charAt(i)) >= ' ' && (i2 != 101 || (cCharAt >= '`' && (cCharAt < 241 || cCharAt > 244))))) ? 100 : 101;
        }
        if (i2 == 101 && bVarL3 == b.FNC_1) {
            return 101;
        }
        if (i2 == 99) {
            return 99;
        }
        if (i2 != 100) {
            if (bVarL3 == b.FNC_1) {
                bVarL3 = l(charSequence, i + 1);
            }
            return bVarL3 == b.TWO_DIGITS ? 99 : 100;
        }
        b bVar3 = b.FNC_1;
        if (bVarL3 == bVar3 || (bVarL = l(charSequence, i + 2)) == bVar2 || bVarL == bVar) {
            return 100;
        }
        if (bVarL == bVar3) {
            return l(charSequence, i + 3) == b.TWO_DIGITS ? 99 : 100;
        }
        int i3 = i + 4;
        while (true) {
            bVarL2 = l(charSequence, i3);
            if (bVarL2 != b.TWO_DIGITS) {
                break;
            }
            i3 += 2;
        }
        return bVarL2 == b.ONE_DIGIT ? 100 : 99;
    }

    private static boolean[] k(String str, int i) {
        int length = str.length();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1;
        while (i2 < length) {
            int iJ = i == -1 ? j(str, i2, i4) : i;
            int iCharAt = 100;
            if (iJ == i4) {
                switch (str.charAt(i2)) {
                    case 241:
                        iCharAt = 102;
                        break;
                    case 242:
                        iCharAt = 97;
                        break;
                    case 243:
                        iCharAt = 96;
                        break;
                    case 244:
                        if (i4 == 101) {
                            iCharAt = 101;
                        }
                        break;
                    default:
                        if (i4 == 100) {
                            iCharAt = str.charAt(i2) - ' ';
                        } else if (i4 == 101) {
                            char cCharAt = str.charAt(i2);
                            iCharAt = cCharAt - ' ';
                            if (iCharAt < 0) {
                                iCharAt = cCharAt + '@';
                            }
                        } else {
                            int i6 = i2 + 1;
                            if (i6 == length) {
                                throw new IllegalArgumentException("Bad number of characters for digit only encoding.");
                            }
                            iCharAt = Integer.parseInt(str.substring(i2, i2 + 2));
                            i2 = i6;
                        }
                        break;
                }
                i2++;
            } else {
                if (i4 == 0) {
                    iCharAt = iJ != 100 ? iJ != 101 ? 105 : 103 : 104;
                } else {
                    iCharAt = iJ;
                }
                i4 = iJ;
            }
            arrayList.add(rd0.c.a[iCharAt]);
            i3 += iCharAt * i5;
            if (i2 != 0) {
                i5++;
            }
        }
        return m(arrayList, i3);
    }

    private static b l(CharSequence charSequence, int i) {
        int length = charSequence.length();
        if (i >= length) {
            return b.UNCODABLE;
        }
        char cCharAt = charSequence.charAt(i);
        if (cCharAt == 241) {
            return b.FNC_1;
        }
        if (cCharAt < '0' || cCharAt > '9') {
            return b.UNCODABLE;
        }
        int i2 = i + 1;
        if (i2 >= length) {
            return b.ONE_DIGIT;
        }
        char cCharAt2 = charSequence.charAt(i2);
        return (cCharAt2 < '0' || cCharAt2 > '9') ? b.ONE_DIGIT : b.TWO_DIGITS;
    }

    static boolean[] m(Collection<int[]> collection, int i) {
        int[][] iArr = rd0.c.a;
        collection.add(iArr[i % 103]);
        collection.add(iArr[106]);
        int iB = 0;
        int i2 = 0;
        for (int[] iArr2 : collection) {
            for (int i3 : iArr2) {
                i2 += i3;
            }
        }
        boolean[] zArr = new boolean[i2];
        Iterator<int[]> it = collection.iterator();
        while (it.hasNext()) {
            iB += s.b(zArr, iB, it.next(), true);
        }
        return zArr;
    }

    @Override // rd0.s
    public boolean[] d(String str) {
        return e(str, null);
    }

    @Override // rd0.s
    public boolean[] e(String str, Map<com.google.zxing.g, ?> map) {
        int i = i(str, map);
        if (map != null) {
            com.google.zxing.g gVar = com.google.zxing.g.CODE128_COMPACT;
            if (map.containsKey(gVar) && Boolean.parseBoolean(map.get(gVar).toString())) {
                return new c(null).e(str);
            }
        }
        return k(str, i);
    }

    @Override // rd0.s
    protected Collection<com.google.zxing.a> g() {
        return Collections.singleton(com.google.zxing.a.CODE_128);
    }
}
