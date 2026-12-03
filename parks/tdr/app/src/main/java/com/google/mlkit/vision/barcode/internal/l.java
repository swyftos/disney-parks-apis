package com.google.mlkit.vision.barcode.internal;

import H6.m;
import M4.C0307h;
import M4.C0329j;
import M4.C0447t8;
import M4.H9;
import M4.S6;
import android.content.Context;
import android.media.Image;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_vision_barcode.zzaj;
import com.google.android.gms.internal.mlkit_vision_barcode.zzal;
import com.google.mlkit.common.MlKitException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class l implements j {
    private boolean a;
    private final Context b;
    private final C0307h c;
    private final H9 d;
    private zzaj e;

    l(Context context, J6.b bVar, H9 h9) {
        C0307h c0307h = new C0307h();
        this.c = c0307h;
        this.b = context;
        c0307h.a = bVar.a();
        this.d = h9;
    }

    @Override // com.google.mlkit.vision.barcode.internal.j
    public final List a(N6.a aVar) throws MlKitException {
        C0447t8[] c0447t8ArrS4;
        if (this.e == null) {
            c();
        }
        zzaj zzajVar = this.e;
        if (zzajVar == null) {
            throw new MlKitException("Error initializing the legacy barcode scanner.", 14);
        }
        zzaj zzajVar2 = (zzaj) C0819m.l(zzajVar);
        C0329j c0329j = new C0329j(aVar.j(), aVar.f(), 0, 0L, O6.b.a(aVar.i()));
        try {
            int iE = aVar.e();
            if (iE == -1) {
                c0447t8ArrS4 = zzajVar2.s4(ObjectWrapper.r4(aVar.b()), c0329j);
            } else if (iE == 17) {
                c0447t8ArrS4 = zzajVar2.r4(ObjectWrapper.r4(aVar.c()), c0329j);
            } else if (iE == 35) {
                Image.Plane[] planeArr = (Image.Plane[]) C0819m.l(aVar.h());
                c0329j.a = planeArr[0].getRowStride();
                c0447t8ArrS4 = zzajVar2.r4(ObjectWrapper.r4(planeArr[0].getBuffer()), c0329j);
            } else {
                if (iE != 842094169) {
                    throw new MlKitException("Unsupported image format: " + aVar.e(), 3);
                }
                c0447t8ArrS4 = zzajVar2.r4(ObjectWrapper.r4(O6.c.d().c(aVar, false)), c0329j);
            }
            ArrayList arrayList = new ArrayList();
            for (C0447t8 c0447t8 : c0447t8ArrS4) {
                arrayList.add(new K6.a(new M6.c(c0447t8), aVar.d()));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new MlKitException("Failed to detect with legacy barcode detector", 13, e);
        }
    }

    @Override // com.google.mlkit.vision.barcode.internal.j
    public final boolean c() throws MlKitException {
        if (this.e != null) {
            return false;
        }
        try {
            zzaj zzajVarL2 = zzal.G(DynamiteModule.e(this.b, DynamiteModule.b, "com.google.android.gms.vision.dynamite").d("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator")).L2(ObjectWrapper.r4(this.b), this.c);
            this.e = zzajVarL2;
            if (zzajVarL2 == null && !this.a) {
                Log.d("LegacyBarcodeScanner", "Request optional module download.");
                m.c(this.b, "barcode");
                this.a = true;
                b.e(this.d, S6.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new MlKitException("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            b.e(this.d, S6.NO_ERROR);
            return false;
        } catch (RemoteException e) {
            throw new MlKitException("Failed to create legacy barcode detector.", 13, e);
        } catch (DynamiteModule.LoadingException e2) {
            throw new MlKitException("Failed to load deprecated vision dynamite module.", 13, e2);
        }
    }

    @Override // com.google.mlkit.vision.barcode.internal.j
    public final void zzb() {
        zzaj zzajVar = this.e;
        if (zzajVar != null) {
            try {
                zzajVar.d();
            } catch (RemoteException e) {
                Log.e("LegacyBarcodeScanner", "Failed to release legacy barcode detector.", e);
            }
            this.e = null;
        }
    }
}
