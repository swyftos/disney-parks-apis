package com.google.android.gms.internal.maps;

import K4.a;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.n;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class zzak extends zza implements zzam {
    zzak(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.ITileProviderDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzam
    public final n z1(int i, int i2, int i3) throws RemoteException {
        Parcel parcelS = S();
        parcelS.writeInt(i);
        parcelS.writeInt(i2);
        parcelS.writeInt(i3);
        Parcel parcelG = G(1, parcelS);
        n nVar = (n) a.a(parcelG, n.CREATOR);
        parcelG.recycle();
        return nVar;
    }
}
