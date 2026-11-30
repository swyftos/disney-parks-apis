package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.χξχξξχχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0427 extends AbstractC0432 {

    /* JADX INFO: renamed from: Ф04240424ФФ0424Ф, reason: contains not printable characters */
    public static int f1430042404240424 = 1;

    /* JADX INFO: renamed from: ФФ04240424Ф0424Ф, reason: contains not printable characters */
    public static int f1431042404240424 = 2;

    /* JADX INFO: renamed from: ФФ0424ФФ0424Ф, reason: contains not printable characters */
    public static int f143204240424 = 51;

    /* JADX INFO: renamed from: Ф0424Ф0424Ф0424Ф, reason: contains not printable characters */
    public static int m1532042404240424() {
        return 35;
    }

    /* JADX INFO: renamed from: ФФФ0424Ф0424Ф, reason: contains not printable characters */
    public static int m153304240424() {
        return 2;
    }

    @Override // p000.AbstractC0432
    /* JADX INFO: renamed from: Џ040F040FЏЏ040F040F */
    public String mo1351040F040F040F040F(String str, char c, char c2) {
        int[] iArr = new int[str.length()];
        C0435 c0435 = new C0435(str);
        int i = 0;
        while (c0435.m1546040F040F040F040F()) {
            int i2 = f143204240424;
            if ((i2 * (f1430042404240424 + i2)) % m153304240424() != 0) {
                f143204240424 = 86;
                int iM1532042404240424 = m1532042404240424();
                f1430042404240424 = iM1532042404240424;
                int i3 = f143204240424;
                if ((i3 * (iM1532042404240424 + i3)) % f1431042404240424 != 0) {
                    f143204240424 = m1532042404240424();
                    f1430042404240424 = m1532042404240424();
                }
            }
            int iM1545040F040F040F040F040F = c0435.m1545040F040F040F040F040F();
            AbstractC0395 abstractC0395M1428040F040F040F = AbstractC0395.m1428040F040F040F(iM1545040F040F040F040F040F);
            iArr[i] = abstractC0395M1428040F040F040F.mo1431040F040F040F040F((abstractC0395M1428040F040F040F.mo1430040F040F040F040F040F(iM1545040F040F040F040F040F) - (c + i)) + c2);
            i++;
        }
        return new String(iArr, 0, i);
    }
}
