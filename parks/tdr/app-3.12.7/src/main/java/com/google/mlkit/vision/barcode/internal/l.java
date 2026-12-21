package com.google.mlkit.vision.barcode.internal;

import D6.m;
import L4.C1205h;
import L4.C1227j;
import L4.C1345t8;
import L4.H9;
import L4.S6;
import android.content.Context;
import android.media.Image;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_vision_barcode.zzaj;
import com.google.android.gms.internal.mlkit_vision_barcode.zzal;
import com.google.mlkit.common.MlKitException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class l implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f32326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f32327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C1205h f32328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final H9 f32329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private zzaj f32330e;

    l(Context context, F6.b bVar, H9 h10) {
        C1205h c1205h = new C1205h();
        this.f32328c = c1205h;
        this.f32327b = context;
        c1205h.f6322a = bVar.a();
        this.f32329d = h10;
    }

    @Override // com.google.mlkit.vision.barcode.internal.j
    public final List a(J6.a aVar) throws MlKitException {
        C1345t8[] c1345t8ArrS4;
        if (this.f32330e == null) {
            c();
        }
        zzaj zzajVar = this.f32330e;
        if (zzajVar == null) {
            throw new MlKitException("Error initializing the legacy barcode scanner.", 14);
        }
        zzaj zzajVar2 = (zzaj) C2608m.l(zzajVar);
        C1227j c1227j = new C1227j(aVar.j(), aVar.f(), 0, 0L, K6.b.a(aVar.i()));
        try {
            int iE = aVar.e();
            if (iE == -1) {
                c1345t8ArrS4 = zzajVar2.s4(ObjectWrapper.r4(aVar.b()), c1227j);
            } else if (iE == 17) {
                c1345t8ArrS4 = zzajVar2.r4(ObjectWrapper.r4(aVar.c()), c1227j);
            } else if (iE == 35) {
                Image.Plane[] planeArr = (Image.Plane[]) C2608m.l(aVar.h());
                c1227j.f6342a = planeArr[0].getRowStride();
                c1345t8ArrS4 = zzajVar2.r4(ObjectWrapper.r4(planeArr[0].getBuffer()), c1227j);
            } else {
                if (iE != 842094169) {
                    throw new MlKitException("Unsupported image format: " + aVar.e(), 3);
                }
                c1345t8ArrS4 = zzajVar2.r4(ObjectWrapper.r4(K6.c.d().c(aVar, false)), c1227j);
            }
            ArrayList arrayList = new ArrayList();
            for (C1345t8 c1345t8 : c1345t8ArrS4) {
                arrayList.add(new G6.a(new I6.c(c1345t8), aVar.d()));
            }
            return arrayList;
        } catch (RemoteException e10) {
            throw new MlKitException("Failed to detect with legacy barcode detector", 13, e10);
        }
    }

    @Override // com.google.mlkit.vision.barcode.internal.j
    public final boolean c() throws MlKitException {
        if (this.f32330e != null) {
            return false;
        }
        try {
            zzaj zzajVarE0 = zzal.G(DynamiteModule.e(this.f32327b, DynamiteModule.f26854b, "com.google.android.gms.vision.dynamite").d("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator")).e0(ObjectWrapper.r4(this.f32327b), this.f32328c);
            this.f32330e = zzajVarE0;
            if (zzajVarE0 == null && !this.f32326a) {
                Log.d("LegacyBarcodeScanner", "Request optional module download.");
                m.c(this.f32327b, "barcode");
                this.f32326a = true;
                b.e(this.f32329d, S6.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new MlKitException("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            b.e(this.f32329d, S6.NO_ERROR);
            return false;
        } catch (RemoteException e10) {
            throw new MlKitException("Failed to create legacy barcode detector.", 13, e10);
        } catch (DynamiteModule.LoadingException e11) {
            throw new MlKitException("Failed to load deprecated vision dynamite module.", 13, e11);
        }
    }

    @Override // com.google.mlkit.vision.barcode.internal.j
    public final void zzb() {
        zzaj zzajVar = this.f32330e;
        if (zzajVar != null) {
            try {
                zzajVar.d();
            } catch (RemoteException e10) {
                Log.e("LegacyBarcodeScanner", "Failed to release legacy barcode detector.", e10);
            }
            this.f32330e = null;
        }
    }
}
