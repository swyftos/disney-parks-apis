package p000;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άράάάάά, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0033 extends ByteArrayOutputStream {

    /* JADX INFO: renamed from: Џ040FЏ040F040F040F040F, reason: contains not printable characters */
    public static int f220040F040F040F040F040F = 13;

    /* JADX INFO: renamed from: ЏЏ040F040F040F040F040F, reason: contains not printable characters */
    public static int f221040F040F040F040F040F = 0;

    /* JADX INFO: renamed from: т0442ттттт, reason: contains not printable characters */
    public static int f2220442 = 1;

    /* JADX INFO: renamed from: тт0442тттт, reason: contains not printable characters */
    public static int f2230442 = 2;

    /* JADX INFO: renamed from: т04420442тттт, reason: contains not printable characters */
    public static int m33304420442() {
        return 91;
    }

    /* JADX INFO: renamed from: т0442т0442ттт, reason: contains not printable characters */
    public static int m33404420442() {
        return 0;
    }

    /* JADX INFO: renamed from: ттт0442ттт, reason: contains not printable characters */
    public static int m3350442() {
        return 1;
    }

    /* JADX INFO: renamed from: ц0446цц0446ц0446, reason: contains not printable characters */
    public static int m336044604460446(String str) {
        int iM170414041404140414 = C0005.m170414041404140414(str.length());
        int i = f220040F040F040F040F040F;
        if (((f2220442 + i) * i) % f2230442 != f221040F040F040F040F040F) {
            f220040F040F040F040F040F = m33304420442();
            int iM33304420442 = m33304420442();
            int i2 = f220040F040F040F040F040F;
            if ((i2 * (f2220442 + i2)) % f2230442 != 0) {
                f220040F040F040F040F040F = 89;
                f221040F040F040F040F040F = 61;
            }
            f221040F040F040F040F040F = iM33304420442;
        }
        return iM170414041404140414 + str.length();
    }

    /* JADX INFO: renamed from: ц04460446ц0446ц0446, reason: contains not printable characters */
    public void m3370446044604460446(long j) throws IOException {
        write(C0005.m19041404140414(j));
        int i = f220040F040F040F040F040F;
        if (((m3350442() + i) * f220040F040F040F040F040F) % f2230442 != f221040F040F040F040F040F) {
            f220040F040F040F040F040F = 32;
            f221040F040F040F040F040F = 91;
        }
        if (((i + m3350442()) * f220040F040F040F040F040F) % f2230442 != f221040F040F040F040F040F) {
            f220040F040F040F040F040F = m33304420442();
            f221040F040F040F040F040F = 4;
        }
    }

    /* JADX INFO: renamed from: цц0446ц0446ц0446, reason: contains not printable characters */
    public void m338044604460446(String str) throws IOException {
        byte[] bytes = str.getBytes();
        int i = f220040F040F040F040F040F;
        if (((f2220442 + i) * i) % f2230442 != m33404420442()) {
            f220040F040F040F040F040F = 41;
            f221040F040F040F040F040F = m33304420442();
        }
        m3370446044604460446(bytes.length);
        int i2 = f220040F040F040F040F040F;
        if (((f2220442 + i2) * i2) % f2230442 != f221040F040F040F040F040F) {
            f220040F040F040F040F040F = m33304420442();
            f221040F040F040F040F040F = m33304420442();
        }
        write(bytes);
    }
}
