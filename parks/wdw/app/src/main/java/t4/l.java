package t4;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
final class l implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LocaleList f21247a;

    l(Object obj) {
        this.f21247a = (LocaleList) obj;
    }

    @Override // t4.k
    public String a() {
        return this.f21247a.toLanguageTags();
    }

    @Override // t4.k
    public Object b() {
        return this.f21247a;
    }

    public boolean equals(Object obj) {
        return this.f21247a.equals(((k) obj).b());
    }

    @Override // t4.k
    public Locale get(int i6) {
        return this.f21247a.get(i6);
    }

    public int hashCode() {
        return this.f21247a.hashCode();
    }

    @Override // t4.k
    public boolean isEmpty() {
        return this.f21247a.isEmpty();
    }

    @Override // t4.k
    public int size() {
        return this.f21247a.size();
    }

    public String toString() {
        return this.f21247a.toString();
    }
}
