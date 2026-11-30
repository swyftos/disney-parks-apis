package com.disney.messaging.mobile.android.lib.webService.list;

import com.disney.messaging.mobile.android.lib.model.list.BuList;
import com.disney.messaging.mobile.android.lib.model.list.BuListPage;
import org.jivesoftware.smackx.jingle_filetransfer.element.Range;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes3.dex */
public interface ListWebService {
    @GET("lists")
    Call<BuListPage> getFilteredList(@Query(Range.ATTR_OFFSET) int i, @Query("tag") String str, @Query("limit") int i2, @Query("includeBuProps") boolean z);

    @GET("lists/{id}")
    Call<BuList> getListById(@Path("id") String str);
}
