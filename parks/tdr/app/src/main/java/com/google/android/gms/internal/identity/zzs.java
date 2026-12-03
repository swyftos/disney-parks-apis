package com.google.android.gms.internal.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class zzs extends zzb implements zzt {
    public zzs() {
        super("com.google.android.gms.location.internal.IGeofencerCallbacks");
    }

    @Override // com.google.android.gms.internal.identity.zzb
    protected final boolean G(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            int i3 = parcel.readInt();
            String[] strArrCreateStringArray = parcel.createStringArray();
            C0839i.d(parcel);
            q4(i3, strArrCreateStringArray);
        } else if (i == 2) {
            int i4 = parcel.readInt();
            String[] strArrCreateStringArray2 = parcel.createStringArray();
            C0839i.d(parcel);
            o0(i4, strArrCreateStringArray2);
        } else {
            if (i != 3) {
                return false;
            }
            int i9 = parcel.readInt();
            PendingIntent pendingIntent = (PendingIntent) C0839i.a(parcel, PendingIntent.CREATOR);
            C0839i.d(parcel);
            W1(i9, pendingIntent);
        }
        return true;
    }
}
