package com.disney.messaging.mobile.android.lib.webService.list;

import com.braze.models.FeatureFlag;
import com.disney.messaging.mobile.android.lib.model.list.BuList;
import com.disney.messaging.mobile.android.lib.model.list.BuListPage;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface ListWebService {
    @GET("lists")
    Call<BuListPage> getFilteredList(@Query("offset") int i, @Query("tag") String str, @Query("limit") int i2, @Query("includeBuProps") boolean z);

    @GET("lists/{id}")
    Call<BuList> getListById(@Path(FeatureFlag.ID) String str);
}
