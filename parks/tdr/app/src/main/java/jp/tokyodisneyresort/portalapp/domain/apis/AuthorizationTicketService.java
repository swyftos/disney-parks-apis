package jp.tokyodisneyresort.portalapp.domain.apis;

import D7.OpenTicketOrderRequest;
import D7.RegisterTicketGroupRequestV3;
import G7.OpenTicketOrderResponse;
import kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

/* JADX INFO: compiled from: AuthorizationTicketService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationTicketService;", "", "LD7/W;", "registerTicketGroupRequestV3", "Lretrofit2/Call;", "Ljava/lang/Void;", "registerTicketGroup", "(LD7/W;)Lretrofit2/Call;", "LD7/t;", "openTicketOrderRequest", "LG7/o;", "requestOpenTicketsInventoryOrder", "(LD7/t;)Lretrofit2/Call;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface AuthorizationTicketService {
    @Headers({"Content-Type: application/json"})
    @POST("rest/v5/ticket-groups")
    Call<Void> registerTicketGroup(@Body RegisterTicketGroupRequestV3 registerTicketGroupRequestV3);

    @POST("rest/v1/open-tickets/order")
    Call<OpenTicketOrderResponse> requestOpenTicketsInventoryOrder(@Body OpenTicketOrderRequest openTicketOrderRequest);
}
