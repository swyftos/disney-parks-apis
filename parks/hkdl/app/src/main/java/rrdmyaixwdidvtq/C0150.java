package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πππζππζ, reason: contains not printable characters */
/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class C0150 {

    /* JADX INFO: renamed from: П041F041F041FПП041F, reason: contains not printable characters */
    public static final int f176041F041F041F041F = 56320;

    /* JADX INFO: renamed from: П041FП041FПП041F, reason: contains not printable characters */
    public static final int f177041F041F041F = 55296;

    /* JADX INFO: renamed from: ПП041F041FПП041F, reason: contains not printable characters */
    public static final int f178041F041F041F = 56320;

    /* JADX INFO: renamed from: ПППП041FП041F, reason: contains not printable characters */
    public static final int f179041F041F = 57344;

    /* JADX INFO: renamed from: Ѧ04660466Ѧ0466Ѧ0466, reason: contains not printable characters */
    public static int f1800466046604660466 = 31;

    /* JADX INFO: renamed from: ѦѦ046604660466Ѧ0466, reason: contains not printable characters */
    public static int f1810466046604660466 = 2;

    /* JADX INFO: renamed from: ѦѦѦ04660466Ѧ0466, reason: contains not printable characters */
    public static int f182046604660466 = 0;

    /* JADX INFO: renamed from: ѦѦѦѦѦ04660466, reason: contains not printable characters */
    public static int f18304660466 = 1;

    /* JADX INFO: renamed from: П041F041FП041FП041F, reason: contains not printable characters */
    private int f184041F041F041F041F;

    /* JADX INFO: renamed from: П041FПП041FП041F, reason: contains not printable characters */
    private final String f185041F041F041F;

    /* JADX INFO: renamed from: ПП041FП041FП041F, reason: contains not printable characters */
    private final int f186041F041F041F;

    public C0150(String str) {
        this.f185041F041F041F = str;
        this.f186041F041F041F = str.length();
    }

    /* JADX INFO: renamed from: Ѧ0466046604660466Ѧ0466, reason: contains not printable characters */
    public static int m181604660466046604660466() {
        return 56;
    }

    /* JADX INFO: renamed from: Ѧ0466Ѧ04660466Ѧ0466, reason: contains not printable characters */
    public static int m18170466046604660466() {
        return 1;
    }

    /* JADX INFO: renamed from: Ѧ0466ѦѦѦ04660466, reason: contains not printable characters */
    public static int m1818046604660466() {
        return 2;
    }

    /* JADX INFO: renamed from: Ѳ04720472ѲѲ04720472, reason: contains not printable characters */
    public boolean m18190472047204720472() {
        int i = f1800466046604660466;
        if (((f18304660466 + i) * i) % f1810466046604660466 != f182046604660466) {
            f1800466046604660466 = 72;
            f182046604660466 = m181604660466046604660466();
        }
        if (((i + f18304660466) * f1800466046604660466) % m1818046604660466() != f182046604660466) {
            f1800466046604660466 = m181604660466046604660466();
            f182046604660466 = m181604660466046604660466();
        }
        return this.f184041F041F041F041F < this.f186041F041F041F;
    }

    /* JADX INFO: renamed from: ѲѲ0472ѲѲ04720472, reason: contains not printable characters */
    public int m1820047204720472() {
        if (((f1800466046604660466 + m18170466046604660466()) * f1800466046604660466) % f1810466046604660466 != f182046604660466) {
            f1800466046604660466 = m181604660466046604660466();
            f182046604660466 = m181604660466046604660466();
        }
        char cCharAt = this.f185041F041F041F.charAt(this.f184041F041F041F041F);
        int i = f1800466046604660466;
        if (((f18304660466 + i) * i) % f1810466046604660466 != f182046604660466) {
            f1800466046604660466 = 57;
            f182046604660466 = m181604660466046604660466();
        }
        this.f184041F041F041F041F++;
        return 65535 & cCharAt;
    }
}
