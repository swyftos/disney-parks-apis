package L;

import android.text.TextUtils;
import java.math.BigInteger;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Version.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class e implements Comparable<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f2680a = g(1, 0, 0, "");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f2681b = g(1, 1, 0, "");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f2682c = g(1, 2, 0, "");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f2683d = g(1, 3, 0, "");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f2684e = g(1, 4, 0, "");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Pattern f2685f = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:\\-(.+))?");

    e() {
    }

    public static e g(int i5, int i6, int i7, String str) {
        return new a(i5, i6, i7, str);
    }

    private static BigInteger i(e eVar) {
        return BigInteger.valueOf(eVar.k()).shiftLeft(32).or(BigInteger.valueOf(eVar.l())).shiftLeft(32).or(BigInteger.valueOf(eVar.m()));
    }

    public static e n(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Matcher matcher = f2685f.matcher(str);
        if (matcher.matches()) {
            return g(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)), Integer.parseInt(matcher.group(3)), matcher.group(4) != null ? matcher.group(4) : "");
        }
        return null;
    }

    public int a(int i5, int i6) {
        return k() == i5 ? Integer.compare(l(), i6) : Integer.compare(k(), i5);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(e eVar) {
        return i(this).compareTo(i(eVar));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Integer.valueOf(k()).equals(Integer.valueOf(eVar.k())) && Integer.valueOf(l()).equals(Integer.valueOf(eVar.l())) && Integer.valueOf(m()).equals(Integer.valueOf(eVar.m()));
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(k()), Integer.valueOf(l()), Integer.valueOf(m()));
    }

    abstract String j();

    public abstract int k();

    abstract int l();

    abstract int m();

    public final String toString() {
        StringBuilder sb = new StringBuilder(k() + "." + l() + "." + m());
        if (!TextUtils.isEmpty(j())) {
            sb.append("-" + j());
        }
        return sb.toString();
    }
}
