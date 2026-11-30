package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.χχξχξχχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0435 {

    /* JADX INFO: renamed from: Ф04240424ФФФФ, reason: contains not printable characters */
    public static int f145704240424 = 15;

    /* JADX INFO: renamed from: Ф0424Ф0424ФФФ, reason: contains not printable characters */
    public static int f145804240424 = 2;

    /* JADX INFO: renamed from: ФФФ0424ФФФ, reason: contains not printable characters */
    public static int f14590424 = 1;

    /* JADX INFO: renamed from: ц04460446044604460446ц, reason: contains not printable characters */
    public static final int f146004460446044604460446 = 57344;

    /* JADX INFO: renamed from: ц0446ц044604460446ц, reason: contains not printable characters */
    public static final int f14610446044604460446 = 56320;

    /* JADX INFO: renamed from: цц0446044604460446ц, reason: contains not printable characters */
    public static final int f14620446044604460446 = 56320;

    /* JADX INFO: renamed from: ццц044604460446ц, reason: contains not printable characters */
    public static final int f1463044604460446 = 55296;

    /* JADX INFO: renamed from: ц0446цццц0446, reason: contains not printable characters */
    private final int f146404460446;

    /* JADX INFO: renamed from: цц0446ццц0446, reason: contains not printable characters */
    private int f146504460446;

    /* JADX INFO: renamed from: цццццц0446, reason: contains not printable characters */
    private final String f14660446;

    public C0435(String str) {
        this.f14660446 = str;
        this.f146404460446 = str.length();
    }

    /* JADX INFO: renamed from: Ф042404240424ФФФ, reason: contains not printable characters */
    public static int m1543042404240424() {
        return 1;
    }

    /* JADX INFO: renamed from: ФФ04240424ФФФ, reason: contains not printable characters */
    public static int m154404240424() {
        return 14;
    }

    /* JADX INFO: renamed from: Џ040F040FЏ040F040F040F, reason: contains not printable characters */
    public int m1545040F040F040F040F040F() {
        char cCharAt = this.f14660446.charAt(this.f146504460446);
        this.f146504460446++;
        return 65535 & cCharAt;
    }

    /* JADX INFO: renamed from: ЏЏЏ040F040F040F040F, reason: contains not printable characters */
    public boolean m1546040F040F040F040F() {
        if (this.f146504460446 >= this.f146404460446) {
            return false;
        }
        int i = f145704240424;
        int i2 = f14590424;
        int i3 = f145804240424;
        if (((i + i2) * i) % i3 != 0) {
            if ((i * (i2 + i)) % i3 != 0) {
                f145704240424 = m154404240424();
                f14590424 = 63;
            }
            f145704240424 = 74;
            f14590424 = 31;
        }
        return true;
    }
}
