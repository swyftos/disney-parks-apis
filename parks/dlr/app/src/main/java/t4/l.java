package t4;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
final class l implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LocaleList f21942a;

    l(Object obj) {
        this.f21942a = (LocaleList) obj;
    }

    @Override // t4.k
    public String a() {
        return this.f21942a.toLanguageTags();
    }

    @Override // t4.k
    public Object b() {
        return this.f21942a;
    }

    public boolean equals(Object obj) {
        return this.f21942a.equals(((k) obj).b());
    }

    @Override // t4.k
    public Locale get(int i6) {
        return this.f21942a.get(i6);
    }

    public int hashCode() {
        return this.f21942a.hashCode();
    }

    @Override // t4.k
    public boolean isEmpty() {
        return this.f21942a.isEmpty();
    }

    @Override // t4.k
    public int size() {
        return this.f21942a.size();
    }

    public String toString() {
        return this.f21942a.toString();
    }
}
