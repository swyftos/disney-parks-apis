package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.base.zab;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class zad extends zab implements zae {
    public zad() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // com.google.android.gms.internal.base.zab
    protected final boolean r4(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 3:
                H4.a.b(parcel);
                break;
            case 4:
                H4.a.b(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                H4.a.b(parcel);
                break;
            case 7:
                H4.a.b(parcel);
                break;
            case 8:
                d dVar = (d) H4.a.a(parcel, d.CREATOR);
                H4.a.b(parcel);
                A0(dVar);
                break;
            case 9:
                H4.a.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
