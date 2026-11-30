package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ππζπππζ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
public final class C0535 extends AbstractC0545 {

    /* JADX INFO: renamed from: П041F041F041F041F041FП, reason: contains not printable characters */
    private static final int f3850041F041F041F041F041F = 127;

    /* JADX INFO: renamed from: П041FПППП041F, reason: contains not printable characters */
    private static final int f3851041F041F = 1921;

    /* JADX INFO: renamed from: ПППППП041F, reason: contains not printable characters */
    private static final int f3852041F = 2048;

    /* JADX INFO: renamed from: Ѧ04660466046604660466Ѧ, reason: contains not printable characters */
    public static int f385304660466046604660466 = 0;

    /* JADX INFO: renamed from: Ѧ0466ѦѦѦѦ0466, reason: contains not printable characters */
    public static int f385404660466 = 2;

    /* JADX INFO: renamed from: ѦѦ0466046604660466Ѧ, reason: contains not printable characters */
    public static int f38550466046604660466 = 13;

    /* JADX INFO: renamed from: ѦѦѦѦѦѦ0466, reason: contains not printable characters */
    public static int f38560466 = 1;

    /* JADX INFO: renamed from: Ѧ04660466ѦѦѦ0466, reason: contains not printable characters */
    public static int m10382046604660466() {
        return 1;
    }

    /* JADX INFO: renamed from: ѦѦ0466ѦѦѦ0466, reason: contains not printable characters */
    public static int m1038304660466() {
        return 33;
    }

    /* JADX INFO: renamed from: ѦѦѦ0466ѦѦ0466, reason: contains not printable characters */
    public static int m1038404660466() {
        return 2;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0545
    /* JADX INFO: renamed from: Ѳ0472047204720472Ѳ0472 */
    public int mo1008604720472047204720472(int i) {
        int i2 = i % f3851041F041F;
        if (i2 == 0) {
            int i3 = f38550466046604660466;
            if (((f38560466 + i3) * i3) % f385404660466 == f385304660466046604660466) {
                return 0;
            }
            f38550466046604660466 = m1038304660466();
            f385304660466046604660466 = m1038304660466();
            return 0;
        }
        if (i2 < 0) {
            i2 += f3851041F041F;
            int i4 = f38550466046604660466;
            if (((f38560466 + i4) * i4) % m1038404660466() != f385304660466046604660466) {
                f38550466046604660466 = 6;
                f385304660466046604660466 = m1038304660466();
            }
        }
        return i2 + 127;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0545
    /* JADX INFO: renamed from: Ѳ0472ѲѲѲ04720472 */
    public boolean mo10087047204720472(int i) {
        if (i < 0) {
            return false;
        }
        if (i <= 0 || i >= 128) {
            int i2 = f38550466046604660466;
            if (((f38560466 + i2) * i2) % f385404660466 != f385304660466046604660466) {
                f38550466046604660466 = 56;
                f385304660466046604660466 = 52;
            }
            return i < 2048;
        }
        int i3 = f38550466046604660466;
        if ((i3 * (f38560466 + i3)) % f385404660466 == 0) {
            return false;
        }
        f38550466046604660466 = m1038304660466();
        f385304660466046604660466 = 36;
        return false;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0545
    /* JADX INFO: renamed from: ѲѲ047204720472Ѳ0472 */
    public int mo100880472047204720472() {
        int i = f38550466046604660466;
        if (((f38560466 + i) * i) % f385404660466 == f385304660466046604660466) {
            return f3851041F041F;
        }
        f38550466046604660466 = 62;
        f385304660466046604660466 = 79;
        return f3851041F041F;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0545
    /* JADX INFO: renamed from: ѲѲѲѲѲ04720472 */
    public int mo1008904720472(int i) {
        int i2 = f38550466046604660466;
        if (((f38560466 + i2) * i2) % f385404660466 != f385304660466046604660466) {
            f38550466046604660466 = 98;
            f385304660466046604660466 = m1038304660466();
        }
        if (((f38550466046604660466 + m10382046604660466()) * f38550466046604660466) % f385404660466 != f385304660466046604660466) {
            f38550466046604660466 = 48;
            f385304660466046604660466 = 12;
        }
        if (i == 0) {
            return 0;
        }
        return i - 127;
    }
}
