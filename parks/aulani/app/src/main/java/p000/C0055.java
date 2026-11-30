package p000;

import java.io.IOException;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άρρράάά, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0055 extends C0039 {

    /* JADX INFO: renamed from: т04420442044204420442т, reason: contains not printable characters */
    public static int f33004420442044204420442 = 2;

    /* JADX INFO: renamed from: т0442т044204420442т, reason: contains not printable characters */
    public static int f3310442044204420442 = 0;

    /* JADX INFO: renamed from: тт0442044204420442т, reason: contains not printable characters */
    public static int f3320442044204420442 = 1;

    /* JADX INFO: renamed from: ттт044204420442т, reason: contains not printable characters */
    public static int f333044204420442 = 74;

    /* JADX INFO: renamed from: ь044C044Cьь044C044C, reason: contains not printable characters */
    private final String f334044C044C044C044C;

    /* JADX INFO: renamed from: ьь044Cьь044C044C, reason: contains not printable characters */
    private final String f335044C044C044C;

    public C0055(C0026 c0026, String str, String str2) {
        super(c0026, EnumC0008.f59044C044C);
        this.f335044C044C044C = str;
        this.f334044C044C044C044C = str2;
    }

    /* JADX INFO: renamed from: т0442тттт0442, reason: contains not printable characters */
    public static int m46604420442() {
        return 1;
    }

    /* JADX INFO: renamed from: тт0442ттт0442, reason: contains not printable characters */
    public static int m46704420442() {
        return 0;
    }

    /* JADX INFO: renamed from: тттттт0442, reason: contains not printable characters */
    public static int m4680442() {
        return 27;
    }

    @Override // p000.C0047
    public int hashCode() {
        return ((((217 + super.hashCode()) * 31) + this.f335044C044C044C.hashCode()) * 31) + this.f334044C044C044C044C.hashCode();
    }

    @Override // p000.C0039, p000.C0047
    /* JADX INFO: renamed from: ц0446ц04460446ц0446 */
    public void mo160446044604460446(C0033 c0033) throws IOException {
        int i = f333044204420442;
        if (((f3320442044204420442 + i) * i) % f33004420442044204420442 != f3310442044204420442) {
            f333044204420442 = m4680442();
            f3310442044204420442 = m4680442();
            int i2 = f333044204420442;
            if ((i2 * (m46604420442() + i2)) % f33004420442044204420442 != 0) {
                f333044204420442 = m4680442();
                f3310442044204420442 = m4680442();
            }
        }
        super.mo160446044604460446(c0033);
        c0033.m338044604460446(this.f335044C044C044C);
        c0033.m338044604460446(this.f334044C044C044C044C);
    }
}
