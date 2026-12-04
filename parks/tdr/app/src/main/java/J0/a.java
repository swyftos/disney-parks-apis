package J0;

import android.text.TextUtils;

/* JADX INFO: compiled from: MediaSessionManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    b f1361a;

    public a(String str, int i5, int i6) {
        if (str == null) {
            throw new NullPointerException("package shouldn't be null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("packageName should be nonempty");
        }
        this.f1361a = new c(str, i5, i6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return this.f1361a.equals(((a) obj).f1361a);
        }
        return false;
    }

    public int hashCode() {
        return this.f1361a.hashCode();
    }
}
