package com.google.android.gms.internal.identity;

import Q4.j;
import Q4.m;
import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.location.LocationRequest;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class zzu extends zza implements zzv {
    zzu(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService");
    }

    @Override // com.google.android.gms.internal.identity.zzv
    public final void D0(K k, IStatusCallback iStatusCallback) throws RemoteException {
        Parcel parcelG = G();
        C0839i.b(parcelG, k);
        C0839i.c(parcelG, iStatusCallback);
        S(98, parcelG);
    }

    @Override // com.google.android.gms.internal.identity.zzv
    public final void L3(G g) throws RemoteException {
        Parcel parcelG = G();
        C0839i.b(parcelG, g);
        S(59, parcelG);
    }

    @Override // com.google.android.gms.internal.identity.zzv
    public final void U3(m mVar, zzab zzabVar, String str) throws RemoteException {
        Parcel parcelG = G();
        C0839i.b(parcelG, mVar);
        C0839i.c(parcelG, zzabVar);
        parcelG.writeString(null);
        S(63, parcelG);
    }

    @Override // com.google.android.gms.internal.identity.zzv
    public final void Y1(C c, IStatusCallback iStatusCallback) throws RemoteException {
        Parcel parcelG = G();
        C0839i.b(parcelG, c);
        C0839i.c(parcelG, iStatusCallback);
        S(89, parcelG);
    }

    @Override // com.google.android.gms.internal.identity.zzv
    public final void b4(j jVar, PendingIntent pendingIntent, zzt zztVar) throws RemoteException {
        Parcel parcelG = G();
        C0839i.b(parcelG, jVar);
        C0839i.b(parcelG, pendingIntent);
        C0839i.c(parcelG, zztVar);
        S(57, parcelG);
    }

    @Override // com.google.android.gms.internal.identity.zzv
    public final void e0(K k, zzt zztVar) throws RemoteException {
        Parcel parcelG = G();
        C0839i.b(parcelG, k);
        C0839i.c(parcelG, zztVar);
        S(74, parcelG);
    }

    @Override // com.google.android.gms.internal.identity.zzv
    public final void q2(j jVar, PendingIntent pendingIntent, IStatusCallback iStatusCallback) throws RemoteException {
        Parcel parcelG = G();
        C0839i.b(parcelG, jVar);
        C0839i.b(parcelG, pendingIntent);
        C0839i.c(parcelG, iStatusCallback);
        S(97, parcelG);
    }

    @Override // com.google.android.gms.internal.identity.zzv
    public final void v1(C c, LocationRequest locationRequest, IStatusCallback iStatusCallback) throws RemoteException {
        Parcel parcelG = G();
        C0839i.b(parcelG, c);
        C0839i.b(parcelG, locationRequest);
        C0839i.c(parcelG, iStatusCallback);
        S(88, parcelG);
    }
}
