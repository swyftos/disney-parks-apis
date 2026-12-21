package com.google.mlkit.vision.barcode.internal;

import D6.m;
import L4.AbstractC1161d0;
import L4.Ba;
import L4.H9;
import L4.S6;
import L4.ma;
import L4.oa;
import android.content.Context;
import android.media.Image;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.internal.C2608m;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class k implements j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AbstractC1161d0 f32318h = AbstractC1161d0.n("com.google.android.gms.vision.barcode", "com.google.android.gms.tflite_dynamite");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f32319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f32320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f32321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f32322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final F6.b f32323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final H9 f32324f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private zzyl f32325g;

    k(Context context, F6.b bVar, H9 h10) {
        this.f32322d = context;
        this.f32323e = bVar;
        this.f32324f = h10;
    }

    static boolean b(Context context) {
        return DynamiteModule.a(context, ModuleDescriptor.MODULE_ID) > 0;
    }

    @Override // com.google.mlkit.vision.barcode.internal.j
    public final List a(J6.a aVar) throws MlKitException {
        if (this.f32325g == null) {
            c();
        }
        zzyl zzylVar = (zzyl) C2608m.l(this.f32325g);
        if (!this.f32319a) {
            try {
                zzylVar.e();
                this.f32319a = true;
            } catch (RemoteException e10) {
                throw new MlKitException("Failed to init barcode scanner.", 13, e10);
            }
        }
        int iJ = aVar.j();
        if (aVar.e() == 35) {
            iJ = ((Image.Plane[]) C2608m.l(aVar.h()))[0].getRowStride();
        }
        try {
            List listR4 = zzylVar.r4(K6.d.b().a(aVar), new Ba(aVar.e(), iJ, aVar.f(), K6.b.a(aVar.i()), SystemClock.elapsedRealtime()));
            ArrayList arrayList = new ArrayList();
            Iterator it = listR4.iterator();
            while (it.hasNext()) {
                arrayList.add(new G6.a(new I6.b((ma) it.next()), aVar.d()));
            }
            return arrayList;
        } catch (RemoteException e11) {
            throw new MlKitException("Failed to run barcode scanner.", 13, e11);
        }
    }

    @Override // com.google.mlkit.vision.barcode.internal.j
    public final boolean c() throws MlKitException {
        if (this.f32325g != null) {
            return this.f32320b;
        }
        if (b(this.f32322d)) {
            this.f32320b = true;
            try {
                this.f32325g = d(DynamiteModule.f26855c, ModuleDescriptor.MODULE_ID, "com.google.mlkit.vision.barcode.bundled.internal.ThickBarcodeScannerCreator");
            } catch (RemoteException e10) {
                throw new MlKitException("Failed to create thick barcode scanner.", 13, e10);
            } catch (DynamiteModule.LoadingException e11) {
                throw new MlKitException("Failed to load the bundled barcode module.", 13, e11);
            }
        } else {
            this.f32320b = false;
            if (!m.a(this.f32322d, f32318h)) {
                if (!this.f32321c) {
                    m.d(this.f32322d, AbstractC1161d0.n("barcode", "tflite_dynamite"));
                    this.f32321c = true;
                }
                b.e(this.f32324f, S6.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new MlKitException("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            try {
                this.f32325g = d(DynamiteModule.f26854b, "com.google.android.gms.vision.barcode", "com.google.android.gms.vision.barcode.mlkit.BarcodeScannerCreator");
            } catch (RemoteException | DynamiteModule.LoadingException e12) {
                b.e(this.f32324f, S6.OPTIONAL_MODULE_INIT_ERROR);
                throw new MlKitException("Failed to create thin barcode scanner.", 13, e12);
            }
        }
        b.e(this.f32324f, S6.NO_ERROR);
        return this.f32320b;
    }

    final zzyl d(DynamiteModule.a aVar, String str, String str2) throws RemoteException, DynamiteModule.LoadingException {
        boolean z10;
        zzyo zzyoVarG = zzyn.G(DynamiteModule.e(this.f32322d, aVar, str).d(str2));
        F6.b bVar = this.f32323e;
        IObjectWrapper iObjectWrapperR4 = ObjectWrapper.r4(this.f32322d);
        int iA = bVar.a();
        if (bVar.d()) {
            z10 = true;
        } else {
            this.f32323e.b();
            z10 = false;
        }
        return zzyoVarG.x3(iObjectWrapperR4, new oa(iA, z10));
    }

    @Override // com.google.mlkit.vision.barcode.internal.j
    public final void zzb() {
        zzyl zzylVar = this.f32325g;
        if (zzylVar != null) {
            try {
                zzylVar.f();
            } catch (RemoteException e10) {
                Log.e("DecoupledBarcodeScanner", "Failed to release barcode scanner.", e10);
            }
            this.f32325g = null;
            this.f32319a = false;
        }
    }
}
