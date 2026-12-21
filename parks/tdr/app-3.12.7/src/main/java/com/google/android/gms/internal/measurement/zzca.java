package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class zzca extends zzbm implements zzcc {
    zzca(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void beginAdUnitExposure(String str, long j10) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeString(str);
        parcelG.writeLong(j10);
        V(23, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeString(str);
        parcelG.writeString(str2);
        O.e(parcelG, bundle);
        V(9, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void endAdUnitExposure(String str, long j10) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeString(str);
        parcelG.writeLong(j10);
        V(24, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void generateEventId(zzcf zzcfVar) throws RemoteException {
        Parcel parcelG = G();
        O.f(parcelG, zzcfVar);
        V(22, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void getCachedAppInstanceId(zzcf zzcfVar) throws RemoteException {
        Parcel parcelG = G();
        O.f(parcelG, zzcfVar);
        V(19, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void getConditionalUserProperties(String str, String str2, zzcf zzcfVar) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeString(str);
        parcelG.writeString(str2);
        O.f(parcelG, zzcfVar);
        V(10, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void getCurrentScreenClass(zzcf zzcfVar) throws RemoteException {
        Parcel parcelG = G();
        O.f(parcelG, zzcfVar);
        V(17, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void getCurrentScreenName(zzcf zzcfVar) throws RemoteException {
        Parcel parcelG = G();
        O.f(parcelG, zzcfVar);
        V(16, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void getGmpAppId(zzcf zzcfVar) throws RemoteException {
        Parcel parcelG = G();
        O.f(parcelG, zzcfVar);
        V(21, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void getMaxUserProperties(String str, zzcf zzcfVar) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeString(str);
        O.f(parcelG, zzcfVar);
        V(6, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void getUserProperties(String str, String str2, boolean z10, zzcf zzcfVar) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeString(str);
        parcelG.writeString(str2);
        O.d(parcelG, z10);
        O.f(parcelG, zzcfVar);
        V(5, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void initialize(IObjectWrapper iObjectWrapper, Y y10, long j10) throws RemoteException {
        Parcel parcelG = G();
        O.f(parcelG, iObjectWrapper);
        O.e(parcelG, y10);
        parcelG.writeLong(j10);
        V(1, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void logEvent(String str, String str2, Bundle bundle, boolean z10, boolean z11, long j10) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeString(str);
        parcelG.writeString(str2);
        O.e(parcelG, bundle);
        O.d(parcelG, z10);
        O.d(parcelG, z11);
        parcelG.writeLong(j10);
        V(2, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void logHealthData(int i10, String str, IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeInt(5);
        parcelG.writeString(str);
        O.f(parcelG, iObjectWrapper);
        O.f(parcelG, iObjectWrapper2);
        O.f(parcelG, iObjectWrapper3);
        V(33, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void onActivityCreated(IObjectWrapper iObjectWrapper, Bundle bundle, long j10) throws RemoteException {
        Parcel parcelG = G();
        O.f(parcelG, iObjectWrapper);
        O.e(parcelG, bundle);
        parcelG.writeLong(j10);
        V(27, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void onActivityDestroyed(IObjectWrapper iObjectWrapper, long j10) throws RemoteException {
        Parcel parcelG = G();
        O.f(parcelG, iObjectWrapper);
        parcelG.writeLong(j10);
        V(28, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void onActivityPaused(IObjectWrapper iObjectWrapper, long j10) throws RemoteException {
        Parcel parcelG = G();
        O.f(parcelG, iObjectWrapper);
        parcelG.writeLong(j10);
        V(29, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void onActivityResumed(IObjectWrapper iObjectWrapper, long j10) throws RemoteException {
        Parcel parcelG = G();
        O.f(parcelG, iObjectWrapper);
        parcelG.writeLong(j10);
        V(30, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void onActivitySaveInstanceState(IObjectWrapper iObjectWrapper, zzcf zzcfVar, long j10) throws RemoteException {
        Parcel parcelG = G();
        O.f(parcelG, iObjectWrapper);
        O.f(parcelG, zzcfVar);
        parcelG.writeLong(j10);
        V(31, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void onActivityStarted(IObjectWrapper iObjectWrapper, long j10) throws RemoteException {
        Parcel parcelG = G();
        O.f(parcelG, iObjectWrapper);
        parcelG.writeLong(j10);
        V(25, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void onActivityStopped(IObjectWrapper iObjectWrapper, long j10) throws RemoteException {
        Parcel parcelG = G();
        O.f(parcelG, iObjectWrapper);
        parcelG.writeLong(j10);
        V(26, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void registerOnMeasurementEventListener(zzci zzciVar) throws RemoteException {
        Parcel parcelG = G();
        O.f(parcelG, zzciVar);
        V(35, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setConditionalUserProperty(Bundle bundle, long j10) throws RemoteException {
        Parcel parcelG = G();
        O.e(parcelG, bundle);
        parcelG.writeLong(j10);
        V(8, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setCurrentScreen(IObjectWrapper iObjectWrapper, String str, String str2, long j10) throws RemoteException {
        Parcel parcelG = G();
        O.f(parcelG, iObjectWrapper);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        parcelG.writeLong(j10);
        V(15, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setDataCollectionEnabled(boolean z10) throws RemoteException {
        Parcel parcelG = G();
        O.d(parcelG, z10);
        V(39, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setUserId(String str, long j10) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeString(str);
        parcelG.writeLong(j10);
        V(7, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setUserProperty(String str, String str2, IObjectWrapper iObjectWrapper, boolean z10, long j10) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeString(str);
        parcelG.writeString(str2);
        O.f(parcelG, iObjectWrapper);
        O.d(parcelG, z10);
        parcelG.writeLong(j10);
        V(4, parcelG);
    }
}
