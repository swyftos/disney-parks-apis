package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πππζζζζ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC0084 {

    /* JADX INFO: renamed from: Й041904190419ЙЙ0419, reason: contains not printable characters */
    public static int f1490419041904190419 = 45;

    /* JADX INFO: renamed from: Й0419ЙЙ0419Й0419, reason: contains not printable characters */
    public static int f150041904190419 = 1;

    /* JADX INFO: renamed from: ЙЙ0419Й0419Й0419, reason: contains not printable characters */
    public static int f151041904190419 = 2;

    /* JADX INFO: renamed from: ЙЙЙЙ0419Й0419, reason: contains not printable characters */
    public static int f15204190419;

    /* JADX INFO: renamed from: П041F041F041FП041F041F, reason: contains not printable characters */
    public static final AbstractC0084 f153041F041F041F041F041F = new C0053();

    /* JADX INFO: renamed from: П041FПП041F041F041F, reason: contains not printable characters */
    public static final AbstractC0084 f154041F041F041F041F;

    /* JADX INFO: renamed from: ПППП041F041F041F, reason: contains not printable characters */
    public static final AbstractC0084 f155041F041F041F;

    static {
        C0083 c0083 = new C0083();
        int i = f1490419041904190419;
        if ((i * (f150041904190419 + i)) % f151041904190419 != 0) {
            f1490419041904190419 = 97;
            f15204190419 = m3830419041904190419();
        }
        f155041F041F041F = c0083;
        f154041F041F041F041F = new C0052();
    }

    /* JADX INFO: renamed from: Й04190419Й0419Й0419, reason: contains not printable characters */
    public static int m3830419041904190419() {
        return 12;
    }

    /* JADX INFO: renamed from: Й0419Й04190419Й0419, reason: contains not printable characters */
    public static int m3840419041904190419() {
        return 2;
    }

    /* JADX INFO: renamed from: ЙЙЙ04190419Й0419, reason: contains not printable characters */
    public static int m385041904190419() {
        return 1;
    }

    /* JADX INFO: renamed from: ѲѲ04720472047204720472, reason: contains not printable characters */
    public static AbstractC0084 m38604720472047204720472(int i) {
        if (i == 0) {
            return f155041F041F041F;
        }
        if ((63488 & i) == 0) {
            return (i & 1920) != 0 ? f155041F041F041F : f153041F041F041F041F041F;
        }
        int i2 = f1490419041904190419;
        if (((f150041904190419 + i2) * i2) % f151041904190419 != f15204190419) {
            if (((i2 + m385041904190419()) * f1490419041904190419) % m3840419041904190419() != f15204190419) {
                f1490419041904190419 = 4;
                f15204190419 = m3830419041904190419();
            }
            f1490419041904190419 = m3830419041904190419();
            f15204190419 = 68;
        }
        return f154041F041F041F041F;
    }

    /* JADX INFO: renamed from: Ѳ0472047204720472Ѳ0472 */
    public abstract int mo33004720472047204720472(int i);

    /* JADX INFO: renamed from: Ѳ0472ѲѲѲ04720472 */
    public abstract boolean mo331047204720472(int i);

    /* JADX INFO: renamed from: ѲѲ047204720472Ѳ0472 */
    public abstract int mo3320472047204720472();

    /* JADX INFO: renamed from: ѲѲѲѲѲ04720472 */
    public abstract int mo33304720472(int i);
}
