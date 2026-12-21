package Va;

import Ua.s;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: Duration.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b#\b\u0087@\u0018\u0000 L2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001.B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u0018\u0010\u0012\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u000fJ\r\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u000fJ\r\u0010\u001a\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u000fJ\u0018\u0010\u001b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J?\u0010+\u001a\u00020**\u00060$j\u0002`%2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020!2\u0006\u0010)\u001a\u00020\u000bH\u0002¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020!¢\u0006\u0004\b-\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010-R\u0014\u00100\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u0005R\u0014\u00103\u001a\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0011\u00105\u001a\u00020\u00008F¢\u0006\u0006\u001a\u0004\b4\u0010\u0005R\u001a\u0010:\u001a\u00020\u00068@X\u0081\u0004¢\u0006\f\u0012\u0004\b8\u00109\u001a\u0004\b6\u00107R\u001a\u0010=\u001a\u00020\u00068@X\u0081\u0004¢\u0006\f\u0012\u0004\b<\u00109\u001a\u0004\b;\u00107R\u001a\u0010@\u001a\u00020\u00068@X\u0081\u0004¢\u0006\f\u0012\u0004\b?\u00109\u001a\u0004\b>\u00107R\u001a\u0010C\u001a\u00020\u00068@X\u0081\u0004¢\u0006\f\u0012\u0004\bB\u00109\u001a\u0004\bA\u00107R\u0011\u0010E\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bD\u0010\u0005R\u0011\u0010G\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bF\u0010\u0005R\u0011\u0010I\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bH\u0010\u0005R\u0011\u0010K\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bJ\u0010\u0005\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006M"}, d2 = {"LVa/a;", "", "", "rawValue", "m", "(J)J", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "(J)Z", "D", "O", "I", "(JJ)J", "thisMillis", "otherNanos", "g", "(JJJ)J", "H", "G", "C", "l", "(JJ)I", "LVa/d;", "unit", "K", "(JLVa/d;)J", "", "M", "(J)Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "whole", "fractional", "fractionalSize", "isoZeroes", "Lza/G;", "i", "(JLjava/lang/StringBuilder;IIILjava/lang/String;Z)V", "J", "a", "y", "value", "x", "(J)LVa/d;", "storageUnit", "o", "absoluteValue", "p", "(J)I", "getHoursComponent$annotations", "()V", "hoursComponent", "u", "getMinutesComponent$annotations", "minutesComponent", "w", "getSecondsComponent$annotations", "secondsComponent", "v", "getNanosecondsComponent$annotations", "nanosecondsComponent", "q", "inWholeDays", "r", "inWholeHours", "s", "inWholeMinutes", "t", "inWholeSeconds", "b", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a implements Comparable<a> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f12382c = m(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f12383d = c.j(4611686018427387903L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f12384e = c.j(-4611686018427387903L);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long rawValue;

    /* JADX INFO: renamed from: Va.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: Duration.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"LVa/a$a;", "", "<init>", "()V", "", "value", "LVa/a;", "c", "(Ljava/lang/String;)J", "ZERO", "J", "b", "()J", "INFINITE", "a", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final long a() {
            return a.f12383d;
        }

        public final long b() {
            return a.f12382c;
        }

        public final long c(String value) {
            C4448t.f(value, "value");
            try {
                return c.p(value, true);
            } catch (IllegalArgumentException e10) {
                throw new IllegalArgumentException("Invalid ISO duration string format: '" + value + "'.", e10);
            }
        }

        private Companion() {
        }
    }

    private /* synthetic */ a(long j10) {
        this.rawValue = j10;
    }

    public static int B(long j10) {
        return Long.hashCode(j10);
    }

    public static final boolean C(long j10) {
        return !G(j10);
    }

    private static final boolean D(long j10) {
        return (((int) j10) & 1) == 1;
    }

    private static final boolean F(long j10) {
        return (((int) j10) & 1) == 0;
    }

    public static final boolean G(long j10) {
        return j10 == f12383d || j10 == f12384e;
    }

    public static final boolean H(long j10) {
        return j10 < 0;
    }

    public static final long I(long j10, long j11) {
        if (G(j10)) {
            if (C(j11) || (j11 ^ j10) >= 0) {
                return j10;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (G(j11)) {
            return j11;
        }
        if ((((int) j10) & 1) != (((int) j11) & 1)) {
            return D(j10) ? g(j10, y(j10), y(j11)) : g(j10, y(j11), y(j10));
        }
        long jY = y(j10) + y(j11);
        return F(j10) ? c.m(jY) : c.k(jY);
    }

    public static final String J(long j10) {
        StringBuilder sb2 = new StringBuilder();
        if (H(j10)) {
            sb2.append('-');
        }
        sb2.append("PT");
        long jO = o(j10);
        long jR = r(jO);
        int iU = u(jO);
        int iW = w(jO);
        int iV = v(jO);
        long j11 = G(j10) ? 9999999999999L : jR;
        boolean z10 = false;
        boolean z11 = j11 != 0;
        boolean z12 = (iW == 0 && iV == 0) ? false : true;
        if (iU != 0 || (z12 && z11)) {
            z10 = true;
        }
        if (z11) {
            sb2.append(j11);
            sb2.append('H');
        }
        if (z10) {
            sb2.append(iU);
            sb2.append('M');
        }
        if (z12 || (!z11 && !z10)) {
            i(j10, sb2, iW, iV, 9, "S", true);
        }
        return sb2.toString();
    }

    public static final long K(long j10, d unit) {
        C4448t.f(unit, "unit");
        if (j10 == f12383d) {
            return Long.MAX_VALUE;
        }
        if (j10 == f12384e) {
            return Long.MIN_VALUE;
        }
        return e.b(y(j10), x(j10), unit);
    }

    public static String M(long j10) {
        if (j10 == 0) {
            return "0s";
        }
        if (j10 == f12383d) {
            return "Infinity";
        }
        if (j10 == f12384e) {
            return "-Infinity";
        }
        boolean zH = H(j10);
        StringBuilder sb2 = new StringBuilder();
        if (zH) {
            sb2.append('-');
        }
        long jO = o(j10);
        long jQ = q(jO);
        int iP = p(jO);
        int iU = u(jO);
        int iW = w(jO);
        int iV = v(jO);
        int i10 = 0;
        boolean z10 = jQ != 0;
        boolean z11 = iP != 0;
        boolean z12 = iU != 0;
        boolean z13 = (iW == 0 && iV == 0) ? false : true;
        if (z10) {
            sb2.append(jQ);
            sb2.append('d');
            i10 = 1;
        }
        if (z11 || (z10 && (z12 || z13))) {
            int i11 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            sb2.append(iP);
            sb2.append('h');
            i10 = i11;
        }
        if (z12 || (z13 && (z11 || z10))) {
            int i12 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            sb2.append(iU);
            sb2.append('m');
            i10 = i12;
        }
        if (z13) {
            int i13 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            if (iW != 0 || z10 || z11 || z12) {
                i(j10, sb2, iW, iV, 9, "s", false);
            } else if (iV >= 1000000) {
                i(j10, sb2, iV / 1000000, iV % 1000000, 6, "ms", false);
            } else if (iV >= 1000) {
                i(j10, sb2, iV / 1000, iV % 1000, 3, "us", false);
            } else {
                sb2.append(iV);
                sb2.append("ns");
            }
            i10 = i13;
        }
        if (zH && i10 > 1) {
            sb2.insert(1, '(').append(')');
        }
        return sb2.toString();
    }

    public static final long O(long j10) {
        return c.i(-y(j10), ((int) j10) & 1);
    }

    private static final long g(long j10, long j11, long j12) {
        long jO = c.o(j12);
        long j13 = j11 + jO;
        if (-4611686018426L > j13 || j13 >= 4611686018427L) {
            return c.j(Pa.f.h(j13, -4611686018427387903L, 4611686018427387903L));
        }
        return c.l(c.n(j13) + (j12 - c.n(jO)));
    }

    private static final void i(long j10, StringBuilder sb2, int i10, int i11, int i12, String str, boolean z10) {
        sb2.append(i10);
        if (i11 != 0) {
            sb2.append('.');
            String strR0 = s.r0(String.valueOf(i11), i12, '0');
            int i13 = -1;
            int length = strR0.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i14 = length - 1;
                    if (strR0.charAt(length) != '0') {
                        i13 = length;
                        break;
                    } else if (i14 < 0) {
                        break;
                    } else {
                        length = i14;
                    }
                }
            }
            int i15 = i13 + 1;
            if (z10 || i15 >= 3) {
                sb2.append((CharSequence) strR0, 0, ((i13 + 3) / 3) * 3);
                C4448t.e(sb2, "append(...)");
            } else {
                sb2.append((CharSequence) strR0, 0, i15);
                C4448t.e(sb2, "append(...)");
            }
        }
        sb2.append(str);
    }

    public static final /* synthetic */ a j(long j10) {
        return new a(j10);
    }

    public static int l(long j10, long j11) {
        long j12 = j10 ^ j11;
        if (j12 < 0 || (((int) j12) & 1) == 0) {
            return C4448t.i(j10, j11);
        }
        int i10 = (((int) j10) & 1) - (((int) j11) & 1);
        return H(j10) ? -i10 : i10;
    }

    public static long m(long j10) {
        if (!b.a()) {
            return j10;
        }
        if (F(j10)) {
            long jY = y(j10);
            if (-4611686018426999999L <= jY && jY < 4611686018427000000L) {
                return j10;
            }
            throw new AssertionError(y(j10) + " ns is out of nanoseconds range");
        }
        long jY2 = y(j10);
        if (-4611686018427387903L > jY2 || jY2 >= 4611686018427387904L) {
            throw new AssertionError(y(j10) + " ms is out of milliseconds range");
        }
        long jY3 = y(j10);
        if (-4611686018426L > jY3 || jY3 >= 4611686018427L) {
            return j10;
        }
        throw new AssertionError(y(j10) + " ms is denormalized");
    }

    public static boolean n(long j10, Object obj) {
        return (obj instanceof a) && j10 == ((a) obj).getRawValue();
    }

    public static final long o(long j10) {
        return H(j10) ? O(j10) : j10;
    }

    public static final int p(long j10) {
        if (G(j10)) {
            return 0;
        }
        return (int) (r(j10) % ((long) 24));
    }

    public static final long q(long j10) {
        return K(j10, d.DAYS);
    }

    public static final long r(long j10) {
        return K(j10, d.HOURS);
    }

    public static final long s(long j10) {
        return K(j10, d.MINUTES);
    }

    public static final long t(long j10) {
        return K(j10, d.SECONDS);
    }

    public static final int u(long j10) {
        if (G(j10)) {
            return 0;
        }
        return (int) (s(j10) % ((long) 60));
    }

    public static final int v(long j10) {
        if (G(j10)) {
            return 0;
        }
        return (int) (D(j10) ? c.n(y(j10) % ((long) 1000)) : y(j10) % ((long) 1000000000));
    }

    public static final int w(long j10) {
        if (G(j10)) {
            return 0;
        }
        return (int) (t(j10) % ((long) 60));
    }

    private static final d x(long j10) {
        return F(j10) ? d.NANOSECONDS : d.MILLISECONDS;
    }

    private static final long y(long j10) {
        return j10 >> 1;
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final /* synthetic */ long getRawValue() {
        return this.rawValue;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(a aVar) {
        return k(aVar.getRawValue());
    }

    public boolean equals(Object other) {
        return n(this.rawValue, other);
    }

    public int hashCode() {
        return B(this.rawValue);
    }

    public int k(long j10) {
        return l(this.rawValue, j10);
    }

    public String toString() {
        return M(this.rawValue);
    }
}
