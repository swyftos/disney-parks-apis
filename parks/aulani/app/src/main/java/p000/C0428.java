package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.χξχξχξχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0428 extends AbstractC0422 {

    /* JADX INFO: renamed from: Ф042404240424Ф04240424, reason: contains not printable characters */
    public static int f143304240424042404240424 = 1;

    /* JADX INFO: renamed from: ФФ04240424Ф04240424, reason: contains not printable characters */
    public static int f14340424042404240424 = 25;

    /* JADX INFO: renamed from: ФФФФ042404240424, reason: contains not printable characters */
    public static int f1435042404240424 = 2;

    /* JADX INFO: renamed from: Ф0424ФФ042404240424, reason: contains not printable characters */
    public static int m15340424042404240424() {
        return 17;
    }

    /* JADX INFO: renamed from: ФФ0424Ф042404240424, reason: contains not printable characters */
    public static int m15350424042404240424() {
        return 1;
    }

    @Override // p000.AbstractC0422
    /* JADX INFO: renamed from: ЏЏЏ040F040FЏ040F */
    public String mo1331040F040F040F(String str, char c) {
        int[] iArr = new int[str.length()];
        C0435 c0435 = new C0435(str);
        int i = 0;
        while (c0435.m1546040F040F040F040F()) {
            int iM1545040F040F040F040F040F = c0435.m1545040F040F040F040F040F();
            int i2 = f14340424042404240424;
            if ((i2 * (m15350424042404240424() + i2)) % f1435042404240424 != 0) {
                f14340424042404240424 = 28;
                f143304240424042404240424 = 78;
            }
            AbstractC0395 abstractC0395M1428040F040F040F = AbstractC0395.m1428040F040F040F(iM1545040F040F040F040F040F);
            int iMo1430040F040F040F040F040F = abstractC0395M1428040F040F040F.mo1430040F040F040F040F040F(iM1545040F040F040F040F040F);
            char[] cArrM1556040F040F040F040F = C0441.m1556040F040F040F040F();
            int i3 = f14340424042404240424;
            if ((i3 * (f143304240424042404240424 + i3)) % f1435042404240424 != 0) {
                f14340424042404240424 = 2;
                f143304240424042404240424 = m15340424042404240424();
            }
            iArr[i] = abstractC0395M1428040F040F040F.mo1431040F040F040F040F(iMo1430040F040F040F040F040F - (cArrM1556040F040F040F040F[i % C0441.m1556040F040F040F040F().length] ^ (c + i)));
            i++;
        }
        return new String(iArr, 0, i);
    }
}
