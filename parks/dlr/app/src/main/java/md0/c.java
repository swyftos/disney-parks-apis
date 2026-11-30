package md0;

import com.google.zxing.h;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import id0.j;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class c {
    private static final char[] b;
    private static final char[] d;
    private static final char[] a = {'*', '*', '*', SafeJsonPrimitive.NULL_CHAR, '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};
    private static final char[] c = {'*', '*', '*', SafeJsonPrimitive.NULL_CHAR, '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
    private static final char[] e = {'`', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '{', '|', '}', '~', 127};

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.C40_ENCODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.TEXT_ENCODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.ANSIX12_ENCODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[b.EDIFACT_ENCODE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[b.BASE256_ENCODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[b.ECI_ENCODE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private enum b {
        PAD_ENCODE,
        ASCII_ENCODE,
        C40_ENCODE,
        TEXT_ENCODE,
        ANSIX12_ENCODE,
        EDIFACT_ENCODE,
        BASE256_ENCODE,
        ECI_ENCODE
    }

    static {
        char[] cArr = {'!', '\"', '#', '$', '%', '&', '\'', '(', ')', '*', '+', ',', '-', '.', '/', ':', ';', '<', '=', '>', '?', '@', '[', '\\', ']', '^', '_'};
        b = cArr;
        d = cArr;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0075  */
    /* JADX WARN: Code duplicated, block: B:25:0x007a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0097  */
    /* JADX WARN: Code duplicated, block: B:38:0x0099  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c6  */
    static id0.e a(byte[] bArr) throws h {
        int i = 5;
        id0.c cVar = new id0.c(bArr);
        j jVar = new j(100);
        boolean z = false;
        StringBuilder sb = new StringBuilder(0);
        ArrayList arrayList = new ArrayList(1);
        b bVarC = b.ASCII_ENCODE;
        HashSet hashSet = new HashSet();
        do {
            b bVar = b.ASCII_ENCODE;
            if (bVarC == bVar) {
                bVarC = c(cVar, jVar, sb, hashSet);
            } else {
                switch (a.a[bVarC.ordinal()]) {
                    case 1:
                        e(cVar, jVar, hashSet);
                        break;
                    case 2:
                        h(cVar, jVar, hashSet);
                        break;
                    case 3:
                        b(cVar, jVar);
                        break;
                    case 4:
                        g(cVar, jVar);
                        break;
                    case 5:
                        d(cVar, jVar, arrayList);
                        break;
                    case 6:
                        f(cVar, jVar);
                        z = true;
                        break;
                    default:
                        throw h.a();
                }
                bVarC = bVar;
            }
            if (bVarC != b.PAD_ENCODE) {
            }
            if (sb.length() > 0) {
                jVar.e(sb);
            }
            if (!z) {
                if (!hashSet.contains(0) && !hashSet.contains(4)) {
                    if (!hashSet.contains(1) || hashSet.contains(5)) {
                        i = 6;
                    } else {
                        i = 4;
                    }
                }
            } else {
                if (hashSet.contains(0) && !hashSet.contains(4)) {
                    if (hashSet.contains(1) || hashSet.contains(5)) {
                        i = 3;
                    } else {
                        i = 1;
                    }
                    String string = jVar.toString();
                    if (arrayList.isEmpty()) {
                        arrayList = null;
                    }
                    return new id0.e(bArr, string, arrayList, null, i);
                }
                i = 2;
            }
            String string2 = jVar.toString();
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            return new id0.e(bArr, string2, arrayList, null, i);
        } while (cVar.a() > 0);
        if (sb.length() > 0) {
            jVar.e(sb);
        }
        if (!z) {
            if (hashSet.contains(0)) {
                i = 2;
            } else {
                i = 2;
            }
            String string3 = jVar.toString();
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            return new id0.e(bArr, string3, arrayList, null, i);
        }
        if (!hashSet.contains(0)) {
            if (hashSet.contains(1)) {
                i = 6;
            } else {
                i = 6;
            }
        }
        String string4 = jVar.toString();
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        return new id0.e(bArr, string4, arrayList, null, i);
    }

    private static void b(id0.c cVar, j jVar) throws h {
        int iD;
        int[] iArr = new int[3];
        while (cVar.a() != 8 && (iD = cVar.d(8)) != 254) {
            i(iD, cVar.d(8), iArr);
            for (int i = 0; i < 3; i++) {
                int i2 = iArr[i];
                if (i2 == 0) {
                    jVar.b('\r');
                } else if (i2 == 1) {
                    jVar.b('*');
                } else if (i2 == 2) {
                    jVar.b('>');
                } else if (i2 == 3) {
                    jVar.b(SafeJsonPrimitive.NULL_CHAR);
                } else if (i2 < 14) {
                    jVar.b((char) (i2 + 44));
                } else {
                    if (i2 >= 40) {
                        throw h.a();
                    }
                    jVar.b((char) (i2 + 51));
                }
            }
            if (cVar.a() <= 0) {
                return;
            }
        }
    }

    private static b c(id0.c cVar, j jVar, StringBuilder sb, Set<Integer> set) throws h {
        boolean z = false;
        do {
            int iD = cVar.d(8);
            if (iD == 0) {
                throw h.a();
            }
            if (iD > 128) {
                if (iD != 129) {
                    if (iD > 229) {
                        switch (iD) {
                            case 230:
                                return b.C40_ENCODE;
                            case 231:
                                return b.BASE256_ENCODE;
                            case 232:
                                set.add(Integer.valueOf(jVar.i()));
                                jVar.b((char) 29);
                                break;
                            case 233:
                            case 234:
                                break;
                            case 235:
                                z = true;
                                break;
                            case 236:
                                jVar.d("[)>\u001e05\u001d");
                                sb.insert(0, "\u001e\u0004");
                                break;
                            case 237:
                                jVar.d("[)>\u001e06\u001d");
                                sb.insert(0, "\u001e\u0004");
                                break;
                            case 238:
                                return b.ANSIX12_ENCODE;
                            case 239:
                                return b.TEXT_ENCODE;
                            case 240:
                                return b.EDIFACT_ENCODE;
                            case 241:
                                return b.ECI_ENCODE;
                            default:
                                if (iD != 254 || cVar.a() != 0) {
                                    throw h.a();
                                }
                                break;
                        }
                    } else {
                        int i = iD - 130;
                        if (i < 10) {
                            jVar.b('0');
                        }
                        jVar.c(i);
                    }
                } else {
                    return b.PAD_ENCODE;
                }
            } else {
                if (z) {
                    iD += Gestures.TYPE_LONG_PRESS;
                }
                jVar.b((char) (iD - 1));
                return b.ASCII_ENCODE;
            }
        } while (cVar.a() > 0);
        return b.ASCII_ENCODE;
    }

    private static void d(id0.c cVar, j jVar, Collection<byte[]> collection) throws h {
        int iC = cVar.c();
        int i = iC + 2;
        int iJ = j(cVar.d(8), iC + 1);
        if (iJ == 0) {
            iJ = cVar.a() / 8;
        } else if (iJ >= 250) {
            iJ = ((iJ - 249) * AnalyticsEvent.EVENT_TYPE_LIMIT) + j(cVar.d(8), i);
            i = iC + 3;
        }
        if (iJ < 0) {
            throw h.a();
        }
        byte[] bArr = new byte[iJ];
        int i2 = 0;
        while (i2 < iJ) {
            if (cVar.a() < 8) {
                throw h.a();
            }
            bArr[i2] = (byte) j(cVar.d(8), i);
            i2++;
            i++;
        }
        collection.add(bArr);
        jVar.d(new String(bArr, StandardCharsets.ISO_8859_1));
    }

    private static void e(id0.c cVar, j jVar, Set<Integer> set) throws h {
        int iD;
        int[] iArr = new int[3];
        boolean z = false;
        int i = 0;
        while (cVar.a() != 8 && (iD = cVar.d(8)) != 254) {
            i(iD, cVar.d(8), iArr);
            for (int i2 = 0; i2 < 3; i2++) {
                int i3 = iArr[i2];
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            char[] cArr = b;
                            if (i3 < cArr.length) {
                                char c2 = cArr[i3];
                                if (z) {
                                    jVar.b((char) (c2 + 128));
                                    z = false;
                                } else {
                                    jVar.b(c2);
                                }
                            } else if (i3 == 27) {
                                set.add(Integer.valueOf(jVar.i()));
                                jVar.b((char) 29);
                            } else {
                                if (i3 != 30) {
                                    throw h.a();
                                }
                                z = true;
                            }
                        } else {
                            if (i != 3) {
                                throw h.a();
                            }
                            if (z) {
                                jVar.b((char) (i3 + 224));
                                z = false;
                            } else {
                                jVar.b((char) (i3 + 96));
                            }
                        }
                    } else if (z) {
                        jVar.b((char) (i3 + Gestures.TYPE_LONG_PRESS));
                        z = false;
                    } else {
                        jVar.b((char) i3);
                    }
                    i = 0;
                } else if (i3 < 3) {
                    i = i3 + 1;
                } else {
                    char[] cArr2 = a;
                    if (i3 >= cArr2.length) {
                        throw h.a();
                    }
                    char c3 = cArr2[i3];
                    if (z) {
                        jVar.b((char) (c3 + 128));
                        z = false;
                    } else {
                        jVar.b(c3);
                    }
                }
            }
            if (cVar.a() <= 0) {
                return;
            }
        }
    }

    private static void f(id0.c cVar, j jVar) throws h {
        if (cVar.a() < 8) {
            throw h.a();
        }
        int iD = cVar.d(8);
        if (iD <= 127) {
            jVar.f(iD - 1);
        }
    }

    private static void g(id0.c cVar, j jVar) {
        while (cVar.a() > 16) {
            for (int i = 0; i < 4; i++) {
                int iD = cVar.d(6);
                if (iD == 31) {
                    int iB = 8 - cVar.b();
                    if (iB != 8) {
                        cVar.d(iB);
                        return;
                    }
                    return;
                }
                if ((iD & 32) == 0) {
                    iD |= 64;
                }
                jVar.b((char) iD);
            }
            if (cVar.a() <= 0) {
                return;
            }
        }
    }

    private static void h(id0.c cVar, j jVar, Set<Integer> set) throws h {
        int iD;
        int[] iArr = new int[3];
        boolean z = false;
        int i = 0;
        while (cVar.a() != 8 && (iD = cVar.d(8)) != 254) {
            i(iD, cVar.d(8), iArr);
            for (int i2 = 0; i2 < 3; i2++) {
                int i3 = iArr[i2];
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            char[] cArr = d;
                            if (i3 < cArr.length) {
                                char c2 = cArr[i3];
                                if (z) {
                                    jVar.b((char) (c2 + 128));
                                    z = false;
                                } else {
                                    jVar.b(c2);
                                }
                            } else if (i3 == 27) {
                                set.add(Integer.valueOf(jVar.i()));
                                jVar.b((char) 29);
                            } else {
                                if (i3 != 30) {
                                    throw h.a();
                                }
                                z = true;
                            }
                        } else {
                            if (i != 3) {
                                throw h.a();
                            }
                            char[] cArr2 = e;
                            if (i3 >= cArr2.length) {
                                throw h.a();
                            }
                            char c3 = cArr2[i3];
                            if (z) {
                                jVar.b((char) (c3 + 128));
                                z = false;
                            } else {
                                jVar.b(c3);
                            }
                        }
                    } else if (z) {
                        jVar.b((char) (i3 + Gestures.TYPE_LONG_PRESS));
                        z = false;
                    } else {
                        jVar.b((char) i3);
                    }
                    i = 0;
                } else if (i3 < 3) {
                    i = i3 + 1;
                } else {
                    char[] cArr3 = c;
                    if (i3 >= cArr3.length) {
                        throw h.a();
                    }
                    char c4 = cArr3[i3];
                    if (z) {
                        jVar.b((char) (c4 + 128));
                        z = false;
                    } else {
                        jVar.b(c4);
                    }
                }
            }
            if (cVar.a() <= 0) {
                return;
            }
        }
    }

    private static void i(int i, int i2, int[] iArr) {
        int i3 = ((i << 8) + i2) - 1;
        int i4 = i3 / 1600;
        iArr[0] = i4;
        int i5 = i3 - (i4 * 1600);
        int i6 = i5 / 40;
        iArr[1] = i6;
        iArr[2] = i5 - (i6 * 40);
    }

    private static int j(int i, int i2) {
        int i3 = i - (((i2 * 149) % 255) + 1);
        return i3 >= 0 ? i3 : i3 + 256;
    }
}
