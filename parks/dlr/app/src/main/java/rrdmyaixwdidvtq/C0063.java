package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πππζππζ, reason: contains not printable characters */
/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class C0063 {

    /* JADX INFO: renamed from: П041F041F041FПП041F, reason: contains not printable characters */
    public static final int f175041F041F041F041F = 56320;

    /* JADX INFO: renamed from: П041FП041FПП041F, reason: contains not printable characters */
    public static final int f176041F041F041F = 55296;

    /* JADX INFO: renamed from: ПП041F041FПП041F, reason: contains not printable characters */
    public static final int f177041F041F041F = 56320;

    /* JADX INFO: renamed from: ПППП041FП041F, reason: contains not printable characters */
    public static final int f178041F041F = 57344;

    /* JADX INFO: renamed from: Ѧ04660466Ѧ0466Ѧ0466, reason: contains not printable characters */
    public static int f1790466046604660466 = 31;

    /* JADX INFO: renamed from: ѦѦ046604660466Ѧ0466, reason: contains not printable characters */
    public static int f1800466046604660466 = 2;

    /* JADX INFO: renamed from: ѦѦѦ04660466Ѧ0466, reason: contains not printable characters */
    public static int f181046604660466 = 0;

    /* JADX INFO: renamed from: ѦѦѦѦѦ04660466, reason: contains not printable characters */
    public static int f18204660466 = 1;

    /* JADX INFO: renamed from: П041F041FП041FП041F, reason: contains not printable characters */
    private int f183041F041F041F041F;

    /* JADX INFO: renamed from: П041FПП041FП041F, reason: contains not printable characters */
    private final String f184041F041F041F;

    /* JADX INFO: renamed from: ПП041FП041FП041F, reason: contains not printable characters */
    private final int f185041F041F041F;

    public C0063(String str) {
        this.f184041F041F041F = str;
        this.f185041F041F041F = str.length();
    }

    /* JADX INFO: renamed from: Ѧ0466046604660466Ѧ0466, reason: contains not printable characters */
    public static int m141904660466046604660466() {
        return 56;
    }

    /* JADX INFO: renamed from: Ѧ0466Ѧ04660466Ѧ0466, reason: contains not printable characters */
    public static int m14200466046604660466() {
        return 1;
    }

    /* JADX INFO: renamed from: Ѧ0466ѦѦѦ04660466, reason: contains not printable characters */
    public static int m1421046604660466() {
        return 2;
    }

    /* JADX INFO: renamed from: Ѳ04720472ѲѲ04720472, reason: contains not printable characters */
    public boolean m14220472047204720472() {
        int i = f1790466046604660466;
        if (((f18204660466 + i) * i) % f1800466046604660466 != f181046604660466) {
            f1790466046604660466 = 72;
            f181046604660466 = m141904660466046604660466();
        }
        if (((i + f18204660466) * f1790466046604660466) % m1421046604660466() != f181046604660466) {
            f1790466046604660466 = m141904660466046604660466();
            f181046604660466 = m141904660466046604660466();
        }
        return this.f183041F041F041F041F < this.f185041F041F041F;
    }

    /* JADX INFO: renamed from: ѲѲ0472ѲѲ04720472, reason: contains not printable characters */
    public int m1423047204720472() {
        if (((f1790466046604660466 + m14200466046604660466()) * f1790466046604660466) % f1800466046604660466 != f181046604660466) {
            f1790466046604660466 = m141904660466046604660466();
            f181046604660466 = m141904660466046604660466();
        }
        char cCharAt = this.f184041F041F041F.charAt(this.f183041F041F041F041F);
        int i = f1790466046604660466;
        if (((f18204660466 + i) * i) % f1800466046604660466 != f181046604660466) {
            f1790466046604660466 = 57;
            f181046604660466 = m141904660466046604660466();
        }
        this.f183041F041F041F041F++;
        return 65535 & cCharAt;
    }
}
