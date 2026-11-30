package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πππζζζζ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC0545 {

    /* JADX INFO: renamed from: Й041904190419ЙЙ0419, reason: contains not printable characters */
    public static int f38880419041904190419 = 45;

    /* JADX INFO: renamed from: Й0419ЙЙ0419Й0419, reason: contains not printable characters */
    public static int f3889041904190419 = 1;

    /* JADX INFO: renamed from: ЙЙ0419Й0419Й0419, reason: contains not printable characters */
    public static int f3890041904190419 = 2;

    /* JADX INFO: renamed from: ЙЙЙЙ0419Й0419, reason: contains not printable characters */
    public static int f389104190419;

    /* JADX INFO: renamed from: П041F041F041FП041F041F, reason: contains not printable characters */
    public static final AbstractC0545 f3892041F041F041F041F041F = new C0467();

    /* JADX INFO: renamed from: П041FПП041F041F041F, reason: contains not printable characters */
    public static final AbstractC0545 f3893041F041F041F041F;

    /* JADX INFO: renamed from: ПППП041F041F041F, reason: contains not printable characters */
    public static final AbstractC0545 f3894041F041F041F;

    static {
        C0535 c0535 = new C0535();
        int i = f38880419041904190419;
        if ((i * (f3889041904190419 + i)) % f3890041904190419 != 0) {
            f38880419041904190419 = 97;
            f389104190419 = m104460419041904190419();
        }
        f3894041F041F041F = c0535;
        f3893041F041F041F041F = new C0466();
    }

    /* JADX INFO: renamed from: Й04190419Й0419Й0419, reason: contains not printable characters */
    public static int m104460419041904190419() {
        return 12;
    }

    /* JADX INFO: renamed from: Й0419Й04190419Й0419, reason: contains not printable characters */
    public static int m104470419041904190419() {
        return 2;
    }

    /* JADX INFO: renamed from: ЙЙЙ04190419Й0419, reason: contains not printable characters */
    public static int m10448041904190419() {
        return 1;
    }

    /* JADX INFO: renamed from: ѲѲ04720472047204720472, reason: contains not printable characters */
    public static AbstractC0545 m1044904720472047204720472(int i) {
        if (i == 0) {
            return f3894041F041F041F;
        }
        if ((63488 & i) == 0) {
            return (i & 1920) != 0 ? f3894041F041F041F : f3892041F041F041F041F041F;
        }
        int i2 = f38880419041904190419;
        if (((f3889041904190419 + i2) * i2) % f3890041904190419 != f389104190419) {
            if (((i2 + m10448041904190419()) * f38880419041904190419) % m104470419041904190419() != f389104190419) {
                f38880419041904190419 = 4;
                f389104190419 = m104460419041904190419();
            }
            f38880419041904190419 = m104460419041904190419();
            f389104190419 = 68;
        }
        return f3893041F041F041F041F;
    }

    /* JADX INFO: renamed from: Ѳ0472047204720472Ѳ0472 */
    public abstract int mo1008604720472047204720472(int i);

    /* JADX INFO: renamed from: Ѳ0472ѲѲѲ04720472 */
    public abstract boolean mo10087047204720472(int i);

    /* JADX INFO: renamed from: ѲѲ047204720472Ѳ0472 */
    public abstract int mo100880472047204720472();

    /* JADX INFO: renamed from: ѲѲѲѲѲ04720472 */
    public abstract int mo1008904720472(int i);
}
