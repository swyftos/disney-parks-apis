package com.go.disney.disneycruise.chat.feature.guestmessaging.data.remote;

import com.couchbase.lite.internal.replicator.AbstractCBLWebSocket;
import com.go.disney.disneycruise.chat.feature.guestmessaging.data.model.PromoPreferenceOption;
import java.util.Map;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.PUT;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes5.dex */
public interface PreferenceCenterApiService {
    @GET
    Call<Map<String, PromoPreferenceOption>> getPromoPreferenceOptions(@Url String path, @Header(AbstractCBLWebSocket.HEADER_AUTH) String authorization);

    @PUT
    Call<Void> updatePromoPreferenceOptions(@Url String path, @Header(AbstractCBLWebSocket.HEADER_AUTH) String authorization, @Body Map<String, PromoPreferenceOption> preferenceOptionMap);
}
