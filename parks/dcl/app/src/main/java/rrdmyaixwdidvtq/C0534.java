package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ππζπζζζ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
public final class C0534 extends AbstractC0545 {

    /* JADX INFO: renamed from: Й04190419Й04190419Й, reason: contains not printable characters */
    public static int f38430419041904190419 = 0;

    /* JADX INFO: renamed from: Й0419Й041904190419Й, reason: contains not printable characters */
    public static int f38440419041904190419 = 2;

    /* JADX INFO: renamed from: ЙЙ0419Й04190419Й, reason: contains not printable characters */
    public static int f3845041904190419 = 65;

    /* JADX INFO: renamed from: ЙЙЙ041904190419Й, reason: contains not printable characters */
    public static int f3846041904190419 = 1;

    /* JADX INFO: renamed from: П041F041FПП041F041F, reason: contains not printable characters */
    private static final int f3847041F041F041F041F = 1048576;

    /* JADX INFO: renamed from: П041FППП041F041F, reason: contains not printable characters */
    private static final int f3848041F041F041F = 65536;

    /* JADX INFO: renamed from: ПП041FПП041F041F, reason: contains not printable characters */
    private static final int f3849041F041F041F = 1114112;

    /* JADX INFO: renamed from: Й04190419041904190419Й, reason: contains not printable characters */
    public static int m1038004190419041904190419() {
        return 1;
    }

    /* JADX INFO: renamed from: ЙЙ0419041904190419Й, reason: contains not printable characters */
    public static int m103810419041904190419() {
        return 9;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0545
    /* JADX INFO: renamed from: Ѳ0472047204720472Ѳ0472 */
    public int mo1008604720472047204720472(int i) {
        int i2 = i % 1048576;
        if (((m103810419041904190419() + f3846041904190419) * m103810419041904190419()) % f38440419041904190419 != f38430419041904190419) {
            if (((f3845041904190419 + m1038004190419041904190419()) * f3845041904190419) % f38440419041904190419 != f38430419041904190419) {
                f3845041904190419 = m103810419041904190419();
                f38430419041904190419 = m103810419041904190419();
            }
            f3845041904190419 = m103810419041904190419();
            f38430419041904190419 = m103810419041904190419();
        }
        if (i2 < 0) {
            i2 += 1048576;
        }
        return i2 + 65536;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0545
    /* JADX INFO: renamed from: Ѳ0472ѲѲѲ04720472 */
    public boolean mo10087047204720472(int i) {
        int i2 = f3845041904190419;
        if (((f3846041904190419 + i2) * i2) % f38440419041904190419 != f38430419041904190419) {
            f3845041904190419 = m103810419041904190419();
            f38430419041904190419 = 12;
        }
        if (i < 65536 || i >= 1114112) {
            return false;
        }
        int i3 = f3845041904190419;
        if (((f3846041904190419 + i3) * i3) % f38440419041904190419 == f38430419041904190419) {
            return true;
        }
        f3845041904190419 = m103810419041904190419();
        f38430419041904190419 = 7;
        return true;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0545
    /* JADX INFO: renamed from: ѲѲ047204720472Ѳ0472 */
    public int mo100880472047204720472() {
        int i = f3845041904190419;
        if (((f3846041904190419 + i) * i) % f38440419041904190419 != f38430419041904190419) {
            f3845041904190419 = 40;
            f38430419041904190419 = m103810419041904190419();
            int iM103810419041904190419 = m103810419041904190419();
            if ((iM103810419041904190419 * (f3846041904190419 + iM103810419041904190419)) % f38440419041904190419 != 0) {
                f3845041904190419 = 63;
                f38430419041904190419 = m103810419041904190419();
            }
        }
        return 1048576;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0545
    /* JADX INFO: renamed from: ѲѲѲѲѲ04720472 */
    public int mo1008904720472(int i) {
        int i2 = f3845041904190419;
        if ((i2 * (f3846041904190419 + i2)) % f38440419041904190419 != 0) {
            f3845041904190419 = 35;
            f38430419041904190419 = m103810419041904190419();
        }
        return i - 65536;
    }
}
