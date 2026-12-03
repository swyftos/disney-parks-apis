package com.google.android.gms.internal.mlkit_vision_barcode;

import M4.C0307h;
import M4.J;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class zzak extends zza implements zzam {
    zzak(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzam
    public final zzaj L2(IObjectWrapper iObjectWrapper, C0307h c0307h) throws RemoteException {
        zzaj zzajVar;
        Parcel parcelG = G();
        J.b(parcelG, iObjectWrapper);
        J.a(parcelG, c0307h);
        Parcel parcelS = S(1, parcelG);
        IBinder strongBinder = parcelS.readStrongBinder();
        if (strongBinder == null) {
            zzajVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
            zzajVar = iInterfaceQueryLocalInterface instanceof zzaj ? (zzaj) iInterfaceQueryLocalInterface : new zzaj(strongBinder);
        }
        parcelS.recycle();
        return zzajVar;
    }
}
