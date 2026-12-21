package com.go.disney.disneycruise.onboard.remote.xcontrol;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.remote.xcontrol.models.XControlRegisterDeviceRequest;
import com.go.disney.disneycruise.onboard.remote.xcontrol.models.XControlRegisterDeviceResponse;
import com.go.disney.disneycruise.util.NetworkUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: compiled from: XControlRegisterApiClient.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/onboard/remote/xcontrol/XControlRegisterApiClient;", "", "service", "Lcom/go/disney/disneycruise/onboard/remote/xcontrol/XControlRegisterApiService;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "<init>", "(Lcom/go/disney/disneycruise/onboard/remote/xcontrol/XControlRegisterApiService;Lcom/go/disney/disneycruise/cache/GuestData;Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;)V", "registerDevice", "Lretrofit2/Response;", "Lcom/go/disney/disneycruise/onboard/remote/xcontrol/models/XControlRegisterDeviceResponse;", "request", "Lcom/go/disney/disneycruise/onboard/remote/xcontrol/models/XControlRegisterDeviceRequest;", "(Lcom/go/disney/disneycruise/onboard/remote/xcontrol/models/XControlRegisterDeviceRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class XControlRegisterApiClient {
    private final GuestData guestData;
    private final RemoteConfig remoteConfig;
    private final XControlRegisterApiService service;

    @Inject
    public XControlRegisterApiClient(XControlRegisterApiService xControlRegisterApiService, GuestData guestData, RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(xControlRegisterApiService, "service");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        this.service = xControlRegisterApiService;
        this.guestData = guestData;
        this.remoteConfig = remoteConfig;
    }

    public final Object registerDevice(XControlRegisterDeviceRequest xControlRegisterDeviceRequest, Continuation<? super Response<XControlRegisterDeviceResponse>> continuation) {
        String pathXControlRegisterDevice = this.remoteConfig.getPathXControlRegisterDevice();
        String authorizationHeaderValue = NetworkUtils.getAuthorizationHeaderValue(this.guestData.getToken());
        XControlRegisterApiService xControlRegisterApiService = this.service;
        Intrinsics.checkNotNull(pathXControlRegisterDevice);
        Intrinsics.checkNotNull(authorizationHeaderValue);
        return xControlRegisterApiService.registerDevice(pathXControlRegisterDevice, authorizationHeaderValue, xControlRegisterDeviceRequest, continuation);
    }
}
