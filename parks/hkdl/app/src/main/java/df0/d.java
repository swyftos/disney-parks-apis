package df0;

import java.security.SecureRandom;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class d extends p {
    static d e = new d(0, 30000, 2.0f, 0.5f);
    private static final SecureRandom f = new SecureRandom();
    private final long a;
    private final long b;
    private final float c;
    private final float d;

    private d(long j, long j2, float f2, float f3) {
        this.a = j;
        this.b = j2;
        this.c = f2;
        this.d = f3;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0040  */
    @Override // df0.p
    public p.a a(long j) {
        long jNextInt;
        long j2 = this.a;
        if (j2 != 0) {
            j = (long) (j2 * this.c);
        }
        long j3 = this.b;
        long j4 = (j3 <= 0 || j <= j3) ? j : j3;
        float f2 = this.d;
        if (f2 <= 0.0f) {
            jNextInt = j4;
        } else {
            int iRound = Math.round((j4 > 2147483647L ? Integer.MAX_VALUE : (int) j4) * f2);
            if (iRound > 0) {
                jNextInt = j4 - ((long) f.nextInt(iRound));
            } else {
                jNextInt = j4;
            }
        }
        return new p.a(jNextInt, new d(j4, this.b, this.c, this.d));
    }

    public d c(long j, TimeUnit timeUnit) {
        return new d(this.a, i.a(j, timeUnit), this.c, this.d);
    }
}
