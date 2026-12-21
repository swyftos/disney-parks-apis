package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πζζπζζζ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class C0233 extends AbstractC0312 {

    /* JADX INFO: renamed from: Й04190419ЙЙЙ0419, reason: contains not printable characters */
    public static int f881041904190419 = 2;

    /* JADX INFO: renamed from: Й0419ЙЙЙЙ0419, reason: contains not printable characters */
    public static int f88204190419 = 0;

    /* JADX INFO: renamed from: ЙЙ0419ЙЙЙ0419, reason: contains not printable characters */
    public static int f88304190419 = 1;

    /* JADX INFO: renamed from: ЙЙЙЙЙЙ0419, reason: contains not printable characters */
    public static int f8840419 = 6;

    /* JADX INFO: renamed from: П041FП041FП041F041F, reason: contains not printable characters */
    private static final int f885041F041F041F041F = 65536;

    /* JADX INFO: renamed from: ПП041F041FП041F041F, reason: contains not printable characters */
    private static final int f886041F041F041F041F = 63488;

    /* JADX INFO: renamed from: ППП041FП041F041F, reason: contains not printable characters */
    private static final int f887041F041F041F = 2048;

    /* JADX INFO: renamed from: Й0419Й0419ЙЙ0419, reason: contains not printable characters */
    public static int m2752041904190419() {
        return 1;
    }

    /* JADX INFO: renamed from: ЙЙ04190419ЙЙ0419, reason: contains not printable characters */
    public static int m2753041904190419() {
        return 2;
    }

    /* JADX INFO: renamed from: ЙЙЙ0419ЙЙ0419, reason: contains not printable characters */
    public static int m275404190419() {
        return 33;
    }

    /* JADX INFO: renamed from: Ѳ0472Ѳ0472047204720472, reason: contains not printable characters */
    private static int m275504720472047204720472(int i, int i2) {
        int i3 = i % i2;
        int i4 = f8840419;
        int i5 = f88304190419;
        int i6 = (i4 + i5) * i4;
        int i7 = f881041904190419;
        if (i6 % i7 != f88204190419) {
            f8840419 = 47;
            f88204190419 = 55;
        }
        if (i3 < 0) {
            i3 += i2;
            int i8 = f8840419;
            if (((i5 + i8) * i8) % i7 != f88204190419) {
                f8840419 = m275404190419();
                f88204190419 = m275404190419();
            }
        }
        return i3;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0312
    /* JADX INFO: renamed from: Ѳ0472047204720472Ѳ0472, reason: contains not printable characters */
    public int mo275604720472047204720472(int i) {
        return m275504720472047204720472(i, f886041F041F041F041F) + f887041F041F041F;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0312
    /* JADX INFO: renamed from: Ѳ0472ѲѲѲ04720472, reason: contains not printable characters */
    public boolean mo2757047204720472(int i) {
        boolean z = false;
        if (i < f887041F041F041F) {
            int iM275404190419 = m275404190419();
            if ((iM275404190419 * (f88304190419 + iM275404190419)) % m2753041904190419() != 0) {
                f8840419 = m275404190419();
                f88204190419 = 9;
            }
            return false;
        }
        if (i < f885041F041F041F041F) {
            int i2 = f8840419;
            z = true;
            if (((f88304190419 + i2) * i2) % f881041904190419 != f88204190419) {
                f8840419 = m275404190419();
                f88204190419 = 67;
            }
        }
        return z;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0312
    /* JADX INFO: renamed from: ѲѲ047204720472Ѳ0472, reason: contains not printable characters */
    public int mo27580472047204720472() {
        if (((f8840419 + m2752041904190419()) * f8840419) % f881041904190419 != f88204190419) {
            f8840419 = 39;
            f88204190419 = m275404190419();
        }
        return f886041F041F041F041F;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0312
    /* JADX INFO: renamed from: ѲѲѲѲѲ04720472, reason: contains not printable characters */
    public int mo275904720472(int i) {
        int i2 = f8840419;
        if (((f88304190419 + i2) * i2) % f881041904190419 != f88204190419) {
            f8840419 = m275404190419();
            f88204190419 = 58;
        }
        return i - 2048;
    }
}
