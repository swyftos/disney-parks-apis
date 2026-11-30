package p000;

import java.io.IOException;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άρράάάά, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0047 {

    /* JADX INFO: renamed from: т044204420442ттт, reason: contains not printable characters */
    public static int f298044204420442 = 1;

    /* JADX INFO: renamed from: т04420442т0442тт, reason: contains not printable characters */
    public static int f299044204420442 = 0;

    /* JADX INFO: renamed from: тт04420442ттт, reason: contains not printable characters */
    public static int f30004420442 = 45;

    /* JADX INFO: renamed from: тттт0442тт, reason: contains not printable characters */
    public static int f3010442 = 2;

    /* JADX INFO: renamed from: ььь044C044C044Cь, reason: contains not printable characters */
    private final int f302044C044C044C;

    public C0047(EnumC0008 enumC0008) {
        this.f302044C044C044C = enumC0008.m10604460446();
    }

    /* JADX INFO: renamed from: т0442тт0442тт, reason: contains not printable characters */
    public static int m42504420442() {
        return 36;
    }

    /* JADX INFO: renamed from: тт0442т0442тт, reason: contains not printable characters */
    public static int m42604420442() {
        return 0;
    }

    public int hashCode() {
        int i = f30004420442;
        int i2 = f298044204420442;
        int i3 = (i + i2) * i;
        int i4 = f3010442;
        if (i3 % i4 != f299044204420442) {
            f30004420442 = 90;
            f299044204420442 = 59;
            if ((90 * (i2 + 90)) % i4 != 0) {
                f30004420442 = m42504420442();
                f299044204420442 = 97;
            }
        }
        return this.f302044C044C044C;
    }

    /* JADX INFO: renamed from: ц0446ц04460446ц0446 */
    public void mo160446044604460446(C0033 c0033) throws IOException {
        int i = this.f302044C044C044C;
        int i2 = f30004420442;
        int i3 = f298044204420442;
        int i4 = i2 + i3;
        int i5 = f3010442;
        if (((i3 + i2) * i2) % i5 != 0) {
            f30004420442 = 35;
            f298044204420442 = 72;
        }
        if ((i2 * i4) % i5 != 0) {
            f30004420442 = m42504420442();
            f298044204420442 = 95;
        }
        c0033.m3370446044604460446(i);
    }

    /* JADX INFO: renamed from: цц044604460446ц0446, reason: contains not printable characters */
    public int m4270446044604460446() {
        int i = f30004420442;
        if (((f298044204420442 + i) * i) % f3010442 != m42604420442()) {
            f30004420442 = m42504420442();
            f298044204420442 = 36;
        }
        return this.f302044C044C044C;
    }
}
