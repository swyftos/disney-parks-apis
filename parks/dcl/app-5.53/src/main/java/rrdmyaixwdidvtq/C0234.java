package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πζζπππζ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class C0234 extends AbstractC0312 {

    /* JADX INFO: renamed from: П041F041FППП041F, reason: contains not printable characters */
    private static final int f888041F041F041F = 128;

    /* JADX INFO: renamed from: ПП041FППП041F, reason: contains not printable characters */
    private static final int f889041F041F = 1;

    /* JADX INFO: renamed from: ППП041FПП041F, reason: contains not printable characters */
    private static final int f890041F041F = 127;

    /* JADX INFO: renamed from: Ѧ046604660466ѦѦ0466, reason: contains not printable characters */
    public static int f8910466046604660466 = 2;

    /* JADX INFO: renamed from: Ѧ0466Ѧ0466ѦѦ0466, reason: contains not printable characters */
    public static int f892046604660466 = 5;

    /* JADX INFO: renamed from: Ѧ0466ѦѦ0466Ѧ0466, reason: contains not printable characters */
    public static int f893046604660466 = 0;

    /* JADX INFO: renamed from: ѦѦ04660466ѦѦ0466, reason: contains not printable characters */
    public static int f894046604660466 = 1;

    /* JADX INFO: renamed from: ѦѦ0466Ѧ0466Ѧ0466, reason: contains not printable characters */
    public static int m2760046604660466() {
        return 0;
    }

    /* JADX INFO: renamed from: ѦѦѦѦ0466Ѧ0466, reason: contains not printable characters */
    public static int m276104660466() {
        return 24;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0312
    /* JADX INFO: renamed from: Ѳ0472047204720472Ѳ0472 */
    public int mo275604720472047204720472(int i) {
        int i2 = i % f890041F041F;
        int i3 = f892046604660466;
        if (((f894046604660466 + i3) * i3) % f8910466046604660466 != f893046604660466) {
            f892046604660466 = 13;
            f893046604660466 = m276104660466();
        }
        int i4 = f892046604660466;
        if ((i4 * (f894046604660466 + i4)) % f8910466046604660466 != 0) {
            f892046604660466 = m276104660466();
            f893046604660466 = m276104660466();
        }
        if (i2 < 0) {
            i2 += f890041F041F;
        }
        return i2 + 1;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0312
    /* JADX INFO: renamed from: Ѳ0472ѲѲѲ04720472 */
    public boolean mo2757047204720472(int i) {
        if (i < 1) {
            return false;
        }
        int i2 = f892046604660466;
        if (((f894046604660466 + i2) * i2) % f8910466046604660466 != m2760046604660466()) {
            f892046604660466 = m276104660466();
            f893046604660466 = m276104660466();
        }
        return i < f888041F041F041F;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0312
    /* JADX INFO: renamed from: ѲѲ047204720472Ѳ0472 */
    public int mo27580472047204720472() {
        return f890041F041F;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0312
    /* JADX INFO: renamed from: ѲѲѲѲѲ04720472 */
    public int mo275904720472(int i) {
        int i2 = i - 1;
        int i3 = f892046604660466;
        if (((f894046604660466 + i3) * i3) % f8910466046604660466 != f893046604660466) {
            if (((m276104660466() + f894046604660466) * m276104660466()) % f8910466046604660466 != f893046604660466) {
                f892046604660466 = 45;
                f893046604660466 = m276104660466();
            }
            f892046604660466 = m276104660466();
            f893046604660466 = 77;
        }
        return i2;
    }
}
