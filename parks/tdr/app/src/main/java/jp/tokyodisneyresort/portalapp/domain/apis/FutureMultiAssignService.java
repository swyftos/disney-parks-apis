package jp.tokyodisneyresort.portalapp.domain.apis;

import D7.FutureMultiAssignRequest;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FutureMultiAssignResponse;
import kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* JADX INFO: compiled from: FutureMultiAssignService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/FutureMultiAssignService;", "", "", "ticketNo", "Lretrofit2/Call;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;", "requestFutureMultiAssignInformation", "(Ljava/lang/String;)Lretrofit2/Call;", "LD7/i;", "futureMultiAssignRegisterRequest", "requestFutureMultiAssignRegister", "(Ljava/lang/String;LD7/i;)Lretrofit2/Call;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface FutureMultiAssignService {
    @GET("rest/v2/future-multi/assign/{ticketNo}")
    Call<FutureMultiAssignResponse> requestFutureMultiAssignInformation(@Path("ticketNo") String ticketNo);

    @POST("rest/v2/future-multi/assign/{ticketNo}")
    Call<FutureMultiAssignResponse> requestFutureMultiAssignRegister(@Path("ticketNo") String ticketNo, @Body FutureMultiAssignRequest futureMultiAssignRegisterRequest);
}
