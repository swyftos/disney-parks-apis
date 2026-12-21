package com.go.disney.disneycruise.onboard.pin.data.remote;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.remote.RestUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Callback;

/* JADX INFO: compiled from: PinApiClient.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/onboard/pin/data/remote/PinApiClient;", "", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "pinApiService", "Lcom/go/disney/disneycruise/onboard/pin/data/remote/PinApiService;", "<init>", "(Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;Lcom/go/disney/disneycruise/cache/GuestData;Lcom/go/disney/disneycruise/onboard/pin/data/remote/PinApiService;)V", "getPinStatus", "", "callback", "Lretrofit2/Callback;", "Lokhttp3/ResponseBody;", "dcl-onboard-pin_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class PinApiClient {
    private final GuestData guestData;
    private final PinApiService pinApiService;
    private final RemoteConfig remoteConfig;

    public PinApiClient(RemoteConfig remoteConfig, GuestData guestData, PinApiService pinApiService) {
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(pinApiService, "pinApiService");
        this.remoteConfig = remoteConfig;
        this.guestData = guestData;
        this.pinApiService = pinApiService;
    }

    public final void getPinStatus(Callback<ResponseBody> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strReplaceGuestIdPlaceholderWithActualId = RestUtils.replaceGuestIdPlaceholderWithActualId(this.remoteConfig.getFutureCruiseCreatePinEndpointPath(), String.valueOf(this.guestData.getGuestId()));
        if (strReplaceGuestIdPlaceholderWithActualId == null) {
            strReplaceGuestIdPlaceholderWithActualId = "";
        }
        PinApiService pinApiService = this.pinApiService;
        String authorizationHeaderValue = RestUtils.getAuthorizationHeaderValue(this.guestData.getToken());
        Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
        pinApiService.getPinStatus(strReplaceGuestIdPlaceholderWithActualId, authorizationHeaderValue).enqueue(callback);
    }
}
