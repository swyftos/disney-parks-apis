package com.disney.messaging.mobile.android.lib.webService.guest;

import com.disney.messaging.mobile.android.lib.model.guest.impl.GuestImpl;
import com.google.gson.JsonObject;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface GuestWebService {
    @POST("guests/{externalId}/profiles/{profileId}/memberships?createList=false&forceUpdate=false&returnUpdatedGuest=true")
    Call<Void> bulkSubscribeDeliveryProfileToLists(@Path("externalId") String str, @Path("profileId") String str2, @Header("If-Match") String str3, @Body JsonObject jsonObject);

    @POST("guests")
    Call<Void> createGuest(@Body GuestImpl guestImpl);

    @POST("guests/{externalId}/profiles/{profileId}/memberships/{listId}/disable")
    Call<Void> disableGuestProfileMembershipList(@Path("externalId") String str, @Path("profileId") String str2, @Path("listId") String str3, @Header("If-Match") String str4);

    @POST("guests/{externalId}/profiles/{profileId}/memberships/{listId}/enable")
    Call<Void> enableGuestProfileMembershipList(@Path("externalId") String str, @Path("profileId") String str2, @Path("listId") String str3, @Header("If-Match") String str4);

    @GET("guests/{externalId}")
    Call<GuestImpl> getGuest(@Path("externalId") String str, @Header("If-None-Match") String str2);

    @DELETE("guests/{externalId}/profiles/{profileId}/memberships/{membershipId}")
    Call<Void> unsubscribeFromList(@Path("externalId") String str, @Path("profileId") String str2, @Path("membershipId") String str3, @Header("If-Match") String str4);
}
