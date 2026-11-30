package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.χχξχχξχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0436 extends AbstractC0422 {

    /* JADX INFO: renamed from: Ф042404240424ФФ0424, reason: contains not printable characters */
    public static int f14670424042404240424 = 1;

    /* JADX INFO: renamed from: ФФ04240424ФФ0424, reason: contains not printable characters */
    public static int f1468042404240424 = 39;

    /* JADX INFO: renamed from: ФФФФ0424Ф0424, reason: contains not printable characters */
    public static int f146904240424 = 2;

    /* JADX INFO: renamed from: Ф0424ФФ0424Ф0424, reason: contains not printable characters */
    public static int m1547042404240424() {
        return 83;
    }

    /* JADX INFO: renamed from: ФФ0424Ф0424Ф0424, reason: contains not printable characters */
    public static int m1548042404240424() {
        return 1;
    }

    @Override // p000.AbstractC0422
    /* JADX INFO: renamed from: ЏЏЏ040F040FЏ040F */
    public String mo1331040F040F040F(String str, char c) {
        int length = str.length();
        int i = f1468042404240424;
        if ((i * (m1548042404240424() + i)) % f146904240424 != 0) {
            f1468042404240424 = m1547042404240424();
            f14670424042404240424 = 72;
        }
        int[] iArr = new int[length];
        C0435 c0435 = new C0435(str);
        int i2 = 0;
        while (c0435.m1546040F040F040F040F()) {
            int iM1545040F040F040F040F040F = c0435.m1545040F040F040F040F040F();
            AbstractC0395 abstractC0395M1428040F040F040F = AbstractC0395.m1428040F040F040F(iM1545040F040F040F040F040F);
            iArr[i2] = abstractC0395M1428040F040F040F.mo1431040F040F040F040F(abstractC0395M1428040F040F040F.mo1430040F040F040F040F040F(iM1545040F040F040F040F040F) - (c + i2));
            int i3 = f1468042404240424;
            if ((i3 * (f14670424042404240424 + i3)) % f146904240424 != 0) {
                f1468042404240424 = m1547042404240424();
                f14670424042404240424 = 61;
            }
            i2++;
        }
        return new String(iArr, 0, i2);
    }
}
