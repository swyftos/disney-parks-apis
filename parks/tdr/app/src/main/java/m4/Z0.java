package M4;

import com.google.android.gms.common.internal.C0818l;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Z0 {
    private final S6 a;
    private final Boolean c;
    private final C0416q9 e;
    private final AbstractC0263d0 f;
    private final AbstractC0263d0 g;
    private final Boolean b = null;
    private final A6 d = null;

    /* synthetic */ Z0(X0 x0, Y0 y0) {
        this.a = x0.a;
        this.c = x0.b;
        this.e = x0.c;
        this.f = x0.d;
        this.g = x0.e;
    }

    @K0(zza = 6)
    public final AbstractC0263d0 a() {
        return this.f;
    }

    @K0(zza = 7)
    public final AbstractC0263d0 b() {
        return this.g;
    }

    @K0(zza = 1)
    public final S6 c() {
        return this.a;
    }

    @K0(zza = 5)
    public final C0416q9 d() {
        return this.e;
    }

    @K0(zza = 3)
    public final Boolean e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Z0)) {
            return false;
        }
        Z0 z0 = (Z0) obj;
        return C0818l.a(this.a, z0.a) && C0818l.a(null, null) && C0818l.a(this.c, z0.c) && C0818l.a(null, null) && C0818l.a(this.e, z0.e) && C0818l.a(this.f, z0.f) && C0818l.a(this.g, z0.g);
    }

    public final int hashCode() {
        return C0818l.b(this.a, null, this.c, null, this.e, this.f, this.g);
    }
}
