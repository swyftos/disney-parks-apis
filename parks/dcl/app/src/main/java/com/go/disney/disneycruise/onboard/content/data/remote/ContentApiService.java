package com.go.disney.disneycruise.onboard.content.data.remote;

import com.couchbase.lite.internal.replicator.AbstractCBLWebSocket;
import com.go.disney.disneycruise.onboard.content.data.model.ContentTmp;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseContent;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes5.dex */
public interface ContentApiService {
    public static final String QUERY_PARAM_IMG_ROOT = "imgRoot";

    @GET
    Call<ContentTmp> getContentTmp(@Url String path, @Query(QUERY_PARAM_IMG_ROOT) String imgRoot);

    @GET
    Call<FutureCruiseContent> getFutureCruiseContent(@Url String path, @Header(AbstractCBLWebSocket.HEADER_AUTH) String token);
}
