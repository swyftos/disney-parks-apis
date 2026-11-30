package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ππζπππζ, reason: contains not printable characters */
/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class C0061 extends AbstractC0062 {

    /* JADX INFO: renamed from: П041F041F041F041F041FП, reason: contains not printable characters */
    private static final int f161041F041F041F041F041F = 127;

    /* JADX INFO: renamed from: П041FПППП041F, reason: contains not printable characters */
    private static final int f162041F041F = 1921;

    /* JADX INFO: renamed from: ПППППП041F, reason: contains not printable characters */
    private static final int f163041F = 2048;

    /* JADX INFO: renamed from: Ѧ04660466046604660466Ѧ, reason: contains not printable characters */
    public static int f16404660466046604660466 = 0;

    /* JADX INFO: renamed from: Ѧ0466ѦѦѦѦ0466, reason: contains not printable characters */
    public static int f16504660466 = 2;

    /* JADX INFO: renamed from: ѦѦ0466046604660466Ѧ, reason: contains not printable characters */
    public static int f1660466046604660466 = 13;

    /* JADX INFO: renamed from: ѦѦѦѦѦѦ0466, reason: contains not printable characters */
    public static int f1670466 = 1;

    /* JADX INFO: renamed from: Ѧ04660466ѦѦѦ0466, reason: contains not printable characters */
    public static int m1412046604660466() {
        return 1;
    }

    /* JADX INFO: renamed from: ѦѦ0466ѦѦѦ0466, reason: contains not printable characters */
    public static int m141304660466() {
        return 33;
    }

    /* JADX INFO: renamed from: ѦѦѦ0466ѦѦ0466, reason: contains not printable characters */
    public static int m141404660466() {
        return 2;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0062
    /* JADX INFO: renamed from: Ѳ0472047204720472Ѳ0472 */
    public int mo136204720472047204720472(int i) {
        int i2 = i % f162041F041F;
        if (i2 == 0) {
            int i3 = f1660466046604660466;
            if (((f1670466 + i3) * i3) % f16504660466 == f16404660466046604660466) {
                return 0;
            }
            f1660466046604660466 = m141304660466();
            f16404660466046604660466 = m141304660466();
            return 0;
        }
        if (i2 < 0) {
            i2 += f162041F041F;
            int i4 = f1660466046604660466;
            if (((f1670466 + i4) * i4) % m141404660466() != f16404660466046604660466) {
                f1660466046604660466 = 6;
                f16404660466046604660466 = m141304660466();
            }
        }
        return i2 + f161041F041F041F041F041F;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0062
    /* JADX INFO: renamed from: Ѳ0472ѲѲѲ04720472 */
    public boolean mo1363047204720472(int i) {
        if (i < 0) {
            return false;
        }
        if (i <= 0 || i >= 128) {
            int i2 = f1660466046604660466;
            if (((f1670466 + i2) * i2) % f16504660466 != f16404660466046604660466) {
                f1660466046604660466 = 56;
                f16404660466046604660466 = 52;
            }
            return i < f163041F;
        }
        int i3 = f1660466046604660466;
        if ((i3 * (f1670466 + i3)) % f16504660466 == 0) {
            return false;
        }
        f1660466046604660466 = m141304660466();
        f16404660466046604660466 = 36;
        return false;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0062
    /* JADX INFO: renamed from: ѲѲ047204720472Ѳ0472 */
    public int mo13640472047204720472() {
        int i = f1660466046604660466;
        if (((f1670466 + i) * i) % f16504660466 == f16404660466046604660466) {
            return f162041F041F;
        }
        f1660466046604660466 = 62;
        f16404660466046604660466 = 79;
        return f162041F041F;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0062
    /* JADX INFO: renamed from: ѲѲѲѲѲ04720472 */
    public int mo136504720472(int i) {
        int i2 = f1660466046604660466;
        if (((f1670466 + i2) * i2) % f16504660466 != f16404660466046604660466) {
            f1660466046604660466 = 98;
            f16404660466046604660466 = m141304660466();
        }
        if (((f1660466046604660466 + m1412046604660466()) * f1660466046604660466) % f16504660466 != f16404660466046604660466) {
            f1660466046604660466 = 48;
            f16404660466046604660466 = 12;
        }
        if (i == 0) {
            return 0;
        }
        return i - 127;
    }
}
