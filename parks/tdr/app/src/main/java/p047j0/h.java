package p047j0;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: LocaleListCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final h f17847b = a(new Locale[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f17848a;

    /* JADX INFO: compiled from: LocaleListCompat.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Locale[] f17849a = {new Locale("en", "XA"), new Locale("ar", "XB")};

        static Locale a(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    /* JADX INFO: compiled from: LocaleListCompat.java */
    static class b {
        static LocaleList a(Locale... localeArr) {
            return new LocaleList(localeArr);
        }
    }

    private h(i iVar) {
        this.f17848a = iVar;
    }

    public static h a(Locale... localeArr) {
        return h(b.a(localeArr));
    }

    public static h b(String str) {
        if (str == null || str.isEmpty()) {
            return d();
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i5 = 0; i5 < length; i5++) {
            localeArr[i5] = a.a(strArrSplit[i5]);
        }
        return a(localeArr);
    }

    public static h d() {
        return f17847b;
    }

    public static h h(LocaleList localeList) {
        return new h(new j(localeList));
    }

    public Locale c(int i5) {
        return this.f17848a.get(i5);
    }

    public boolean e() {
        return this.f17848a.isEmpty();
    }

    public boolean equals(Object obj) {
        return (obj instanceof h) && this.f17848a.equals(((h) obj).f17848a);
    }

    public int f() {
        return this.f17848a.size();
    }

    public String g() {
        return this.f17848a.a();
    }

    public int hashCode() {
        return this.f17848a.hashCode();
    }

    public String toString() {
        return this.f17848a.toString();
    }
}
