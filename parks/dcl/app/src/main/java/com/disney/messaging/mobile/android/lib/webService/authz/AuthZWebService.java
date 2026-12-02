package com.disney.messaging.mobile.android.lib.webService.authz;

import com.couchbase.lite.internal.core.C4Replicator;
import com.disney.messaging.mobile.android.lib.model.Token;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public interface AuthZWebService {
    @FormUrlEncoded
    @POST(C4Replicator.REPLICATOR_AUTH_TOKEN)
    Call<Token> getNewToken(@Field("grant_type") String str, @Field("scope") String str2, @Field("client_id") String str3, @Field("client_secret") String str4);
}
