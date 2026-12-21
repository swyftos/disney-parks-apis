package L4;

import com.google.android.gms.common.internal.C2607l;

/* JADX INFO: renamed from: L4.q9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1314q9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC1161d0 f6460a;

    /* synthetic */ C1314q9(C1292o9 c1292o9, C1303p9 c1303p9) {
        this.f6460a = c1292o9.f6441a;
    }

    @K0(zza = 1)
    public final AbstractC1161d0 a() {
        return this.f6460a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1314q9) {
            return C2607l.a(this.f6460a, ((C1314q9) obj).f6460a);
        }
        return false;
    }

    public final int hashCode() {
        return C2607l.b(this.f6460a);
    }
}
