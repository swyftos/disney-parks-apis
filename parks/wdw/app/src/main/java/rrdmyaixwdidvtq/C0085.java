package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πππζππζ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes10.dex */
public final class C0085 {

    /* JADX INFO: renamed from: П041F041F041FПП041F, reason: contains not printable characters */
    public static final int f156041F041F041F041F = 56320;

    /* JADX INFO: renamed from: П041FП041FПП041F, reason: contains not printable characters */
    public static final int f157041F041F041F = 55296;

    /* JADX INFO: renamed from: ПП041F041FПП041F, reason: contains not printable characters */
    public static final int f158041F041F041F = 56320;

    /* JADX INFO: renamed from: ПППП041FП041F, reason: contains not printable characters */
    public static final int f159041F041F = 57344;

    /* JADX INFO: renamed from: Ѧ04660466Ѧ0466Ѧ0466, reason: contains not printable characters */
    public static int f1600466046604660466 = 31;

    /* JADX INFO: renamed from: ѦѦ046604660466Ѧ0466, reason: contains not printable characters */
    public static int f1610466046604660466 = 2;

    /* JADX INFO: renamed from: ѦѦѦ04660466Ѧ0466, reason: contains not printable characters */
    public static int f162046604660466 = 0;

    /* JADX INFO: renamed from: ѦѦѦѦѦ04660466, reason: contains not printable characters */
    public static int f16304660466 = 1;

    /* JADX INFO: renamed from: П041F041FП041FП041F, reason: contains not printable characters */
    private int f164041F041F041F041F;

    /* JADX INFO: renamed from: П041FПП041FП041F, reason: contains not printable characters */
    private final String f165041F041F041F;

    /* JADX INFO: renamed from: ПП041FП041FП041F, reason: contains not printable characters */
    private final int f166041F041F041F;

    public C0085(String str) {
        this.f165041F041F041F = str;
        this.f166041F041F041F = str.length();
    }

    /* JADX INFO: renamed from: Ѧ0466046604660466Ѧ0466, reason: contains not printable characters */
    public static int m38704660466046604660466() {
        return 56;
    }

    /* JADX INFO: renamed from: Ѧ0466Ѧ04660466Ѧ0466, reason: contains not printable characters */
    public static int m3880466046604660466() {
        return 1;
    }

    /* JADX INFO: renamed from: Ѧ0466ѦѦѦ04660466, reason: contains not printable characters */
    public static int m389046604660466() {
        return 2;
    }

    /* JADX INFO: renamed from: Ѳ04720472ѲѲ04720472, reason: contains not printable characters */
    public boolean m3900472047204720472() {
        int i = f1600466046604660466;
        if (((f16304660466 + i) * i) % f1610466046604660466 != f162046604660466) {
            f1600466046604660466 = 72;
            f162046604660466 = m38704660466046604660466();
        }
        if (((i + f16304660466) * f1600466046604660466) % m389046604660466() != f162046604660466) {
            f1600466046604660466 = m38704660466046604660466();
            f162046604660466 = m38704660466046604660466();
        }
        return this.f164041F041F041F041F < this.f166041F041F041F;
    }

    /* JADX INFO: renamed from: ѲѲ0472ѲѲ04720472, reason: contains not printable characters */
    public int m391047204720472() {
        if (((f1600466046604660466 + m3880466046604660466()) * f1600466046604660466) % f1610466046604660466 != f162046604660466) {
            f1600466046604660466 = m38704660466046604660466();
            f162046604660466 = m38704660466046604660466();
        }
        char cCharAt = this.f165041F041F041F.charAt(this.f164041F041F041F041F);
        int i = f1600466046604660466;
        if (((f16304660466 + i) * i) % f1610466046604660466 != f162046604660466) {
            f1600466046604660466 = 57;
            f162046604660466 = m38704660466046604660466();
        }
        this.f164041F041F041F041F++;
        return 65535 & cCharAt;
    }
}
