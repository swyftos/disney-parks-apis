package com.go.disney.disneycruise.vendomatic;

import com.couchbase.lite.internal.replicator.AbstractCBLWebSocket;
import com.go.disney.disneycruise.vendomatic.model.VendomaticApiClientResponseBody;
import com.go.disney.disneycruise.vendomatic.model.VendomaticAuthToken;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* JADX INFO: loaded from: classes5.dex */
public interface VendomaticApiService {
    @FormUrlEncoded
    @POST("/token")
    Call<VendomaticAuthToken> getAuthToken(@Field("grant_type") String str, @Field("assertion_type") String str2, @Field("client_id") String str3);

    @GET("/lists-service/configurations/{template-id}/{config-id}")
    Call<VendomaticApiClientResponseBody> getConfiguration(@Path("template-id") String str, @Path("config-id") String str2, @Header(AbstractCBLWebSocket.HEADER_AUTH) String str3);
}
