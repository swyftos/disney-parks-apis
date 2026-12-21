package jp.tokyodisneyresort.portalapp.domain.apis;

import A7.SbpAttractionSelectionTimeRequest;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionSelectionTimeResponse;
import p144kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: compiled from: StandbyPassAttractionService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/StandbyPassAttractionService;", "", "LA7/a0;", "sbpAttractionSelectionTimeRequest", "Lretrofit2/Call;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SbpAttractionSelectionTimeResponse;", "requestStandbyPassAttractionSelection", "(LA7/a0;)Lretrofit2/Call;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface StandbyPassAttractionService {
    @POST("rest/v1/sbp/attraction/selections")
    Call<SbpAttractionSelectionTimeResponse> requestStandbyPassAttractionSelection(@Body SbpAttractionSelectionTimeRequest sbpAttractionSelectionTimeRequest);
}
