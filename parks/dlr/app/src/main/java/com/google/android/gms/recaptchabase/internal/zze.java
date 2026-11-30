package com.google.android.gms.recaptchabase.internal;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.recaptchabase.ExecuteResult;
import com.google.android.gms.recaptchabase.InitResult;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public interface zze extends IInterface {
    void zzb(Status status, ExecuteResult executeResult) throws RemoteException;

    void zzc(Status status, InitResult initResult) throws RemoteException;
}
