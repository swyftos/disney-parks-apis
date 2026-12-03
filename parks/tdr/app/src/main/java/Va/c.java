package Va;

import Ua.s;
import java.util.Collection;
import java.util.Iterator;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.K;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: Duration.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u000f\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0013\u001a\u0017\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0013\u001a\u0017\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0019\u0010\u0013\u001a\u001f\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0017\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001f\u0010\u0013\u001a\u0017\u0010 \u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0000H\u0002¢\u0006\u0004\b \u0010\u0013¨\u0006!"}, d2 = {"", "LVa/d;", "unit", "LVa/a;", "s", "(JLVa/d;)J", "", "r", "(DLVa/d;)J", "", "value", "", "strictIso", "p", "(Ljava/lang/String;Z)J", "q", "(Ljava/lang/String;)J", "nanos", "o", "(J)J", "millis", "n", "normalNanos", "l", "normalMillis", "j", "normalValue", "", "unitDiscriminator", "i", "(JI)J", "m", "k", "kotlin-stdlib"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class c {
    /* JADX INFO: Access modifiers changed from: private */
    public static final long i(long j, int i) {
        return a.m((j << 1) + ((long) i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long j(long j) {
        return a.m((j << 1) + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long k(long j) {
        return (-4611686018426L > j || j >= 4611686018427L) ? j(Pa.f.h(j, -4611686018427387903L, 4611686018427387903L)) : l(n(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long l(long j) {
        return a.m(j << 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long m(long j) {
        return (-4611686018426999999L > j || j >= 4611686018427000000L) ? j(o(j)) : l(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long n(long j) {
        return j * ((long) 1000000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long o(long j) {
        return j / ((long) 1000000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long p(String str, boolean z) {
        boolean z2;
        int i;
        char cCharAt;
        char cCharAt2;
        int i2;
        int length = str.length();
        if (length == 0) {
            throw new IllegalArgumentException("The string is empty");
        }
        a.Companion c0052a = a.INSTANCE;
        long jB = c0052a.b();
        char cCharAt3 = str.charAt(0);
        int length2 = (cCharAt3 == '+' || cCharAt3 == '-') ? 1 : 0;
        boolean z3 = length2 > 0;
        boolean z4 = z3 && s.L0(str, '-', false, 2, null);
        if (length <= length2) {
            throw new IllegalArgumentException("No components");
        }
        char c = ':';
        char c2 = '0';
        String str2 = "null cannot be cast to non-null type java.lang.String";
        if (str.charAt(length2) == 'P') {
            int i3 = length2 + 1;
            if (i3 == length) {
                throw new IllegalArgumentException();
            }
            boolean z5 = false;
            d dVar = null;
            while (i3 < length) {
                if (str.charAt(i3) != 'T') {
                    int i4 = i3;
                    while (true) {
                        if (i4 >= str.length()) {
                            i2 = length;
                            break;
                        }
                        char cCharAt4 = str.charAt(i4);
                        if (c2 > cCharAt4 || cCharAt4 >= c) {
                            i2 = length;
                            if (!s.S("+-.", cCharAt4, false, 2, null)) {
                                break;
                            }
                        } else {
                            i2 = length;
                        }
                        i4++;
                        length = i2;
                        c2 = '0';
                        c = ':';
                    }
                    C1346t.d(str, "null cannot be cast to non-null type java.lang.String");
                    String strSubstring = str.substring(i3, i4);
                    C1346t.e(strSubstring, "substring(...)");
                    if (strSubstring.length() == 0) {
                        throw new IllegalArgumentException();
                    }
                    int length3 = i3 + strSubstring.length();
                    if (length3 < 0 || length3 >= str.length()) {
                        throw new IllegalArgumentException("Missing unit for value " + strSubstring);
                    }
                    char cCharAt5 = str.charAt(length3);
                    i3 = length3 + 1;
                    d dVarD = f.d(cCharAt5, z5);
                    if (dVar != null && dVar.compareTo(dVarD) <= 0) {
                        throw new IllegalArgumentException("Unexpected order of duration components");
                    }
                    int iF0 = s.f0(strSubstring, '.', 0, false, 6, null);
                    if (dVarD != d.SECONDS || iF0 <= 0) {
                        jB = a.J(jB, s(q(strSubstring), dVarD));
                    } else {
                        C1346t.d(strSubstring, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring2 = strSubstring.substring(0, iF0);
                        C1346t.e(strSubstring2, "substring(...)");
                        long J = a.J(jB, s(q(strSubstring2), dVarD));
                        C1346t.d(strSubstring, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring3 = strSubstring.substring(iF0);
                        C1346t.e(strSubstring3, "substring(...)");
                        jB = a.J(J, r(Double.parseDouble(strSubstring3), dVarD));
                    }
                    dVar = dVarD;
                    length = i2;
                    c2 = '0';
                    c = ':';
                } else {
                    if (z5 || (i3 = i3 + 1) == length) {
                        throw new IllegalArgumentException();
                    }
                    z5 = true;
                }
            }
        } else {
            if (z) {
                throw new IllegalArgumentException();
            }
            int iMax = Math.max(length - length2, 8);
            char c3 = '0';
            if (s.B(str, length2, "Infinity", 0, iMax, true)) {
                jB = c0052a.a();
            } else {
                boolean z6 = !z3;
                if (z3 && str.charAt(length2) == '(' && s.f1(str) == ')') {
                    length2++;
                    int i5 = length - 1;
                    if (length2 == i5) {
                        throw new IllegalArgumentException("No components");
                    }
                    i = i5;
                    z2 = true;
                } else {
                    z2 = z6;
                    i = length;
                }
                boolean z7 = false;
                d dVarE = null;
                while (length2 < i) {
                    if (z7 && z2) {
                        while (length2 < str.length() && str.charAt(length2) == ' ') {
                            length2++;
                        }
                    }
                    int i6 = length2;
                    while (i6 < str.length() && ((c3 <= (cCharAt2 = str.charAt(i6)) && cCharAt2 < ':') || cCharAt2 == '.')) {
                        i6++;
                    }
                    C1346t.d(str, str2);
                    String strSubstring4 = str.substring(length2, i6);
                    C1346t.e(strSubstring4, "substring(...)");
                    if (strSubstring4.length() == 0) {
                        throw new IllegalArgumentException();
                    }
                    int length4 = length2 + strSubstring4.length();
                    int i7 = length4;
                    while (i7 < str.length() && 'a' <= (cCharAt = str.charAt(i7)) && cCharAt < '{') {
                        i7++;
                    }
                    C1346t.d(str, str2);
                    String strSubstring5 = str.substring(length4, i7);
                    C1346t.e(strSubstring5, "substring(...)");
                    length2 = length4 + strSubstring5.length();
                    dVarE = f.e(strSubstring5);
                    if (dVarE != null && dVarE.compareTo(dVarE) <= 0) {
                        throw new IllegalArgumentException("Unexpected order of duration components");
                    }
                    int iF1 = s.f0(strSubstring4, '.', 0, false, 6, null);
                    if (iF1 > 0) {
                        C1346t.d(strSubstring4, str2);
                        String strSubstring6 = strSubstring4.substring(0, iF1);
                        C1346t.e(strSubstring6, "substring(...)");
                        String str3 = str2;
                        long J2 = a.J(jB, s(Long.parseLong(strSubstring6), dVarE));
                        C1346t.d(strSubstring4, str3);
                        String strSubstring7 = strSubstring4.substring(iF1);
                        C1346t.e(strSubstring7, "substring(...)");
                        boolean z10 = z2;
                        jB = a.J(J2, r(Double.parseDouble(strSubstring7), dVarE));
                        if (length2 < i) {
                            throw new IllegalArgumentException("Fractional component must be last");
                        }
                        z2 = z10;
                        str2 = str3;
                    } else {
                        jB = a.J(jB, s(Long.parseLong(strSubstring4), dVarE));
                        z2 = z2;
                    }
                    z7 = true;
                    c3 = '0';
                }
            }
        }
        return z4 ? a.O(jB) : jB;
    }

    private static final long q(String str) {
        int length = str.length();
        int i = (length <= 0 || !s.S("+-", str.charAt(0), false, 2, null)) ? 0 : 1;
        if (length - i > 16) {
            Iterable eVar = new Pa.e(i, s.a0(str));
            if (!(eVar instanceof Collection) || !((Collection) eVar).isEmpty()) {
                Iterator it = eVar.iterator();
                while (true) {
                    if (it.hasNext()) {
                        char cCharAt = str.charAt(((K) it).a());
                        if ('0' > cCharAt || cCharAt >= ':') {
                        }
                    }
                }
            }
            return str.charAt(0) == '-' ? Long.MIN_VALUE : Long.MAX_VALUE;
        }
        return s.N(str, "+", false, 2, null) ? Long.parseLong(s.e1(str, 1)) : Long.parseLong(str);
    }

    public static final long r(double d, d unit) {
        C1346t.f(unit, "unit");
        double dA = e.a(d, unit, d.NANOSECONDS);
        if (Double.isNaN(dA)) {
            throw new IllegalArgumentException("Duration value cannot be NaN.");
        }
        long jB = Ma.a.b(dA);
        return (-4611686018426999999L > jB || jB >= 4611686018427000000L) ? k(Ma.a.b(e.a(d, unit, d.MILLISECONDS))) : l(jB);
    }

    public static final long s(long j, d unit) {
        C1346t.f(unit, "unit");
        d dVar = d.NANOSECONDS;
        long jC = e.c(4611686018426999999L, dVar, unit);
        return ((-jC) > j || j > jC) ? j(Pa.f.h(e.b(j, unit, d.MILLISECONDS), -4611686018427387903L, 4611686018427387903L)) : l(e.c(j, unit, dVar));
    }
}
