package com.google.android.gms.internal.identity;

import P4.j;
import P4.m;
import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.location.LocationRequest;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class zzu extends zza implements zzv {
    zzu(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService");
    }

    @Override // com.google.android.gms.internal.identity.zzv
    public final void D0(K k10, IStatusCallback iStatusCallback) throws RemoteException {
        Parcel parcelG = G();
        C2628i.b(parcelG, k10);
        C2628i.c(parcelG, iStatusCallback);
        S(98, parcelG);
    }

    @Override // com.google.android.gms.internal.identity.zzv
    public final void K1(j jVar, PendingIntent pendingIntent, IStatusCallback iStatusCallback) throws RemoteException {
        Parcel parcelG = G();
        C2628i.b(parcelG, jVar);
        C2628i.b(parcelG, pendingIntent);
        C2628i.c(parcelG, iStatusCallback);
        S(97, parcelG);
    }

    @Override // com.google.android.gms.internal.identity.zzv
    public final void K3(G g10) throws RemoteException {
        Parcel parcelG = G();
        C2628i.b(parcelG, g10);
        S(59, parcelG);
    }

    @Override // com.google.android.gms.internal.identity.zzv
    public final void V3(j jVar, PendingIntent pendingIntent, zzt zztVar) throws RemoteException {
        Parcel parcelG = G();
        C2628i.b(parcelG, jVar);
        C2628i.b(parcelG, pendingIntent);
        C2628i.c(parcelG, zztVar);
        S(57, parcelG);
    }

    @Override // com.google.android.gms.internal.identity.zzv
    public final void Y1(C c10, IStatusCallback iStatusCallback) throws RemoteException {
        Parcel parcelG = G();
        C2628i.b(parcelG, c10);
        C2628i.c(parcelG, iStatusCallback);
        S(89, parcelG);
    }

    @Override // com.google.android.gms.internal.identity.zzv
    public final void f0(K k10, zzt zztVar) throws RemoteException {
        Parcel parcelG = G();
        C2628i.b(parcelG, k10);
        C2628i.c(parcelG, zztVar);
        S(74, parcelG);
    }

    @Override // com.google.android.gms.internal.identity.zzv
    public final void f1(m mVar, zzab zzabVar, String str) throws RemoteException {
        Parcel parcelG = G();
        C2628i.b(parcelG, mVar);
        C2628i.c(parcelG, zzabVar);
        parcelG.writeString(null);
        S(63, parcelG);
    }

    @Override // com.google.android.gms.internal.identity.zzv
    public final void u1(C c10, LocationRequest locationRequest, IStatusCallback iStatusCallback) throws RemoteException {
        Parcel parcelG = G();
        C2628i.b(parcelG, c10);
        C2628i.b(parcelG, locationRequest);
        C2628i.c(parcelG, iStatusCallback);
        S(88, parcelG);
    }
}
