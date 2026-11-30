package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.χχχξχχχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0440 extends AbstractC0422 {

    /* JADX INFO: renamed from: Ѯ046E046EѮѮѮ046E, reason: contains not printable characters */
    public static int f1484046E046E046E = 1;

    /* JADX INFO: renamed from: Ѯ046EѮѮѮѮ046E, reason: contains not printable characters */
    public static int f1485046E046E = 74;

    /* JADX INFO: renamed from: ѮѮ046EѮѮѮ046E, reason: contains not printable characters */
    public static int f1486046E046E = 0;

    /* JADX INFO: renamed from: ѮѮѮ046EѮѮ046E, reason: contains not printable characters */
    public static int f1487046E046E = 2;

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
            int i2 = c + c;
            int i3 = f1485046E046E;
            if (((f1484046E046E046E + i3) * i3) % f1487046E046E != f1486046E046E) {
                f1485046E046E = 96;
                f1486046E046E = 88;
            }
            iArr[i] = abstractC0395M1428040F040F040F.mo1431040F040F040F040F(iMo1430040F040F040F040F040F - (i2 + i));
            i++;
        }
        return new String(iArr, 0, i);
    }
}
