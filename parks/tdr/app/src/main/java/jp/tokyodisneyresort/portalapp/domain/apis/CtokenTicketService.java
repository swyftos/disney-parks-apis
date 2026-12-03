package jp.tokyodisneyresort.portalapp.domain.apis;

import D7.EditTicketNameFormV3;
import D7.OpenTicketSearchRequest;
import D7.TicketInfoForm;
import D7.UpdateTicketGroupUseDateRequest;
import G7.C0170e;
import G7.OpenTicketSearchResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.GetEntryRequestOfferHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.TicketGroupResponseV3;
import kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: compiled from: CtokenTicketService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\b\b\u0001\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0010\u001a\u00020\u000fH'¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00022\b\b\u0001\u0010\u0014\u001a\u00020\u00132\b\b\u0001\u0010\u0015\u001a\u00020\u0006H'¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00022\b\b\u0001\u0010\u0014\u001a\u00020\u0013H'¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'¢\u0006\u0004\b\u001c\u0010\nJ\u001f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00022\b\b\u0001\u0010\u001e\u001a\u00020\u001dH'¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenTicketService;", "", "Lretrofit2/Call;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/TicketGroupResponseV3;", "requestTicketGroups", "()Lretrofit2/Call;", "", "encryptTicketNo", "Ljava/lang/Void;", "deleteTicketGroup", "(Ljava/lang/String;)Lretrofit2/Call;", "LD7/i0;", "tickets", "updateTicketGroupUseDate", "(LD7/i0;)Lretrofit2/Call;", "LD7/e;", "editTicketNameForm", "editTicketName", "(Ljava/lang/String;LD7/e;)Lretrofit2/Call;", "LD7/f0;", "ticketInfoForm", "stageId", "LG7/e;", "requestTicketEntryStatus", "(LD7/f0;Ljava/lang/String;)Lretrofit2/Call;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;", "requestTicketEntryHistories", "(LD7/f0;)Lretrofit2/Call;", "requestOpenTicketsChangeAbility", "LD7/u;", "openTicketSearchRequest", "LG7/p;", "requestOpenTicketsInventorySearch", "(LD7/u;)Lretrofit2/Call;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CtokenTicketService {
    @DELETE("rest/v2/ticket-groups/tickets/{encryptTicketNo}")
    Call<Void> deleteTicketGroup(@Path("encryptTicketNo") String encryptTicketNo);

    @Headers({"Content-Type: application/json"})
    @POST("rest/v3/tickets/{encryptTicketNo}/nickname")
    Call<Void> editTicketName(@Path("encryptTicketNo") String encryptTicketNo, @Body EditTicketNameFormV3 editTicketNameForm);

    @GET("rest/v1/open-tickets/changeability/{encryptTicketNo}")
    Call<Void> requestOpenTicketsChangeAbility(@Path("encryptTicketNo") String encryptTicketNo);

    @POST("rest/v1/open-tickets/inventory-search")
    Call<OpenTicketSearchResponse> requestOpenTicketsInventorySearch(@Body OpenTicketSearchRequest openTicketSearchRequest);

    @POST("rest/v4/entry-request/histories")
    Call<GetEntryRequestOfferHistoriesResponseV2> requestTicketEntryHistories(@Body TicketInfoForm ticketInfoForm);

    @POST("rest/v2/entry-request/ticket-statuses")
    Call<C0170e> requestTicketEntryStatus(@Body TicketInfoForm ticketInfoForm, @Query("stageId") String stageId);

    @GET("rest/v3/ticket-groups")
    Call<TicketGroupResponseV3> requestTicketGroups();

    @Headers({"Content-Type: application/json"})
    @PUT("rest/v1/ticket-groups/tickets/usedate")
    Call<Void> updateTicketGroupUseDate(@Body UpdateTicketGroupUseDateRequest tickets);
}
