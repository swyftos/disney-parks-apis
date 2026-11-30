package com.google.android.gms.internal.auth;

import android.os.RemoteException;
import com.google.android.gms.auth.account.WorkAccountApi;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzae extends BaseImplementation.ApiMethodImpl<WorkAccountApi.AddAccountResult, zzam> {
    final /* synthetic */ String zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzae(zzal zzalVar, Api api, GoogleApiClient googleApiClient, String str) {
        super(api, googleApiClient);
        this.zza = str;
    }

    protected final /* bridge */ /* synthetic */ Result createFailedResult(Status status) {
        return new zzai(status, null);
    }

    protected final /* bridge */ /* synthetic */ void doExecute(Api.AnyClient anyClient) throws RemoteException {
        ((zzam) anyClient).getService().zzd(new zzad(this), this.zza);
    }

    @KeepForSdk
    public final /* bridge */ /* synthetic */ void setResult(Object obj) {
        super/*com.google.android.gms.common.api.internal.BasePendingResult*/.setResult((Result) obj);
    }
}
