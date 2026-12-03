package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.a1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C1051a1 extends Z0 implements J1 {
    protected C1051a1(AbstractC1056b1 abstractC1056b1) {
        super(abstractC1056b1);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.Z0
    protected final void s() {
        super.s();
        if (((AbstractC1056b1) this.b).zzb != U0.d()) {
            AbstractC1056b1 abstractC1056b1 = (AbstractC1056b1) this.b;
            abstractC1056b1.zzb = abstractC1056b1.zzb.clone();
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.Z0
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final AbstractC1056b1 k() {
        if (!((AbstractC1056b1) this.b).F()) {
            return (AbstractC1056b1) this.b;
        }
        ((AbstractC1056b1) this.b).zzb.g();
        return (AbstractC1056b1) super.k();
    }
}
