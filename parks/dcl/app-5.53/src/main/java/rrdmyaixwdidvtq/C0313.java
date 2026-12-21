package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πππζππζ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class C0313 {

    /* JADX INFO: renamed from: П041F041F041FПП041F, reason: contains not printable characters */
    public static final int f1232041F041F041F041F = 56320;

    /* JADX INFO: renamed from: П041FП041FПП041F, reason: contains not printable characters */
    public static final int f1233041F041F041F = 55296;

    /* JADX INFO: renamed from: ПП041F041FПП041F, reason: contains not printable characters */
    public static final int f1234041F041F041F = 56320;

    /* JADX INFO: renamed from: ПППП041FП041F, reason: contains not printable characters */
    public static final int f1235041F041F = 57344;

    /* JADX INFO: renamed from: Ѧ04660466Ѧ0466Ѧ0466, reason: contains not printable characters */
    public static int f12360466046604660466 = 31;

    /* JADX INFO: renamed from: ѦѦ046604660466Ѧ0466, reason: contains not printable characters */
    public static int f12370466046604660466 = 2;

    /* JADX INFO: renamed from: ѦѦѦ04660466Ѧ0466, reason: contains not printable characters */
    public static int f1238046604660466 = 0;

    /* JADX INFO: renamed from: ѦѦѦѦѦ04660466, reason: contains not printable characters */
    public static int f123904660466 = 1;

    /* JADX INFO: renamed from: П041F041FП041FП041F, reason: contains not printable characters */
    private int f1240041F041F041F041F;

    /* JADX INFO: renamed from: П041FПП041FП041F, reason: contains not printable characters */
    private final String f1241041F041F041F;

    /* JADX INFO: renamed from: ПП041FП041FП041F, reason: contains not printable characters */
    private final int f1242041F041F041F;

    public C0313(String str) {
        this.f1241041F041F041F = str;
        this.f1242041F041F041F = str.length();
    }

    /* JADX INFO: renamed from: Ѧ0466046604660466Ѧ0466, reason: contains not printable characters */
    public static int m312004660466046604660466() {
        return 56;
    }

    /* JADX INFO: renamed from: Ѧ0466Ѧ04660466Ѧ0466, reason: contains not printable characters */
    public static int m31210466046604660466() {
        return 1;
    }

    /* JADX INFO: renamed from: Ѧ0466ѦѦѦ04660466, reason: contains not printable characters */
    public static int m3122046604660466() {
        return 2;
    }

    /* JADX INFO: renamed from: Ѳ04720472ѲѲ04720472, reason: contains not printable characters */
    public boolean m31230472047204720472() {
        int i = f12360466046604660466;
        if (((f123904660466 + i) * i) % f12370466046604660466 != f1238046604660466) {
            f12360466046604660466 = 72;
            f1238046604660466 = m312004660466046604660466();
        }
        if (((i + f123904660466) * f12360466046604660466) % m3122046604660466() != f1238046604660466) {
            f12360466046604660466 = m312004660466046604660466();
            f1238046604660466 = m312004660466046604660466();
        }
        return this.f1240041F041F041F041F < this.f1242041F041F041F;
    }

    /* JADX INFO: renamed from: ѲѲ0472ѲѲ04720472, reason: contains not printable characters */
    public int m3124047204720472() {
        if (((f12360466046604660466 + m31210466046604660466()) * f12360466046604660466) % f12370466046604660466 != f1238046604660466) {
            f12360466046604660466 = m312004660466046604660466();
            f1238046604660466 = m312004660466046604660466();
        }
        char cCharAt = this.f1241041F041F041F.charAt(this.f1240041F041F041F041F);
        int i = f12360466046604660466;
        if (((f123904660466 + i) * i) % f12370466046604660466 != f1238046604660466) {
            f12360466046604660466 = 57;
            f1238046604660466 = m312004660466046604660466();
        }
        this.f1240041F041F041F041F++;
        return 65535 & cCharAt;
    }
}
