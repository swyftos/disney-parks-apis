package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class zzbm extends zzb implements zzbn {
    public zzbm() {
        super("com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzb
    protected final boolean G(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            d();
            parcel2.writeNoException();
        } else if (i10 == 2) {
            f();
            parcel2.writeNoException();
        } else if (i10 == 3) {
            IObjectWrapper iObjectWrapperS = IObjectWrapper.Stub.S(parcel.readStrongBinder());
            Z z10 = (Z) W.a(parcel, Z.CREATOR);
            W.b(parcel);
            List listU2 = U2(iObjectWrapperS, z10);
            parcel2.writeNoException();
            parcel2.writeTypedList(listU2);
        } else if (i10 == 4) {
            IObjectWrapper iObjectWrapperS2 = IObjectWrapper.Stub.S(parcel.readStrongBinder());
            Z z11 = (Z) W.a(parcel, Z.CREATOR);
            C c10 = (C) W.a(parcel, C.CREATOR);
            W.b(parcel);
            List listW0 = W0(iObjectWrapperS2, z11, c10);
            parcel2.writeNoException();
            parcel2.writeTypedList(listW0);
        } else {
            if (i10 != 5) {
                return false;
            }
            E e10 = (E) W.a(parcel, E.CREATOR);
            W.b(parcel);
            U0(e10);
            parcel2.writeNoException();
        }
        return true;
    }
}
