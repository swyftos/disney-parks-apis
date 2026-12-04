package M4;

import com.google.android.gms.common.internal.C0818l;

/* JADX INFO: renamed from: M4.q9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0416q9 {
    private final AbstractC0263d0 a;

    /* synthetic */ C0416q9(C0394o9 c0394o9, C0405p9 c0405p9) {
        this.a = c0394o9.a;
    }

    @K0(zza = 1)
    public final AbstractC0263d0 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0416q9) {
            return C0818l.a(this.a, ((C0416q9) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return C0818l.b(this.a);
    }
}
