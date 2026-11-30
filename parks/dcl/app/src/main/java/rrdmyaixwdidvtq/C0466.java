package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πζζπζζζ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
public final class C0466 extends AbstractC0545 {

    /* JADX INFO: renamed from: Й04190419ЙЙЙ0419, reason: contains not printable characters */
    public static int f3544041904190419 = 2;

    /* JADX INFO: renamed from: Й0419ЙЙЙЙ0419, reason: contains not printable characters */
    public static int f354504190419 = 0;

    /* JADX INFO: renamed from: ЙЙ0419ЙЙЙ0419, reason: contains not printable characters */
    public static int f354604190419 = 1;

    /* JADX INFO: renamed from: ЙЙЙЙЙЙ0419, reason: contains not printable characters */
    public static int f35470419 = 6;

    /* JADX INFO: renamed from: П041FП041FП041F041F, reason: contains not printable characters */
    private static final int f3548041F041F041F041F = 65536;

    /* JADX INFO: renamed from: ПП041F041FП041F041F, reason: contains not printable characters */
    private static final int f3549041F041F041F041F = 63488;

    /* JADX INFO: renamed from: ППП041FП041F041F, reason: contains not printable characters */
    private static final int f3550041F041F041F = 2048;

    /* JADX INFO: renamed from: Й0419Й0419ЙЙ0419, reason: contains not printable characters */
    public static int m10082041904190419() {
        return 1;
    }

    /* JADX INFO: renamed from: ЙЙ04190419ЙЙ0419, reason: contains not printable characters */
    public static int m10083041904190419() {
        return 2;
    }

    /* JADX INFO: renamed from: ЙЙЙ0419ЙЙ0419, reason: contains not printable characters */
    public static int m1008404190419() {
        return 33;
    }

    /* JADX INFO: renamed from: Ѳ0472Ѳ0472047204720472, reason: contains not printable characters */
    private static int m1008504720472047204720472(int i, int i2) {
        int i3 = i % i2;
        int i4 = f35470419;
        int i5 = f354604190419;
        int i6 = (i4 + i5) * i4;
        int i7 = f3544041904190419;
        if (i6 % i7 != f354504190419) {
            f35470419 = 47;
            f354504190419 = 55;
        }
        if (i3 < 0) {
            i3 += i2;
            int i8 = f35470419;
            if (((i5 + i8) * i8) % i7 != f354504190419) {
                f35470419 = m1008404190419();
                f354504190419 = m1008404190419();
            }
        }
        return i3;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0545
    /* JADX INFO: renamed from: Ѳ0472047204720472Ѳ0472, reason: contains not printable characters */
    public int mo1008604720472047204720472(int i) {
        return m1008504720472047204720472(i, f3549041F041F041F041F) + 2048;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0545
    /* JADX INFO: renamed from: Ѳ0472ѲѲѲ04720472, reason: contains not printable characters */
    public boolean mo10087047204720472(int i) {
        boolean z = false;
        if (i < 2048) {
            int iM1008404190419 = m1008404190419();
            if ((iM1008404190419 * (f354604190419 + iM1008404190419)) % m10083041904190419() != 0) {
                f35470419 = m1008404190419();
                f354504190419 = 9;
            }
            return false;
        }
        if (i < 65536) {
            int i2 = f35470419;
            z = true;
            if (((f354604190419 + i2) * i2) % f3544041904190419 != f354504190419) {
                f35470419 = m1008404190419();
                f354504190419 = 67;
            }
        }
        return z;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0545
    /* JADX INFO: renamed from: ѲѲ047204720472Ѳ0472, reason: contains not printable characters */
    public int mo100880472047204720472() {
        if (((f35470419 + m10082041904190419()) * f35470419) % f3544041904190419 != f354504190419) {
            f35470419 = 39;
            f354504190419 = m1008404190419();
        }
        return f3549041F041F041F041F;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0545
    /* JADX INFO: renamed from: ѲѲѲѲѲ04720472, reason: contains not printable characters */
    public int mo1008904720472(int i) {
        int i2 = f35470419;
        if (((f354604190419 + i2) * i2) % f3544041904190419 != f354504190419) {
            f35470419 = m1008404190419();
            f354504190419 = 58;
        }
        return i - 2048;
    }
}
