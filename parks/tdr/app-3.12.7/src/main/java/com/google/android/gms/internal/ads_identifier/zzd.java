package com.google.android.gms.internal.ads_identifier;

import F4.a;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-identifier@@17.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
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
    public final boolean y0(boolean z10) throws RemoteException {
        Parcel parcelG = G();
        a.a(parcelG, true);
        Parcel parcelS = S(2, parcelG);
        boolean zB = a.b(parcelS);
        parcelS.recycle();
        return zB;
    }
}
