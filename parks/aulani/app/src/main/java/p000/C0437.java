package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.χχξχχχχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0437 extends AbstractC0432 {

    /* JADX INFO: renamed from: Ѯ046E046E046EѮ046EѮ, reason: contains not printable characters */
    public static int f1470046E046E046E046E = 1;

    /* JADX INFO: renamed from: Ѯ046EѮ046EѮ046EѮ, reason: contains not printable characters */
    public static int f1471046E046E046E = 79;

    /* JADX INFO: renamed from: ѮѮ046E046EѮ046EѮ, reason: contains not printable characters */
    public static int f1472046E046E046E = 0;

    /* JADX INFO: renamed from: ѮѮѮѮ046E046EѮ, reason: contains not printable characters */
    public static int f1473046E046E = 2;

    /* JADX INFO: renamed from: Ѯ046EѮѮ046E046EѮ, reason: contains not printable characters */
    public static int m1549046E046E046E() {
        return 60;
    }

    @Override // p000.AbstractC0432
    /* JADX INFO: renamed from: Џ040F040FЏЏ040F040F */
    public String mo1351040F040F040F040F(String str, char c, char c2) {
        int i = f1471046E046E046E;
        if (((f1470046E046E046E046E + i) * i) % f1473046E046E != f1472046E046E046E) {
            f1471046E046E046E = m1549046E046E046E();
            f1472046E046E046E = m1549046E046E046E();
        }
        int[] iArr = new int[str.length()];
        C0435 c0435 = new C0435(str);
        int i2 = 0;
        while (c0435.m1546040F040F040F040F()) {
            int i3 = f1471046E046E046E;
            if ((i3 * (f1470046E046E046E046E + i3)) % f1473046E046E != 0) {
                f1471046E046E046E = m1549046E046E046E();
                f1472046E046E046E = 33;
            }
            int iM1545040F040F040F040F040F = c0435.m1545040F040F040F040F040F();
            AbstractC0395 abstractC0395M1428040F040F040F = AbstractC0395.m1428040F040F040F(iM1545040F040F040F040F040F);
            iArr[i2] = abstractC0395M1428040F040F040F.mo1431040F040F040F040F(abstractC0395M1428040F040F040F.mo1430040F040F040F040F040F(iM1545040F040F040F040F040F) + c + i2 + c2);
            i2++;
        }
        return new String(iArr, 0, i2);
    }
}
