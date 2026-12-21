package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ππζπζζζ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class C0301 extends AbstractC0312 {

    /* JADX INFO: renamed from: Й04190419Й04190419Й, reason: contains not printable characters */
    public static int f11800419041904190419 = 0;

    /* JADX INFO: renamed from: Й0419Й041904190419Й, reason: contains not printable characters */
    public static int f11810419041904190419 = 2;

    /* JADX INFO: renamed from: ЙЙ0419Й04190419Й, reason: contains not printable characters */
    public static int f1182041904190419 = 65;

    /* JADX INFO: renamed from: ЙЙЙ041904190419Й, reason: contains not printable characters */
    public static int f1183041904190419 = 1;

    /* JADX INFO: renamed from: П041F041FПП041F041F, reason: contains not printable characters */
    private static final int f1184041F041F041F041F = 1048576;

    /* JADX INFO: renamed from: П041FППП041F041F, reason: contains not printable characters */
    private static final int f1185041F041F041F = 65536;

    /* JADX INFO: renamed from: ПП041FПП041F041F, reason: contains not printable characters */
    private static final int f1186041F041F041F = 1114112;

    /* JADX INFO: renamed from: Й04190419041904190419Й, reason: contains not printable characters */
    public static int m305004190419041904190419() {
        return 1;
    }

    /* JADX INFO: renamed from: ЙЙ0419041904190419Й, reason: contains not printable characters */
    public static int m30510419041904190419() {
        return 9;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0312
    /* JADX INFO: renamed from: Ѳ0472047204720472Ѳ0472 */
    public int mo275604720472047204720472(int i) {
        int i2 = i % f1184041F041F041F041F;
        if (((m30510419041904190419() + f1183041904190419) * m30510419041904190419()) % f11810419041904190419 != f11800419041904190419) {
            if (((f1182041904190419 + m305004190419041904190419()) * f1182041904190419) % f11810419041904190419 != f11800419041904190419) {
                f1182041904190419 = m30510419041904190419();
                f11800419041904190419 = m30510419041904190419();
            }
            f1182041904190419 = m30510419041904190419();
            f11800419041904190419 = m30510419041904190419();
        }
        if (i2 < 0) {
            i2 += f1184041F041F041F041F;
        }
        return i2 + f1185041F041F041F;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0312
    /* JADX INFO: renamed from: Ѳ0472ѲѲѲ04720472 */
    public boolean mo2757047204720472(int i) {
        int i2 = f1182041904190419;
        if (((f1183041904190419 + i2) * i2) % f11810419041904190419 != f11800419041904190419) {
            f1182041904190419 = m30510419041904190419();
            f11800419041904190419 = 12;
        }
        if (i < f1185041F041F041F || i >= f1186041F041F041F) {
            return false;
        }
        int i3 = f1182041904190419;
        if (((f1183041904190419 + i3) * i3) % f11810419041904190419 == f11800419041904190419) {
            return true;
        }
        f1182041904190419 = m30510419041904190419();
        f11800419041904190419 = 7;
        return true;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0312
    /* JADX INFO: renamed from: ѲѲ047204720472Ѳ0472 */
    public int mo27580472047204720472() {
        int i = f1182041904190419;
        if (((f1183041904190419 + i) * i) % f11810419041904190419 != f11800419041904190419) {
            f1182041904190419 = 40;
            f11800419041904190419 = m30510419041904190419();
            int iM30510419041904190419 = m30510419041904190419();
            if ((iM30510419041904190419 * (f1183041904190419 + iM30510419041904190419)) % f11810419041904190419 != 0) {
                f1182041904190419 = 63;
                f11800419041904190419 = m30510419041904190419();
            }
        }
        return f1184041F041F041F041F;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0312
    /* JADX INFO: renamed from: ѲѲѲѲѲ04720472 */
    public int mo275904720472(int i) {
        int i2 = f1182041904190419;
        if ((i2 * (f1183041904190419 + i2)) % f11810419041904190419 != 0) {
            f1182041904190419 = 35;
            f11800419041904190419 = m30510419041904190419();
        }
        return i - f1185041F041F041F;
    }
}
