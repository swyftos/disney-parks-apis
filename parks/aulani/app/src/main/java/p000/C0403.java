package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ξξξήήήή, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0403 extends AbstractC0395 {

    /* JADX INFO: renamed from: ц04460446цц0446ц, reason: contains not printable characters */
    private static final int f1277044604460446 = 63488;

    /* JADX INFO: renamed from: ц0446ццц0446ц, reason: contains not printable characters */
    private static final int f127804460446 = 2048;

    /* JADX INFO: renamed from: цц0446цц0446ц, reason: contains not printable characters */
    private static final int f127904460446 = 65536;

    /* JADX INFO: renamed from: Ѯ046EѮ046EѮѮѮ, reason: contains not printable characters */
    public static int f1280046E046E = 80;

    /* JADX INFO: renamed from: ѮѮ046E046EѮѮѮ, reason: contains not printable characters */
    public static int f1281046E046E = 0;

    /* JADX INFO: renamed from: ѮѮ046EѮ046EѮѮ, reason: contains not printable characters */
    public static int f1282046E046E = 1;

    /* JADX INFO: renamed from: ѮѮѮѮ046EѮѮ, reason: contains not printable characters */
    public static int f1283046E = 2;

    /* JADX INFO: renamed from: ЏЏ040FЏЏ040F040F, reason: contains not printable characters */
    private static int m1450040F040F040F(int i, int i2) {
        int i3 = i % i2;
        int i4 = f1280046E046E;
        if (((f1282046E046E + i4) * i4) % m1452046E046E046E() != f1281046E046E) {
            f1280046E046E = m1453046E046E();
            f1281046E046E = m1453046E046E();
        }
        if (i3 < 0) {
            i3 += i2;
            if (((f1280046E046E + m1451046E046E046E()) * f1280046E046E) % f1283046E != f1281046E046E) {
                f1280046E046E = m1453046E046E();
                f1281046E046E = 23;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: Ѯ046E046E046EѮѮѮ, reason: contains not printable characters */
    public static int m1451046E046E046E() {
        return 1;
    }

    /* JADX INFO: renamed from: Ѯ046E046EѮ046EѮѮ, reason: contains not printable characters */
    public static int m1452046E046E046E() {
        return 2;
    }

    /* JADX INFO: renamed from: Ѯ046EѮѮ046EѮѮ, reason: contains not printable characters */
    public static int m1453046E046E() {
        return 72;
    }

    @Override // p000.AbstractC0395
    /* JADX INFO: renamed from: Џ040F040F040F040FЏ040F */
    public int mo1430040F040F040F040F040F(int i) {
        int i2 = f1280046E046E;
        int i3 = f1282046E046E;
        if ((i2 * (i2 + i3)) % f1283046E != 0) {
            f1280046E046E = 53;
            f1281046E046E = 38;
        }
        int i4 = i - 2048;
        int i5 = f1280046E046E;
        if (((i3 + i5) * i5) % m1452046E046E046E() != f1281046E046E) {
            f1280046E046E = 83;
            f1281046E046E = m1453046E046E();
        }
        return i4;
    }

    @Override // p000.AbstractC0395
    /* JADX INFO: renamed from: Џ040FЏ040F040FЏ040F */
    public int mo1431040F040F040F040F(int i) {
        return m1450040F040F040F(i, f1277044604460446) + f127804460446;
    }

    @Override // p000.AbstractC0395
    /* JADX INFO: renamed from: ЏЏ040F040F040FЏ040F */
    public int mo1432040F040F040F040F() {
        int i = f1280046E046E;
        if ((i * (f1282046E046E + i)) % f1283046E == 0) {
            return f1277044604460446;
        }
        f1280046E046E = 33;
        f1281046E046E = m1453046E046E();
        return f1277044604460446;
    }

    @Override // p000.AbstractC0395
    /* JADX INFO: renamed from: ЏЏЏЏЏ040F040F */
    public boolean mo1433040F040F(int i) {
        int i2 = f1280046E046E;
        int iM1451046E046E046E = i2 * (m1451046E046E046E() + i2);
        int i3 = f1283046E;
        if (iM1451046E046E046E % i3 != 0) {
            f1280046E046E = 47;
            f1281046E046E = 14;
        }
        if (i < f127804460446 || i >= f127904460446) {
            return false;
        }
        int i4 = f1280046E046E;
        if ((i4 * (f1282046E046E + i4)) % i3 != 0) {
            f1280046E046E = m1453046E046E();
            f1281046E046E = 50;
        }
        return true;
    }
}
