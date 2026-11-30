package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πζζπππζ, reason: contains not printable characters */
/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class C0118 extends AbstractC0149 {

    /* JADX INFO: renamed from: П041F041FППП041F, reason: contains not printable characters */
    private static final int f76041F041F041F = 128;

    /* JADX INFO: renamed from: ПП041FППП041F, reason: contains not printable characters */
    private static final int f77041F041F = 1;

    /* JADX INFO: renamed from: ППП041FПП041F, reason: contains not printable characters */
    private static final int f78041F041F = 127;

    /* JADX INFO: renamed from: Ѧ046604660466ѦѦ0466, reason: contains not printable characters */
    public static int f790466046604660466 = 2;

    /* JADX INFO: renamed from: Ѧ0466Ѧ0466ѦѦ0466, reason: contains not printable characters */
    public static int f80046604660466 = 5;

    /* JADX INFO: renamed from: Ѧ0466ѦѦ0466Ѧ0466, reason: contains not printable characters */
    public static int f81046604660466 = 0;

    /* JADX INFO: renamed from: ѦѦ04660466ѦѦ0466, reason: contains not printable characters */
    public static int f82046604660466 = 1;

    /* JADX INFO: renamed from: ѦѦ0466Ѧ0466Ѧ0466, reason: contains not printable characters */
    public static int m1763046604660466() {
        return 0;
    }

    /* JADX INFO: renamed from: ѦѦѦѦ0466Ѧ0466, reason: contains not printable characters */
    public static int m176404660466() {
        return 24;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0149
    /* JADX INFO: renamed from: Ѳ0472047204720472Ѳ0472 */
    public int mo175904720472047204720472(int i) {
        int i2 = i % 127;
        int i3 = f80046604660466;
        if (((f82046604660466 + i3) * i3) % f790466046604660466 != f81046604660466) {
            f80046604660466 = 13;
            f81046604660466 = m176404660466();
        }
        int i4 = f80046604660466;
        if ((i4 * (f82046604660466 + i4)) % f790466046604660466 != 0) {
            f80046604660466 = m176404660466();
            f81046604660466 = m176404660466();
        }
        if (i2 < 0) {
            i2 += 127;
        }
        return i2 + 1;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0149
    /* JADX INFO: renamed from: Ѳ0472ѲѲѲ04720472 */
    public boolean mo1760047204720472(int i) {
        if (i < 1) {
            return false;
        }
        int i2 = f80046604660466;
        if (((f82046604660466 + i2) * i2) % f790466046604660466 != m1763046604660466()) {
            f80046604660466 = m176404660466();
            f81046604660466 = m176404660466();
        }
        return i < 128;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0149
    /* JADX INFO: renamed from: ѲѲ047204720472Ѳ0472 */
    public int mo17610472047204720472() {
        return 127;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0149
    /* JADX INFO: renamed from: ѲѲѲѲѲ04720472 */
    public int mo176204720472(int i) {
        int i2 = i - 1;
        int i3 = f80046604660466;
        if (((f82046604660466 + i3) * i3) % f790466046604660466 != f81046604660466) {
            if (((m176404660466() + f82046604660466) * m176404660466()) % f790466046604660466 != f81046604660466) {
                f80046604660466 = 45;
                f81046604660466 = m176404660466();
            }
            f80046604660466 = m176404660466();
            f81046604660466 = 77;
        }
        return i2;
    }
}
