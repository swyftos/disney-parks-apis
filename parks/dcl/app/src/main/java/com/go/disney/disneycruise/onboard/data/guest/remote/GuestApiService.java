package com.go.disney.disneycruise.onboard.data.guest.remote;

import com.couchbase.lite.internal.replicator.AbstractCBLWebSocket;
import com.go.disney.disneycruise.model.AuthenticationInfo;
import com.go.disney.disneycruise.onboard.data.guest.model.GcmTokenRequestBody;
import com.go.disney.disneycruise.onboard.data.guest.model.GuestChatInfo;
import com.go.disney.disneycruise.onboard.data.guest.model.ManagePermissionPinRequestBody;
import com.go.disney.disneycruise.onboard.data.guest.model.UpdateGuestRequestBody;
import com.go.disney.disneycruise.onboard.model.MinorStateroomGuestPin;
import com.go.disney.disneycruise.onboard.model.ReservationInfo;
import com.squareup.okhttp.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes5.dex */
public interface GuestApiService {
    @POST
    Call<AuthenticationInfo> authenticate(@Url String path, @Body ReservationInfo reservationInfo);

    @POST
    Call<MinorStateroomGuestPin> deactivatePin(@Url String path, @Body ManagePermissionPinRequestBody requestBody);

    @DELETE
    Call<ResponseBody> logout(@Url String path, @Header(AbstractCBLWebSocket.HEADER_AUTH) String authorization);

    @GET
    Call<GuestChatInfo> lookupGuest(@Url String path, @Header(AbstractCBLWebSocket.HEADER_AUTH) String authorization);

    @POST
    Call<MinorStateroomGuestPin> requestPin(@Url String path, @Body ManagePermissionPinRequestBody requestBody);

    @PUT
    Call<ResponseBody> sendGcmToken(@Url String path, @Header(AbstractCBLWebSocket.HEADER_AUTH) String authorization, @Body GcmTokenRequestBody requestBody);

    @POST
    Call<Void> updateGuest(@Url String path, @Header(AbstractCBLWebSocket.HEADER_AUTH) String authorization, @Body UpdateGuestRequestBody requestBody);
}
