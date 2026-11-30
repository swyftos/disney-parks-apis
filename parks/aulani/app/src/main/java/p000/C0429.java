package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.χξχξχχχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0429 extends AbstractC0395 {

    /* JADX INFO: renamed from: ц0446ц0446ц0446ц, reason: contains not printable characters */
    private static final int f1436044604460446 = 1114112;

    /* JADX INFO: renamed from: цц04460446ц0446ц, reason: contains not printable characters */
    private static final int f1437044604460446 = 1048576;

    /* JADX INFO: renamed from: ццц0446ц0446ц, reason: contains not printable characters */
    private static final int f143804460446 = 65536;

    /* JADX INFO: renamed from: Ѯ046E046E046EѮѮ046E, reason: contains not printable characters */
    public static int f1439046E046E046E046E = 2;

    /* JADX INFO: renamed from: Ѯ046EѮ046EѮѮ046E, reason: contains not printable characters */
    public static int f1440046E046E046E = 3;

    /* JADX INFO: renamed from: Ѯ046EѮѮ046EѮ046E, reason: contains not printable characters */
    public static int f1441046E046E046E = 0;

    /* JADX INFO: renamed from: ѮѮ046E046EѮѮ046E, reason: contains not printable characters */
    public static int f1442046E046E046E = 1;

    /* JADX INFO: renamed from: ѮѮ046EѮ046EѮ046E, reason: contains not printable characters */
    public static int m1536046E046E046E() {
        return 1;
    }

    /* JADX INFO: renamed from: ѮѮѮѮ046EѮ046E, reason: contains not printable characters */
    public static int m1537046E046E() {
        return 16;
    }

    @Override // p000.AbstractC0395
    /* JADX INFO: renamed from: Џ040F040F040F040FЏ040F */
    public int mo1430040F040F040F040F040F(int i) {
        int i2 = f1440046E046E046E;
        if (((f1442046E046E046E + i2) * i2) % f1439046E046E046E046E != f1441046E046E046E) {
            int iM1537046E046E = m1537046E046E();
            if ((iM1537046E046E * (m1536046E046E046E() + iM1537046E046E)) % f1439046E046E046E046E != 0) {
                f1440046E046E046E = 91;
                f1441046E046E046E = m1537046E046E();
            }
            f1440046E046E046E = 0;
            f1441046E046E046E = m1537046E046E();
        }
        return i - f143804460446;
    }

    @Override // p000.AbstractC0395
    /* JADX INFO: renamed from: Џ040FЏ040F040FЏ040F */
    public int mo1431040F040F040F040F(int i) {
        int i2 = i % f1437044604460446;
        if (i2 < 0) {
            i2 += f1437044604460446;
        }
        return i2 + f143804460446;
    }

    @Override // p000.AbstractC0395
    /* JADX INFO: renamed from: ЏЏ040F040F040FЏ040F */
    public int mo1432040F040F040F040F() {
        int i = f1440046E046E046E;
        if ((i * (f1442046E046E046E + i)) % f1439046E046E046E046E != 0) {
            f1440046E046E046E = 99;
            f1442046E046E046E = m1537046E046E();
        }
        int i2 = f1440046E046E046E;
        if ((i2 * (f1442046E046E046E + i2)) % f1439046E046E046E046E != 0) {
            f1440046E046E046E = m1537046E046E();
            f1442046E046E046E = 96;
        }
        return f1437044604460446;
    }

    @Override // p000.AbstractC0395
    /* JADX INFO: renamed from: ЏЏЏЏЏ040F040F */
    public boolean mo1433040F040F(int i) {
        int i2 = f1440046E046E046E;
        int iM1536046E046E046E = i2 * (m1536046E046E046E() + i2);
        int i3 = f1439046E046E046E046E;
        if (iM1536046E046E046E % i3 != 0) {
            f1440046E046E046E = 95;
            f1441046E046E046E = 9;
            if ((95 * (f1442046E046E046E + 95)) % i3 != 0) {
                f1440046E046E046E = 67;
                f1441046E046E046E = m1537046E046E();
            }
        }
        return i >= f143804460446 && i < f1436044604460446;
    }
}
