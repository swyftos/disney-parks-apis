package t4;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final j f21245b = a(new Locale[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f21246a;

    static class a {
        static LocaleList a(Locale... localeArr) {
            return new LocaleList(localeArr);
        }

        static LocaleList b() {
            return LocaleList.getAdjustedDefault();
        }
    }

    private j(k kVar) {
        this.f21246a = kVar;
    }

    public static j a(Locale... localeArr) {
        return j(a.a(localeArr));
    }

    public static j b(String str) {
        if (str == null || str.isEmpty()) {
            return e();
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
        return j(a.b());
    }

    public static j e() {
        return f21245b;
    }

    public static j j(LocaleList localeList) {
        return new j(new l(localeList));
    }

    public Locale c(int i6) {
        return this.f21246a.get(i6);
    }

    public boolean equals(Object obj) {
        return (obj instanceof j) && this.f21246a.equals(((j) obj).f21246a);
    }

    public boolean f() {
        return this.f21246a.isEmpty();
    }

    public int g() {
        return this.f21246a.size();
    }

    public String h() {
        return this.f21246a.a();
    }

    public int hashCode() {
        return this.f21246a.hashCode();
    }

    public Object i() {
        return this.f21246a.b();
    }

    public String toString() {
        return this.f21246a.toString();
    }
}
