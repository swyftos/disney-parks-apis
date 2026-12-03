package com.google.mlkit.vision.barcode.internal;

import H6.m;
import M4.AbstractC0263d0;
import M4.Ba;
import M4.H9;
import M4.S6;
import M4.ma;
import M4.oa;
import android.content.Context;
import android.media.Image;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyl;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyn;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyo;
import com.google.mlkit.common.MlKitException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class k implements j {
    private static final AbstractC0263d0 h = AbstractC0263d0.n("com.google.android.gms.vision.barcode", "com.google.android.gms.tflite_dynamite");
    private boolean a;
    private boolean b;
    private boolean c;
    private final Context d;
    private final J6.b e;
    private final H9 f;
    private zzyl g;

    k(Context context, J6.b bVar, H9 h9) {
        this.d = context;
        this.e = bVar;
        this.f = h9;
    }

    static boolean b(Context context) {
        return DynamiteModule.a(context, ModuleDescriptor.MODULE_ID) > 0;
    }

    @Override // com.google.mlkit.vision.barcode.internal.j
    public final List a(N6.a aVar) throws MlKitException {
        if (this.g == null) {
            c();
        }
        zzyl zzylVar = (zzyl) C0819m.l(this.g);
        if (!this.a) {
            try {
                zzylVar.e();
                this.a = true;
            } catch (RemoteException e) {
                throw new MlKitException("Failed to init barcode scanner.", 13, e);
            }
        }
        int iJ = aVar.j();
        if (aVar.e() == 35) {
            iJ = ((Image.Plane[]) C0819m.l(aVar.h()))[0].getRowStride();
        }
        try {
            List listR4 = zzylVar.r4(O6.d.b().a(aVar), new Ba(aVar.e(), iJ, aVar.f(), O6.b.a(aVar.i()), SystemClock.elapsedRealtime()));
            ArrayList arrayList = new ArrayList();
            Iterator it = listR4.iterator();
            while (it.hasNext()) {
                arrayList.add(new K6.a(new M6.b((ma) it.next()), aVar.d()));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new MlKitException("Failed to run barcode scanner.", 13, e2);
        }
    }

    @Override // com.google.mlkit.vision.barcode.internal.j
    public final boolean c() throws MlKitException {
        if (this.g != null) {
            return this.b;
        }
        if (b(this.d)) {
            this.b = true;
            try {
                this.g = d(DynamiteModule.c, ModuleDescriptor.MODULE_ID, "com.google.mlkit.vision.barcode.bundled.internal.ThickBarcodeScannerCreator");
            } catch (RemoteException e) {
                throw new MlKitException("Failed to create thick barcode scanner.", 13, e);
            } catch (DynamiteModule.LoadingException e2) {
                throw new MlKitException("Failed to load the bundled barcode module.", 13, e2);
            }
        } else {
            this.b = false;
            if (!m.a(this.d, h)) {
                if (!this.c) {
                    m.d(this.d, AbstractC0263d0.n("barcode", "tflite_dynamite"));
                    this.c = true;
                }
                b.e(this.f, S6.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new MlKitException("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            try {
                this.g = d(DynamiteModule.b, "com.google.android.gms.vision.barcode", "com.google.android.gms.vision.barcode.mlkit.BarcodeScannerCreator");
            } catch (RemoteException | DynamiteModule.LoadingException e3) {
                b.e(this.f, S6.OPTIONAL_MODULE_INIT_ERROR);
                throw new MlKitException("Failed to create thin barcode scanner.", 13, e3);
            }
        }
        b.e(this.f, S6.NO_ERROR);
        return this.b;
    }

    final zzyl d(DynamiteModule.a aVar, String str, String str2) throws RemoteException, DynamiteModule.LoadingException {
        boolean z;
        zzyo zzyoVarG = zzyn.G(DynamiteModule.e(this.d, aVar, str).d(str2));
        J6.b bVar = this.e;
        IObjectWrapper iObjectWrapperR4 = ObjectWrapper.r4(this.d);
        int iA = bVar.a();
        if (bVar.d()) {
            z = true;
        } else {
            this.e.b();
            z = false;
        }
        return zzyoVarG.d1(iObjectWrapperR4, new oa(iA, z));
    }

    @Override // com.google.mlkit.vision.barcode.internal.j
    public final void zzb() {
        zzyl zzylVar = this.g;
        if (zzylVar != null) {
            try {
                zzylVar.f();
            } catch (RemoteException e) {
                Log.e("DecoupledBarcodeScanner", "Failed to release barcode scanner.", e);
            }
            this.g = null;
            this.a = false;
        }
    }
}
