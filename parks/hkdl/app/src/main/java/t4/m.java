package t4;

import java.io.PrintWriter;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f21985a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static char[] f21986b = new char[24];

    private static int a(int i6, int i7, boolean z6, int i8) {
        if (i6 > 99 || (z6 && i8 >= 3)) {
            return i7 + 3;
        }
        if (i6 > 9 || (z6 && i8 >= 2)) {
            return i7 + 2;
        }
        if (z6 || i6 > 0) {
            return i7 + 1;
        }
        return 0;
    }

    public static void b(long j6, long j7, PrintWriter printWriter) {
        if (j6 == 0) {
            printWriter.print("--");
        } else {
            d(j6 - j7, printWriter, 0);
        }
    }

    public static void c(long j6, PrintWriter printWriter) {
        d(j6, printWriter, 0);
    }

    public static void d(long j6, PrintWriter printWriter, int i6) {
        synchronized (f21985a) {
            printWriter.print(new String(f21986b, 0, f(j6, i6)));
        }
    }

    public static void e(long j6, StringBuilder sb) {
        synchronized (f21985a) {
            sb.append(f21986b, 0, f(j6, 0));
        }
    }

    private static int f(long j6, int i6) {
        char c7;
        int i7;
        int i8;
        int i9;
        int i10;
        long j7 = j6;
        if (f21986b.length < i6) {
            f21986b = new char[i6];
        }
        char[] cArr = f21986b;
        if (j7 == 0) {
            int i11 = i6 - 1;
            while (i11 > 0) {
                cArr[0] = ' ';
            }
            cArr[0] = '0';
            return 1;
        }
        if (j7 > 0) {
            c7 = '+';
        } else {
            j7 = -j7;
            c7 = '-';
        }
        int i12 = (int) (j7 % 1000);
        int iFloor = (int) Math.floor(j7 / 1000);
        if (iFloor > 86400) {
            i7 = iFloor / 86400;
            iFloor -= 86400 * i7;
        } else {
            i7 = 0;
        }
        if (iFloor > 3600) {
            i8 = iFloor / 3600;
            iFloor -= i8 * 3600;
        } else {
            i8 = 0;
        }
        if (iFloor > 60) {
            int i13 = iFloor / 60;
            iFloor -= i13 * 60;
            i9 = i13;
        } else {
            i9 = 0;
        }
        if (i6 != 0) {
            int iA = a(i7, 1, false, 0);
            int iA2 = iA + a(i8, 1, iA > 0, 2);
            int iA3 = iA2 + a(i9, 1, iA2 > 0, 2);
            int iA4 = iA3 + a(iFloor, 1, iA3 > 0, 2);
            i10 = 0;
            for (int iA5 = iA4 + a(i12, 2, true, iA4 > 0 ? 3 : 0) + 1; iA5 < i6; iA5++) {
                cArr[i10] = ' ';
                i10++;
            }
        } else {
            i10 = 0;
        }
        cArr[i10] = c7;
        int i14 = i10 + 1;
        boolean z6 = i6 != 0;
        int iG = g(cArr, i7, 'd', i14, false, 0);
        int iG2 = g(cArr, i8, 'h', iG, iG != i14, z6 ? 2 : 0);
        int iG3 = g(cArr, i9, 'm', iG2, iG2 != i14, z6 ? 2 : 0);
        int iG4 = g(cArr, iFloor, 's', iG3, iG3 != i14, z6 ? 2 : 0);
        int iG5 = g(cArr, i12, 'm', iG4, true, (!z6 || iG4 == i14) ? 0 : 3);
        cArr[iG5] = 's';
        return iG5 + 1;
    }

    private static int g(char[] cArr, int i6, char c7, int i7, boolean z6, int i8) {
        int i9;
        if (!z6 && i6 <= 0) {
            return i7;
        }
        if ((!z6 || i8 < 3) && i6 <= 99) {
            i9 = i7;
        } else {
            int i10 = i6 / 100;
            cArr[i7] = (char) (i10 + 48);
            i9 = i7 + 1;
            i6 -= i10 * 100;
        }
        if ((z6 && i8 >= 2) || i6 > 9 || i7 != i9) {
            int i11 = i6 / 10;
            cArr[i9] = (char) (i11 + 48);
            i9++;
            i6 -= i11 * 10;
        }
        cArr[i9] = (char) (i6 + 48);
        cArr[i9 + 1] = c7;
        return i9 + 2;
    }
}
