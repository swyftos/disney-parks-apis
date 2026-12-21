package com.google.android.gms.internal.maps;

import J4.a;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.n;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class zzak extends zza implements zzam {
    zzak(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.ITileProviderDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzam
    public final n y1(int i10, int i11, int i12) throws RemoteException {
        Parcel parcelS = S();
        parcelS.writeInt(i10);
        parcelS.writeInt(i11);
        parcelS.writeInt(i12);
        Parcel parcelG = G(1, parcelS);
        n nVar = (n) a.a(parcelG, n.CREATOR);
        parcelG.recycle();
        return nVar;
    }
}
