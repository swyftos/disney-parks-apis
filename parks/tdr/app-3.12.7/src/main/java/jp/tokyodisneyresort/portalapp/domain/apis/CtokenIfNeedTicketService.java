package jp.tokyodisneyresort.portalapp.domain.apis;

import A7.GetTicketInfoRequest;
import A7.TicketScanRequest;
import D7.GetTicketInfoResponseV7;
import D7.TicketScanResponseV3;
import L7.EnumC1431b;
import p144kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: compiled from: CtokenIfNeedTicketService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenIfNeedTicketService;", "", "LA7/j;", "ticketInfoForm", "Lretrofit2/Call;", "LD7/g;", "requestTickets", "(LA7/j;)Lretrofit2/Call;", "LL7/b;", "scene", "LA7/g0;", "ticketScanRequest", "LD7/L;", "decodeQRCode", "(LL7/b;LA7/g0;)Lretrofit2/Call;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CtokenIfNeedTicketService {
    @Headers({"Content-Type: application/json"})
    @POST("rest/v3/tickets/scan")
    Call<TicketScanResponseV3> decodeQRCode(@Query("scene") EnumC1431b scene, @Body TicketScanRequest ticketScanRequest);

    @POST("rest/v7/tickets")
    Call<GetTicketInfoResponseV7> requestTickets(@Body GetTicketInfoRequest ticketInfoForm);
}
