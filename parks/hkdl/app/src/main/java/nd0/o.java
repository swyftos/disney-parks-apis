package nd0;

import android.content.Context;
import android.media.Image;
import android.os.RemoteException;
import android.os.SystemClock;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_vision_barcode.zzcs;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrb;
import com.google.android.gms.internal.mlkit_vision_barcode.zzwp;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyb;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyd;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyl;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyn;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyo;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyu;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@Instrumented
final class o implements m {
    private static final zzcs h = zzcs.zzh("com.google.android.gms.vision.barcode", "com.google.android.gms.tflite_dynamite");
    private boolean a;
    private boolean b;
    private boolean c;
    private final Context d;
    private final kd0.b e;
    private final zzwp f;
    private zzyl g;

    o(Context context, kd0.b bVar, zzwp zzwpVar) {
        this.d = context;
        this.e = bVar;
        this.f = zzwpVar;
    }

    static boolean b(Context context) {
        return DynamiteModule.getLocalVersion(context, "com.google.mlkit.dynamite.barcode") > 0;
    }

    @Override // nd0.m
    public final List a(qd0.a aVar) throws fd0.a {
        if (this.g == null) {
            zzc();
        }
        zzyl zzylVar = (zzyl) Preconditions.checkNotNull(this.g);
        if (!this.a) {
            try {
                zzylVar.zze();
                this.a = true;
            } catch (RemoteException e) {
                throw new fd0.a("Failed to init barcode scanner.", 13, e);
            }
        }
        int iJ = aVar.j();
        if (aVar.e() == 35) {
            iJ = ((Image.Plane[]) Preconditions.checkNotNull(aVar.h()))[0].getRowStride();
        }
        try {
            List listZzd = zzylVar.zzd(rd0.d.b().a(aVar), new zzyu(aVar.e(), iJ, aVar.f(), rd0.b.a(aVar.i()), SystemClock.elapsedRealtime()));
            ArrayList arrayList = new ArrayList();
            Iterator it = listZzd.iterator();
            while (it.hasNext()) {
                arrayList.add(new ld0.a(new n((zzyb) it.next()), aVar.d()));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new fd0.a("Failed to run barcode scanner.", 13, e2);
        }
    }

    final zzyl c(DynamiteModule.VersionPolicy versionPolicy, String str, String str2) throws RemoteException, DynamiteModule.LoadingException {
        boolean z;
        zzyo zzyoVarZza = zzyn.zza(DynamiteModule.load(this.d, versionPolicy, str).instantiate(str2));
        kd0.b bVar = this.e;
        IObjectWrapper iObjectWrapperWrap = ObjectWrapper.wrap(this.d);
        int iA = bVar.a();
        if (bVar.d()) {
            z = true;
        } else {
            this.e.b();
            z = false;
        }
        return zzyoVarZza.zzd(iObjectWrapperWrap, new zzyd(iA, z));
    }

    @Override // nd0.m
    public final void zzb() {
        zzyl zzylVar = this.g;
        if (zzylVar != null) {
            try {
                zzylVar.zzf();
            } catch (RemoteException e) {
                LogInstrumentation.e("DecoupledBarcodeScanner", "Failed to release barcode scanner.", e);
            }
            this.g = null;
            this.a = false;
        }
    }

    @Override // nd0.m
    public final boolean zzc() throws fd0.a {
        if (this.g != null) {
            return this.b;
        }
        if (b(this.d)) {
            this.b = true;
            try {
                this.g = c(DynamiteModule.PREFER_LOCAL, "com.google.mlkit.dynamite.barcode", "com.google.mlkit.vision.barcode.bundled.internal.ThickBarcodeScannerCreator");
            } catch (RemoteException e) {
                throw new fd0.a("Failed to create thick barcode scanner.", 13, e);
            } catch (DynamiteModule.LoadingException e2) {
                throw new fd0.a("Failed to load the bundled barcode module.", 13, e2);
            }
        } else {
            this.b = false;
            if (!com.google.mlkit.common.sdkinternal.m.a(this.d, h)) {
                if (!this.c) {
                    com.google.mlkit.common.sdkinternal.m.d(this.d, zzcs.zzh("barcode", "tflite_dynamite"));
                    this.c = true;
                }
                b.e(this.f, zzrb.zzB);
                throw new fd0.a("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            try {
                this.g = c(DynamiteModule.PREFER_REMOTE, "com.google.android.gms.vision.barcode", "com.google.android.gms.vision.barcode.mlkit.BarcodeScannerCreator");
            } catch (DynamiteModule.LoadingException | RemoteException e3) {
                b.e(this.f, zzrb.zzC);
                throw new fd0.a("Failed to create thin barcode scanner.", 13, e3);
            }
        }
        b.e(this.f, zzrb.zza);
        return this.b;
    }
}
