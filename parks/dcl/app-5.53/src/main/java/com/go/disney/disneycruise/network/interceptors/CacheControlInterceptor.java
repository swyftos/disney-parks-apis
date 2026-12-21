package com.go.disney.disneycruise.network.interceptors;

import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.io.IOException;
import javax.inject.Inject;
import okhttp3.CacheControl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class CacheControlInterceptor implements Interceptor {
    private NetworkConnectionHelper connectionHelper;

    @Inject
    public CacheControlInterceptor(NetworkConnectionHelper networkConnectionHelper) {
        this.connectionHelper = networkConnectionHelper;
    }

    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        if (Boolean.parseBoolean(request.header("Force-Cache")) || !this.connectionHelper.isConnectedToAnyNetwork()) {
            Request.Builder builderCacheControl = request.newBuilder().cacheControl(CacheControl.FORCE_CACHE);
            request = builderCacheControl == null ? builderCacheControl.build() : OkHttp3Instrumentation.build(builderCacheControl);
        }
        return chain.proceed(request);
    }
}
