package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.χχξξχχχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0434 extends AbstractC0422 {

    /* JADX INFO: renamed from: Ѯ046E046EѮ046EѮ046E, reason: contains not printable characters */
    public static int f1454046E046E046E046E = 91;

    /* JADX INFO: renamed from: Ѯ046EѮ046E046EѮ046E, reason: contains not printable characters */
    public static int f1455046E046E046E046E = 2;

    /* JADX INFO: renamed from: ѮѮѮ046E046EѮ046E, reason: contains not printable characters */
    public static int f1456046E046E046E = 1;

    /* JADX INFO: renamed from: ѮѮ046E046E046EѮ046E, reason: contains not printable characters */
    public static int m1542046E046E046E046E() {
        return 2;
    }

    @Override // p000.AbstractC0422
    /* JADX INFO: renamed from: ЏЏЏ040F040FЏ040F */
    public String mo1331040F040F040F(String str, char c) {
        int[] iArr = new int[str.length()];
        C0435 c0435 = new C0435(str);
        int i = 0;
        while (c0435.m1546040F040F040F040F()) {
            int iM1545040F040F040F040F040F = c0435.m1545040F040F040F040F040F();
            int i2 = f1454046E046E046E046E;
            if ((i2 * (f1456046E046E046E + i2)) % f1455046E046E046E046E != 0) {
                f1454046E046E046E046E = 58;
                f1456046E046E046E = 51;
            }
            AbstractC0395 abstractC0395M1428040F040F040F = AbstractC0395.m1428040F040F040F(iM1545040F040F040F040F040F);
            iArr[i] = abstractC0395M1428040F040F040F.mo1431040F040F040F040F(abstractC0395M1428040F040F040F.mo1430040F040F040F040F040F(iM1545040F040F040F040F040F) + c + c + c + i);
            i++;
            int i3 = f1454046E046E046E046E;
            if ((i3 * (f1456046E046E046E + i3)) % f1455046E046E046E046E != 0) {
                f1454046E046E046E046E = m1542046E046E046E046E();
                f1456046E046E046E = m1542046E046E046E046E();
            }
        }
        return new String(iArr, 0, i);
    }
}
