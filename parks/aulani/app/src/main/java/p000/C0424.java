package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.χξξχξχχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0424 extends AbstractC0422 {

    /* JADX INFO: renamed from: Ф04240424Ф0424ФФ, reason: contains not printable characters */
    public static int f1415042404240424 = 2;

    /* JADX INFO: renamed from: Ф0424ФФ0424ФФ, reason: contains not printable characters */
    public static int f141604240424 = 0;

    /* JADX INFO: renamed from: ФФ0424Ф0424ФФ, reason: contains not printable characters */
    public static int f141704240424 = 1;

    /* JADX INFO: renamed from: ФФФ04240424ФФ, reason: contains not printable characters */
    public static int f141804240424 = 65;

    /* JADX INFO: renamed from: ФФФФ0424ФФ, reason: contains not printable characters */
    public static int m15260424() {
        return 45;
    }

    @Override // p000.AbstractC0422
    /* JADX INFO: renamed from: ЏЏЏ040F040FЏ040F */
    public String mo1331040F040F040F(String str, char c) {
        int[] iArr = new int[str.length()];
        C0435 c0435 = new C0435(str);
        int i = 0;
        while (c0435.m1546040F040F040F040F()) {
            int iM1545040F040F040F040F040F = c0435.m1545040F040F040F040F040F();
            int i2 = f141804240424;
            if (((f141704240424 + i2) * i2) % f1415042404240424 != f141604240424) {
                f141804240424 = m15260424();
                f141604240424 = m15260424();
            }
            AbstractC0395 abstractC0395M1428040F040F040F = AbstractC0395.m1428040F040F040F(iM1545040F040F040F040F040F);
            iArr[i] = abstractC0395M1428040F040F040F.mo1431040F040F040F040F(abstractC0395M1428040F040F040F.mo1430040F040F040F040F040F(iM1545040F040F040F040F040F) - (((c + c) + c) + i));
            i++;
            if (((m15260424() + f141704240424) * m15260424()) % f1415042404240424 != f141604240424) {
                f141604240424 = m15260424();
            }
        }
        return new String(iArr, 0, i);
    }
}
