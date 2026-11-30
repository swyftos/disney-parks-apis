package com.go.disney.disneycruise.network.interceptors;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class SystemDateOverrideInterceptor implements Interceptor {
    private String overriddenSystemDate;

    public SystemDateOverrideInterceptor(String str) {
        this.overriddenSystemDate = str;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request.Builder builderHeader = chain.request().newBuilder().header("X-Disney-Internal-SystemDateOverride", this.overriddenSystemDate);
        return chain.proceed(builderHeader == null ? builderHeader.build() : OkHttp3Instrumentation.build(builderHeader));
    }
}
