package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.χξχχχξχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0431 extends AbstractC0432 {

    /* JADX INFO: renamed from: Ф04240424ФФФ0424, reason: contains not printable characters */
    public static int f1446042404240424 = 1;

    /* JADX INFO: renamed from: Ф0424ФФФФ0424, reason: contains not printable characters */
    public static int f144704240424 = 29;

    /* JADX INFO: renamed from: ФФ0424ФФФ0424, reason: contains not printable characters */
    public static int f144804240424 = 0;

    /* JADX INFO: renamed from: ФФФ0424ФФ0424, reason: contains not printable characters */
    public static int f144904240424 = 2;

    /* JADX INFO: renamed from: Ф0424Ф0424ФФ0424, reason: contains not printable characters */
    public static int m1540042404240424() {
        return 80;
    }

    @Override // p000.AbstractC0432
    /* JADX INFO: renamed from: Џ040F040FЏЏ040F040F */
    public String mo1351040F040F040F040F(String str, char c, char c2) {
        int[] iArr = new int[str.length()];
        C0435 c0435 = new C0435(str);
        int i = f144704240424;
        if (((f1446042404240424 + i) * i) % f144904240424 != f144804240424) {
            f144704240424 = m1540042404240424();
            f144804240424 = 32;
        }
        int i2 = 0;
        while (c0435.m1546040F040F040F040F()) {
            int iM1545040F040F040F040F040F = c0435.m1545040F040F040F040F040F();
            AbstractC0395 abstractC0395M1428040F040F040F = AbstractC0395.m1428040F040F040F(iM1545040F040F040F040F040F);
            int iMo1431040F040F040F040F = abstractC0395M1428040F040F040F.mo1431040F040F040F040F(abstractC0395M1428040F040F040F.mo1430040F040F040F040F040F(iM1545040F040F040F040F040F) - (C0441.m1556040F040F040F040F()[i2 % C0441.m1556040F040F040F040F().length] ^ ((i2 * c2) + c)));
            int i3 = f144704240424;
            if ((i3 * (f1446042404240424 + i3)) % f144904240424 != 0) {
                f144704240424 = m1540042404240424();
                f144804240424 = 97;
            }
            iArr[i2] = iMo1431040F040F040F040F;
            i2++;
        }
        return new String(iArr, 0, i2);
    }
}
