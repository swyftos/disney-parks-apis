package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.a1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C2840a1 extends Z0 implements J1 {
    protected C2840a1(AbstractC2845b1 abstractC2845b1) {
        super(abstractC2845b1);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.Z0
    protected final void s() {
        super.s();
        if (((AbstractC2845b1) this.f27920b).zzb != U0.d()) {
            AbstractC2845b1 abstractC2845b1 = (AbstractC2845b1) this.f27920b;
            abstractC2845b1.zzb = abstractC2845b1.zzb.clone();
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.Z0
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final AbstractC2845b1 k() {
        if (!((AbstractC2845b1) this.f27920b).F()) {
            return (AbstractC2845b1) this.f27920b;
        }
        ((AbstractC2845b1) this.f27920b).zzb.g();
        return (AbstractC2845b1) super.k();
    }
}
