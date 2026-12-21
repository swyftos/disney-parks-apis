package com.threatmetrix.TrustDefender;

import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class kkmkmk {

    /* JADX INFO: renamed from: b044204420442тт0442, reason: contains not printable characters */
    public static int f1582b0442044204420442 = 2;

    /* JADX INFO: renamed from: b0442т0442тт0442, reason: contains not printable characters */
    public static int f1583b044204420442 = 52;

    /* JADX INFO: renamed from: bт04420442тт0442, reason: contains not printable characters */
    public static int f1584b044204420442 = 1;

    /* JADX INFO: renamed from: bтт0442тт0442, reason: contains not printable characters */
    public static final String f1585b04420442;

    /* JADX INFO: renamed from: bттт0442т0442, reason: contains not printable characters */
    public static int f1586b04420442;

    /* JADX INFO: renamed from: b04420442044204420442т, reason: contains not printable characters */
    private final String f1587b04420442044204420442;

    /* JADX INFO: renamed from: b04420442ттт0442, reason: contains not printable characters */
    public final int f1588b044204420442;

    /* JADX INFO: renamed from: b0442тттт0442, reason: contains not printable characters */
    private final long f1589b04420442;

    /* JADX INFO: renamed from: bт0442ттт0442, reason: contains not printable characters */
    public final String f1590b04420442;

    /* JADX INFO: renamed from: bттттт0442, reason: contains not printable characters */
    private final short[] f1591b0442;

    static {
        int i = f1583b044204420442;
        if (((f1584b044204420442 + i) * i) % f1582b0442044204420442 != f1586b04420442) {
            f1583b044204420442 = m1540b041F041F();
            f1586b04420442 = 17;
        }
        String str = f1585b04420442;
        String strM1425b043704370437 = wjjjjj.m1425b043704370437("d͐032A͉͋͊),+:̈́", 'T', (char) 3);
        Class cls = Character.TYPE;
        try {
            String str2 = (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls).invoke(null, str, (char) 153, (char) 5);
            int i2 = f1583b044204420442;
            if (((f1584b044204420442 + i2) * i2) % f1582b0442044204420442 != f1586b04420442) {
                f1583b044204420442 = m1540b041F041F();
                f1586b04420442 = 67;
            }
            f1585b04420442 = str2;
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    public kkmkmk(String str, String str2, short[] sArr, long j, int i) {
        this.f1587b04420442044204420442 = str;
        this.f1588b044204420442 = i;
        this.f1591b0442 = sArr;
        this.f1590b04420442 = str2;
        this.f1589b04420442 = j;
    }

    /* JADX INFO: renamed from: b041F041F041FП041FП, reason: contains not printable characters */
    public static int m1536b041F041F041F041F() {
        return 1;
    }

    /* JADX INFO: renamed from: b041FПП041F041FП, reason: contains not printable characters */
    public static int m1537b041F041F041F() {
        return 2;
    }

    /* JADX INFO: renamed from: bП041FП041F041FП, reason: contains not printable characters */
    private void m1538b041F041F041F(StringBuilder sb, short[] sArr) throws Exception {
        if (this.f1591b0442 == null) {
            return;
        }
        int iM1539b041F041F041F = m1539b041F041F041F(sArr.length);
        int i = f1583b044204420442;
        if ((i * (f1584b044204420442 + i)) % f1582b0442044204420442 != 0) {
            f1583b044204420442 = 87;
            f1586b04420442 = m1540b041F041F();
        }
        for (int i2 = 0; i2 < sArr.length; i2++) {
            if (Arrays.binarySearch(this.f1591b0442, sArr[i2]) >= 0) {
                String hexString = Integer.toHexString(i2);
                if (((m1540b041F041F() + f1584b044204420442) * m1540b041F041F()) % m1537b041F041F041F() != f1586b04420442) {
                    f1583b044204420442 = m1540b041F041F();
                    f1586b04420442 = m1540b041F041F();
                }
                String strM1426b043704370437 = wjjjjj.m1426b043704370437("Gβ\u0013\u0016\u0015$έάΫ\f\u000f\u000e\u001dΦ", (char) 233, 'O', (char) 1);
                Class cls = Character.TYPE;
                try {
                    sb.append(((String) gdddgd.class.getMethod(strM1426b043704370437, String.class, cls, cls).invoke(null, "()*+,-./", (char) 250, (char) 1)).substring(0, iM1539b041F041F041F - hexString.length()));
                    sb.append(hexString);
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                } catch (Exception e2) {
                    throw e2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: bПП041F041F041FП, reason: contains not printable characters */
    public static int m1539b041F041F041F(int i) {
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                f1583b044204420442 = m1540b041F041F();
                try {
                    throw null;
                } catch (Exception unused2) {
                    f1583b044204420442 = m1540b041F041F();
                    while (true) {
                        try {
                            int[] iArr2 = new int[-1];
                        } catch (Exception unused3) {
                            f1583b044204420442 = 85;
                            if (((f1583b044204420442 + f1584b044204420442) * f1583b044204420442) % f1582b0442044204420442 != f1586b04420442) {
                                f1583b044204420442 = 57;
                                f1586b04420442 = 76;
                            }
                            return (35 - Integer.numberOfLeadingZeros(i)) / 4;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: bППП041F041FП, reason: contains not printable characters */
    public static int m1540b041F041F() {
        return 87;
    }

    /* JADX INFO: renamed from: b041F041FП041F041FП, reason: contains not printable characters */
    public String m1541b041F041F041F041F() {
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                f1583b044204420442 = m1540b041F041F();
                return this.f1587b04420442044204420442;
            }
        }
    }

    /* JADX INFO: renamed from: bП041F041FП041FП, reason: contains not printable characters */
    public void m1542b041F041F041F(StringBuilder sb, short[] sArr) {
        String str;
        int i = this.f1588b044204420442;
        Class cls = Character.TYPE;
        if (i > 0) {
            try {
                str = (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("Zق*/0Aهوى167Hَ", (char) 250, (char) 1), String.class, cls, cls).invoke(null, "\u001d", (char) 233, (char) 5);
                int i2 = f1583b044204420442;
                if ((i2 * (f1584b044204420442 + i2)) % f1582b0442044204420442 != 0) {
                    f1583b044204420442 = 24;
                    f1584b044204420442 = m1540b041F041F();
                }
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        } else {
            try {
                try {
                    str = (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("2қҚ|\u007f~\u000eҕҔvyx\bҏ", '\n', 'Y', (char) 1), String.class, cls, cls, cls).invoke(null, "9", '\n', 'Y', (char) 1);
                } catch (InvocationTargetException e3) {
                    throw e3.getCause();
                }
            } catch (Exception e4) {
                throw e4;
            }
        }
        sb.append(str);
        try {
            sb.append((String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("<ҥ\b\u000b\n\u0019ҠҟҞ\u0001\u0004\u0003\u0012ҙ", 'm', (char) 198, (char) 1), String.class, cls, cls).invoke(null, "c", (char) 183, (char) 4));
            String str2 = this.f1587b04420442044204420442;
            if (str2 != null) {
                sb.append(str2);
            }
            if (sArr != null) {
                if (((f1583b044204420442 + m1536b041F041F041F041F()) * f1583b044204420442) % m1537b041F041F041F() != f1586b04420442) {
                    f1583b044204420442 = 2;
                    f1586b04420442 = 66;
                }
                try {
                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\fٳٴ\\absٹٺbghyٿ", (char) 183, (char) 4), String.class, cls, cls, cls).invoke(null, "\u0014", 'm', (char) 198, (char) 1));
                    m1538b041F041F041F(sb, sArr);
                } catch (InvocationTargetException e5) {
                    throw e5.getCause();
                }
            }
        } catch (InvocationTargetException e6) {
            throw e6.getCause();
        }
    }

    public String toString() throws Exception {
        char c = 3;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1587b04420442044204420442);
        String strM1426b043704370437 = wjjjjj.m1426b043704370437("MҸҹ\u001e#$5Ҿҿ$)*;ӄ", (char) 242, (char) 136, (char) 0);
        Class cls = Character.TYPE;
        try {
            sb.append((String) gdddgd.class.getMethod(strM1426b043704370437, String.class, cls, cls, cls).invoke(null, "\u001fR\u001e", (char) 233, 'O', (char) 1));
            sb.append(this.f1590b04420442);
            char c2 = 206;
            try {
                sb.append((String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("\u0015\u05fddij{\u0602\u0603\u0604kpq\u0003؉", (char) 206, (char) 225, (char) 3), String.class, cls, cls).invoke(null, "H\u0001G", 'P', (char) 3));
                sb.append(this.f1589b04420442);
                try {
                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("!Ό\u038bknm|Ά΅ehgv\u0380", '`', (char) 5), String.class, cls, cls, cls).invoke(null, "%\\", (char) 242, (char) 136, (char) 0));
                    String[] strArrM1759b041D041D041D = kmmkkk.m1726b041D041D041D041D().m1759b041D041D041D(this.f1591b0442);
                    if (strArrM1759b041D041D041D != null) {
                        int length = strArrM1759b041D041D041D.length;
                        int i = 0;
                        while (i < length) {
                            String str = strArrM1759b041D041D041D[i];
                            try {
                                sb.append((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("p͛͜;>=L͖͕587F͐", 'P', c), String.class, cls, cls, cls).invoke(null, "m", Character.valueOf(c2), (char) 225, (char) 3));
                                sb.append(str);
                                i++;
                                c = 3;
                                c2 = 206;
                            } catch (InvocationTargetException e) {
                                throw e.getCause();
                            }
                        }
                    }
                    return sb.toString();
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            } catch (InvocationTargetException e3) {
                throw e3.getCause();
            }
        } catch (InvocationTargetException e4) {
            throw e4.getCause();
        }
    }
}
