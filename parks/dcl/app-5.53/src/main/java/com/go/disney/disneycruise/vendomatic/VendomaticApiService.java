package com.go.disney.disneycruise.vendomatic;

import com.go.disney.disneycruise.vendomatic.model.VendomaticApiClientResponseBody;
import com.go.disney.disneycruise.vendomatic.model.VendomaticAuthToken;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public interface VendomaticApiService {
    @FormUrlEncoded
    @POST("/token")
    Call<VendomaticAuthToken> getAuthToken(@Field("grant_type") String str, @Field("assertion_type") String str2, @Field("client_id") String str3);

    @GET("/lists-service/configurations/{template-id}/{config-id}")
    Call<VendomaticApiClientResponseBody> getConfiguration(@Path("template-id") String str, @Path("config-id") String str2, @Header("Authorization") String str3);
}
