package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.χξξξχχχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0423 extends AbstractC0422 {

    /* JADX INFO: renamed from: Ѯ046E046E046E046EѮ046E, reason: contains not printable characters */
    public static int f1411046E046E046E046E046E = 70;

    /* JADX INFO: renamed from: Ѯ046EѮѮѮ046E046E, reason: contains not printable characters */
    public static int f1412046E046E046E = 1;

    /* JADX INFO: renamed from: ѮѮ046EѮѮ046E046E, reason: contains not printable characters */
    public static int f1413046E046E046E = 2;

    /* JADX INFO: renamed from: ѮѮѮѮѮ046E046E, reason: contains not printable characters */
    public static int f1414046E046E;

    /* JADX INFO: renamed from: Ѯ046E046EѮѮ046E046E, reason: contains not printable characters */
    public static int m1525046E046E046E046E() {
        return 55;
    }

    @Override // p000.AbstractC0422
    /* JADX INFO: renamed from: ЏЏЏ040F040FЏ040F */
    public String mo1331040F040F040F(String str, char c) {
        int[] iArr = new int[str.length()];
        C0435 c0435 = new C0435(str);
        int i = 0;
        while (c0435.m1546040F040F040F040F()) {
            int iM1545040F040F040F040F040F = c0435.m1545040F040F040F040F040F();
            AbstractC0395 abstractC0395M1428040F040F040F = AbstractC0395.m1428040F040F040F(iM1545040F040F040F040F040F);
            int iMo1430040F040F040F040F040F = abstractC0395M1428040F040F040F.mo1430040F040F040F040F040F(iM1545040F040F040F040F040F);
            char[] cArrM1556040F040F040F040F = C0441.m1556040F040F040F040F();
            int length = C0441.m1556040F040F040F040F().length;
            int i2 = f1411046E046E046E046E046E;
            if (((f1412046E046E046E + i2) * i2) % f1413046E046E046E != f1414046E046E) {
                f1411046E046E046E046E046E = m1525046E046E046E046E();
                f1414046E046E = 16;
            }
            iArr[i] = abstractC0395M1428040F040F040F.mo1431040F040F040F040F(iMo1430040F040F040F040F040F + (cArrM1556040F040F040F040F[i % length] ^ ((c + c) + i)));
            i++;
        }
        return new String(iArr, 0, i);
    }
}
