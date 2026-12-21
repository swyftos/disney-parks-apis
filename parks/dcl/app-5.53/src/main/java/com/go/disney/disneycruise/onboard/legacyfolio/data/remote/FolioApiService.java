package com.go.disney.disneycruise.onboard.legacyfolio.data.remote;

import com.go.disney.disneycruise.onboard.legacyfolio.data.model.Folio;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Url;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public interface FolioApiService {
    @GET
    Call<Folio> getFolio(@Url String path, @Header("Authorization") String authorization, @Header("Force-Cache") boolean forceCache);
}
