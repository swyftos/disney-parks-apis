package com.go.disney.disneycruise.onboard.legacyfolio.data.remote;

import com.couchbase.lite.internal.replicator.AbstractCBLWebSocket;
import com.go.disney.disneycruise.onboard.legacyfolio.data.model.Folio;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes5.dex */
public interface FolioApiService {
    @GET
    Call<Folio> getFolio(@Url String path, @Header(AbstractCBLWebSocket.HEADER_AUTH) String authorization, @Header("Force-Cache") boolean forceCache);
}
