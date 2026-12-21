package Na;

import java.io.Serializable;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;

/* JADX INFO: compiled from: Random.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0004\b'\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0007J\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"LNa/d;", "", "<init>", "()V", "", "bitCount", "b", "(I)I", "d", "()I", "until", "e", "from", "f", "(II)I", "", "g", "()J", "h", "(JJ)J", "", "c", "()D", "a", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d f9342b = Fa.b.f2078a.b();

    /* JADX INFO: renamed from: Na.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Random.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"LNa/d$a;", "LNa/d;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "<init>", "()V", "", "bitCount", "b", "(I)I", "d", "()I", "until", "e", "from", "f", "(II)I", "", "g", "()J", "h", "(JJ)J", "", "c", "()D", "defaultRandom", "LNa/d;", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion extends d implements Serializable {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        @Override // Na.d
        public int b(int bitCount) {
            return d.f9342b.b(bitCount);
        }

        @Override // Na.d
        public double c() {
            return d.f9342b.c();
        }

        @Override // Na.d
        public int d() {
            return d.f9342b.d();
        }

        @Override // Na.d
        public int e(int until) {
            return d.f9342b.e(until);
        }

        @Override // Na.d
        public int f(int from, int until) {
            return d.f9342b.f(from, until);
        }

        @Override // Na.d
        public long g() {
            return d.f9342b.g();
        }

        @Override // Na.d
        public long h(long from, long until) {
            return d.f9342b.h(from, until);
        }

        private Companion() {
        }
    }

    public abstract int b(int bitCount);

    public double c() {
        return c.a(b(26), b(27));
    }

    public abstract int d();

    public int e(int until) {
        return f(0, until);
    }

    public int f(int from, int until) {
        int iD;
        int i10;
        int iB;
        e.c(from, until);
        int i11 = until - from;
        if (i11 > 0 || i11 == Integer.MIN_VALUE) {
            if (((-i11) & i11) == i11) {
                iB = b(e.e(i11));
            } else {
                do {
                    iD = d() >>> 1;
                    i10 = iD % i11;
                } while ((iD - i10) + (i11 - 1) < 0);
                iB = i10;
            }
            return from + iB;
        }
        while (true) {
            int iD2 = d();
            if (from <= iD2 && iD2 < until) {
                return iD2;
            }
        }
    }

    public long g() {
        return (((long) d()) << 32) + ((long) d());
    }

    public long h(long from, long until) {
        long jG;
        long j10;
        long jB;
        int iD;
        e.d(from, until);
        long j11 = until - from;
        if (j11 > 0) {
            if (((-j11) & j11) == j11) {
                int i10 = (int) j11;
                int i11 = (int) (j11 >>> 32);
                if (i10 != 0) {
                    iD = b(e.e(i10));
                } else if (i11 == 1) {
                    iD = d();
                } else {
                    jB = (((long) b(e.e(i11))) << 32) + (((long) d()) & 4294967295L);
                }
                jB = ((long) iD) & 4294967295L;
            } else {
                do {
                    jG = g() >>> 1;
                    j10 = jG % j11;
                } while ((jG - j10) + (j11 - 1) < 0);
                jB = j10;
            }
            return from + jB;
        }
        while (true) {
            long jG2 = g();
            if (from <= jG2 && jG2 < until) {
                return jG2;
            }
        }
    }
}
