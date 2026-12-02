package com.disney.messaging.mobile.android.lib.webService.list;

import com.braze.models.FeatureFlag;
import com.disney.messaging.mobile.android.lib.model.list.BuList;
import com.disney.messaging.mobile.android.lib.model.list.BuListPage;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public interface ListWebService {
    @GET("lists")
    Call<BuListPage> getFilteredList(@Query("offset") int i, @Query("tag") String str, @Query("limit") int i2, @Query("includeBuProps") boolean z);

    @GET("lists/{id}")
    Call<BuList> getListById(@Path(FeatureFlag.ID) String str);
}
