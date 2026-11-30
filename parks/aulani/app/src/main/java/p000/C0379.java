package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ξήξξήήή, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0379 extends AbstractC0422 {

    /* JADX INFO: renamed from: У04230423УУ04230423, reason: contains not printable characters */
    public static int f11560423042304230423 = 2;

    /* JADX INFO: renamed from: У0423У0423У04230423, reason: contains not printable characters */
    public static int f11570423042304230423 = 1;

    /* JADX INFO: renamed from: УУ04230423У04230423, reason: contains not printable characters */
    public static int f11580423042304230423 = 2;

    /* JADX INFO: renamed from: УУУ0423У04230423, reason: contains not printable characters */
    public static int f1159042304230423;

    /* JADX INFO: renamed from: У042304230423У04230423, reason: contains not printable characters */
    public static int m138604230423042304230423() {
        return 86;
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
            int i2 = f11560423042304230423;
            if (((f11570423042304230423 + i2) * i2) % f11580423042304230423 != f1159042304230423) {
                f11560423042304230423 = 39;
                f1159042304230423 = m138604230423042304230423();
                int iM138604230423042304230423 = m138604230423042304230423();
                if ((iM138604230423042304230423 * (f11570423042304230423 + iM138604230423042304230423)) % f11580423042304230423 != 0) {
                    f11560423042304230423 = 89;
                    f1159042304230423 = 55;
                }
            }
            iArr[i] = abstractC0395M1428040F040F040F.mo1431040F040F040F040F(abstractC0395M1428040F040F040F.mo1430040F040F040F040F040F(iM1545040F040F040F040F040F) - (c ^ i));
            i++;
        }
        return new String(iArr, 0, i);
    }
}
