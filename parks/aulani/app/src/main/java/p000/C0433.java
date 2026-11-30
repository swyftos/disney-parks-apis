package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.χχξξξχχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0433 extends AbstractC0432 {

    /* JADX INFO: renamed from: Ф042404240424Ф0424Ф, reason: contains not printable characters */
    public static int f14500424042404240424 = 75;

    /* JADX INFO: renamed from: Ф0424ФФ04240424Ф, reason: contains not printable characters */
    public static int f1451042404240424 = 1;

    /* JADX INFO: renamed from: ФФ0424Ф04240424Ф, reason: contains not printable characters */
    public static int f1452042404240424 = 2;

    /* JADX INFO: renamed from: ФФФФ04240424Ф, reason: contains not printable characters */
    public static int f145304240424;

    /* JADX INFO: renamed from: Ф04240424Ф04240424Ф, reason: contains not printable characters */
    public static int m15410424042404240424() {
        return 24;
    }

    @Override // p000.AbstractC0432
    /* JADX INFO: renamed from: Џ040F040FЏЏ040F040F */
    public String mo1351040F040F040F040F(String str, char c, char c2) {
        int[] iArr = new int[str.length()];
        C0435 c0435 = new C0435(str);
        int i = 0;
        while (c0435.m1546040F040F040F040F()) {
            int iM1545040F040F040F040F040F = c0435.m1545040F040F040F040F040F();
            AbstractC0395 abstractC0395M1428040F040F040F = AbstractC0395.m1428040F040F040F(iM1545040F040F040F040F040F);
            int iMo1430040F040F040F040F040F = abstractC0395M1428040F040F040F.mo1430040F040F040F040F040F(iM1545040F040F040F040F040F);
            int i2 = f14500424042404240424;
            if (((f1451042404240424 + i2) * i2) % f1452042404240424 != f145304240424) {
                int iM15410424042404240424 = m15410424042404240424();
                if ((iM15410424042404240424 * (f1451042404240424 + iM15410424042404240424)) % f1452042404240424 != 0) {
                    f14500424042404240424 = m15410424042404240424();
                    f145304240424 = m15410424042404240424();
                }
                f14500424042404240424 = 39;
                f145304240424 = 83;
            }
            iArr[i] = abstractC0395M1428040F040F040F.mo1431040F040F040F040F(iMo1430040F040F040F040F040F + ((i * c2) ^ c));
            i++;
        }
        return new String(iArr, 0, i);
    }
}
