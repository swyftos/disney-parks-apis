package p000;

import java.util.Arrays;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άράρράρ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0045 implements Comparable<C0045> {

    /* JADX INFO: renamed from: Ѣ04620462ѢѢ04620462, reason: contains not printable characters */
    public static int f2880462046204620462 = 0;

    /* JADX INFO: renamed from: Ѣ0462Ѣ0462Ѣ04620462, reason: contains not printable characters */
    public static int f2890462046204620462 = 2;

    /* JADX INFO: renamed from: ѢѢ0462ѢѢ04620462, reason: contains not printable characters */
    public static int f290046204620462 = 24;

    /* JADX INFO: renamed from: ѢѢѢ0462Ѣ04620462, reason: contains not printable characters */
    public static int f291046204620462 = 1;

    /* JADX INFO: renamed from: ШШШШШШ0428, reason: contains not printable characters */
    public final byte[] f2920428;

    public C0045(byte[] bArr) {
        this.f2920428 = bArr;
    }

    /* JADX INFO: renamed from: Ѣ046204620462Ѣ04620462, reason: contains not printable characters */
    public static int m41504620462046204620462() {
        return 1;
    }

    /* JADX INFO: renamed from: Ѣ0462ѢѢ046204620462, reason: contains not printable characters */
    public static int m4160462046204620462() {
        return 2;
    }

    /* JADX INFO: renamed from: ѢѢ04620462Ѣ04620462, reason: contains not printable characters */
    public static int m4170462046204620462() {
        return 34;
    }

    /* JADX INFO: renamed from: ѢѢѢѢ046204620462, reason: contains not printable characters */
    public static int m418046204620462() {
        return 0;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(C0045 c0045) {
        C0045 c0046 = c0045;
        int i = f290046204620462;
        if (((f291046204620462 + i) * i) % f2890462046204620462 != f2880462046204620462) {
            f290046204620462 = m4170462046204620462();
            f2880462046204620462 = 74;
        }
        return m419041404140414(c0046);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0045)) {
            return false;
        }
        byte[] bArr = this.f2920428;
        if (((f290046204620462 + m41504620462046204620462()) * f290046204620462) % f2890462046204620462 != f2880462046204620462) {
            f290046204620462 = m4170462046204620462();
            f2880462046204620462 = 49;
        }
        if (!Arrays.equals(bArr, ((C0045) obj).f2920428)) {
            return false;
        }
        int i = f290046204620462;
        if ((i * (f291046204620462 + i)) % f2890462046204620462 != 0) {
            f290046204620462 = m4170462046204620462();
            f2880462046204620462 = m4170462046204620462();
        }
        return true;
    }

    public int hashCode() {
        byte[] bArr = this.f2920428;
        int i = f290046204620462;
        if (((f291046204620462 + i) * i) % f2890462046204620462 != m418046204620462()) {
            if (((f290046204620462 + m41504620462046204620462()) * f290046204620462) % f2890462046204620462 != m418046204620462()) {
                f290046204620462 = 67;
                f2880462046204620462 = m4170462046204620462();
            }
            f290046204620462 = 11;
            f2880462046204620462 = 32;
        }
        return Arrays.hashCode(bArr);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.f2920428.length * 2);
        byte[] bArr = this.f2920428;
        int length = bArr.length;
        int i = 0;
        while (i < length) {
            byte b = bArr[i];
            int i2 = f290046204620462;
            if (((f291046204620462 + i2) * i2) % m4160462046204620462() != f2880462046204620462) {
                f290046204620462 = 19;
                f2880462046204620462 = 80;
            }
            sb.append(String.format(C0441.m1557040F040F040F040F("\u007fGuY", (char) (C0420.m1522046D046D() ^ 831683033), (char) (C0421.m1523046D046D046D046D() ^ (-2116079705)), (char) (C0420.m1522046D046D() ^ 831682819)), Byte.valueOf(b)));
            i++;
            int i3 = f290046204620462;
            if (((f291046204620462 + i3) * i3) % f2890462046204620462 != f2880462046204620462) {
                f290046204620462 = 95;
                f2880462046204620462 = 44;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: ДДД0414Д04140414, reason: contains not printable characters */
    public int m419041404140414(C0045 c0045) {
        int length = this.f2920428.length - c0045.f2920428.length;
        if (length != 0) {
            int i = length < 0 ? -1 : 1;
            if (((f290046204620462 + m41504620462046204620462()) * f290046204620462) % f2890462046204620462 != f2880462046204620462) {
                f290046204620462 = m4170462046204620462();
                f2880462046204620462 = m4170462046204620462();
            }
            return i;
        }
        int i2 = 0;
        while (true) {
            byte[] bArr = this.f2920428;
            if (i2 >= bArr.length) {
                return 0;
            }
            int i3 = bArr[i2] - c0045.f2920428[i2];
            if (i3 != 0) {
                return i3;
            }
            i2++;
            int i4 = f290046204620462;
            if (((f291046204620462 + i4) * i4) % f2890462046204620462 != f2880462046204620462) {
                f290046204620462 = m4170462046204620462();
                f2880462046204620462 = 6;
            }
        }
    }
}
