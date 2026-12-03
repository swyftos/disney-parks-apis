package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C1140s1 {
    protected volatile I1 a;
    private volatile D0 b;

    public final int a() {
        if (this.b != null) {
            return ((C0) this.b).c.length;
        }
        if (this.a != null) {
            return this.a.p();
        }
        return 0;
    }

    public final D0 b() {
        if (this.b != null) {
            return this.b;
        }
        synchronized (this) {
            try {
                if (this.b != null) {
                    return this.b;
                }
                if (this.a == null) {
                    this.b = D0.b;
                } else {
                    this.b = this.a.l();
                }
                return this.b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final I1 c(I1 i1) {
        I1 i2 = this.a;
        this.b = null;
        this.a = i1;
        return i2;
    }

    protected final void d(I1 i1) {
        if (this.a != null) {
            return;
        }
        synchronized (this) {
            if (this.a != null) {
                return;
            }
            try {
                this.a = i1;
                this.b = D0.b;
            } catch (zzer unused) {
                this.a = i1;
                this.b = D0.b;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1140s1)) {
            return false;
        }
        C1140s1 c1140s1 = (C1140s1) obj;
        I1 i1 = this.a;
        I1 i2 = c1140s1.a;
        if (i1 == null && i2 == null) {
            return b().equals(c1140s1.b());
        }
        if (i1 != null && i2 != null) {
            return i1.equals(i2);
        }
        if (i1 != null) {
            c1140s1.d(i1.e());
            return i1.equals(c1140s1.a);
        }
        d(i2.e());
        return this.a.equals(i2);
    }

    public int hashCode() {
        return 1;
    }
}
