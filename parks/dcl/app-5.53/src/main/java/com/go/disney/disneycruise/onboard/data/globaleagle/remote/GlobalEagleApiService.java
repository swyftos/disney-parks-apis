package com.go.disney.disneycruise.onboard.data.globaleagle.remote;

import com.go.disney.disneycruise.onboard.data.globaleagle.model.GlobalEagleAccessToken;
import com.go.disney.disneycruise.onboard.data.globaleagle.model.GlobalEagleRegisterMacAddressBody;
import com.go.disney.disneycruise.onboard.data.globaleagle.model.GlobalEagleRequestTokenBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public interface GlobalEagleApiService {
    @POST
    Call<Void> registerMacAddress(@Url String path, @Header("Authorization") String authorization, @Body GlobalEagleRegisterMacAddressBody body);

    @POST
    Call<GlobalEagleAccessToken> requestAccessToken(@Url String path, @Body GlobalEagleRequestTokenBody body);

    @GET
    Call<Void> retrieveMacAddress(@Url String path);
}
