package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πζζπππζ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes10.dex */
public final class C0053 extends AbstractC0084 {

    /* JADX INFO: renamed from: П041F041FППП041F, reason: contains not printable characters */
    private static final int f56041F041F041F = 128;

    /* JADX INFO: renamed from: ПП041FППП041F, reason: contains not printable characters */
    private static final int f57041F041F = 1;

    /* JADX INFO: renamed from: ППП041FПП041F, reason: contains not printable characters */
    private static final int f58041F041F = 127;

    /* JADX INFO: renamed from: Ѧ046604660466ѦѦ0466, reason: contains not printable characters */
    public static int f590466046604660466 = 2;

    /* JADX INFO: renamed from: Ѧ0466Ѧ0466ѦѦ0466, reason: contains not printable characters */
    public static int f60046604660466 = 5;

    /* JADX INFO: renamed from: Ѧ0466ѦѦ0466Ѧ0466, reason: contains not printable characters */
    public static int f61046604660466 = 0;

    /* JADX INFO: renamed from: ѦѦ04660466ѦѦ0466, reason: contains not printable characters */
    public static int f62046604660466 = 1;

    /* JADX INFO: renamed from: ѦѦ0466Ѧ0466Ѧ0466, reason: contains not printable characters */
    public static int m334046604660466() {
        return 0;
    }

    /* JADX INFO: renamed from: ѦѦѦѦ0466Ѧ0466, reason: contains not printable characters */
    public static int m33504660466() {
        return 24;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0084
    /* JADX INFO: renamed from: Ѳ0472047204720472Ѳ0472 */
    public int mo33004720472047204720472(int i) {
        int i2 = i % f58041F041F;
        int i3 = f60046604660466;
        if (((f62046604660466 + i3) * i3) % f590466046604660466 != f61046604660466) {
            f60046604660466 = 13;
            f61046604660466 = m33504660466();
        }
        int i4 = f60046604660466;
        if ((i4 * (f62046604660466 + i4)) % f590466046604660466 != 0) {
            f60046604660466 = m33504660466();
            f61046604660466 = m33504660466();
        }
        if (i2 < 0) {
            i2 += f58041F041F;
        }
        return i2 + 1;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0084
    /* JADX INFO: renamed from: Ѳ0472ѲѲѲ04720472 */
    public boolean mo331047204720472(int i) {
        if (i < 1) {
            return false;
        }
        int i2 = f60046604660466;
        if (((f62046604660466 + i2) * i2) % f590466046604660466 != m334046604660466()) {
            f60046604660466 = m33504660466();
            f61046604660466 = m33504660466();
        }
        return i < f56041F041F041F;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0084
    /* JADX INFO: renamed from: ѲѲ047204720472Ѳ0472 */
    public int mo3320472047204720472() {
        return f58041F041F;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0084
    /* JADX INFO: renamed from: ѲѲѲѲѲ04720472 */
    public int mo33304720472(int i) {
        int i2 = i - 1;
        int i3 = f60046604660466;
        if (((f62046604660466 + i3) * i3) % f590466046604660466 != f61046604660466) {
            if (((m33504660466() + f62046604660466) * m33504660466()) % f590466046604660466 != f61046604660466) {
                f60046604660466 = 45;
                f61046604660466 = m33504660466();
            }
            f60046604660466 = m33504660466();
            f61046604660466 = 77;
        }
        return i2;
    }
}
