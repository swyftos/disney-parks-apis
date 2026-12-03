package com.google.android.gms.internal.mlkit_vision_barcode;

import M4.C0329j;
import M4.C0447t8;
import M4.J;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class zzaj extends zza implements IInterface {
    zzaj(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
    }

    public final void d() throws RemoteException {
        V(3, G());
    }

    public final C0447t8[] r4(IObjectWrapper iObjectWrapper, C0329j c0329j) throws RemoteException {
        Parcel parcelG = G();
        J.b(parcelG, iObjectWrapper);
        J.a(parcelG, c0329j);
        Parcel parcelS = S(1, parcelG);
        C0447t8[] c0447t8Arr = (C0447t8[]) parcelS.createTypedArray(C0447t8.CREATOR);
        parcelS.recycle();
        return c0447t8Arr;
    }

    public final C0447t8[] s4(IObjectWrapper iObjectWrapper, C0329j c0329j) throws RemoteException {
        Parcel parcelG = G();
        J.b(parcelG, iObjectWrapper);
        J.a(parcelG, c0329j);
        Parcel parcelS = S(2, parcelG);
        C0447t8[] c0447t8Arr = (C0447t8[]) parcelS.createTypedArray(C0447t8.CREATOR);
        parcelS.recycle();
        return c0447t8Arr;
    }
}
