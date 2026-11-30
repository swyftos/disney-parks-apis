package p000;

import java.io.IOException;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άράάράά, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0036 extends C0047 {

    /* JADX INFO: renamed from: т04420442т0442т0442, reason: contains not printable characters */
    public static int f2330442044204420442 = 2;

    /* JADX INFO: renamed from: т0442тт0442т0442, reason: contains not printable characters */
    public static int f234044204420442 = 0;

    /* JADX INFO: renamed from: тт0442т0442т0442, reason: contains not printable characters */
    public static int f235044204420442 = 1;

    /* JADX INFO: renamed from: тттт0442т0442, reason: contains not printable characters */
    public static int f23604420442 = 95;

    /* JADX INFO: renamed from: ь044Cь044Cь044C044C, reason: contains not printable characters */
    private final long f237044C044C044C044C;

    public C0036(EnumC0008 enumC0008, long j) {
        super(enumC0008);
        this.f237044C044C044C044C = j;
    }

    /* JADX INFO: renamed from: т0442т04420442т0442, reason: contains not printable characters */
    public static int m3490442044204420442() {
        return 1;
    }

    /* JADX INFO: renamed from: ттт04420442т0442, reason: contains not printable characters */
    public static int m350044204420442() {
        return 47;
    }

    @Override // p000.C0047
    /* JADX INFO: renamed from: ц0446ц04460446ц0446 */
    public void mo160446044604460446(C0033 c0033) throws IOException {
        c0033.m3370446044604460446(m4270446044604460446());
        int i = f23604420442;
        int i2 = (f235044204420442 + i) * i;
        if (((i + m3490442044204420442()) * f23604420442) % f2330442044204420442 != f234044204420442) {
            f23604420442 = m350044204420442();
            f234044204420442 = m350044204420442();
        }
        if (i2 % f2330442044204420442 != f234044204420442) {
            f23604420442 = m350044204420442();
            f234044204420442 = 63;
        }
        c0033.m3370446044604460446(this.f237044C044C044C044C);
    }
}
