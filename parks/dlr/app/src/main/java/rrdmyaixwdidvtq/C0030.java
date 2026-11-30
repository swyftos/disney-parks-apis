package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πζζπζζζ, reason: contains not printable characters */
/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class C0030 extends AbstractC0062 {

    /* JADX INFO: renamed from: Й04190419ЙЙЙ0419, reason: contains not printable characters */
    public static int f68041904190419 = 2;

    /* JADX INFO: renamed from: Й0419ЙЙЙЙ0419, reason: contains not printable characters */
    public static int f6904190419 = 0;

    /* JADX INFO: renamed from: ЙЙ0419ЙЙЙ0419, reason: contains not printable characters */
    public static int f7004190419 = 1;

    /* JADX INFO: renamed from: ЙЙЙЙЙЙ0419, reason: contains not printable characters */
    public static int f710419 = 6;

    /* JADX INFO: renamed from: П041FП041FП041F041F, reason: contains not printable characters */
    private static final int f72041F041F041F041F = 65536;

    /* JADX INFO: renamed from: ПП041F041FП041F041F, reason: contains not printable characters */
    private static final int f73041F041F041F041F = 63488;

    /* JADX INFO: renamed from: ППП041FП041F041F, reason: contains not printable characters */
    private static final int f74041F041F041F = 2048;

    /* JADX INFO: renamed from: Й0419Й0419ЙЙ0419, reason: contains not printable characters */
    public static int m1358041904190419() {
        return 1;
    }

    /* JADX INFO: renamed from: ЙЙ04190419ЙЙ0419, reason: contains not printable characters */
    public static int m1359041904190419() {
        return 2;
    }

    /* JADX INFO: renamed from: ЙЙЙ0419ЙЙ0419, reason: contains not printable characters */
    public static int m136004190419() {
        return 33;
    }

    /* JADX INFO: renamed from: Ѳ0472Ѳ0472047204720472, reason: contains not printable characters */
    private static int m136104720472047204720472(int i, int i2) {
        int i3 = i % i2;
        int i4 = f710419;
        int i5 = f7004190419;
        int i6 = (i4 + i5) * i4;
        int i7 = f68041904190419;
        if (i6 % i7 != f6904190419) {
            f710419 = 47;
            f6904190419 = 55;
        }
        if (i3 < 0) {
            i3 += i2;
            int i8 = f710419;
            if (((i5 + i8) * i8) % i7 != f6904190419) {
                f710419 = m136004190419();
                f6904190419 = m136004190419();
            }
        }
        return i3;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0062
    /* JADX INFO: renamed from: Ѳ0472047204720472Ѳ0472, reason: contains not printable characters */
    public int mo136204720472047204720472(int i) {
        return m136104720472047204720472(i, f73041F041F041F041F) + f74041F041F041F;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0062
    /* JADX INFO: renamed from: Ѳ0472ѲѲѲ04720472, reason: contains not printable characters */
    public boolean mo1363047204720472(int i) {
        boolean z = false;
        if (i < f74041F041F041F) {
            int iM136004190419 = m136004190419();
            if ((iM136004190419 * (f7004190419 + iM136004190419)) % m1359041904190419() != 0) {
                f710419 = m136004190419();
                f6904190419 = 9;
            }
            return false;
        }
        if (i < f72041F041F041F041F) {
            int i2 = f710419;
            z = true;
            if (((f7004190419 + i2) * i2) % f68041904190419 != f6904190419) {
                f710419 = m136004190419();
                f6904190419 = 67;
            }
        }
        return z;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0062
    /* JADX INFO: renamed from: ѲѲ047204720472Ѳ0472, reason: contains not printable characters */
    public int mo13640472047204720472() {
        if (((f710419 + m1358041904190419()) * f710419) % f68041904190419 != f6904190419) {
            f710419 = 39;
            f6904190419 = m136004190419();
        }
        return f73041F041F041F041F;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0062
    /* JADX INFO: renamed from: ѲѲѲѲѲ04720472, reason: contains not printable characters */
    public int mo136504720472(int i) {
        int i2 = f710419;
        if (((f7004190419 + i2) * i2) % f68041904190419 != f6904190419) {
            f710419 = m136004190419();
            f6904190419 = 58;
        }
        return i - 2048;
    }
}
