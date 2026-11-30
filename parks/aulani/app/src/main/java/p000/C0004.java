package p000;

import java.io.IOException;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άάάάράά, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0004 extends C0047 {

    /* JADX INFO: renamed from: т04420442ттт0442, reason: contains not printable characters */
    public static int f16044204420442 = 32;

    /* JADX INFO: renamed from: т0442т0442тт0442, reason: contains not printable characters */
    public static int f17044204420442 = 1;

    /* JADX INFO: renamed from: тт04420442тт0442, reason: contains not printable characters */
    public static int f18044204420442 = 2;

    /* JADX INFO: renamed from: ттт0442тт0442, reason: contains not printable characters */
    public static int f1904420442;

    /* JADX INFO: renamed from: ььь044Cь044C044C, reason: contains not printable characters */
    private final String f20044C044C044C;

    public C0004(EnumC0008 enumC0008, String str) {
        super(enumC0008);
        this.f20044C044C044C = str;
    }

    /* JADX INFO: renamed from: т044204420442тт0442, reason: contains not printable characters */
    public static int m150442044204420442() {
        return 22;
    }

    @Override // p000.C0047
    /* JADX INFO: renamed from: ц0446ц04460446ц0446, reason: contains not printable characters */
    public void mo160446044604460446(C0033 c0033) throws IOException {
        int i = f16044204420442;
        if (((f17044204420442 + i) * i) % f18044204420442 != f1904420442) {
            f16044204420442 = 3;
            f1904420442 = m150442044204420442();
        }
        int i2 = f16044204420442;
        if ((i2 * (f17044204420442 + i2)) % f18044204420442 != 0) {
            f16044204420442 = m150442044204420442();
            f1904420442 = 22;
        }
        c0033.m3370446044604460446(m4270446044604460446());
        c0033.m338044604460446(this.f20044C044C044C);
    }
}
