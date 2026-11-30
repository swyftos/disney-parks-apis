package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ππζπππζ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes10.dex */
public final class C0083 extends AbstractC0084 {

    /* JADX INFO: renamed from: П041F041F041F041F041FП, reason: contains not printable characters */
    private static final int f142041F041F041F041F041F = 127;

    /* JADX INFO: renamed from: П041FПППП041F, reason: contains not printable characters */
    private static final int f143041F041F = 1921;

    /* JADX INFO: renamed from: ПППППП041F, reason: contains not printable characters */
    private static final int f144041F = 2048;

    /* JADX INFO: renamed from: Ѧ04660466046604660466Ѧ, reason: contains not printable characters */
    public static int f14504660466046604660466 = 0;

    /* JADX INFO: renamed from: Ѧ0466ѦѦѦѦ0466, reason: contains not printable characters */
    public static int f14604660466 = 2;

    /* JADX INFO: renamed from: ѦѦ0466046604660466Ѧ, reason: contains not printable characters */
    public static int f1470466046604660466 = 13;

    /* JADX INFO: renamed from: ѦѦѦѦѦѦ0466, reason: contains not printable characters */
    public static int f1480466 = 1;

    /* JADX INFO: renamed from: Ѧ04660466ѦѦѦ0466, reason: contains not printable characters */
    public static int m380046604660466() {
        return 1;
    }

    /* JADX INFO: renamed from: ѦѦ0466ѦѦѦ0466, reason: contains not printable characters */
    public static int m38104660466() {
        return 33;
    }

    /* JADX INFO: renamed from: ѦѦѦ0466ѦѦ0466, reason: contains not printable characters */
    public static int m38204660466() {
        return 2;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0084
    /* JADX INFO: renamed from: Ѳ0472047204720472Ѳ0472 */
    public int mo33004720472047204720472(int i) {
        int i2 = i % f143041F041F;
        if (i2 == 0) {
            int i3 = f1470466046604660466;
            if (((f1480466 + i3) * i3) % f14604660466 == f14504660466046604660466) {
                return 0;
            }
            f1470466046604660466 = m38104660466();
            f14504660466046604660466 = m38104660466();
            return 0;
        }
        if (i2 < 0) {
            i2 += f143041F041F;
            int i4 = f1470466046604660466;
            if (((f1480466 + i4) * i4) % m38204660466() != f14504660466046604660466) {
                f1470466046604660466 = 6;
                f14504660466046604660466 = m38104660466();
            }
        }
        return i2 + f142041F041F041F041F041F;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0084
    /* JADX INFO: renamed from: Ѳ0472ѲѲѲ04720472 */
    public boolean mo331047204720472(int i) {
        if (i < 0) {
            return false;
        }
        if (i <= 0 || i >= 128) {
            int i2 = f1470466046604660466;
            if (((f1480466 + i2) * i2) % f14604660466 != f14504660466046604660466) {
                f1470466046604660466 = 56;
                f14504660466046604660466 = 52;
            }
            return i < 2048;
        }
        int i3 = f1470466046604660466;
        if ((i3 * (f1480466 + i3)) % f14604660466 == 0) {
            return false;
        }
        f1470466046604660466 = m38104660466();
        f14504660466046604660466 = 36;
        return false;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0084
    /* JADX INFO: renamed from: ѲѲ047204720472Ѳ0472 */
    public int mo3320472047204720472() {
        int i = f1470466046604660466;
        if (((f1480466 + i) * i) % f14604660466 == f14504660466046604660466) {
            return f143041F041F;
        }
        f1470466046604660466 = 62;
        f14504660466046604660466 = 79;
        return f143041F041F;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0084
    /* JADX INFO: renamed from: ѲѲѲѲѲ04720472 */
    public int mo33304720472(int i) {
        int i2 = f1470466046604660466;
        if (((f1480466 + i2) * i2) % f14604660466 != f14504660466046604660466) {
            f1470466046604660466 = 98;
            f14504660466046604660466 = m38104660466();
        }
        if (((f1470466046604660466 + m380046604660466()) * f1470466046604660466) % f14604660466 != f14504660466046604660466) {
            f1470466046604660466 = 48;
            f14504660466046604660466 = 12;
        }
        if (i == 0) {
            return 0;
        }
        return i - 127;
    }
}
