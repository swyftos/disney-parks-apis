package com.google.android.gms.recaptchabase.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.recaptchabase.ExecuteRequest;
import com.google.android.gms.recaptchabase.InitRequest;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzf extends zza implements IInterface {
    zzf(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzc(zze zzeVar, ExecuteRequest executeRequest) throws RemoteException {
        Parcel parcelZza = zza();
        zzc.zzd(parcelZza, zzeVar);
        zzc.zzc(parcelZza, executeRequest);
        zzb(2, parcelZza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzd(zze zzeVar, InitRequest initRequest) throws RemoteException {
        Parcel parcelZza = zza();
        zzc.zzd(parcelZza, zzeVar);
        zzc.zzc(parcelZza, initRequest);
        zzb(1, parcelZza);
    }
}
