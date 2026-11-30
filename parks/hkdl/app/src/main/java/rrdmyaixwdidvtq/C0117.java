package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πζζπζζζ, reason: contains not printable characters */
/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class C0117 extends AbstractC0149 {

    /* JADX INFO: renamed from: Й04190419ЙЙЙ0419, reason: contains not printable characters */
    public static int f69041904190419 = 2;

    /* JADX INFO: renamed from: Й0419ЙЙЙЙ0419, reason: contains not printable characters */
    public static int f7004190419 = 0;

    /* JADX INFO: renamed from: ЙЙ0419ЙЙЙ0419, reason: contains not printable characters */
    public static int f7104190419 = 1;

    /* JADX INFO: renamed from: ЙЙЙЙЙЙ0419, reason: contains not printable characters */
    public static int f720419 = 6;

    /* JADX INFO: renamed from: П041FП041FП041F041F, reason: contains not printable characters */
    private static final int f73041F041F041F041F = 65536;

    /* JADX INFO: renamed from: ПП041F041FП041F041F, reason: contains not printable characters */
    private static final int f74041F041F041F041F = 63488;

    /* JADX INFO: renamed from: ППП041FП041F041F, reason: contains not printable characters */
    private static final int f75041F041F041F = 2048;

    /* JADX INFO: renamed from: Й0419Й0419ЙЙ0419, reason: contains not printable characters */
    public static int m1755041904190419() {
        return 1;
    }

    /* JADX INFO: renamed from: ЙЙ04190419ЙЙ0419, reason: contains not printable characters */
    public static int m1756041904190419() {
        return 2;
    }

    /* JADX INFO: renamed from: ЙЙЙ0419ЙЙ0419, reason: contains not printable characters */
    public static int m175704190419() {
        return 33;
    }

    /* JADX INFO: renamed from: Ѳ0472Ѳ0472047204720472, reason: contains not printable characters */
    private static int m175804720472047204720472(int i, int i2) {
        int i3 = i % i2;
        int i4 = f720419;
        int i5 = f7104190419;
        int i6 = (i4 + i5) * i4;
        int i7 = f69041904190419;
        if (i6 % i7 != f7004190419) {
            f720419 = 47;
            f7004190419 = 55;
        }
        if (i3 < 0) {
            i3 += i2;
            int i8 = f720419;
            if (((i5 + i8) * i8) % i7 != f7004190419) {
                f720419 = m175704190419();
                f7004190419 = m175704190419();
            }
        }
        return i3;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0149
    /* JADX INFO: renamed from: Ѳ0472047204720472Ѳ0472, reason: contains not printable characters */
    public int mo175904720472047204720472(int i) {
        return m175804720472047204720472(i, f74041F041F041F041F) + f75041F041F041F;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0149
    /* JADX INFO: renamed from: Ѳ0472ѲѲѲ04720472, reason: contains not printable characters */
    public boolean mo1760047204720472(int i) {
        boolean z = false;
        if (i < f75041F041F041F) {
            int iM175704190419 = m175704190419();
            if ((iM175704190419 * (f7104190419 + iM175704190419)) % m1756041904190419() != 0) {
                f720419 = m175704190419();
                f7004190419 = 9;
            }
            return false;
        }
        if (i < f73041F041F041F041F) {
            int i2 = f720419;
            z = true;
            if (((f7104190419 + i2) * i2) % f69041904190419 != f7004190419) {
                f720419 = m175704190419();
                f7004190419 = 67;
            }
        }
        return z;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0149
    /* JADX INFO: renamed from: ѲѲ047204720472Ѳ0472, reason: contains not printable characters */
    public int mo17610472047204720472() {
        if (((f720419 + m1755041904190419()) * f720419) % f69041904190419 != f7004190419) {
            f720419 = 39;
            f7004190419 = m175704190419();
        }
        return f74041F041F041F041F;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0149
    /* JADX INFO: renamed from: ѲѲѲѲѲ04720472, reason: contains not printable characters */
    public int mo176204720472(int i) {
        int i2 = f720419;
        if (((f7104190419 + i2) * i2) % f69041904190419 != f7004190419) {
            f720419 = m175704190419();
            f7004190419 = 58;
        }
        return i - 2048;
    }
}
