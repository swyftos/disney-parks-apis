package J0;

import android.text.TextUtils;

/* JADX INFO: compiled from: MediaSessionManagerImplBase.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1365c;

    d(String str, int i5, int i6) {
        this.f1363a = str;
        this.f1364b = i5;
        this.f1365c = i6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f1364b < 0 || dVar.f1364b < 0) {
            return TextUtils.equals(this.f1363a, dVar.f1363a) && this.f1365c == dVar.f1365c;
        }
        return TextUtils.equals(this.f1363a, dVar.f1363a) && this.f1364b == dVar.f1364b && this.f1365c == dVar.f1365c;
    }

    public int hashCode() {
        return p062m0.c.b(this.f1363a, Integer.valueOf(this.f1365c));
    }
}
