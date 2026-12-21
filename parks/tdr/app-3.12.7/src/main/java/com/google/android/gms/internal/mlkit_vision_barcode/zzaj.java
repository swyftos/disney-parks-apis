package com.google.android.gms.internal.mlkit_vision_barcode;

import L4.C1227j;
import L4.C1345t8;
import L4.J;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class zzaj extends zza implements IInterface {
    zzaj(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
    }

    public final void d() throws RemoteException {
        V(3, G());
    }

    public final C1345t8[] r4(IObjectWrapper iObjectWrapper, C1227j c1227j) throws RemoteException {
        Parcel parcelG = G();
        J.b(parcelG, iObjectWrapper);
        J.a(parcelG, c1227j);
        Parcel parcelS = S(1, parcelG);
        C1345t8[] c1345t8Arr = (C1345t8[]) parcelS.createTypedArray(C1345t8.CREATOR);
        parcelS.recycle();
        return c1345t8Arr;
    }

    public final C1345t8[] s4(IObjectWrapper iObjectWrapper, C1227j c1227j) throws RemoteException {
        Parcel parcelG = G();
        J.b(parcelG, iObjectWrapper);
        J.a(parcelG, c1227j);
        Parcel parcelS = S(2, parcelG);
        C1345t8[] c1345t8Arr = (C1345t8[]) parcelS.createTypedArray(C1345t8.CREATOR);
        parcelS.recycle();
        return c1345t8Arr;
    }
}
