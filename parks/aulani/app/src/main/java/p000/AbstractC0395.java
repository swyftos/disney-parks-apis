package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ξξήξήήή, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public abstract class AbstractC0395 {

    /* JADX INFO: renamed from: У0423УУ042304230423, reason: contains not printable characters */
    public static int f11840423042304230423 = 1;

    /* JADX INFO: renamed from: УУ0423У042304230423, reason: contains not printable characters */
    public static int f11850423042304230423 = 2;

    /* JADX INFO: renamed from: УУУ0423042304230423, reason: contains not printable characters */
    public static int f11860423042304230423 = 0;

    /* JADX INFO: renamed from: УУУУ042304230423, reason: contains not printable characters */
    public static int f1187042304230423 = 33;

    /* JADX INFO: renamed from: ццццц0446ц, reason: contains not printable characters */
    public static final AbstractC0395 f11900446;

    /* JADX INFO: renamed from: цц044604460446цц, reason: contains not printable characters */
    public static final AbstractC0395 f1189044604460446 = new C0438();

    /* JADX INFO: renamed from: ц0446044604460446цц, reason: contains not printable characters */
    public static final AbstractC0395 f11880446044604460446 = new C0425();

    static {
        C0403 c0403 = new C0403();
        int i = f1187042304230423;
        if (((f11840423042304230423 + i) * i) % f11850423042304230423 != f11860423042304230423) {
            f1187042304230423 = m142904230423042304230423();
            f11860423042304230423 = m142904230423042304230423();
        }
        if ((i * (f11840423042304230423 + i)) % f11850423042304230423 != 0) {
            f1187042304230423 = 1;
            f11860423042304230423 = 19;
        }
        f11900446 = c0403;
    }

    /* JADX INFO: renamed from: Џ040FЏЏЏ040F040F, reason: contains not printable characters */
    public static AbstractC0395 m1428040F040F040F(int i) {
        if (i == 0) {
            return f11880446044604460446;
        }
        if ((63488 & i) != 0) {
            return f11900446;
        }
        if ((i & 1920) == 0) {
            return f1189044604460446;
        }
        int i2 = f1187042304230423;
        if ((i2 * (f11840423042304230423 + i2)) % f11850423042304230423 != 0) {
            f1187042304230423 = m142904230423042304230423();
            f11840423042304230423 = 54;
        }
        return f11880446044604460446;
    }

    /* JADX INFO: renamed from: У04230423У042304230423, reason: contains not printable characters */
    public static int m142904230423042304230423() {
        return 17;
    }

    /* JADX INFO: renamed from: Џ040F040F040F040FЏ040F, reason: contains not printable characters */
    public abstract int mo1430040F040F040F040F040F(int i);

    /* JADX INFO: renamed from: Џ040FЏ040F040FЏ040F, reason: contains not printable characters */
    public abstract int mo1431040F040F040F040F(int i);

    /* JADX INFO: renamed from: ЏЏ040F040F040FЏ040F, reason: contains not printable characters */
    public abstract int mo1432040F040F040F040F();

    /* JADX INFO: renamed from: ЏЏЏЏЏ040F040F, reason: contains not printable characters */
    public abstract boolean mo1433040F040F(int i);
}
