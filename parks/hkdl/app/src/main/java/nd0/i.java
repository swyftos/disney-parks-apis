package nd0;

import android.content.Context;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.internal.mlkit_vision_barcode.zzwp;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxa;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class i extends com.google.mlkit.common.sdkinternal.e {
    private final com.google.mlkit.common.sdkinternal.i a;

    public i(com.google.mlkit.common.sdkinternal.i iVar) {
        this.a = iVar;
    }

    @Override // com.google.mlkit.common.sdkinternal.e
    protected final /* bridge */ /* synthetic */ Object create(Object obj) {
        kd0.b bVar = (kd0.b) obj;
        Context contextB = this.a.b();
        zzwp zzwpVarZzb = zzxa.zzb(b.d());
        return new l(this.a, bVar, (o.b(contextB) || GoogleApiAvailabilityLight.getInstance().getApkVersion(contextB) >= 204500000) ? new o(contextB, bVar, zzwpVarZzb) : new q(contextB, bVar, zzwpVarZzb), zzwpVarZzb);
    }
}
