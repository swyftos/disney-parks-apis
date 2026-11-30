package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.χξξχχχχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0426 extends AbstractC0432 {

    /* JADX INFO: renamed from: Ѯ046E046EѮ046E046EѮ, reason: contains not printable characters */
    public static int f1426046E046E046E046E = 0;

    /* JADX INFO: renamed from: Ѯ046EѮ046E046E046EѮ, reason: contains not printable characters */
    public static int f1427046E046E046E046E = 2;

    /* JADX INFO: renamed from: ѮѮ046EѮ046E046EѮ, reason: contains not printable characters */
    public static int f1428046E046E046E = 25;

    /* JADX INFO: renamed from: ѮѮѮ046E046E046EѮ, reason: contains not printable characters */
    public static int f1429046E046E046E = 1;

    /* JADX INFO: renamed from: Ѯ046E046E046E046E046EѮ, reason: contains not printable characters */
    public static int m1529046E046E046E046E046E() {
        return 1;
    }

    /* JADX INFO: renamed from: ѮѮ046E046E046E046EѮ, reason: contains not printable characters */
    public static int m1530046E046E046E046E() {
        return 51;
    }

    /* JADX INFO: renamed from: ѮѮѮѮѮѮ046E, reason: contains not printable characters */
    public static int m1531046E() {
        return 2;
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
            int i2 = f1428046E046E046E;
            if ((i2 * (m1529046E046E046E046E046E() + i2)) % m1531046E() != 0) {
                f1428046E046E046E = 56;
                f1426046E046E046E046E = 49;
            }
            int i3 = C0441.m1556040F040F040F040F()[i % C0441.m1556040F040F040F040F().length] ^ ((c + c) + (i * c2));
            int i4 = f1428046E046E046E;
            if (((f1429046E046E046E + i4) * i4) % f1427046E046E046E046E != f1426046E046E046E046E) {
                f1428046E046E046E = m1530046E046E046E046E();
                f1426046E046E046E046E = 86;
            }
            iArr[i] = abstractC0395M1428040F040F040F.mo1431040F040F040F040F(iMo1430040F040F040F040F040F + i3);
            i++;
        }
        return new String(iArr, 0, i);
    }
}
