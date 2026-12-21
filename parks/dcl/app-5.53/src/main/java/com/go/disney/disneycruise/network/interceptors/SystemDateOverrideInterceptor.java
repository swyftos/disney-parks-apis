package com.go.disney.disneycruise.network.interceptors;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class SystemDateOverrideInterceptor implements Interceptor {
    private String overriddenSystemDate;

    public SystemDateOverrideInterceptor(String str) {
        this.overriddenSystemDate = str;
    }

    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request.Builder builderHeader = chain.request().newBuilder().header("X-Disney-Internal-SystemDateOverride", this.overriddenSystemDate);
        return chain.proceed(builderHeader == null ? builderHeader.build() : OkHttp3Instrumentation.build(builderHeader));
    }
}
