package com.google.android.gms.location;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.identity.C0839i;
import com.google.android.gms.internal.identity.zzb;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class zzv extends zzb implements zzw {
    public zzv() {
        super("com.google.android.gms.location.ILocationCallback");
    }

    public static zzw S(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
        return iInterfaceQueryLocalInterface instanceof zzw ? (zzw) iInterfaceQueryLocalInterface : new zzu(iBinder);
    }

    @Override // com.google.android.gms.internal.identity.zzb
    protected final boolean G(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            LocationResult locationResult = (LocationResult) C0839i.a(parcel, LocationResult.CREATOR);
            C0839i.d(parcel);
            J2(locationResult);
        } else if (i == 2) {
            LocationAvailability locationAvailability = (LocationAvailability) C0839i.a(parcel, LocationAvailability.CREATOR);
            C0839i.d(parcel);
            L0(locationAvailability);
        } else {
            if (i != 3) {
                return false;
            }
            f();
        }
        return true;
    }
}
