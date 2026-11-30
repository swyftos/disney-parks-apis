package com.wdpr.ee.ra.rahybrid.plugin.sso;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.net.URL;
import java.util.concurrent.TimeUnit;
import okhttp3.CacheControl;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public class ProfileService {
    private static final int CONNECTION_TIME_OUT_IN_SEC = 30;
    private static final int READ_TIME_OUT_IN_SEC = 30;
    private static final String TAG = "ProfileService";
    private URL refreshAuthURL;

    public ProfileService(URL url) {
        this.refreshAuthURL = url;
    }

    private void fetchJWTResponse(URL url, String str, int i, int i2, Callback callback) {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        long j = i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient okHttpClientBuild = builder.connectTimeout(j, timeUnit).readTimeout(i2, timeUnit).build();
        Request.Builder builderCacheControl = new Request.Builder().header(Constants.AUTHORIZATION, "BEARER " + str).url(url).post(RequestBody.create(MediaType.parse("application/json"), Utils.Str.EMPTY_STRING)).cacheControl(new CacheControl.Builder().noCache().build());
        Request requestBuild = builderCacheControl == null ? builderCacheControl.build() : OkHttp3Instrumentation.build(builderCacheControl);
        (okHttpClientBuild == null ? okHttpClientBuild.newCall(requestBuild) : OkHttp3Instrumentation.newCall(okHttpClientBuild, requestBuild)).enqueue(callback);
    }

    public void generateJWTWithAccessToken(String str, Callback callback) {
        fetchJWTResponse(this.refreshAuthURL, str, 30, 30, callback);
    }
}
