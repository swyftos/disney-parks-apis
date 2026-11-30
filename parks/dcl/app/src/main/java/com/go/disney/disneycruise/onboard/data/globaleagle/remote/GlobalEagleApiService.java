package com.go.disney.disneycruise.onboard.data.globaleagle.remote;

import com.couchbase.lite.internal.replicator.AbstractCBLWebSocket;
import com.go.disney.disneycruise.onboard.data.globaleagle.model.GlobalEagleAccessToken;
import com.go.disney.disneycruise.onboard.data.globaleagle.model.GlobalEagleRegisterMacAddressBody;
import com.go.disney.disneycruise.onboard.data.globaleagle.model.GlobalEagleRequestTokenBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes5.dex */
public interface GlobalEagleApiService {
    @POST
    Call<Void> registerMacAddress(@Url String path, @Header(AbstractCBLWebSocket.HEADER_AUTH) String authorization, @Body GlobalEagleRegisterMacAddressBody body);

    @POST
    Call<GlobalEagleAccessToken> requestAccessToken(@Url String path, @Body GlobalEagleRequestTokenBody body);

    @GET
    Call<Void> retrieveMacAddress(@Url String path);
}
