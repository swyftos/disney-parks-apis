package jp.tokyodisneyresort.portalapp.domain.apis;

import D7.FastPassUpdateReasonRequest;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassUpdateReasonResponse;
import kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

/* JADX INFO: compiled from: CtokenFastPassService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenFastPassService;", "", "Lretrofit2/Call;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;", "requestEntitlements", "()Lretrofit2/Call;", "LD7/h;", "fastPassUpdateReasonRequest", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassUpdateReasonResponse;", "updateReason", "(LD7/h;)Lretrofit2/Call;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CtokenFastPassService {
    @GET("rest/v6/fastpass/entitlements")
    Call<FastPassEntitlementResponseV6> requestEntitlements();

    @POST("/rest/v1/fastpass/update-reason")
    Call<FastPassUpdateReasonResponse> updateReason(@Body FastPassUpdateReasonRequest fastPassUpdateReasonRequest);
}
