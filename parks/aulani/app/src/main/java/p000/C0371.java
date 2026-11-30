package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ξήξήήήή, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0371 extends AbstractC0432 {

    /* JADX INFO: renamed from: Ѯ046E046E046E046EѮѮ, reason: contains not printable characters */
    public static int f1124046E046E046E046E = 2;

    /* JADX INFO: renamed from: ѮѮ046E046E046EѮѮ, reason: contains not printable characters */
    public static int f1125046E046E046E = 1;

    /* JADX INFO: renamed from: ѮѮѮѮѮ046EѮ, reason: contains not printable characters */
    public static int f1126046E = 67;

    /* JADX INFO: renamed from: Ѯ046EѮ046E046EѮѮ, reason: contains not printable characters */
    public static int m1349046E046E046E() {
        return 0;
    }

    /* JADX INFO: renamed from: ѮѮѮ046E046EѮѮ, reason: contains not printable characters */
    public static int m1350046E046E() {
        return 72;
    }

    @Override // p000.AbstractC0432
    /* JADX INFO: renamed from: Џ040F040FЏЏ040F040F, reason: contains not printable characters */
    public String mo1351040F040F040F040F(String str, char c, char c2) {
        int[] iArr = new int[str.length()];
        C0435 c0435 = new C0435(str);
        int i = 0;
        while (c0435.m1546040F040F040F040F()) {
            int iM1545040F040F040F040F040F = c0435.m1545040F040F040F040F040F();
            AbstractC0395 abstractC0395M1428040F040F040F = AbstractC0395.m1428040F040F040F(iM1545040F040F040F040F040F);
            iArr[i] = abstractC0395M1428040F040F040F.mo1431040F040F040F040F((abstractC0395M1428040F040F040F.mo1430040F040F040F040F040F(iM1545040F040F040F040F040F) + (c + i)) - c2);
            i++;
            if (((m1350046E046E() + f1125046E046E046E) * m1350046E046E()) % f1124046E046E046E046E != m1349046E046E046E()) {
                int i2 = f1126046E;
                if ((i2 * (f1125046E046E046E + i2)) % f1124046E046E046E046E != 0) {
                    f1126046E = 39;
                    f1125046E046E046E = 5;
                }
                f1125046E046E046E = 43;
            }
        }
        return new String(iArr, 0, i);
    }
}
