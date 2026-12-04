package com.google.android.gms.internal.mlkit_vision_barcode;

import M4.J;
import M4.oa;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class zzym extends zza implements zzyo {
    zzym(IBinder iBinder) {
        super(iBinder, "com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzyo
    public final zzyl d1(IObjectWrapper iObjectWrapper, oa oaVar) throws RemoteException {
        zzyl zzylVar;
        Parcel parcelG = G();
        J.b(parcelG, iObjectWrapper);
        J.a(parcelG, oaVar);
        Parcel parcelS = S(1, parcelG);
        IBinder strongBinder = parcelS.readStrongBinder();
        if (strongBinder == null) {
            zzylVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
            zzylVar = iInterfaceQueryLocalInterface instanceof zzyl ? (zzyl) iInterfaceQueryLocalInterface : new zzyl(strongBinder);
        }
        parcelS.recycle();
        return zzylVar;
    }
}
