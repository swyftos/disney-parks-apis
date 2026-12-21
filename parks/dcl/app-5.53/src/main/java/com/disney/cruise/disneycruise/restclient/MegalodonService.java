package com.disney.cruise.disneycruise.restclient;

import com.couchbase.lite.internal.replicator.AbstractCBLWebSocket;
import com.disney.cruise.disneycruise.model.BookingOrderBody;
import com.disney.cruise.disneycruise.model.Content;
import com.disney.cruise.disneycruise.model.FavoritesBody;
import com.disney.cruise.disneycruise.model.MyPlans;
import com.disney.cruise.disneycruise.model.PositionInLine;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseContent;
import com.google.gson.JsonObject;
import com.squareup.okhttp.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Query;
import retrofit2.http.Url;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface MegalodonService {
    @PUT
    Call<PositionInLine> addToVacationPlanningDeskQueue(@Url String path, @Header(AbstractCBLWebSocket.HEADER_AUTH) String authorization);

    @POST
    Call<JsonObject> createBookingOrder(@Url String path, @Header(AbstractCBLWebSocket.HEADER_AUTH) String authorization, @Body BookingOrderBody bookingOrder);

    @GET
    Call<Content> getContent(@Url String path, @Query("imgRoot") String imgRoot);

    @GET
    Call<FutureCruiseContent> getFutureCruiseContent(@Url String path, @Header(AbstractCBLWebSocket.HEADER_AUTH) String token);

    @GET
    Call<PositionInLine> getGuestPositionInLine(@Url String path, @Header(AbstractCBLWebSocket.HEADER_AUTH) String authorization);

    @GET
    Call<MyPlans> getMyPlans(@Url String path, @Header(AbstractCBLWebSocket.HEADER_AUTH) String token);

    @PUT
    Call<Content> putContent(@Url String path, @Header(AbstractCBLWebSocket.HEADER_AUTH) String token, @Header("x-imgRoot") String imgRoot, @Header("If-None-Match") String eTag, @Body FavoritesBody body);

    @DELETE
    Call<ResponseBody> removeFromQueue(@Url String path, @Header(AbstractCBLWebSocket.HEADER_AUTH) String authorization);
}
