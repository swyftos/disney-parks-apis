package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.χξχχξχχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0430 extends AbstractC0422 {

    /* JADX INFO: renamed from: Ф0424ФФФФФ, reason: contains not printable characters */
    public static int f14430424 = 2;

    /* JADX INFO: renamed from: ѮѮ046E046E046E046E046E, reason: contains not printable characters */
    public static int f1444046E046E046E046E046E = 1;

    /* JADX INFO: renamed from: ѮѮѮ046E046E046E046E, reason: contains not printable characters */
    public static int f1445046E046E046E046E = 76;

    /* JADX INFO: renamed from: ФФ0424ФФФФ, reason: contains not printable characters */
    public static int m15380424() {
        return 93;
    }

    /* JADX INFO: renamed from: Ѯ046EѮ046E046E046E046E, reason: contains not printable characters */
    public static int m1539046E046E046E046E046E() {
        return 0;
    }

    @Override // p000.AbstractC0422
    /* JADX INFO: renamed from: ЏЏЏ040F040FЏ040F */
    public String mo1331040F040F040F(String str, char c) {
        int[] iArr = new int[str.length()];
        C0435 c0435 = new C0435(str);
        int i = 0;
        while (true) {
            boolean zM1546040F040F040F040F = c0435.m1546040F040F040F040F();
            int i2 = f1445046E046E046E046E;
            if ((i2 * (f1444046E046E046E046E046E + i2)) % f14430424 != 0) {
                f1445046E046E046E046E = 99;
                f1444046E046E046E046E046E = m15380424();
            }
            if (!zM1546040F040F040F040F) {
                return new String(iArr, 0, i);
            }
            int iM1545040F040F040F040F040F = c0435.m1545040F040F040F040F040F();
            AbstractC0395 abstractC0395M1428040F040F040F = AbstractC0395.m1428040F040F040F(iM1545040F040F040F040F040F);
            int iMo1430040F040F040F040F040F = abstractC0395M1428040F040F040F.mo1430040F040F040F040F040F(iM1545040F040F040F040F040F);
            int i3 = c ^ i;
            int i4 = f1445046E046E046E046E;
            if (((f1444046E046E046E046E046E + i4) * i4) % f14430424 != m1539046E046E046E046E046E()) {
                f1445046E046E046E046E = m15380424();
                f1444046E046E046E046E046E = 99;
            }
            iArr[i] = abstractC0395M1428040F040F040F.mo1431040F040F040F040F(iMo1430040F040F040F040F040F + i3);
            i++;
        }
    }
}
