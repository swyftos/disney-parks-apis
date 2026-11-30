package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άάρράάά, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0026 {

    /* JADX INFO: renamed from: т044204420442т0442т, reason: contains not printable characters */
    public static int f1710442044204420442 = 2;

    /* JADX INFO: renamed from: т0442т0442т0442т, reason: contains not printable characters */
    public static int f172044204420442 = 0;

    /* JADX INFO: renamed from: тт04420442т0442т, reason: contains not printable characters */
    public static int f173044204420442 = 1;

    /* JADX INFO: renamed from: ттт0442т0442т, reason: contains not printable characters */
    public static int f17404420442 = 78;

    /* JADX INFO: renamed from: ь044C044C044C044Cь044C, reason: contains not printable characters */
    private long f175044C044C044C044C044C;

    /* JADX INFO: renamed from: ь044C044Cь044Cь044C, reason: contains not printable characters */
    private final int f176044C044C044C044C;

    /* JADX INFO: renamed from: ь044Cь044C044Cь044C, reason: contains not printable characters */
    private final int f177044C044C044C044C;

    /* JADX INFO: renamed from: ьь044C044C044Cь044C, reason: contains not printable characters */
    private final long f179044C044C044C044C;

    /* JADX INFO: renamed from: ьь044Cь044Cь044C, reason: contains not printable characters */
    private final long f180044C044C044C;

    /* JADX INFO: renamed from: ььь044C044Cь044C, reason: contains not printable characters */
    private final int f181044C044C044C;

    /* JADX INFO: renamed from: ь044Cььь044C044C, reason: contains not printable characters */
    private List<C0047> f178044C044C044C = new ArrayList();

    /* JADX INFO: renamed from: ььььь044C044C, reason: contains not printable characters */
    private long f182044C044C = 1;

    public C0026(int i, int i2, int i3, long j) {
        this.f176044C044C044C044C = i;
        this.f181044C044C044C = i2;
        this.f177044C044C044C044C = i3;
        this.f179044C044C044C044C = j;
        this.f180044C044C044C = (((long) i2) << 3) | ((long) i3);
    }

    /* JADX INFO: renamed from: т04420442т04420442т, reason: contains not printable characters */
    public static int m2760442044204420442() {
        return 0;
    }

    /* JADX INFO: renamed from: т0442тт04420442т, reason: contains not printable characters */
    public static int m277044204420442() {
        return 2;
    }

    /* JADX INFO: renamed from: тт0442т04420442т, reason: contains not printable characters */
    public static int m278044204420442() {
        return 1;
    }

    /* JADX INFO: renamed from: тттт04420442т, reason: contains not printable characters */
    public static int m27904420442() {
        return 66;
    }

    public int hashCode() {
        int i = 217 + this.f176044C044C044C044C;
        int i2 = f17404420442;
        if (((f173044204420442 + i2) * i2) % f1710442044204420442 != m2760442044204420442()) {
            f17404420442 = m27904420442();
            f172044204420442 = 24;
        }
        int i3 = ((((i * 31) + this.f181044C044C044C) * 31) + this.f177044C044C044C044C) * 31;
        long j = this.f180044C044C044C;
        int iHashCode = ((i3 + ((int) j)) * 31) + ((int) (j >>> 32));
        Iterator<C0047> it = this.f178044C044C044C.iterator();
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + it.next().hashCode();
            int i4 = f17404420442;
            if (((f173044204420442 + i4) * i4) % f1710442044204420442 != m2760442044204420442()) {
                f17404420442 = m27904420442();
                f172044204420442 = 56;
            }
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: ц044604460446ц04460446, reason: contains not printable characters */
    public long m28004460446044604460446() {
        int i = f17404420442;
        int i2 = f173044204420442;
        int i3 = (i + i2) * i;
        int i4 = f1710442044204420442;
        if (i3 % i4 != f172044204420442) {
            f17404420442 = 66;
            f172044204420442 = 89;
        }
        long j = this.f179044C044C044C044C;
        int i5 = f17404420442;
        if ((i5 * (i2 + i5)) % i4 != 0) {
            f17404420442 = 4;
            f172044204420442 = m27904420442();
        }
        return j;
    }

    /* JADX INFO: renamed from: ц04460446ц044604460446, reason: contains not printable characters */
    public void m28104460446044604460446(long j) {
        int i = f17404420442;
        if ((i * (m278044204420442() + i)) % m277044204420442() != 0) {
            int iM27904420442 = m27904420442();
            f17404420442 = iM27904420442;
            f172044204420442 = 24;
            if ((iM27904420442 * (f173044204420442 + iM27904420442)) % f1710442044204420442 != 0) {
                f17404420442 = 46;
                f172044204420442 = 54;
            }
        }
        this.f182044C044C = j;
    }

    /* JADX INFO: renamed from: ц04460446цц04460446, reason: contains not printable characters */
    public C0047 m2820446044604460446(String str, String str2) {
        C0055 c0055 = new C0055(this, str, str2);
        int i = f17404420442;
        if (((f173044204420442 + i) * i) % m277044204420442() != f172044204420442) {
            f17404420442 = m27904420442();
            f172044204420442 = m27904420442();
            int i2 = f17404420442;
            if (((f173044204420442 + i2) * i2) % f1710442044204420442 != m2760442044204420442()) {
                f17404420442 = 4;
                f172044204420442 = 40;
            }
        }
        return c0055;
    }

    /* JADX INFO: renamed from: ц0446ц0446ц04460446, reason: contains not printable characters */
    public List<C0047> m2830446044604460446() {
        int i = f17404420442;
        if (((f173044204420442 + i) * i) % f1710442044204420442 != f172044204420442) {
            f17404420442 = m27904420442();
            int iM27904420442 = m27904420442();
            f172044204420442 = iM27904420442;
            int i2 = f17404420442;
            if (((f173044204420442 + i2) * i2) % f1710442044204420442 != iM27904420442) {
                f17404420442 = 65;
                f172044204420442 = m27904420442();
            }
        }
        return this.f178044C044C044C;
    }

    /* JADX INFO: renamed from: ц0446цц044604460446, reason: contains not printable characters */
    public void m2840446044604460446(List<C0047> list) {
        this.f178044C044C044C = list;
        int i = f17404420442;
        if ((i * (f173044204420442 + i)) % f1710442044204420442 != 0) {
            f17404420442 = 32;
            int iM27904420442 = m27904420442();
            f172044204420442 = iM27904420442;
            int i2 = f17404420442;
            if (((f173044204420442 + i2) * i2) % f1710442044204420442 != iM27904420442) {
                f17404420442 = m27904420442();
                f172044204420442 = m27904420442();
            }
        }
    }

    /* JADX INFO: renamed from: цц04460446ц04460446, reason: contains not printable characters */
    public long m2850446044604460446() {
        int i = f17404420442;
        if ((i * (f173044204420442 + i)) % m277044204420442() != 0) {
            if (((m27904420442() + m278044204420442()) * m27904420442()) % f1710442044204420442 != f172044204420442) {
                f17404420442 = m27904420442();
                f172044204420442 = m27904420442();
            }
            f17404420442 = 26;
            f172044204420442 = m27904420442();
        }
        return this.f175044C044C044C044C044C;
    }

    /* JADX INFO: renamed from: цц0446ц044604460446, reason: contains not printable characters */
    public void m2860446044604460446(long j) {
        this.f175044C044C044C044C044C = j;
        int i = f17404420442;
        if ((i * (f173044204420442 + i)) % m277044204420442() != 0) {
            f17404420442 = m27904420442();
            f172044204420442 = 48;
        }
    }

    /* JADX INFO: renamed from: цц0446цц04460446, reason: contains not printable characters */
    public C0047 m287044604460446(InterfaceC0016 interfaceC0016) {
        int i = f17404420442;
        if (((f173044204420442 + i) * i) % f1710442044204420442 != f172044204420442) {
            f17404420442 = m27904420442();
            f172044204420442 = 70;
        }
        C0039 c0039Mo176044604460446 = interfaceC0016.mo176044604460446(this);
        int i2 = f17404420442;
        if ((i2 * (f173044204420442 + i2)) % f1710442044204420442 != 0) {
            f17404420442 = m27904420442();
            f172044204420442 = 33;
        }
        return c0039Mo176044604460446;
    }

    /* JADX INFO: renamed from: ццц0446ц04460446, reason: contains not printable characters */
    public void m288044604460446(C0033 c0033, long j) throws IOException {
        c0033.m3370446044604460446(this.f180044C044C044C);
        c0033.m3370446044604460446(this.f176044C044C044C044C);
        c0033.m3370446044604460446(j);
        c0033.m3370446044604460446(this.f182044C044C & 1048575);
    }

    /* JADX INFO: renamed from: цццц044604460446, reason: contains not printable characters */
    public long m289044604460446() {
        int i = f17404420442;
        if (((f173044204420442 + i) * i) % f1710442044204420442 != m2760442044204420442()) {
            f17404420442 = m27904420442();
            f172044204420442 = 51;
            int iM27904420442 = m27904420442();
            if ((iM27904420442 * (f173044204420442 + iM27904420442)) % f1710442044204420442 != 0) {
                f17404420442 = 12;
                f172044204420442 = m27904420442();
            }
        }
        return this.f182044C044C;
    }
}
