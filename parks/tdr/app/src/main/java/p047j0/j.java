package p047j0;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: LocaleListPlatformWrapper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class j implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LocaleList f17850a;

    j(Object obj) {
        this.f17850a = (LocaleList) obj;
    }

    @Override // p047j0.i
    public String a() {
        return this.f17850a.toLanguageTags();
    }

    @Override // p047j0.i
    public Object b() {
        return this.f17850a;
    }

    public boolean equals(Object obj) {
        return this.f17850a.equals(((i) obj).b());
    }

    @Override // p047j0.i
    public Locale get(int i5) {
        return this.f17850a.get(i5);
    }

    public int hashCode() {
        return this.f17850a.hashCode();
    }

    @Override // p047j0.i
    public boolean isEmpty() {
        return this.f17850a.isEmpty();
    }

    @Override // p047j0.i
    public int size() {
        return this.f17850a.size();
    }

    public String toString() {
        return this.f17850a.toString();
    }
}
