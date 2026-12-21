package com.go.disney.disneycruise.onboard.pin.data.remote;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Callback;

/* JADX INFO: compiled from: PinRemoteDataSource.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/onboard/pin/data/remote/PinRemoteDataSource;", "", "pinApiClient", "Lcom/go/disney/disneycruise/onboard/pin/data/remote/PinApiClient;", "<init>", "(Lcom/go/disney/disneycruise/onboard/pin/data/remote/PinApiClient;)V", "getPinStatus", "", "callback", "Lretrofit2/Callback;", "Lokhttp3/ResponseBody;", "dcl-onboard-pin_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class PinRemoteDataSource {
    private final PinApiClient pinApiClient;

    public PinRemoteDataSource(PinApiClient pinApiClient) {
        Intrinsics.checkNotNullParameter(pinApiClient, "pinApiClient");
        this.pinApiClient = pinApiClient;
    }

    public final void getPinStatus(Callback<ResponseBody> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.pinApiClient.getPinStatus(callback);
    }
}
