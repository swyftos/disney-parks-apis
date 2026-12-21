package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class zzcg extends zzbm implements zzci {
    zzcg(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.zzci
    public final int d() throws RemoteException {
        Parcel parcelS = S(2, G());
        int i10 = parcelS.readInt();
        parcelS.recycle();
        return i10;
    }

    @Override // com.google.android.gms.internal.measurement.zzci
    public final void d0(String str, String str2, Bundle bundle, long j10) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeString(str);
        parcelG.writeString(str2);
        O.e(parcelG, bundle);
        parcelG.writeLong(j10);
        V(1, parcelG);
    }
}
