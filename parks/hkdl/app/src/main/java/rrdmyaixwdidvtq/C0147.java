package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ππζπζζζ, reason: contains not printable characters */
/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class C0147 extends AbstractC0149 {

    /* JADX INFO: renamed from: Й04190419Й04190419Й, reason: contains not printable characters */
    public static int f1550419041904190419 = 0;

    /* JADX INFO: renamed from: Й0419Й041904190419Й, reason: contains not printable characters */
    public static int f1560419041904190419 = 2;

    /* JADX INFO: renamed from: ЙЙ0419Й04190419Й, reason: contains not printable characters */
    public static int f157041904190419 = 65;

    /* JADX INFO: renamed from: ЙЙЙ041904190419Й, reason: contains not printable characters */
    public static int f158041904190419 = 1;

    /* JADX INFO: renamed from: П041F041FПП041F041F, reason: contains not printable characters */
    private static final int f159041F041F041F041F = 1048576;

    /* JADX INFO: renamed from: П041FППП041F041F, reason: contains not printable characters */
    private static final int f160041F041F041F = 65536;

    /* JADX INFO: renamed from: ПП041FПП041F041F, reason: contains not printable characters */
    private static final int f161041F041F041F = 1114112;

    /* JADX INFO: renamed from: Й04190419041904190419Й, reason: contains not printable characters */
    public static int m180704190419041904190419() {
        return 1;
    }

    /* JADX INFO: renamed from: ЙЙ0419041904190419Й, reason: contains not printable characters */
    public static int m18080419041904190419() {
        return 9;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0149
    /* JADX INFO: renamed from: Ѳ0472047204720472Ѳ0472 */
    public int mo175904720472047204720472(int i) {
        int i2 = i % f159041F041F041F041F;
        if (((m18080419041904190419() + f158041904190419) * m18080419041904190419()) % f1560419041904190419 != f1550419041904190419) {
            if (((f157041904190419 + m180704190419041904190419()) * f157041904190419) % f1560419041904190419 != f1550419041904190419) {
                f157041904190419 = m18080419041904190419();
                f1550419041904190419 = m18080419041904190419();
            }
            f157041904190419 = m18080419041904190419();
            f1550419041904190419 = m18080419041904190419();
        }
        if (i2 < 0) {
            i2 += f159041F041F041F041F;
        }
        return i2 + f160041F041F041F;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0149
    /* JADX INFO: renamed from: Ѳ0472ѲѲѲ04720472 */
    public boolean mo1760047204720472(int i) {
        int i2 = f157041904190419;
        if (((f158041904190419 + i2) * i2) % f1560419041904190419 != f1550419041904190419) {
            f157041904190419 = m18080419041904190419();
            f1550419041904190419 = 12;
        }
        if (i < f160041F041F041F || i >= f161041F041F041F) {
            return false;
        }
        int i3 = f157041904190419;
        if (((f158041904190419 + i3) * i3) % f1560419041904190419 == f1550419041904190419) {
            return true;
        }
        f157041904190419 = m18080419041904190419();
        f1550419041904190419 = 7;
        return true;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0149
    /* JADX INFO: renamed from: ѲѲ047204720472Ѳ0472 */
    public int mo17610472047204720472() {
        int i = f157041904190419;
        if (((f158041904190419 + i) * i) % f1560419041904190419 != f1550419041904190419) {
            f157041904190419 = 40;
            f1550419041904190419 = m18080419041904190419();
            int iM18080419041904190419 = m18080419041904190419();
            if ((iM18080419041904190419 * (f158041904190419 + iM18080419041904190419)) % f1560419041904190419 != 0) {
                f157041904190419 = 63;
                f1550419041904190419 = m18080419041904190419();
            }
        }
        return f159041F041F041F041F;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0149
    /* JADX INFO: renamed from: ѲѲѲѲѲ04720472 */
    public int mo176204720472(int i) {
        int i2 = f157041904190419;
        if ((i2 * (f158041904190419 + i2)) % f1560419041904190419 != 0) {
            f157041904190419 = 35;
            f1550419041904190419 = m18080419041904190419();
        }
        return i - f160041F041F041F;
    }
}
