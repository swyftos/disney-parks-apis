package com.google.android.gms.internal.location;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.location.ActivityRecognition;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
abstract class zzv extends BaseImplementation.ApiMethodImpl {
    public zzv(GoogleApiClient googleApiClient) {
        super(ActivityRecognition.API, googleApiClient);
    }

    public final /* bridge */ /* synthetic */ Result createFailedResult(Status status) {
        return status;
    }

    @KeepForSdk
    public final /* bridge */ /* synthetic */ void setResult(Object obj) {
        super/*com.google.android.gms.common.api.internal.BasePendingResult*/.setResult((Result) obj);
    }
}
