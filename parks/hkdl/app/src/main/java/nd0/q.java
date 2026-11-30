package nd0;

import android.content.Context;
import android.media.Image;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_vision_barcode.zzah;
import com.google.android.gms.internal.mlkit_vision_barcode.zzaj;
import com.google.android.gms.internal.mlkit_vision_barcode.zzal;
import com.google.android.gms.internal.mlkit_vision_barcode.zzan;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrb;
import com.google.android.gms.internal.mlkit_vision_barcode.zzu;
import com.google.android.gms.internal.mlkit_vision_barcode.zzwp;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@Instrumented
final class q implements m {
    private boolean a;
    private final Context b;
    private final zzah c;
    private final zzwp d;
    private zzaj e;

    q(Context context, kd0.b bVar, zzwp zzwpVar) {
        zzah zzahVar = new zzah();
        this.c = zzahVar;
        this.b = context;
        zzahVar.zza = bVar.a();
        this.d = zzwpVar;
    }

    @Override // nd0.m
    public final List a(qd0.a aVar) throws fd0.a {
        zzu[] zzuVarArrZzf;
        if (this.e == null) {
            zzc();
        }
        zzaj zzajVar = this.e;
        if (zzajVar == null) {
            throw new fd0.a("Error initializing the legacy barcode scanner.", 14);
        }
        zzaj zzajVar2 = (zzaj) Preconditions.checkNotNull(zzajVar);
        zzan zzanVar = new zzan(aVar.j(), aVar.f(), 0, 0L, rd0.b.a(aVar.i()));
        try {
            int iE = aVar.e();
            if (iE == -1) {
                zzuVarArrZzf = zzajVar2.zzf(ObjectWrapper.wrap(aVar.b()), zzanVar);
            } else if (iE == 17) {
                zzuVarArrZzf = zzajVar2.zze(ObjectWrapper.wrap(aVar.c()), zzanVar);
            } else if (iE == 35) {
                Image.Plane[] planeArr = (Image.Plane[]) Preconditions.checkNotNull(aVar.h());
                zzanVar.zza = planeArr[0].getRowStride();
                zzuVarArrZzf = zzajVar2.zze(ObjectWrapper.wrap(planeArr[0].getBuffer()), zzanVar);
            } else {
                if (iE != 842094169) {
                    throw new fd0.a("Unsupported image format: " + aVar.e(), 3);
                }
                zzuVarArrZzf = zzajVar2.zze(ObjectWrapper.wrap(rd0.c.c().b(aVar, false)), zzanVar);
            }
            ArrayList arrayList = new ArrayList();
            for (zzu zzuVar : zzuVarArrZzf) {
                arrayList.add(new ld0.a(new p(zzuVar), aVar.d()));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new fd0.a("Failed to detect with legacy barcode detector", 13, e);
        }
    }

    @Override // nd0.m
    public final void zzb() {
        zzaj zzajVar = this.e;
        if (zzajVar != null) {
            try {
                zzajVar.zzd();
            } catch (RemoteException e) {
                LogInstrumentation.e("LegacyBarcodeScanner", "Failed to release legacy barcode detector.", e);
            }
            this.e = null;
        }
    }

    @Override // nd0.m
    public final boolean zzc() throws fd0.a {
        if (this.e != null) {
            return false;
        }
        try {
            zzaj zzajVarZzd = zzal.zza(DynamiteModule.load(this.b, DynamiteModule.PREFER_REMOTE, "com.google.android.gms.vision.dynamite").instantiate("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator")).zzd(ObjectWrapper.wrap(this.b), this.c);
            this.e = zzajVarZzd;
            if (zzajVarZzd == null && !this.a) {
                LogInstrumentation.d("LegacyBarcodeScanner", "Request optional module download.");
                com.google.mlkit.common.sdkinternal.m.c(this.b, "barcode");
                this.a = true;
                b.e(this.d, zzrb.zzB);
                throw new fd0.a("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            b.e(this.d, zzrb.zza);
            return false;
        } catch (DynamiteModule.LoadingException e) {
            throw new fd0.a("Failed to load deprecated vision dynamite module.", 13, e);
        } catch (RemoteException e2) {
            throw new fd0.a("Failed to create legacy barcode detector.", 13, e2);
        }
    }
}
