package p106i0;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: LocaleListPlatformWrapper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class j implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LocaleList f34348a;

    j(Object obj) {
        this.f34348a = (LocaleList) obj;
    }

    @Override // p106i0.i
    public String a() {
        return this.f34348a.toLanguageTags();
    }

    @Override // p106i0.i
    public Object b() {
        return this.f34348a;
    }

    public boolean equals(Object obj) {
        return this.f34348a.equals(((i) obj).b());
    }

    @Override // p106i0.i
    public Locale get(int i10) {
        return this.f34348a.get(i10);
    }

    public int hashCode() {
        return this.f34348a.hashCode();
    }

    @Override // p106i0.i
    public boolean isEmpty() {
        return this.f34348a.isEmpty();
    }

    @Override // p106i0.i
    public int size() {
        return this.f34348a.size();
    }

    public String toString() {
        return this.f34348a.toString();
    }
}
