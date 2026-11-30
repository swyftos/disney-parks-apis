package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.χξξχχξχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0425 extends AbstractC0395 {

    /* JADX INFO: renamed from: Ф0424042404240424Ф0424, reason: contains not printable characters */
    public static int f141904240424042404240424 = 0;

    /* JADX INFO: renamed from: Ф04240424Ф0424Ф0424, reason: contains not printable characters */
    public static int f14200424042404240424 = 15;

    /* JADX INFO: renamed from: Ф0424Ф04240424Ф0424, reason: contains not printable characters */
    public static int f14210424042404240424 = 2;

    /* JADX INFO: renamed from: ФФФ04240424Ф0424, reason: contains not printable characters */
    public static int f1422042404240424 = 1;

    /* JADX INFO: renamed from: ц044604460446цц0446, reason: contains not printable characters */
    private static final int f14230446044604460446 = 2048;

    /* JADX INFO: renamed from: цц04460446цц0446, reason: contains not printable characters */
    private static final int f1424044604460446 = 127;

    /* JADX INFO: renamed from: цццц0446ц0446, reason: contains not printable characters */
    private static final int f142504460446 = 1921;

    /* JADX INFO: renamed from: ФФ042404240424Ф0424, reason: contains not printable characters */
    public static int m15270424042404240424() {
        return 20;
    }

    /* JADX INFO: renamed from: ФФФФФ04240424, reason: contains not printable characters */
    public static int m152804240424() {
        return 1;
    }

    @Override // p000.AbstractC0395
    /* JADX INFO: renamed from: Џ040F040F040F040FЏ040F */
    public int mo1430040F040F040F040F040F(int i) {
        if (i != 0) {
            return i - 127;
        }
        int i2 = f14200424042404240424;
        if (((f1422042404240424 + i2) * i2) % f14210424042404240424 == f141904240424042404240424) {
            return 0;
        }
        if ((i2 * (m152804240424() + i2)) % f14210424042404240424 != 0) {
            f14200424042404240424 = 75;
            f141904240424042404240424 = 52;
        }
        f14200424042404240424 = m15270424042404240424();
        f141904240424042404240424 = m15270424042404240424();
        return 0;
    }

    @Override // p000.AbstractC0395
    /* JADX INFO: renamed from: Џ040FЏ040F040FЏ040F */
    public int mo1431040F040F040F040F(int i) {
        int i2 = i % f142504460446;
        if (i2 == 0) {
            int iM15270424042404240424 = m15270424042404240424();
            if ((iM15270424042404240424 * (f1422042404240424 + iM15270424042404240424)) % f14210424042404240424 != 0) {
                f14200424042404240424 = m15270424042404240424();
                f141904240424042404240424 = m15270424042404240424();
            }
            return 0;
        }
        if (i2 < 0) {
            i2 += f142504460446;
            int i3 = f14200424042404240424;
            if (((f1422042404240424 + i3) * i3) % f14210424042404240424 != f141904240424042404240424) {
                f14200424042404240424 = 76;
                f141904240424042404240424 = m15270424042404240424();
            }
        }
        return i2 + f1424044604460446;
    }

    @Override // p000.AbstractC0395
    /* JADX INFO: renamed from: ЏЏ040F040F040FЏ040F */
    public int mo1432040F040F040F040F() {
        int i = f14200424042404240424;
        if ((i * (f1422042404240424 + i)) % f14210424042404240424 == 0) {
            return f142504460446;
        }
        f14200424042404240424 = 50;
        f1422042404240424 = m15270424042404240424();
        return f142504460446;
    }

    @Override // p000.AbstractC0395
    /* JADX INFO: renamed from: ЏЏЏЏЏ040F040F */
    public boolean mo1433040F040F(int i) {
        if (i >= 0 && (i <= 0 || i >= 128)) {
            int i2 = f14200424042404240424;
            if (((f1422042404240424 + i2) * i2) % f14210424042404240424 != f141904240424042404240424) {
                f14200424042404240424 = m15270424042404240424();
                f141904240424042404240424 = m15270424042404240424();
            }
            if (i < f14230446044604460446) {
                return true;
            }
            int i3 = f14200424042404240424;
            if (((f1422042404240424 + i3) * i3) % f14210424042404240424 != f141904240424042404240424) {
                f14200424042404240424 = 78;
                f141904240424042404240424 = m15270424042404240424();
            }
        }
        return false;
    }
}
