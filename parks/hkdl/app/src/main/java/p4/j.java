package p4;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final j f20912b = a(new Locale[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f20913a;

    static class a {
        static LocaleList a(Locale... localeArr) {
            return new LocaleList(localeArr);
        }
    }

    private j(k kVar) {
        this.f20913a = kVar;
    }

    public static j a(Locale... localeArr) {
        return i(a.a(localeArr));
    }

    public static j b(String str) {
        if (str == null || str.isEmpty()) {
            return d();
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i6 = 0; i6 < length; i6++) {
            localeArr[i6] = Locale.forLanguageTag(strArrSplit[i6]);
        }
        return a(localeArr);
    }

    public static j d() {
        return f20912b;
    }

    public static j i(LocaleList localeList) {
        return new j(new l(localeList));
    }

    public Locale c(int i6) {
        return this.f20913a.get(i6);
    }

    public boolean e() {
        return this.f20913a.isEmpty();
    }

    public boolean equals(Object obj) {
        return (obj instanceof j) && this.f20913a.equals(((j) obj).f20913a);
    }

    public int f() {
        return this.f20913a.size();
    }

    public String g() {
        return this.f20913a.a();
    }

    public Object h() {
        return this.f20913a.b();
    }

    public int hashCode() {
        return this.f20913a.hashCode();
    }

    public String toString() {
        return this.f20913a.toString();
    }
}
