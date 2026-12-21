package com.go.disney.disneycruise.onboard.remote.xcontrol;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.remote.xcontrol.models.XControlRegisterDeviceRequest;
import com.go.disney.disneycruise.onboard.remote.xcontrol.models.XControlRegisterDeviceResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* JADX INFO: compiled from: XControlRegisterApiService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\tH§@¢\u0006\u0002\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/onboard/remote/xcontrol/XControlRegisterApiService;", "", "registerDevice", "Lretrofit2/Response;", "Lcom/go/disney/disneycruise/onboard/remote/xcontrol/models/XControlRegisterDeviceResponse;", "path", "", "authorization", "request", "Lcom/go/disney/disneycruise/onboard/remote/xcontrol/models/XControlRegisterDeviceRequest;", "(Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/onboard/remote/xcontrol/models/XControlRegisterDeviceRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface XControlRegisterApiService {
    @POST
    Object registerDevice(@Url String str, @Header("Authorization") String str2, @Body XControlRegisterDeviceRequest xControlRegisterDeviceRequest, Continuation<? super Response<XControlRegisterDeviceResponse>> continuation);
}
