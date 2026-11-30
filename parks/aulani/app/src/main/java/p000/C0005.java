package p000;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άάάάράρ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0005 {

    /* JADX INFO: renamed from: Ш0428ШШШ0428Ш, reason: contains not printable characters */
    private static final int f2104280428 = 127;

    /* JADX INFO: renamed from: ШШ0428ШШ0428Ш, reason: contains not printable characters */
    private static final int f2204280428 = 128;

    /* JADX INFO: renamed from: ШШШШШ0428Ш, reason: contains not printable characters */
    private static final int f230428 = 64;

    /* JADX INFO: renamed from: Ѣ046204620462ѢѢѢ, reason: contains not printable characters */
    public static int f24046204620462 = 1;

    /* JADX INFO: renamed from: Ѣ0462Ѣ0462ѢѢѢ, reason: contains not printable characters */
    public static int f2504620462 = 54;

    /* JADX INFO: renamed from: ѢѢ04620462ѢѢѢ, reason: contains not printable characters */
    public static int f2604620462 = 0;

    /* JADX INFO: renamed from: ѢѢѢѢ0462ѢѢ, reason: contains not printable characters */
    public static int f270462 = 2;

    /* JADX INFO: renamed from: Д0414041404140414ДД, reason: contains not printable characters */
    public static int m170414041404140414(long j) {
        int i = 0;
        do {
            j >>>= 7;
            int i2 = f2504620462;
            if (((f24046204620462 + i2) * i2) % m2204620462() != f2604620462) {
                f2504620462 = 31;
                f2604620462 = 2;
                if (((31 + m20046204620462()) * f2504620462) % f270462 != f2604620462) {
                    f2504620462 = m2104620462();
                    f2604620462 = m2104620462();
                }
            }
            i++;
        } while (j != 0);
        return i;
    }

    /* JADX INFO: renamed from: Д0414Д04140414ДД, reason: contains not printable characters */
    public static long m18041404140414(InputStream inputStream) throws IOException {
        int i;
        long j = 0;
        int i2 = 0;
        do {
            int i3 = inputStream.read();
            if (i3 == -1) {
                throw new IOException(C0441.m1557040F040F040F040F("$<2D;/,<,*d\t\u0012\b", (char) (C0418.m1516046D046D046D() ^ 1672317558), (char) (C0418.m1516046D046D046D() ^ 1672317530), (char) (C0420.m1522046D046D() ^ 831682818)));
            }
            j += (((long) i3) & 127) << i2;
            i2 += 7;
            i = i3 & f2204280428;
            int i4 = f2504620462;
            if ((i4 * (f24046204620462 + i4)) % f270462 != 0) {
                f2504620462 = m2104620462();
                f2604620462 = 57;
            }
        } while (i == f2204280428);
        if (i2 < f230428) {
            return j;
        }
        ArithmeticException arithmeticException = new ArithmeticException(C0441.m1557040F040F040F040F("lF\\@;@\u0001\u001fdq<6PG0n\u0001|Kn5rDy sn$5I'_'t~R\u0016557\u000b^", (char) (C0418.m1516046D046D046D() ^ 1672317660), (char) (C0418.m1516046D046D046D() ^ 1672317639), (char) (C0418.m1516046D046D046D() ^ 1672317490)));
        int i5 = f2504620462;
        if (((f24046204620462 + i5) * i5) % f270462 == f2604620462) {
            throw arithmeticException;
        }
        f2504620462 = m2104620462();
        f2604620462 = m2104620462();
        throw arithmeticException;
    }

    /* JADX INFO: renamed from: ДД041404140414ДД, reason: contains not printable characters */
    public static byte[] m19041404140414(long j) {
        if (((m2104620462() + f24046204620462) * m2104620462()) % f270462 != f2604620462) {
            f2504620462 = 16;
            f2604620462 = m2104620462();
        }
        if (j < 0) {
            throw new ArithmeticException(C0441.m1559040F040F040F("!+5=,e.7b.07$0\\0#\u001b'W1\u001b'#`", (char) (C0418.m1516046D046D046D() ^ 1672317568), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        do {
            byte b = (byte) (127 & j);
            j >>>= 7;
            if (j != 0) {
                b = (byte) (b | 128);
            }
            int i = f2504620462;
            if (((f24046204620462 + i) * i) % f270462 != f2604620462) {
                f2504620462 = 73;
                f2604620462 = f230428;
            }
            byteArrayOutputStream.write(b);
        } while (j != 0);
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: Ѣ04620462Ѣ0462ѢѢ, reason: contains not printable characters */
    public static int m20046204620462() {
        return 1;
    }

    /* JADX INFO: renamed from: Ѣ0462ѢѢ0462ѢѢ, reason: contains not printable characters */
    public static int m2104620462() {
        return 27;
    }

    /* JADX INFO: renamed from: ѢѢ0462Ѣ0462ѢѢ, reason: contains not printable characters */
    public static int m2204620462() {
        return 2;
    }
}
