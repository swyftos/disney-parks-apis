package p000;

import java.io.IOException;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άράράάά, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0039 extends C0047 {

    /* JADX INFO: renamed from: т0442ттт0442т, reason: contains not printable characters */
    public static int f25604420442 = 1;

    /* JADX INFO: renamed from: тт0442тт0442т, reason: contains not printable characters */
    public static int f25704420442 = 2;

    /* JADX INFO: renamed from: ттттт0442т, reason: contains not printable characters */
    public static int f2580442 = 12;

    /* JADX INFO: renamed from: ь044Cьь044Cь044C, reason: contains not printable characters */
    public C0026 f259044C044C044C;

    public C0039(C0026 c0026, EnumC0008 enumC0008) {
        super(enumC0008);
        this.f259044C044C044C = c0026;
        c0026.m2830446044604460446().add(this);
    }

    /* JADX INFO: renamed from: т04420442тт0442т, reason: contains not printable characters */
    public static int m368044204420442() {
        return 17;
    }

    @Override // p000.C0047
    /* JADX INFO: renamed from: ц0446ц04460446ц0446 */
    public void mo160446044604460446(C0033 c0033) throws IOException {
        super.mo160446044604460446(c0033);
        int i = f2580442;
        if ((i * (f25604420442 + i)) % f25704420442 != 0) {
            f2580442 = 64;
            f25604420442 = m368044204420442();
        }
        c0033.m3370446044604460446(this.f259044C044C044C.m2850446044604460446());
    }
}
