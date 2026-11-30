package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.χχχξχξχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0439 extends AbstractC0422 {

    /* JADX INFO: renamed from: Ф04240424ФФ04240424, reason: contains not printable characters */
    public static int f14810424042404240424 = 2;

    /* JADX INFO: renamed from: Ф0424Ф0424Ф04240424, reason: contains not printable characters */
    public static int f14820424042404240424 = 1;

    /* JADX INFO: renamed from: Ф0424ФФФ04240424, reason: contains not printable characters */
    public static int f1483042404240424 = 32;

    /* JADX INFO: renamed from: ФФ0424ФФ04240424, reason: contains not printable characters */
    public static int m1551042404240424() {
        return 1;
    }

    /* JADX INFO: renamed from: ФФФ0424Ф04240424, reason: contains not printable characters */
    public static int m1552042404240424() {
        return 92;
    }

    @Override // p000.AbstractC0422
    /* JADX INFO: renamed from: ЏЏЏ040F040FЏ040F */
    public String mo1331040F040F040F(String str, char c) {
        int[] iArr = new int[str.length()];
        C0435 c0435 = new C0435(str);
        int i = 0;
        while (c0435.m1546040F040F040F040F()) {
            int i2 = f1483042404240424;
            if ((i2 * (f14820424042404240424 + i2)) % f14810424042404240424 != 0) {
                f1483042404240424 = 94;
                f14820424042404240424 = m1552042404240424();
            }
            int iM1545040F040F040F040F040F = c0435.m1545040F040F040F040F040F();
            AbstractC0395 abstractC0395M1428040F040F040F = AbstractC0395.m1428040F040F040F(iM1545040F040F040F040F040F);
            iArr[i] = abstractC0395M1428040F040F040F.mo1431040F040F040F040F(abstractC0395M1428040F040F040F.mo1430040F040F040F040F040F(iM1545040F040F040F040F040F) + c + c + i);
            i++;
        }
        return new String(iArr, 0, i);
    }
}
