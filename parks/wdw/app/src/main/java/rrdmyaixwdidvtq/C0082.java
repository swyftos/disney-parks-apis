package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ππζπζζζ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes10.dex */
public final class C0082 extends AbstractC0084 {

    /* JADX INFO: renamed from: Й04190419Й04190419Й, reason: contains not printable characters */
    public static int f1350419041904190419 = 0;

    /* JADX INFO: renamed from: Й0419Й041904190419Й, reason: contains not printable characters */
    public static int f1360419041904190419 = 2;

    /* JADX INFO: renamed from: ЙЙ0419Й04190419Й, reason: contains not printable characters */
    public static int f137041904190419 = 65;

    /* JADX INFO: renamed from: ЙЙЙ041904190419Й, reason: contains not printable characters */
    public static int f138041904190419 = 1;

    /* JADX INFO: renamed from: П041F041FПП041F041F, reason: contains not printable characters */
    private static final int f139041F041F041F041F = 1048576;

    /* JADX INFO: renamed from: П041FППП041F041F, reason: contains not printable characters */
    private static final int f140041F041F041F = 65536;

    /* JADX INFO: renamed from: ПП041FПП041F041F, reason: contains not printable characters */
    private static final int f141041F041F041F = 1114112;

    /* JADX INFO: renamed from: Й04190419041904190419Й, reason: contains not printable characters */
    public static int m37804190419041904190419() {
        return 1;
    }

    /* JADX INFO: renamed from: ЙЙ0419041904190419Й, reason: contains not printable characters */
    public static int m3790419041904190419() {
        return 9;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0084
    /* JADX INFO: renamed from: Ѳ0472047204720472Ѳ0472 */
    public int mo33004720472047204720472(int i) {
        int i2 = i % f139041F041F041F041F;
        if (((m3790419041904190419() + f138041904190419) * m3790419041904190419()) % f1360419041904190419 != f1350419041904190419) {
            if (((f137041904190419 + m37804190419041904190419()) * f137041904190419) % f1360419041904190419 != f1350419041904190419) {
                f137041904190419 = m3790419041904190419();
                f1350419041904190419 = m3790419041904190419();
            }
            f137041904190419 = m3790419041904190419();
            f1350419041904190419 = m3790419041904190419();
        }
        if (i2 < 0) {
            i2 += f139041F041F041F041F;
        }
        return i2 + f140041F041F041F;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0084
    /* JADX INFO: renamed from: Ѳ0472ѲѲѲ04720472 */
    public boolean mo331047204720472(int i) {
        int i2 = f137041904190419;
        if (((f138041904190419 + i2) * i2) % f1360419041904190419 != f1350419041904190419) {
            f137041904190419 = m3790419041904190419();
            f1350419041904190419 = 12;
        }
        if (i < f140041F041F041F || i >= f141041F041F041F) {
            return false;
        }
        int i3 = f137041904190419;
        if (((f138041904190419 + i3) * i3) % f1360419041904190419 == f1350419041904190419) {
            return true;
        }
        f137041904190419 = m3790419041904190419();
        f1350419041904190419 = 7;
        return true;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0084
    /* JADX INFO: renamed from: ѲѲ047204720472Ѳ0472 */
    public int mo3320472047204720472() {
        int i = f137041904190419;
        if (((f138041904190419 + i) * i) % f1360419041904190419 != f1350419041904190419) {
            f137041904190419 = 40;
            f1350419041904190419 = m3790419041904190419();
            int iM3790419041904190419 = m3790419041904190419();
            if ((iM3790419041904190419 * (f138041904190419 + iM3790419041904190419)) % f1360419041904190419 != 0) {
                f137041904190419 = 63;
                f1350419041904190419 = m3790419041904190419();
            }
        }
        return f139041F041F041F041F;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0084
    /* JADX INFO: renamed from: ѲѲѲѲѲ04720472 */
    public int mo33304720472(int i) {
        int i2 = f137041904190419;
        if ((i2 * (f138041904190419 + i2)) % f1360419041904190419 != 0) {
            f137041904190419 = 35;
            f1350419041904190419 = m3790419041904190419();
        }
        return i - f140041F041F041F;
    }
}
