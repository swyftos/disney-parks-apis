package com.go.disney.disneycruise.onboard.data.config.remote;

import com.google.gson.internal.LinkedTreeMap;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes5.dex */
public interface ConfigApiService {
    @GET
    Call<LinkedTreeMap<String, String>> getConfig(@Url String path);
}
