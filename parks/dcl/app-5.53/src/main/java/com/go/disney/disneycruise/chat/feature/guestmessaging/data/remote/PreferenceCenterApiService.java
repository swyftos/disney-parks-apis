package com.go.disney.disneycruise.chat.feature.guestmessaging.data.remote;

import com.go.disney.disneycruise.chat.feature.guestmessaging.data.model.PromoPreferenceOption;
import java.util.Map;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.PUT;
import retrofit2.http.Url;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public interface PreferenceCenterApiService {
    @GET
    Call<Map<String, PromoPreferenceOption>> getPromoPreferenceOptions(@Url String path, @Header("Authorization") String authorization);

    @PUT
    Call<Void> updatePromoPreferenceOptions(@Url String path, @Header("Authorization") String authorization, @Body Map<String, PromoPreferenceOption> preferenceOptionMap);
}
