package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.base.zab;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class zad extends zab implements zae {
    public zad() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // com.google.android.gms.internal.base.zab
    protected final boolean r4(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        switch (i10) {
            case 3:
                G4.a.b(parcel);
                break;
            case 4:
                G4.a.b(parcel);
                break;
            case 5:
            default:
                return false;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                G4.a.b(parcel);
                break;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                G4.a.b(parcel);
                break;
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                d dVar = (d) G4.a.a(parcel, d.CREATOR);
                G4.a.b(parcel);
                A0(dVar);
                break;
            case 9:
                G4.a.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
