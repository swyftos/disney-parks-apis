package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class zzbm extends zzb implements zzbn {
    public zzbm() {
        super("com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzb
    protected final boolean G(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            d();
            parcel2.writeNoException();
        } else if (i == 2) {
            f();
            parcel2.writeNoException();
        } else if (i == 3) {
            IObjectWrapper iObjectWrapperS = IObjectWrapper.Stub.S(parcel.readStrongBinder());
            Z z = (Z) W.a(parcel, Z.CREATOR);
            W.b(parcel);
            List listT2 = T2(iObjectWrapperS, z);
            parcel2.writeNoException();
            parcel2.writeTypedList(listT2);
        } else if (i == 4) {
            IObjectWrapper iObjectWrapperS2 = IObjectWrapper.Stub.S(parcel.readStrongBinder());
            Z z2 = (Z) W.a(parcel, Z.CREATOR);
            C c = (C) W.a(parcel, C.CREATOR);
            W.b(parcel);
            List listX0 = X0(iObjectWrapperS2, z2, c);
            parcel2.writeNoException();
            parcel2.writeTypedList(listX0);
        } else {
            if (i != 5) {
                return false;
            }
            E e = (E) W.a(parcel, E.CREATOR);
            W.b(parcel);
            V0(e);
            parcel2.writeNoException();
        }
        return true;
    }
}
