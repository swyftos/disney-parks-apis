package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ξξήήήήή, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0387 extends AbstractC0432 {

    /* JADX INFO: renamed from: Ѯ046E046EѮѮ046EѮ, reason: contains not printable characters */
    public static int f1172046E046E046E = 2;

    /* JADX INFO: renamed from: Ѯ046EѮѮѮ046EѮ, reason: contains not printable characters */
    public static int f1173046E046E = 41;

    /* JADX INFO: renamed from: ѮѮ046EѮѮ046EѮ, reason: contains not printable characters */
    public static int f1174046E046E = 1;

    /* JADX INFO: renamed from: ѮѮѮ046EѮ046EѮ, reason: contains not printable characters */
    public static int m1409046E046E() {
        return 8;
    }

    @Override // p000.AbstractC0432
    /* JADX INFO: renamed from: Џ040F040FЏЏ040F040F */
    public String mo1351040F040F040F040F(String str, char c, char c2) {
        int[] iArr = new int[str.length()];
        C0435 c0435 = new C0435(str);
        int iM1409046E046E = m1409046E046E();
        if ((iM1409046E046E * (f1174046E046E + iM1409046E046E)) % f1172046E046E046E != 0) {
            f1173046E046E = m1409046E046E();
            f1174046E046E = m1409046E046E();
        }
        int i = 0;
        while (c0435.m1546040F040F040F040F()) {
            int iM1545040F040F040F040F040F = c0435.m1545040F040F040F040F040F();
            AbstractC0395 abstractC0395M1428040F040F040F = AbstractC0395.m1428040F040F040F(iM1545040F040F040F040F040F);
            iArr[i] = abstractC0395M1428040F040F040F.mo1431040F040F040F040F(abstractC0395M1428040F040F040F.mo1430040F040F040F040F040F(iM1545040F040F040F040F040F) - ((i * c2) ^ c));
            i++;
        }
        String str2 = new String(iArr, 0, i);
        int i2 = f1173046E046E;
        if ((i2 * (f1174046E046E + i2)) % f1172046E046E046E != 0) {
            f1173046E046E = 20;
            f1174046E046E = m1409046E046E();
        }
        return str2;
    }
}
