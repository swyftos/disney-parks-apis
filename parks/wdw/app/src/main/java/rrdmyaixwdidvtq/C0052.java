package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πζζπζζζ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes10.dex */
public final class C0052 extends AbstractC0084 {

    /* JADX INFO: renamed from: Й04190419ЙЙЙ0419, reason: contains not printable characters */
    public static int f49041904190419 = 2;

    /* JADX INFO: renamed from: Й0419ЙЙЙЙ0419, reason: contains not printable characters */
    public static int f5004190419 = 0;

    /* JADX INFO: renamed from: ЙЙ0419ЙЙЙ0419, reason: contains not printable characters */
    public static int f5104190419 = 1;

    /* JADX INFO: renamed from: ЙЙЙЙЙЙ0419, reason: contains not printable characters */
    public static int f520419 = 6;

    /* JADX INFO: renamed from: П041FП041FП041F041F, reason: contains not printable characters */
    private static final int f53041F041F041F041F = 65536;

    /* JADX INFO: renamed from: ПП041F041FП041F041F, reason: contains not printable characters */
    private static final int f54041F041F041F041F = 63488;

    /* JADX INFO: renamed from: ППП041FП041F041F, reason: contains not printable characters */
    private static final int f55041F041F041F = 2048;

    /* JADX INFO: renamed from: Й0419Й0419ЙЙ0419, reason: contains not printable characters */
    public static int m326041904190419() {
        return 1;
    }

    /* JADX INFO: renamed from: ЙЙ04190419ЙЙ0419, reason: contains not printable characters */
    public static int m327041904190419() {
        return 2;
    }

    /* JADX INFO: renamed from: ЙЙЙ0419ЙЙ0419, reason: contains not printable characters */
    public static int m32804190419() {
        return 33;
    }

    /* JADX INFO: renamed from: Ѳ0472Ѳ0472047204720472, reason: contains not printable characters */
    private static int m32904720472047204720472(int i, int i2) {
        int i3 = i % i2;
        int i4 = f520419;
        int i5 = f5104190419;
        int i6 = (i4 + i5) * i4;
        int i7 = f49041904190419;
        if (i6 % i7 != f5004190419) {
            f520419 = 47;
            f5004190419 = 55;
        }
        if (i3 < 0) {
            i3 += i2;
            int i8 = f520419;
            if (((i5 + i8) * i8) % i7 != f5004190419) {
                f520419 = m32804190419();
                f5004190419 = m32804190419();
            }
        }
        return i3;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0084
    /* JADX INFO: renamed from: Ѳ0472047204720472Ѳ0472, reason: contains not printable characters */
    public int mo33004720472047204720472(int i) {
        return m32904720472047204720472(i, f54041F041F041F041F) + 2048;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0084
    /* JADX INFO: renamed from: Ѳ0472ѲѲѲ04720472, reason: contains not printable characters */
    public boolean mo331047204720472(int i) {
        boolean z = false;
        if (i < 2048) {
            int iM32804190419 = m32804190419();
            if ((iM32804190419 * (f5104190419 + iM32804190419)) % m327041904190419() != 0) {
                f520419 = m32804190419();
                f5004190419 = 9;
            }
            return false;
        }
        if (i < f53041F041F041F041F) {
            int i2 = f520419;
            z = true;
            if (((f5104190419 + i2) * i2) % f49041904190419 != f5004190419) {
                f520419 = m32804190419();
                f5004190419 = 67;
            }
        }
        return z;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0084
    /* JADX INFO: renamed from: ѲѲ047204720472Ѳ0472, reason: contains not printable characters */
    public int mo3320472047204720472() {
        if (((f520419 + m326041904190419()) * f520419) % f49041904190419 != f5004190419) {
            f520419 = 39;
            f5004190419 = m32804190419();
        }
        return f54041F041F041F041F;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0084
    /* JADX INFO: renamed from: ѲѲѲѲѲ04720472, reason: contains not printable characters */
    public int mo33304720472(int i) {
        int i2 = f520419;
        if (((f5104190419 + i2) * i2) % f49041904190419 != f5004190419) {
            f520419 = m32804190419();
            f5004190419 = 58;
        }
        return i - 2048;
    }
}
