package p4;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class l implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LocaleList f20914a;

    l(Object obj) {
        this.f20914a = (LocaleList) obj;
    }

    @Override // p4.k
    public String a() {
        return this.f20914a.toLanguageTags();
    }

    @Override // p4.k
    public Object b() {
        return this.f20914a;
    }

    public boolean equals(Object obj) {
        return this.f20914a.equals(((k) obj).b());
    }

    @Override // p4.k
    public Locale get(int i6) {
        return this.f20914a.get(i6);
    }

    public int hashCode() {
        return this.f20914a.hashCode();
    }

    @Override // p4.k
    public boolean isEmpty() {
        return this.f20914a.isEmpty();
    }

    @Override // p4.k
    public int size() {
        return this.f20914a.size();
    }

    public String toString() {
        return this.f20914a.toString();
    }
}
