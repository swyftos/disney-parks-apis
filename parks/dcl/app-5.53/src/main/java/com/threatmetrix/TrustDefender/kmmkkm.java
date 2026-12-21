package com.threatmetrix.TrustDefender;

import android.os.Process;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class kmmkkm {

    /* JADX INFO: renamed from: b04450445044504450445х, reason: contains not printable characters */
    public static int f1844b04450445044504450445 = 0;

    /* JADX INFO: renamed from: b044504450445х0445х, reason: contains not printable characters */
    private static final String f1845b0445044504450445;

    /* JADX INFO: renamed from: b04450445х04450445х, reason: contains not printable characters */
    private static final int f1846b0445044504450445 = 10;

    /* JADX INFO: renamed from: b0445х044504450445х, reason: contains not printable characters */
    private static final int f1847b0445044504450445 = 1024;

    /* JADX INFO: renamed from: b0445хх04450445х, reason: contains not printable characters */
    private static final int f1848b044504450445 = 48;

    /* JADX INFO: renamed from: b0445хххх0445, reason: contains not printable characters */
    public static int f1849b04450445 = 2;

    /* JADX INFO: renamed from: bх0445044504450445х, reason: contains not printable characters */
    public static int f1850b0445044504450445 = 48;

    /* JADX INFO: renamed from: bх0445х04450445х, reason: contains not printable characters */
    private static final int f1851b044504450445 = 120;

    /* JADX INFO: renamed from: bхх044504450445х, reason: contains not printable characters */
    private static final int f1852b044504450445 = 8192;

    /* JADX INFO: renamed from: bххх04450445х, reason: contains not printable characters */
    private static final int f1853b04450445 = 32;

    /* JADX INFO: renamed from: bххххх0445, reason: contains not printable characters */
    public static int f1854b0445 = 1;

    static {
        String strM1514b041D041D041D = kkmkkk.m1514b041D041D041D(kmmkkm.class);
        int i = f1850b0445044504450445;
        if (((f1854b0445 + i) * i) % f1849b04450445 != f1844b04450445044504450445) {
            f1850b0445044504450445 = 87;
            int iM1769b043D043D043D043D043D = m1769b043D043D043D043D043D();
            f1844b04450445044504450445 = iM1769b043D043D043D043D043D;
            int i2 = f1850b0445044504450445;
            if (((f1854b0445 + i2) * i2) % f1849b04450445 != iM1769b043D043D043D043D043D) {
                f1850b0445044504450445 = m1769b043D043D043D043D043D();
                f1844b04450445044504450445 = m1769b043D043D043D043D043D();
            }
        }
        f1845b0445044504450445 = strM1514b041D041D041D;
    }

    /* JADX INFO: renamed from: b043D043D043D043D043Dн, reason: contains not printable characters */
    public static int m1769b043D043D043D043D043D() {
        return 27;
    }

    /* JADX INFO: renamed from: b043D043Dннн043D, reason: contains not printable characters */
    private static int m1770b043D043D043D(char[] cArr, int i, int i2, FileReader fileReader) throws Exception {
        if (i > 0) {
            int i3 = f1850b0445044504450445;
            int i4 = f1854b0445;
            int i5 = f1849b04450445;
            if (((i3 + i4) * i3) % i5 != 0) {
                if ((i3 * (i4 + i3)) % i5 != 0) {
                    f1850b0445044504450445 = 37;
                    f1844b04450445044504450445 = m1769b043D043D043D043D043D();
                }
                f1850b0445044504450445 = 91;
                f1844b04450445044504450445 = m1769b043D043D043D043D043D();
            }
            System.arraycopy(cArr, i, cArr, 0, i2);
        }
        try {
            try {
                int i6 = fileReader.read(cArr, i2, 8192 - i2);
                if (i6 > 0) {
                    return i6;
                }
                try {
                    fileReader.close();
                    return -1;
                } catch (Exception e) {
                    throw e;
                }
            } catch (Exception e2) {
                throw e2;
            }
        } catch (IOException unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: b043Dнннн043D, reason: contains not printable characters */
    private static int m1771b043D043D(char[] cArr, int i) {
        char c;
        do {
            c = cArr[i];
            i++;
        } while (c != ' ');
        int i2 = f1850b0445044504450445;
        if (((f1854b0445 + i2) * i2) % f1849b04450445 != f1844b04450445044504450445) {
            f1850b0445044504450445 = m1769b043D043D043D043D043D();
            f1844b04450445044504450445 = 89;
            if (((m1769b043D043D043D043D043D() + f1854b0445) * m1769b043D043D043D043D043D()) % f1849b04450445 != f1844b04450445044504450445) {
                f1850b0445044504450445 = m1769b043D043D043D043D043D();
                f1844b04450445044504450445 = 46;
            }
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:149:0x0172 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:0x0174 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x0150 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x0150 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x014c A[EDGE_INSN: B:158:0x014c->B:44:0x014c BREAK  A[LOOP:2: B:34:0x0124->B:43:0x0149], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x0149 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x018d A[EDGE_INSN: B:162:0x018d->B:65:0x018d BREAK  A[LOOP:4: B:61:0x0180->B:64:0x0188], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0118  */
    /* JADX WARN: Code duplicated, block: B:31:0x011a  */
    /* JADX WARN: Code duplicated, block: B:37:0x012c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0130  */
    /* JADX WARN: Code duplicated, block: B:42:0x0141  */
    /* JADX WARN: Code duplicated, block: B:47:0x015b A[Catch: ArrayIndexOutOfBoundsException -> 0x025b, TRY_ENTER, TRY_LEAVE, TryCatch #11 {ArrayIndexOutOfBoundsException -> 0x025b, blocks: (B:33:0x011e, B:34:0x0124, B:47:0x015b, B:56:0x0174, B:57:0x0178, B:59:0x017c, B:61:0x0180), top: B:144:0x011e }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0169  */
    /* JADX WARN: Code duplicated, block: B:59:0x017c A[Catch: ArrayIndexOutOfBoundsException -> 0x025b, LOOP:3: B:57:0x0178->B:59:0x017c, LOOP_END, TryCatch #11 {ArrayIndexOutOfBoundsException -> 0x025b, blocks: (B:33:0x011e, B:34:0x0124, B:47:0x015b, B:56:0x0174, B:57:0x0178, B:59:0x017c, B:61:0x0180), top: B:144:0x011e }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0188 A[LOOP:4: B:61:0x0180->B:64:0x0188, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:79:0x01df  */
    /* JADX WARN: Code duplicated, block: B:85:0x0205  */
    /* JADX WARN: Code duplicated, block: B:87:0x0212  */
    /* JADX WARN: Code duplicated, block: B:90:0x021e A[Catch: ArrayIndexOutOfBoundsException -> 0x024b, TRY_ENTER, TryCatch #2 {ArrayIndexOutOfBoundsException -> 0x024b, blocks: (B:66:0x018f, B:68:0x01b7, B:70:0x01bd, B:81:0x01f9, B:83:0x01ff, B:90:0x021e, B:93:0x022a, B:97:0x0250, B:98:0x0254, B:100:0x0256, B:101:0x025a), top: B:127:0x018f, inners: #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0224  */
    /* JADX WARN: Code duplicated, block: B:93:0x022a A[Catch: ArrayIndexOutOfBoundsException -> 0x024b, TryCatch #2 {ArrayIndexOutOfBoundsException -> 0x024b, blocks: (B:66:0x018f, B:68:0x01b7, B:70:0x01bd, B:81:0x01f9, B:83:0x01ff, B:90:0x021e, B:93:0x022a, B:97:0x0250, B:98:0x0254, B:100:0x0256, B:101:0x025a), top: B:127:0x018f, inners: #5, #6 }] */
    /* JADX INFO: renamed from: bн043Dннн043D, reason: contains not printable characters */
    public static ggdgdg.gddgdg m1772b043D043D() throws Exception {
        char c;
        int iM1771b043D043D;
        boolean z;
        char c2;
        int iM1771b043D043D2;
        char c3;
        int iM1771b043D043D3;
        int i;
        int i2;
        String str;
        int i3;
        char c4;
        int i4;
        int iM1770b043D043D043D;
        Character ch = (char) 5;
        String strM1425b043704370437 = wjjjjj.m1425b043704370437("lј<ABSѝўџCHIZѤ", (char) 5, (char) 1);
        Class cls = Character.TYPE;
        try {
            try {
                try {
                    String strConcat = ((String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls).invoke(null, "fd^", (char) 252, (char) 4)).concat((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u001cІgjixЁЀϿ`cbqϺ", 'F', (char) 2), String.class, cls, cls).invoke(null, "~oy:C=D>IFA\u007f\u0005\u0001", ch, (char) 1)).concat((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u001a΅ehgv\u0380Ϳ;^a`o\u0379", (char) 199, (char) 2), String.class, cls, cls).invoke(null, "g,'", 'F', (char) 2));
                    char[] cArr = new char[f1852b044504450445];
                    StringBuilder sb = new StringBuilder();
                    try {
                        sb.append((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("B̮\u000e\u0011\u0010\u001f̨̧̩\u0007\n\t\u0018̢", (char) 143, (char) 5), String.class, cls, cls).invoke(null, "\bJMK@\r", (char) 241, (char) 4));
                        sb.append(Process.myPid());
                        try {
                            sb.append((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\\݂,12C݈݇݉389Jݎ", (char) 252, (char) 4), String.class, cls, cls).invoke(null, "f$\u0017%'", (char) 199, (char) 2));
                            try {
                                FileReader fileReader = new FileReader(sb.toString());
                                int i5 = -1;
                                int i6 = -1;
                                int length = -1;
                                FileReader fileReader2 = fileReader;
                                int i7 = 0;
                                boolean z2 = false;
                                int i8 = 0;
                                int i9 = 0;
                                boolean z3 = false;
                                int length2 = -1;
                                while (true) {
                                    if (fileReader2 == null && i7 < 0) {
                                        break;
                                    }
                                    if (z2) {
                                        do {
                                            try {
                                                c = cArr[i8];
                                                i8++;
                                            } catch (ArrayIndexOutOfBoundsException unused) {
                                            }
                                        } while (c != '\n');
                                        i7 -= i8 - i9;
                                        i9 = i8;
                                        while (fileReader2 != null && i7 < 1024) {
                                            iM1770b043D043D043D = m1770b043D043D043D(cArr, i9, i7, fileReader2);
                                            if (iM1770b043D043D043D < 0) {
                                                fileReader2 = null;
                                            } else {
                                                i7 += iM1770b043D043D043D;
                                            }
                                            i9 = 0;
                                        }
                                        try {
                                            iM1771b043D043D = m1771b043D043D(cArr, i9);
                                            z = false;
                                            while (true) {
                                                c2 = cArr[iM1771b043D043D];
                                                if (c2 != ' ') {
                                                    break;
                                                }
                                                if (c2 == f1851b044504450445) {
                                                    z = true;
                                                }
                                                iM1771b043D043D++;
                                                i4 = f1850b0445044504450445;
                                                if ((i4 * (m1773b043D() + i4)) % f1849b04450445 != 0) {
                                                    f1850b0445044504450445 = m1769b043D043D043D043D043D();
                                                    f1844b04450445044504450445 = 72;
                                                }
                                            }
                                            iM1771b043D043D2 = iM1771b043D043D + 1;
                                            if (!z) {
                                                iM1771b043D043D2 = m1771b043D043D(cArr, m1771b043D043D(cArr, iM1771b043D043D2));
                                                if (cArr[iM1771b043D043D2] == f1848b044504450445) {
                                                    c4 = cArr[iM1771b043D043D2 + 1];
                                                    c3 = SafeJsonPrimitive.NULL_CHAR;
                                                    if (c4 == ' ') {
                                                    }
                                                } else {
                                                    c3 = SafeJsonPrimitive.NULL_CHAR;
                                                }
                                                iM1771b043D043D3 = m1771b043D043D(cArr, iM1771b043D043D2);
                                                while (cArr[iM1771b043D043D3] == c3) {
                                                    iM1771b043D043D3++;
                                                }
                                                i = iM1771b043D043D3;
                                                while (true) {
                                                    i2 = i5;
                                                    if (cArr[i] != '\n') {
                                                        break;
                                                    }
                                                    i++;
                                                    i5 = i2;
                                                }
                                                int i10 = i + 1;
                                                try {
                                                    str = new String(cArr, iM1771b043D043D3, i - iM1771b043D043D3);
                                                    char[] cArr2 = cArr;
                                                    try {
                                                        if (str.startsWith((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437(";ܡ\u000b\u0010\u0011\"ܦܧܨ\u0012\u0017\u0018)ܭ", (char) 241, (char) 4), String.class, cls, cls).invoke(null, "W\u001b \u0019\u0019\t\u0010", (char) 234, ch))) {
                                                            i5 = i2 + 1;
                                                            try {
                                                                try {
                                                                    length2 = (int) (((long) length2) + new File(str).length());
                                                                    i5 = i5;
                                                                    ch = ch;
                                                                } catch (ArrayIndexOutOfBoundsException unused2) {
                                                                    i5 = i5;
                                                                }
                                                            } catch (ArrayIndexOutOfBoundsException unused3) {
                                                            }
                                                        } else {
                                                            try {
                                                                if (str.startsWith((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u000bɸVYXgɳɲɱORQ`ɬ", (char) 234, (char) 5), String.class, cls, cls).invoke(null, "\u000fCCS", (char) 143, ch))) {
                                                                    i6++;
                                                                    i3 = f1850b0445044504450445;
                                                                    if ((i3 * (f1854b0445 + i3)) % f1849b04450445 != 0) {
                                                                        f1850b0445044504450445 = 72;
                                                                        f1844b04450445044504450445 = m1769b043D043D043D043D043D();
                                                                    }
                                                                } else if (str.endsWith(strConcat)) {
                                                                    ch = ch;
                                                                    i5 = i2;
                                                                    z3 = true;
                                                                } else {
                                                                    i6++;
                                                                    length = (int) (((long) length) + new File(str).length());
                                                                }
                                                                i5 = i2;
                                                            } catch (InvocationTargetException e) {
                                                                throw e.getCause();
                                                            }
                                                        }
                                                        ch = ch;
                                                        cArr = cArr2;
                                                        i8 = i10;
                                                        z2 = false;
                                                    } catch (InvocationTargetException e2) {
                                                        throw e2.getCause();
                                                    }
                                                } catch (ArrayIndexOutOfBoundsException unused4) {
                                                    i5 = i2;
                                                }
                                            }
                                            i8 = iM1771b043D043D2;
                                            z2 = true;
                                        } catch (ArrayIndexOutOfBoundsException unused5) {
                                        }
                                    } else {
                                        i7 -= i8 - i9;
                                        i9 = i8;
                                        while (fileReader2 != null) {
                                            iM1770b043D043D043D = m1770b043D043D043D(cArr, i9, i7, fileReader2);
                                            if (iM1770b043D043D043D < 0) {
                                                fileReader2 = null;
                                            } else {
                                                i7 += iM1770b043D043D043D;
                                            }
                                            i9 = 0;
                                        }
                                        iM1771b043D043D = m1771b043D043D(cArr, i9);
                                        z = false;
                                        while (true) {
                                            c2 = cArr[iM1771b043D043D];
                                            if (c2 != ' ') {
                                                break;
                                                break;
                                            }
                                            if (c2 == f1851b044504450445) {
                                                z = true;
                                            }
                                            iM1771b043D043D++;
                                            i4 = f1850b0445044504450445;
                                            if ((i4 * (m1773b043D() + i4)) % f1849b04450445 != 0) {
                                                f1850b0445044504450445 = m1769b043D043D043D043D043D();
                                                f1844b04450445044504450445 = 72;
                                            }
                                        }
                                        iM1771b043D043D2 = iM1771b043D043D + 1;
                                        if (!z) {
                                            iM1771b043D043D2 = m1771b043D043D(cArr, m1771b043D043D(cArr, iM1771b043D043D2));
                                            if (cArr[iM1771b043D043D2] == f1848b044504450445) {
                                                c4 = cArr[iM1771b043D043D2 + 1];
                                                c3 = SafeJsonPrimitive.NULL_CHAR;
                                                if (c4 == ' ') {
                                                }
                                            } else {
                                                c3 = SafeJsonPrimitive.NULL_CHAR;
                                            }
                                            iM1771b043D043D3 = m1771b043D043D(cArr, iM1771b043D043D2);
                                            while (cArr[iM1771b043D043D3] == c3) {
                                                iM1771b043D043D3++;
                                            }
                                            i = iM1771b043D043D3;
                                            while (true) {
                                                i2 = i5;
                                                if (cArr[i] != '\n') {
                                                    break;
                                                    break;
                                                }
                                                i++;
                                                i5 = i2;
                                            }
                                            int i11 = i + 1;
                                            str = new String(cArr, iM1771b043D043D3, i - iM1771b043D043D3);
                                            char[] cArr3 = cArr;
                                            if (str.startsWith((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437(";ܡ\u000b\u0010\u0011\"ܦܧܨ\u0012\u0017\u0018)ܭ", (char) 241, (char) 4), String.class, cls, cls).invoke(null, "W\u001b \u0019\u0019\t\u0010", (char) 234, ch))) {
                                                i5 = i2 + 1;
                                                length2 = (int) (((long) length2) + new File(str).length());
                                                i5 = i5;
                                                ch = ch;
                                            } else {
                                                if (str.startsWith((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u000bɸVYXgɳɲɱORQ`ɬ", (char) 234, (char) 5), String.class, cls, cls).invoke(null, "\u000fCCS", (char) 143, ch))) {
                                                    i6++;
                                                    i3 = f1850b0445044504450445;
                                                    if ((i3 * (f1854b0445 + i3)) % f1849b04450445 != 0) {
                                                        f1850b0445044504450445 = 72;
                                                        f1844b04450445044504450445 = m1769b043D043D043D043D043D();
                                                    }
                                                } else if (str.endsWith(strConcat)) {
                                                    ch = ch;
                                                    i5 = i2;
                                                    z3 = true;
                                                } else {
                                                    i6++;
                                                    length = (int) (((long) length) + new File(str).length());
                                                }
                                                i5 = i2;
                                            }
                                            ch = ch;
                                            cArr = cArr3;
                                            i8 = i11;
                                            z2 = false;
                                        }
                                        i8 = iM1771b043D043D2;
                                        z2 = true;
                                    }
                                }
                                return new ggdgdg.gddgdg(i5, length2, i6, length, z3);
                            } catch (FileNotFoundException unused6) {
                                return new ggdgdg.gddgdg(-1, -1, -1, -1, false);
                            }
                        } catch (InvocationTargetException e3) {
                            throw e3.getCause();
                        }
                    } catch (InvocationTargetException e4) {
                        throw e4.getCause();
                    }
                } catch (InvocationTargetException e5) {
                    throw e5.getCause();
                }
            } catch (InvocationTargetException e6) {
                throw e6.getCause();
            }
        } catch (InvocationTargetException e7) {
            throw e7.getCause();
        }
    }

    /* JADX INFO: renamed from: bннннн043D, reason: contains not printable characters */
    public static int m1773b043D() {
        return 1;
    }
}
