package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C2929s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected volatile I1 f28706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile D0 f28707b;

    public final int a() {
        if (this.f28707b != null) {
            return ((C0) this.f28707b).f27744c.length;
        }
        if (this.f28706a != null) {
            return this.f28706a.p();
        }
        return 0;
    }

    public final D0 b() {
        if (this.f28707b != null) {
            return this.f28707b;
        }
        synchronized (this) {
            try {
                if (this.f28707b != null) {
                    return this.f28707b;
                }
                if (this.f28706a == null) {
                    this.f28707b = D0.f27767b;
                } else {
                    this.f28707b = this.f28706a.l();
                }
                return this.f28707b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final I1 c(I1 i10) {
        I1 i11 = this.f28706a;
        this.f28707b = null;
        this.f28706a = i10;
        return i11;
    }

    protected final void d(I1 i10) {
        if (this.f28706a != null) {
            return;
        }
        synchronized (this) {
            if (this.f28706a != null) {
                return;
            }
            try {
                this.f28706a = i10;
                this.f28707b = D0.f27767b;
            } catch (zzer unused) {
                this.f28706a = i10;
                this.f28707b = D0.f27767b;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2929s1)) {
            return false;
        }
        C2929s1 c2929s1 = (C2929s1) obj;
        I1 i10 = this.f28706a;
        I1 i11 = c2929s1.f28706a;
        if (i10 == null && i11 == null) {
            return b().equals(c2929s1.b());
        }
        if (i10 != null && i11 != null) {
            return i10.equals(i11);
        }
        if (i10 != null) {
            c2929s1.d(i10.e());
            return i10.equals(c2929s1.f28706a);
        }
        d(i11.e());
        return this.f28706a.equals(i11);
    }

    public int hashCode() {
        return 1;
    }
}
