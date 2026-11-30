package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πζζπππζ, reason: contains not printable characters */
/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class C0031 extends AbstractC0062 {

    /* JADX INFO: renamed from: П041F041FППП041F, reason: contains not printable characters */
    private static final int f75041F041F041F = 128;

    /* JADX INFO: renamed from: ПП041FППП041F, reason: contains not printable characters */
    private static final int f76041F041F = 1;

    /* JADX INFO: renamed from: ППП041FПП041F, reason: contains not printable characters */
    private static final int f77041F041F = 127;

    /* JADX INFO: renamed from: Ѧ046604660466ѦѦ0466, reason: contains not printable characters */
    public static int f780466046604660466 = 2;

    /* JADX INFO: renamed from: Ѧ0466Ѧ0466ѦѦ0466, reason: contains not printable characters */
    public static int f79046604660466 = 5;

    /* JADX INFO: renamed from: Ѧ0466ѦѦ0466Ѧ0466, reason: contains not printable characters */
    public static int f80046604660466 = 0;

    /* JADX INFO: renamed from: ѦѦ04660466ѦѦ0466, reason: contains not printable characters */
    public static int f81046604660466 = 1;

    /* JADX INFO: renamed from: ѦѦ0466Ѧ0466Ѧ0466, reason: contains not printable characters */
    public static int m1366046604660466() {
        return 0;
    }

    /* JADX INFO: renamed from: ѦѦѦѦ0466Ѧ0466, reason: contains not printable characters */
    public static int m136704660466() {
        return 24;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0062
    /* JADX INFO: renamed from: Ѳ0472047204720472Ѳ0472 */
    public int mo136204720472047204720472(int i) {
        int i2 = i % f77041F041F;
        int i3 = f79046604660466;
        if (((f81046604660466 + i3) * i3) % f780466046604660466 != f80046604660466) {
            f79046604660466 = 13;
            f80046604660466 = m136704660466();
        }
        int i4 = f79046604660466;
        if ((i4 * (f81046604660466 + i4)) % f780466046604660466 != 0) {
            f79046604660466 = m136704660466();
            f80046604660466 = m136704660466();
        }
        if (i2 < 0) {
            i2 += f77041F041F;
        }
        return i2 + 1;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0062
    /* JADX INFO: renamed from: Ѳ0472ѲѲѲ04720472 */
    public boolean mo1363047204720472(int i) {
        if (i < 1) {
            return false;
        }
        int i2 = f79046604660466;
        if (((f81046604660466 + i2) * i2) % f780466046604660466 != m1366046604660466()) {
            f79046604660466 = m136704660466();
            f80046604660466 = m136704660466();
        }
        return i < f75041F041F041F;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0062
    /* JADX INFO: renamed from: ѲѲ047204720472Ѳ0472 */
    public int mo13640472047204720472() {
        return f77041F041F;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0062
    /* JADX INFO: renamed from: ѲѲѲѲѲ04720472 */
    public int mo136504720472(int i) {
        int i2 = i - 1;
        int i3 = f79046604660466;
        if (((f81046604660466 + i3) * i3) % f780466046604660466 != f80046604660466) {
            if (((m136704660466() + f81046604660466) * m136704660466()) % f780466046604660466 != f80046604660466) {
                f79046604660466 = 45;
                f80046604660466 = m136704660466();
            }
            f79046604660466 = m136704660466();
            f80046604660466 = 77;
        }
        return i2;
    }
}
