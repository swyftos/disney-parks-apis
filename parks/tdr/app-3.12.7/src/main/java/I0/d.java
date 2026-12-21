package I0;

import android.text.TextUtils;

/* JADX INFO: compiled from: MediaSessionManagerImplBase.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2668c;

    d(String str, int i10, int i11) {
        this.f2666a = str;
        this.f2667b = i10;
        this.f2668c = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f2667b < 0 || dVar.f2667b < 0) {
            return TextUtils.equals(this.f2666a, dVar.f2666a) && this.f2668c == dVar.f2668c;
        }
        return TextUtils.equals(this.f2666a, dVar.f2666a) && this.f2667b == dVar.f2667b && this.f2668c == dVar.f2668c;
    }

    public int hashCode() {
        return p146l0.c.b(this.f2666a, Integer.valueOf(this.f2668c));
    }
}
