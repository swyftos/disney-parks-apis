package com.google.android.gms.internal.identity;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.location.LocationSettingsResult;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
abstract class zzcy extends BaseImplementation.ApiMethodImpl {
    public zzcy(GoogleApiClient googleApiClient) {
        super(zzbi.zzb, googleApiClient);
    }

    public final /* synthetic */ Result createFailedResult(Status status) {
        return new LocationSettingsResult(status, null);
    }

    @KeepForSdk
    public final /* bridge */ /* synthetic */ void setResult(Object obj) {
        super/*com.google.android.gms.common.api.internal.BasePendingResult*/.setResult((Result) obj);
    }
}
