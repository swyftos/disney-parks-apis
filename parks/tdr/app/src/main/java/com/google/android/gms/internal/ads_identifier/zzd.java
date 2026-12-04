package com.google.android.gms.internal.ads_identifier;

import G4.a;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-identifier@@17.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class zzd extends zza implements zzf {
    zzd(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // com.google.android.gms.internal.ads_identifier.zzf
    public final String c() throws RemoteException {
        Parcel parcelS = S(1, G());
        String string = parcelS.readString();
        parcelS.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads_identifier.zzf
    public final boolean y0(boolean z) throws RemoteException {
        Parcel parcelG = G();
        a.a(parcelG, true);
        Parcel parcelS = S(2, parcelG);
        boolean zB = a.b(parcelS);
        parcelS.recycle();
        return zB;
    }
}
