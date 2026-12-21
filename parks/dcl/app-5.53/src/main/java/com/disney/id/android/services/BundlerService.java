package com.disney.id.android.services;

import com.braze.Constants;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Streaming;
import retrofit2.http.Url;

/* JADX INFO: compiled from: BundlerService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001J7\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\b\u0010\tJ+\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/id/android/services/BundlerService;", "", "", Constants.BRAZE_WEBVIEW_URL_EXTRA, "transactionId", "ifNoneMatchValue", "Lretrofit2/Call;", "Lokhttp3/ResponseBody;", "requestBundle", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;", "getSiteConfig", "(Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface BundlerService {
    @GET
    Call<ResponseBody> getSiteConfig(@Url String url, @Header("transaction-id") String transactionId);

    @Streaming
    @GET
    Call<ResponseBody> requestBundle(@Url String url, @Header("transaction-id") String transactionId, @Header("If-None-Match") String ifNoneMatchValue);
}
