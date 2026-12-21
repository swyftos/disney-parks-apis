package com.google.android.gms.internal.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class zzs extends zzb implements zzt {
    public zzs() {
        super("com.google.android.gms.location.internal.IGeofencerCallbacks");
    }

    @Override // com.google.android.gms.internal.identity.zzb
    protected final boolean G(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            int i12 = parcel.readInt();
            String[] strArrCreateStringArray = parcel.createStringArray();
            C2628i.d(parcel);
            q4(i12, strArrCreateStringArray);
        } else if (i10 == 2) {
            int i13 = parcel.readInt();
            String[] strArrCreateStringArray2 = parcel.createStringArray();
            C2628i.d(parcel);
            o0(i13, strArrCreateStringArray2);
        } else {
            if (i10 != 3) {
                return false;
            }
            int i14 = parcel.readInt();
            PendingIntent pendingIntent = (PendingIntent) C2628i.a(parcel, PendingIntent.CREATOR);
            C2628i.d(parcel);
            W1(i14, pendingIntent);
        }
        return true;
    }
}
