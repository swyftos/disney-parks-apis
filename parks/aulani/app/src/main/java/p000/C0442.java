package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.χχχχχξχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0442 extends AbstractC0432 {

    /* JADX INFO: renamed from: Ф0424Ф042404240424Ф, reason: contains not printable characters */
    public static int f14970424042404240424 = 1;

    /* JADX INFO: renamed from: ФФ0424042404240424Ф, reason: contains not printable characters */
    public static int f14980424042404240424 = 2;

    /* JADX INFO: renamed from: ФФФ042404240424Ф, reason: contains not printable characters */
    public static int f1499042404240424 = 52;

    /* JADX INFO: renamed from: ФФФФФФ0424, reason: contains not printable characters */
    public static int f15000424;

    /* JADX INFO: renamed from: Ф04240424042404240424Ф, reason: contains not printable characters */
    public static int m156404240424042404240424() {
        return 45;
    }

    @Override // p000.AbstractC0432
    /* JADX INFO: renamed from: Џ040F040FЏЏ040F040F */
    public String mo1351040F040F040F040F(String str, char c, char c2) {
        int[] iArr = new int[str.length()];
        C0435 c0435 = new C0435(str);
        int i = f1499042404240424;
        if (((f14970424042404240424 + i) * i) % f14980424042404240424 != f15000424) {
            f1499042404240424 = m156404240424042404240424();
            f15000424 = m156404240424042404240424();
        }
        int i2 = 0;
        while (c0435.m1546040F040F040F040F()) {
            int iM1545040F040F040F040F040F = c0435.m1545040F040F040F040F040F();
            AbstractC0395 abstractC0395M1428040F040F040F = AbstractC0395.m1428040F040F040F(iM1545040F040F040F040F040F);
            int iMo1430040F040F040F040F040F = abstractC0395M1428040F040F040F.mo1430040F040F040F040F040F(iM1545040F040F040F040F040F);
            int i3 = f1499042404240424;
            if ((i3 * (f14970424042404240424 + i3)) % f14980424042404240424 != 0) {
                f1499042404240424 = m156404240424042404240424();
                f14970424042404240424 = m156404240424042404240424();
            }
            iArr[i2] = abstractC0395M1428040F040F040F.mo1431040F040F040F040F((iMo1430040F040F040F040F040F - (c + i2)) - c2);
            i2++;
        }
        return new String(iArr, 0, i2);
    }
}
