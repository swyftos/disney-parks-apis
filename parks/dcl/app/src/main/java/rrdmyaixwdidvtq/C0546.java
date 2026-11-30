package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πππζππζ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
public final class C0546 {

    /* JADX INFO: renamed from: П041F041F041FПП041F, reason: contains not printable characters */
    public static final int f3895041F041F041F041F = 56320;

    /* JADX INFO: renamed from: П041FП041FПП041F, reason: contains not printable characters */
    public static final int f3896041F041F041F = 55296;

    /* JADX INFO: renamed from: ПП041F041FПП041F, reason: contains not printable characters */
    public static final int f3897041F041F041F = 56320;

    /* JADX INFO: renamed from: ПППП041FП041F, reason: contains not printable characters */
    public static final int f3898041F041F = 57344;

    /* JADX INFO: renamed from: Ѧ04660466Ѧ0466Ѧ0466, reason: contains not printable characters */
    public static int f38990466046604660466 = 31;

    /* JADX INFO: renamed from: ѦѦ046604660466Ѧ0466, reason: contains not printable characters */
    public static int f39000466046604660466 = 2;

    /* JADX INFO: renamed from: ѦѦѦ04660466Ѧ0466, reason: contains not printable characters */
    public static int f3901046604660466 = 0;

    /* JADX INFO: renamed from: ѦѦѦѦѦ04660466, reason: contains not printable characters */
    public static int f390204660466 = 1;

    /* JADX INFO: renamed from: П041F041FП041FП041F, reason: contains not printable characters */
    private int f3903041F041F041F041F;

    /* JADX INFO: renamed from: П041FПП041FП041F, reason: contains not printable characters */
    private final String f3904041F041F041F;

    /* JADX INFO: renamed from: ПП041FП041FП041F, reason: contains not printable characters */
    private final int f3905041F041F041F;

    public C0546(String str) {
        this.f3904041F041F041F = str;
        this.f3905041F041F041F = str.length();
    }

    /* JADX INFO: renamed from: Ѧ0466046604660466Ѧ0466, reason: contains not printable characters */
    public static int m1045004660466046604660466() {
        return 56;
    }

    /* JADX INFO: renamed from: Ѧ0466Ѧ04660466Ѧ0466, reason: contains not printable characters */
    public static int m104510466046604660466() {
        return 1;
    }

    /* JADX INFO: renamed from: Ѧ0466ѦѦѦ04660466, reason: contains not printable characters */
    public static int m10452046604660466() {
        return 2;
    }

    /* JADX INFO: renamed from: Ѳ04720472ѲѲ04720472, reason: contains not printable characters */
    public boolean m104530472047204720472() {
        int i = f38990466046604660466;
        if (((f390204660466 + i) * i) % f39000466046604660466 != f3901046604660466) {
            f38990466046604660466 = 72;
            f3901046604660466 = m1045004660466046604660466();
        }
        if (((i + f390204660466) * f38990466046604660466) % m10452046604660466() != f3901046604660466) {
            f38990466046604660466 = m1045004660466046604660466();
            f3901046604660466 = m1045004660466046604660466();
        }
        return this.f3903041F041F041F041F < this.f3905041F041F041F;
    }

    /* JADX INFO: renamed from: ѲѲ0472ѲѲ04720472, reason: contains not printable characters */
    public int m10454047204720472() {
        if (((f38990466046604660466 + m104510466046604660466()) * f38990466046604660466) % f39000466046604660466 != f3901046604660466) {
            f38990466046604660466 = m1045004660466046604660466();
            f3901046604660466 = m1045004660466046604660466();
        }
        char cCharAt = this.f3904041F041F041F.charAt(this.f3903041F041F041F041F);
        int i = f38990466046604660466;
        if (((f390204660466 + i) * i) % f39000466046604660466 != f3901046604660466) {
            f38990466046604660466 = 57;
            f3901046604660466 = m1045004660466046604660466();
        }
        this.f3903041F041F041F041F++;
        return 65535 & cCharAt;
    }
}
