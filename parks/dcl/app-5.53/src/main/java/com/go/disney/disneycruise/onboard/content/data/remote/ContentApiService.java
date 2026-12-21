package com.go.disney.disneycruise.onboard.content.data.remote;

import com.go.disney.disneycruise.onboard.content.data.model.ContentTmp;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseContent;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;
import retrofit2.http.Url;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public interface ContentApiService {
    public static final String QUERY_PARAM_IMG_ROOT = "imgRoot";

    @GET
    Call<ContentTmp> getContentTmp(@Url String path, @Query(QUERY_PARAM_IMG_ROOT) String imgRoot);

    @GET
    Call<FutureCruiseContent> getFutureCruiseContent(@Url String path, @Header("Authorization") String token);
}
