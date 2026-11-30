package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πζζπππζ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
public final class C0467 extends AbstractC0545 {

    /* JADX INFO: renamed from: П041F041FППП041F, reason: contains not printable characters */
    private static final int f3551041F041F041F = 128;

    /* JADX INFO: renamed from: ПП041FППП041F, reason: contains not printable characters */
    private static final int f3552041F041F = 1;

    /* JADX INFO: renamed from: ППП041FПП041F, reason: contains not printable characters */
    private static final int f3553041F041F = 127;

    /* JADX INFO: renamed from: Ѧ046604660466ѦѦ0466, reason: contains not printable characters */
    public static int f35540466046604660466 = 2;

    /* JADX INFO: renamed from: Ѧ0466Ѧ0466ѦѦ0466, reason: contains not printable characters */
    public static int f3555046604660466 = 5;

    /* JADX INFO: renamed from: Ѧ0466ѦѦ0466Ѧ0466, reason: contains not printable characters */
    public static int f3556046604660466 = 0;

    /* JADX INFO: renamed from: ѦѦ04660466ѦѦ0466, reason: contains not printable characters */
    public static int f3557046604660466 = 1;

    /* JADX INFO: renamed from: ѦѦ0466Ѧ0466Ѧ0466, reason: contains not printable characters */
    public static int m10090046604660466() {
        return 0;
    }

    /* JADX INFO: renamed from: ѦѦѦѦ0466Ѧ0466, reason: contains not printable characters */
    public static int m1009104660466() {
        return 24;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0545
    /* JADX INFO: renamed from: Ѳ0472047204720472Ѳ0472 */
    public int mo1008604720472047204720472(int i) {
        int i2 = i % 127;
        int i3 = f3555046604660466;
        if (((f3557046604660466 + i3) * i3) % f35540466046604660466 != f3556046604660466) {
            f3555046604660466 = 13;
            f3556046604660466 = m1009104660466();
        }
        int i4 = f3555046604660466;
        if ((i4 * (f3557046604660466 + i4)) % f35540466046604660466 != 0) {
            f3555046604660466 = m1009104660466();
            f3556046604660466 = m1009104660466();
        }
        if (i2 < 0) {
            i2 += 127;
        }
        return i2 + 1;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0545
    /* JADX INFO: renamed from: Ѳ0472ѲѲѲ04720472 */
    public boolean mo10087047204720472(int i) {
        if (i < 1) {
            return false;
        }
        int i2 = f3555046604660466;
        if (((f3557046604660466 + i2) * i2) % f35540466046604660466 != m10090046604660466()) {
            f3555046604660466 = m1009104660466();
            f3556046604660466 = m1009104660466();
        }
        return i < 128;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0545
    /* JADX INFO: renamed from: ѲѲ047204720472Ѳ0472 */
    public int mo100880472047204720472() {
        return 127;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0545
    /* JADX INFO: renamed from: ѲѲѲѲѲ04720472 */
    public int mo1008904720472(int i) {
        int i2 = i - 1;
        int i3 = f3555046604660466;
        if (((f3557046604660466 + i3) * i3) % f35540466046604660466 != f3556046604660466) {
            if (((m1009104660466() + f3557046604660466) * m1009104660466()) % f35540466046604660466 != f3556046604660466) {
                f3555046604660466 = 45;
                f3556046604660466 = m1009104660466();
            }
            f3555046604660466 = m1009104660466();
            f3556046604660466 = 77;
        }
        return i2;
    }
}
