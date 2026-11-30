package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.χχχξξχχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0438 extends AbstractC0395 {

    /* JADX INFO: renamed from: Ф0424042404240424ФФ, reason: contains not printable characters */
    public static int f14740424042404240424 = 1;

    /* JADX INFO: renamed from: Ф0424Ф04240424ФФ, reason: contains not printable characters */
    public static int f1475042404240424 = 74;

    /* JADX INFO: renamed from: ФФ042404240424ФФ, reason: contains not printable characters */
    public static int f1476042404240424 = 0;

    /* JADX INFO: renamed from: ФФФФФ0424Ф, reason: contains not printable characters */
    public static int f14770424 = 2;

    /* JADX INFO: renamed from: ц04460446ццц0446, reason: contains not printable characters */
    private static final int f1478044604460446 = 1;

    /* JADX INFO: renamed from: ц0446ц0446цц0446, reason: contains not printable characters */
    private static final int f1479044604460446 = 127;

    /* JADX INFO: renamed from: ццц0446цц0446, reason: contains not printable characters */
    private static final int f148004460446 = 128;

    /* JADX INFO: renamed from: Ф0424ФФФ0424Ф, reason: contains not printable characters */
    public static int m155004240424() {
        return 88;
    }

    @Override // p000.AbstractC0395
    /* JADX INFO: renamed from: Џ040F040F040F040FЏ040F */
    public int mo1430040F040F040F040F040F(int i) {
        int i2 = f1475042404240424;
        int i3 = f14740424042404240424;
        int i4 = f14770424;
        if (((i2 + i3) * i2) % i4 != f1476042404240424) {
            if ((i2 * (i3 + i2)) % i4 != 0) {
                f1475042404240424 = m155004240424();
                f1476042404240424 = 68;
            }
            f1475042404240424 = 75;
            f1476042404240424 = 79;
        }
        return i - 1;
    }

    @Override // p000.AbstractC0395
    /* JADX INFO: renamed from: Џ040FЏ040F040FЏ040F */
    public int mo1431040F040F040F040F(int i) {
        int i2 = i % f1479044604460446;
        int i3 = f1475042404240424;
        int i4 = ((f14740424042404240424 + i3) * i3) % f14770424;
        int i5 = f1476042404240424;
        if (i2 < 0) {
            if (i4 != i5) {
                f1475042404240424 = 99;
                f1476042404240424 = m155004240424();
            }
            i2 += f1479044604460446;
        } else if (i4 != i5) {
            f1475042404240424 = 6;
            f1476042404240424 = 54;
        }
        return i2 + 1;
    }

    @Override // p000.AbstractC0395
    /* JADX INFO: renamed from: ЏЏ040F040F040FЏ040F */
    public int mo1432040F040F040F040F() {
        int i = f1475042404240424;
        if (((f14740424042404240424 + i) * i) % f14770424 != f1476042404240424) {
            f1475042404240424 = m155004240424();
            f1476042404240424 = m155004240424();
            int i2 = f1475042404240424;
            if ((i2 * (f14740424042404240424 + i2)) % f14770424 != 0) {
                f1475042404240424 = 78;
                f1476042404240424 = m155004240424();
            }
        }
        return f1479044604460446;
    }

    @Override // p000.AbstractC0395
    /* JADX INFO: renamed from: ЏЏЏЏЏ040F040F */
    public boolean mo1433040F040F(int i) {
        if (i < 1 || i >= f148004460446) {
            return false;
        }
        int i2 = f1475042404240424;
        if ((i2 * (f14740424042404240424 + i2)) % f14770424 != 0) {
            f1475042404240424 = 88;
            f1476042404240424 = m155004240424();
        }
        return true;
    }
}
