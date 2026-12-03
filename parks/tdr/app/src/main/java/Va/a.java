package Va;

import Ua.s;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: Duration.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b#\b\u0087@\u0018\u0000 L2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001.B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u0018\u0010\u0012\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u000fJ\r\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u000fJ\r\u0010\u001a\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u000fJ\u0018\u0010\u001b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J?\u0010+\u001a\u00020**\u00060$j\u0002`%2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020!2\u0006\u0010)\u001a\u00020\u000bH\u0002¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020!¢\u0006\u0004\b-\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010\u0012R\u0014\u00100\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u0005R\u0014\u00103\u001a\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0011\u00105\u001a\u00020\u00008F¢\u0006\u0006\u001a\u0004\b4\u0010\u0005R\u001a\u0010:\u001a\u00020\u00068@X\u0081\u0004¢\u0006\f\u0012\u0004\b8\u00109\u001a\u0004\b6\u00107R\u001a\u0010=\u001a\u00020\u00068@X\u0081\u0004¢\u0006\f\u0012\u0004\b<\u00109\u001a\u0004\b;\u00107R\u001a\u0010@\u001a\u00020\u00068@X\u0081\u0004¢\u0006\f\u0012\u0004\b?\u00109\u001a\u0004\b>\u00107R\u001a\u0010C\u001a\u00020\u00068@X\u0081\u0004¢\u0006\f\u0012\u0004\bB\u00109\u001a\u0004\bA\u00107R\u0011\u0010E\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bD\u0010\u0005R\u0011\u0010G\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bF\u0010\u0005R\u0011\u0010I\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bH\u0010\u0005R\u0011\u0010K\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bJ\u0010\u0005\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006M"}, d2 = {"LVa/a;", "", "", "rawValue", "m", "(J)J", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "E", "(J)Z", "D", "O", "J", "(JJ)J", "thisMillis", "otherNanos", "g", "(JJJ)J", "H", "G", "C", "l", "(JJ)I", "LVa/d;", "unit", "L", "(JLVa/d;)J", "", "N", "(J)Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "whole", "fractional", "fractionalSize", "isoZeroes", "Lza/G;", "i", "(JLjava/lang/StringBuilder;IIILjava/lang/String;Z)V", "K", "a", "y", "value", "x", "(J)LVa/d;", "storageUnit", "o", "absoluteValue", "p", "(J)I", "getHoursComponent$annotations", "()V", "hoursComponent", "u", "getMinutesComponent$annotations", "minutesComponent", "w", "getSecondsComponent$annotations", "secondsComponent", "v", "getNanosecondsComponent$annotations", "nanosecondsComponent", "q", "inWholeDays", "r", "inWholeHours", "s", "inWholeMinutes", "t", "inWholeSeconds", "b", "kotlin-stdlib"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class a implements Comparable<a> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long c = m(0);
    private static final long d = c.j(4611686018427387903L);
    private static final long e = c.j(-4611686018427387903L);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long rawValue;

    /* JADX INFO: renamed from: Va.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: Duration.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"LVa/a$a;", "", "<init>", "()V", "", "value", "LVa/a;", "c", "(Ljava/lang/String;)J", "ZERO", "J", "b", "()J", "INFINITE", "a", "kotlin-stdlib"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final long a() {
            return a.d;
        }

        public final long b() {
            return a.c;
        }

        public final long c(String value) {
            C1346t.f(value, "value");
            try {
                return c.p(value, true);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Invalid ISO duration string format: '" + value + "'.", e);
            }
        }

        private Companion() {
        }
    }

    private /* synthetic */ a(long j) {
        this.rawValue = j;
    }

    public static final boolean C(long j) {
        return !G(j);
    }

    private static final boolean D(long j) {
        return (((int) j) & 1) == 1;
    }

    private static final boolean E(long j) {
        return (((int) j) & 1) == 0;
    }

    public static final boolean G(long j) {
        return j == d || j == e;
    }

    public static final boolean H(long j) {
        return j < 0;
    }

    public static final long J(long j, long j2) {
        if (G(j)) {
            if (C(j2) || (j2 ^ j) >= 0) {
                return j;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (G(j2)) {
            return j2;
        }
        if ((((int) j) & 1) != (((int) j2) & 1)) {
            return D(j) ? g(j, y(j), y(j2)) : g(j, y(j2), y(j));
        }
        long jY = y(j) + y(j2);
        return E(j) ? c.m(jY) : c.k(jY);
    }

    public static final String K(long j) {
        StringBuilder sb2 = new StringBuilder();
        if (H(j)) {
            sb2.append('-');
        }
        sb2.append("PT");
        long jO = o(j);
        long jR = r(jO);
        int iU = u(jO);
        int iW = w(jO);
        int iV = v(jO);
        long j2 = G(j) ? 9999999999999L : jR;
        boolean z = false;
        boolean z2 = j2 != 0;
        boolean z3 = (iW == 0 && iV == 0) ? false : true;
        if (iU != 0 || (z3 && z2)) {
            z = true;
        }
        if (z2) {
            sb2.append(j2);
            sb2.append('H');
        }
        if (z) {
            sb2.append(iU);
            sb2.append('M');
        }
        if (z3 || (!z2 && !z)) {
            i(j, sb2, iW, iV, 9, "S", true);
        }
        return sb2.toString();
    }

    public static final long L(long j, d unit) {
        C1346t.f(unit, "unit");
        if (j == d) {
            return Long.MAX_VALUE;
        }
        if (j == e) {
            return Long.MIN_VALUE;
        }
        return e.b(y(j), x(j), unit);
    }

    public static String N(long j) {
        if (j == 0) {
            return "0s";
        }
        if (j == d) {
            return "Infinity";
        }
        if (j == e) {
            return "-Infinity";
        }
        boolean zH = H(j);
        StringBuilder sb2 = new StringBuilder();
        if (zH) {
            sb2.append('-');
        }
        long jO = o(j);
        long jQ = q(jO);
        int iP = p(jO);
        int iU = u(jO);
        int iW = w(jO);
        int iV = v(jO);
        int i = 0;
        boolean z = jQ != 0;
        boolean z2 = iP != 0;
        boolean z3 = iU != 0;
        boolean z4 = (iW == 0 && iV == 0) ? false : true;
        if (z) {
            sb2.append(jQ);
            sb2.append('d');
            i = 1;
        }
        if (z2 || (z && (z3 || z4))) {
            int i2 = i + 1;
            if (i > 0) {
                sb2.append(' ');
            }
            sb2.append(iP);
            sb2.append('h');
            i = i2;
        }
        if (z3 || (z4 && (z2 || z))) {
            int i3 = i + 1;
            if (i > 0) {
                sb2.append(' ');
            }
            sb2.append(iU);
            sb2.append('m');
            i = i3;
        }
        if (z4) {
            int i4 = i + 1;
            if (i > 0) {
                sb2.append(' ');
            }
            if (iW != 0 || z || z2 || z3) {
                i(j, sb2, iW, iV, 9, "s", false);
            } else if (iV >= 1000000) {
                i(j, sb2, iV / 1000000, iV % 1000000, 6, "ms", false);
            } else if (iV >= 1000) {
                i(j, sb2, iV / 1000, iV % 1000, 3, "us", false);
            } else {
                sb2.append(iV);
                sb2.append("ns");
            }
            i = i4;
        }
        if (zH && i > 1) {
            sb2.insert(1, '(').append(')');
        }
        return sb2.toString();
    }

    public static final long O(long j) {
        return c.i(-y(j), ((int) j) & 1);
    }

    private static final long g(long j, long j2, long j3) {
        long jO = c.o(j3);
        long j4 = j2 + jO;
        if (-4611686018426L > j4 || j4 >= 4611686018427L) {
            return c.j(Pa.f.h(j4, -4611686018427387903L, 4611686018427387903L));
        }
        return c.l(c.n(j4) + (j3 - c.n(jO)));
    }

    private static final void i(long j, StringBuilder sb2, int i, int i2, int i3, String str, boolean z) {
        sb2.append(i);
        if (i2 != 0) {
            sb2.append('.');
            String strR0 = s.r0(String.valueOf(i2), i3, '0');
            int i4 = -1;
            int length = strR0.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (strR0.charAt(length) != '0') {
                        i4 = length;
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        length = i5;
                    }
                }
            }
            int i6 = i4 + 1;
            if (z || i6 >= 3) {
                sb2.append((CharSequence) strR0, 0, ((i4 + 3) / 3) * 3);
                C1346t.e(sb2, "append(...)");
            } else {
                sb2.append((CharSequence) strR0, 0, i6);
                C1346t.e(sb2, "append(...)");
            }
        }
        sb2.append(str);
    }

    public static final /* synthetic */ a j(long j) {
        return new a(j);
    }

    public static int l(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 < 0 || (((int) j3) & 1) == 0) {
            return C1346t.i(j, j2);
        }
        int i = (((int) j) & 1) - (((int) j2) & 1);
        return H(j) ? -i : i;
    }

    public static long m(long j) {
        if (!b.a()) {
            return j;
        }
        if (E(j)) {
            long jY = y(j);
            if (-4611686018426999999L <= jY && jY < 4611686018427000000L) {
                return j;
            }
            throw new AssertionError(y(j) + " ns is out of nanoseconds range");
        }
        long jY2 = y(j);
        if (-4611686018427387903L > jY2 || jY2 >= 4611686018427387904L) {
            throw new AssertionError(y(j) + " ms is out of milliseconds range");
        }
        long jY3 = y(j);
        if (-4611686018426L > jY3 || jY3 >= 4611686018427L) {
            return j;
        }
        throw new AssertionError(y(j) + " ms is denormalized");
    }

    public static boolean n(long j, Object obj) {
        return (obj instanceof a) && j == ((a) obj).getRawValue();
    }

    public static final long o(long j) {
        return H(j) ? O(j) : j;
    }

    public static final int p(long j) {
        if (G(j)) {
            return 0;
        }
        return (int) (r(j) % ((long) 24));
    }

    public static final long q(long j) {
        return L(j, d.DAYS);
    }

    public static final long r(long j) {
        return L(j, d.HOURS);
    }

    public static final long s(long j) {
        return L(j, d.MINUTES);
    }

    public static final long t(long j) {
        return L(j, d.SECONDS);
    }

    public static final int u(long j) {
        if (G(j)) {
            return 0;
        }
        return (int) (s(j) % ((long) 60));
    }

    public static final int v(long j) {
        if (G(j)) {
            return 0;
        }
        return (int) (D(j) ? c.n(y(j) % ((long) 1000)) : y(j) % ((long) 1000000000));
    }

    public static final int w(long j) {
        if (G(j)) {
            return 0;
        }
        return (int) (t(j) % ((long) 60));
    }

    private static final d x(long j) {
        return E(j) ? d.NANOSECONDS : d.MILLISECONDS;
    }

    private static final long y(long j) {
        return j >> 1;
    }

    public static int z(long j) {
        return Long.hashCode(j);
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
        return z(this.rawValue);
    }

    public int k(long j) {
        return l(this.rawValue, j);
    }

    public String toString() {
        return N(this.rawValue);
    }
}
