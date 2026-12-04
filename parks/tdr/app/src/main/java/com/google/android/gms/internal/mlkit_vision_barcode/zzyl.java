package com.google.android.gms.internal.mlkit_vision_barcode;

import M4.Ba;
import M4.J;
import M4.ma;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class zzyl extends zza implements IInterface {
    zzyl(IBinder iBinder) {
        super(iBinder, "com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
    }

    public final void e() throws RemoteException {
        V(1, G());
    }

    public final void f() throws RemoteException {
        V(2, G());
    }

    public final List r4(IObjectWrapper iObjectWrapper, Ba ba) throws RemoteException {
        Parcel parcelG = G();
        J.b(parcelG, iObjectWrapper);
        J.a(parcelG, ba);
        Parcel parcelS = S(3, parcelG);
        ArrayList arrayListCreateTypedArrayList = parcelS.createTypedArrayList(ma.CREATOR);
        parcelS.recycle();
        return arrayListCreateTypedArrayList;
    }
}
