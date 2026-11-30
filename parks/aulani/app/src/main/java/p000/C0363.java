package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ξήήξήήή, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0363 extends AbstractC0422 {

    /* JADX INFO: renamed from: У0423У0423042304230423, reason: contains not printable characters */
    public static int f110804230423042304230423 = 45;

    /* JADX INFO: renamed from: Ѯ046E046EѮѮѮѮ, reason: contains not printable characters */
    public static int f1109046E046E = 2;

    /* JADX INFO: renamed from: ѮѮ046EѮѮѮѮ, reason: contains not printable characters */
    public static int f1110046E = 1;

    /* JADX INFO: renamed from: УУ04230423042304230423, reason: contains not printable characters */
    public static int m132804230423042304230423() {
        return 1;
    }

    /* JADX INFO: renamed from: Ѯ046EѮѮѮѮѮ, reason: contains not printable characters */
    public static int m1329046E() {
        return 2;
    }

    /* JADX INFO: renamed from: ѮѮѮ046EѮѮѮ, reason: contains not printable characters */
    public static int m1330046E() {
        return 22;
    }

    @Override // p000.AbstractC0422
    /* JADX INFO: renamed from: ЏЏЏ040F040FЏ040F, reason: contains not printable characters */
    public String mo1331040F040F040F(String str, char c) {
        int[] iArr = new int[str.length()];
        C0435 c0435 = new C0435(str);
        int i = 0;
        while (c0435.m1546040F040F040F040F()) {
            int iM1545040F040F040F040F040F = c0435.m1545040F040F040F040F040F();
            AbstractC0395 abstractC0395M1428040F040F040F = AbstractC0395.m1428040F040F040F(iM1545040F040F040F040F040F);
            int i2 = f110804230423042304230423;
            if ((i2 * (m132804230423042304230423() + i2)) % m1329046E() != 0) {
                f110804230423042304230423 = 26;
            }
            iArr[i] = abstractC0395M1428040F040F040F.mo1431040F040F040F040F(abstractC0395M1428040F040F040F.mo1430040F040F040F040F040F(iM1545040F040F040F040F040F) + c + i);
            i++;
            int i3 = f110804230423042304230423;
            if ((i3 * (f1110046E + i3)) % f1109046E046E != 0) {
                f110804230423042304230423 = m1330046E();
                f1110046E = 92;
            }
        }
        return new String(iArr, 0, i);
    }
}
