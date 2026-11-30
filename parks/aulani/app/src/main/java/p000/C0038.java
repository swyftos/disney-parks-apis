package p000;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άράάρρά, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0038 {

    /* JADX INFO: renamed from: Ч042704270427Ч0427Ч, reason: contains not printable characters */
    public static int f2480427042704270427 = 0;

    /* JADX INFO: renamed from: Ч0427ЧЧ04270427Ч, reason: contains not printable characters */
    public static int f249042704270427 = 2;

    /* JADX INFO: renamed from: ЧЧ04270427Ч0427Ч, reason: contains not printable characters */
    public static int f250042704270427 = 33;

    /* JADX INFO: renamed from: ЧЧЧЧ04270427Ч, reason: contains not printable characters */
    public static int f25104270427 = 1;

    /* JADX INFO: renamed from: Ѫ046A046AѪ046AѪ046A, reason: contains not printable characters */
    private final byte[] f252046A046A046A046A = new byte[4096];

    /* JADX INFO: renamed from: Ѫ046AѪ046A046AѪ046A, reason: contains not printable characters */
    private long f253046A046A046A046A = 0;

    /* JADX INFO: renamed from: ѪѪ046AѪ046AѪ046A, reason: contains not printable characters */
    private final InputStream f254046A046A046A;

    /* JADX INFO: renamed from: ѪѪѪ046A046AѪ046A, reason: contains not printable characters */
    private final int f255046A046A046A;

    public C0038(File file, int i) throws FileNotFoundException {
        this.f254046A046A046A = new FileInputStream(file);
        this.f255046A046A046A = i;
    }

    /* JADX INFO: renamed from: Ч04270427Ч04270427Ч, reason: contains not printable characters */
    public static int m3590427042704270427() {
        return 0;
    }

    /* JADX INFO: renamed from: ЧЧ0427Ч04270427Ч, reason: contains not printable characters */
    public static int m360042704270427() {
        return 5;
    }

    /* JADX INFO: renamed from: ЧЧЧ042704270427Ч, reason: contains not printable characters */
    public static int m361042704270427() {
        return 2;
    }

    /* JADX INFO: renamed from: ѽ047D047D047D047Dѽѽ, reason: contains not printable characters */
    public static int[][] m362047D047D047D047D(C0045[] c0045Arr) {
        int[][] iArr = new int[c0045Arr.length][];
        for (int i = 0; i < c0045Arr.length; i++) {
            iArr[i] = new int[c0045Arr[i].f2920428.length];
            byte b = 0;
            for (int i2 = 1; i2 < c0045Arr[i].f2920428.length; i2++) {
                byte[] bArr = c0045Arr[i].f2920428;
                int i3 = f250042704270427;
                if (((f25104270427 + i3) * i3) % f249042704270427 != f2480427042704270427) {
                    f250042704270427 = 15;
                    f2480427042704270427 = m360042704270427();
                }
                b = bArr[i2] == c0045Arr[i].f2920428[b] ? (byte) (b + 1) : (byte) 0;
                iArr[i][i2] = b;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: ѽ047D047Dѽѽ047Dѽ, reason: contains not printable characters */
    public static int m363047D047D047D(RandomAccessFile randomAccessFile, C0045[] c0045Arr, int[][] iArr, long j) throws IOException {
        int[] iArr2 = new int[c0045Arr.length];
        for (long j2 = 0; j2 < j; j2++) {
            int i = randomAccessFile.read();
            int i2 = 0;
            while (i2 < c0045Arr.length) {
                byte[] bArr = c0045Arr[i2].f2920428;
                int i3 = iArr2[i2];
                if (i == bArr[i3]) {
                    int i4 = i3 + 1;
                    iArr2[i2] = i4;
                    if (i4 == c0045Arr[i2].f2920428.length) {
                        return i2;
                    }
                } else if (i3 != 0) {
                    int i5 = f250042704270427;
                    if (((f25104270427 + i5) * i5) % f249042704270427 != f2480427042704270427) {
                        f250042704270427 = m360042704270427();
                        f2480427042704270427 = m360042704270427();
                    }
                    iArr2[i2] = iArr[i2][iArr2[i2] - 1];
                    i2--;
                }
                i2++;
                int i6 = f250042704270427;
                if (((f25104270427 + i6) * i6) % f249042704270427 != f2480427042704270427) {
                    f250042704270427 = 57;
                    f2480427042704270427 = 11;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: ѽ047Dѽѽѽ047Dѽ, reason: contains not printable characters */
    public static Set<Integer> m364047D047D(RandomAccessFile randomAccessFile, C0045[] c0045Arr, int[][] iArr, long j) throws IOException {
        HashSet hashSet = new HashSet();
        int[] iArr2 = new int[c0045Arr.length];
        for (long j2 = 0; j2 < j; j2++) {
            int i = randomAccessFile.read();
            int i2 = 0;
            while (i2 < c0045Arr.length) {
                byte[] bArr = c0045Arr[i2].f2920428;
                int i3 = iArr2[i2];
                if (i == bArr[i3]) {
                    int i4 = i3 + 1;
                    iArr2[i2] = i4;
                    if (i4 == c0045Arr[i2].f2920428.length) {
                        hashSet.add(Integer.valueOf(i2));
                        iArr2[i2] = 0;
                        int i5 = f250042704270427;
                        if ((i5 * (f25104270427 + i5)) % f249042704270427 != 0) {
                            f250042704270427 = 56;
                            f2480427042704270427 = 34;
                        }
                    }
                } else if (i3 != 0) {
                    int i6 = f250042704270427;
                    if ((i6 * (f25104270427 + i6)) % f249042704270427 != 0) {
                        f250042704270427 = 26;
                        f2480427042704270427 = 55;
                    }
                    iArr2[i2] = iArr[i2][i3 - 1];
                    i2--;
                }
                i2++;
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: ѽѽ047Dѽѽ047Dѽ, reason: contains not printable characters */
    private static boolean m365047D047D(byte[] bArr, byte[] bArr2) {
        int length = bArr.length - bArr2.length;
        for (int i = 0; i <= length; i++) {
            int i2 = 0;
            do {
                int i3 = f250042704270427;
                int i4 = f25104270427;
                int i5 = (i3 + i4) * i3;
                int i6 = f249042704270427;
                if (i5 % i6 != f2480427042704270427) {
                    f250042704270427 = 8;
                    if ((8 * (i4 + 8)) % i6 != 0) {
                        f250042704270427 = m360042704270427();
                        f2480427042704270427 = 75;
                    }
                    f2480427042704270427 = 32;
                }
                if (bArr[i + i2] == bArr2[i2]) {
                    i2++;
                }
            } while (i2 != bArr2.length);
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: ѽѽѽ047Dѽ047Dѽ, reason: contains not printable characters */
    public boolean m366047D047D() throws IOException {
        int i;
        if (this.f253046A046A046A046A == 0) {
            int i2 = f250042704270427;
            if (((f25104270427 + i2) * i2) % m361042704270427() != m3590427042704270427()) {
                int i3 = f250042704270427;
                if ((i3 * (f25104270427 + i3)) % f249042704270427 != 0) {
                    f250042704270427 = m360042704270427();
                    f2480427042704270427 = m360042704270427();
                }
                f250042704270427 = 78;
                f2480427042704270427 = m360042704270427();
            }
            InputStream inputStream = this.f254046A046A046A;
            byte[] bArr = this.f252046A046A046A046A;
            i = inputStream.read(bArr, 0, bArr.length);
        } else {
            byte[] bArr2 = this.f252046A046A046A046A;
            int length = bArr2.length;
            int i4 = this.f255046A046A046A;
            System.arraycopy(bArr2, length - i4, bArr2, 0, i4);
            InputStream inputStream2 = this.f254046A046A046A;
            byte[] bArr3 = this.f252046A046A046A046A;
            int i5 = this.f255046A046A046A;
            i = inputStream2.read(bArr3, i5, bArr3.length - i5);
        }
        this.f253046A046A046A046A += (long) i;
        return i > 0;
    }

    /* JADX INFO: renamed from: ѽѽѽѽѽ047Dѽ, reason: contains not printable characters */
    public boolean m367047D(byte[] bArr) {
        byte[] bArr2 = this.f252046A046A046A046A;
        int i = f250042704270427;
        if (((f25104270427 + i) * i) % m361042704270427() != f2480427042704270427) {
            f250042704270427 = m360042704270427();
            f2480427042704270427 = 17;
        }
        return m365047D047D(bArr2, bArr);
    }
}
