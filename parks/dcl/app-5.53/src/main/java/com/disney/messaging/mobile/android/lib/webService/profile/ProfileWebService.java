package com.disney.messaging.mobile.android.lib.webService.profile;

import com.disney.messaging.mobile.android.lib.model.guest.DeliveryProfileImpl;
import com.google.gson.JsonObject;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface ProfileWebService {
    @POST("guests/{externalId}/profiles")
    Call<Void> addNewProfile(@Path("externalId") String str, @Header("If-Match") String str2, @Body DeliveryProfileImpl deliveryProfileImpl);

    @POST("guests/{externalId}/profiles/{profileId}/disable")
    Call<JsonObject> disableProfile(@Path("externalId") String str, @Path("profileId") String str2, @Header("If-Match") String str3);

    @POST("guests/{externalId}/profiles/{profileId}/enable")
    Call<Void> enableProfile(@Path("externalId") String str, @Path("profileId") String str2, @Header("If-Match") String str3);

    @POST("guests/{externalId}/profiles/{profileId}")
    Call<Void> updateProfile(@Path("externalId") String str, @Path("profileId") String str2, @Header("If-Match") String str3, @Body JsonObject jsonObject);

    @PUT("guests/{externalId}/profiles/{profileId}/location")
    Call<JsonObject> updateProfileLocation(@Path("externalId") String str, @Path("profileId") String str2, @Body JsonObject jsonObject);
}
