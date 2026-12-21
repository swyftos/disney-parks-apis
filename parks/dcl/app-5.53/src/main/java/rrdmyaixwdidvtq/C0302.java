package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ππζπππζ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class C0302 extends AbstractC0312 {

    /* JADX INFO: renamed from: П041F041F041F041F041FП, reason: contains not printable characters */
    private static final int f1187041F041F041F041F041F = 127;

    /* JADX INFO: renamed from: П041FПППП041F, reason: contains not printable characters */
    private static final int f1188041F041F = 1921;

    /* JADX INFO: renamed from: ПППППП041F, reason: contains not printable characters */
    private static final int f1189041F = 2048;

    /* JADX INFO: renamed from: Ѧ04660466046604660466Ѧ, reason: contains not printable characters */
    public static int f119004660466046604660466 = 0;

    /* JADX INFO: renamed from: Ѧ0466ѦѦѦѦ0466, reason: contains not printable characters */
    public static int f119104660466 = 2;

    /* JADX INFO: renamed from: ѦѦ0466046604660466Ѧ, reason: contains not printable characters */
    public static int f11920466046604660466 = 13;

    /* JADX INFO: renamed from: ѦѦѦѦѦѦ0466, reason: contains not printable characters */
    public static int f11930466 = 1;

    /* JADX INFO: renamed from: Ѧ04660466ѦѦѦ0466, reason: contains not printable characters */
    public static int m3052046604660466() {
        return 1;
    }

    /* JADX INFO: renamed from: ѦѦ0466ѦѦѦ0466, reason: contains not printable characters */
    public static int m305304660466() {
        return 33;
    }

    /* JADX INFO: renamed from: ѦѦѦ0466ѦѦ0466, reason: contains not printable characters */
    public static int m305404660466() {
        return 2;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0312
    /* JADX INFO: renamed from: Ѳ0472047204720472Ѳ0472 */
    public int mo275604720472047204720472(int i) {
        int i2 = i % f1188041F041F;
        if (i2 == 0) {
            int i3 = f11920466046604660466;
            if (((f11930466 + i3) * i3) % f119104660466 == f119004660466046604660466) {
                return 0;
            }
            f11920466046604660466 = m305304660466();
            f119004660466046604660466 = m305304660466();
            return 0;
        }
        if (i2 < 0) {
            i2 += f1188041F041F;
            int i4 = f11920466046604660466;
            if (((f11930466 + i4) * i4) % m305404660466() != f119004660466046604660466) {
                f11920466046604660466 = 6;
                f119004660466046604660466 = m305304660466();
            }
        }
        return i2 + f1187041F041F041F041F041F;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0312
    /* JADX INFO: renamed from: Ѳ0472ѲѲѲ04720472 */
    public boolean mo2757047204720472(int i) {
        if (i < 0) {
            return false;
        }
        if (i <= 0 || i >= 128) {
            int i2 = f11920466046604660466;
            if (((f11930466 + i2) * i2) % f119104660466 != f119004660466046604660466) {
                f11920466046604660466 = 56;
                f119004660466046604660466 = 52;
            }
            return i < f1189041F;
        }
        int i3 = f11920466046604660466;
        if ((i3 * (f11930466 + i3)) % f119104660466 == 0) {
            return false;
        }
        f11920466046604660466 = m305304660466();
        f119004660466046604660466 = 36;
        return false;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0312
    /* JADX INFO: renamed from: ѲѲ047204720472Ѳ0472 */
    public int mo27580472047204720472() {
        int i = f11920466046604660466;
        if (((f11930466 + i) * i) % f119104660466 == f119004660466046604660466) {
            return f1188041F041F;
        }
        f11920466046604660466 = 62;
        f119004660466046604660466 = 79;
        return f1188041F041F;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0312
    /* JADX INFO: renamed from: ѲѲѲѲѲ04720472 */
    public int mo275904720472(int i) {
        int i2 = f11920466046604660466;
        if (((f11930466 + i2) * i2) % f119104660466 != f119004660466046604660466) {
            f11920466046604660466 = 98;
            f119004660466046604660466 = m305304660466();
        }
        if (((f11920466046604660466 + m3052046604660466()) * f11920466046604660466) % f119104660466 != f119004660466046604660466) {
            f11920466046604660466 = 48;
            f119004660466046604660466 = 12;
        }
        if (i == 0) {
            return 0;
        }
        return i - 127;
    }
}
