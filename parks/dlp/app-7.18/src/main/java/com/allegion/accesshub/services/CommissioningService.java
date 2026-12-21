package com.allegion.accesshub.services;

import com.allegion.accesshub.models.CommissionRequest;
import com.allegion.accesshub.models.CommissionResponse;
import com.allegion.accesshub.models.DecommissionRequest;
import com.allegion.accesshub.models.DecommissionResponse;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.HTTP;
import retrofit2.http.Headers;
import retrofit2.http.POST;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\tH'¨\u0006\n"}, d2 = {"Lcom/allegion/accesshub/services/CommissioningService;", "", "commissionDevice", "Lretrofit2/Call;", "Lcom/allegion/accesshub/models/CommissionResponse;", "request", "Lcom/allegion/accesshub/models/CommissionRequest;", "decommissionDevice", "Lcom/allegion/accesshub/models/DecommissionResponse;", "Lcom/allegion/accesshub/models/DecommissionRequest;", "AccessHub_prodRelease"}, k = 1, mv = {1, 4, 3})
public interface CommissioningService {
    @Headers({"AlHeader:CONTENT_TYPE_JSON", "AlHeader:SUBSCRIPTION_KEY", "AlHeader:DEVICE_SIG", "AlHeader:AUTH"})
    @POST("app/api/CommissioningPayloads")
    @NotNull
    Call<CommissionResponse> commissionDevice(@Body @NotNull CommissionRequest request);

    @Headers({"AlHeader:CONTENT_TYPE_JSON", "AlHeader:SUBSCRIPTION_KEY", "AlHeader:DEVICE_SIG", "AlHeader:AUTH"})
    @NotNull
    @HTTP(hasBody = true, method = "DELETE", path = "app/api/CommissioningPayloads/Decommission")
    Call<DecommissionResponse> decommissionDevice(@Body @NotNull DecommissionRequest request);
}
