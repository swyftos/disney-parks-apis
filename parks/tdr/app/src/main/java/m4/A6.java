package M4;

import com.google.android.gms.common.internal.C0818l;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class A6 {
    private final EnumC0500y6 a;
    private final Integer b;
    private final Integer c = null;
    private final Boolean d = null;

    /* synthetic */ A6(C0489x6 c0489x6, C0511z6 c0511z6) {
        this.a = c0489x6.a;
        this.b = c0489x6.b;
    }

    @K0(zza = 1)
    public final EnumC0500y6 a() {
        return this.a;
    }

    @K0(zza = 2)
    public final Integer b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof A6)) {
            return false;
        }
        A6 a9 = (A6) obj;
        return C0818l.a(this.a, a9.a) && C0818l.a(this.b, a9.b) && C0818l.a(null, null) && C0818l.a(null, null);
    }

    public final int hashCode() {
        return C0818l.b(this.a, this.b, null, null);
    }
}
