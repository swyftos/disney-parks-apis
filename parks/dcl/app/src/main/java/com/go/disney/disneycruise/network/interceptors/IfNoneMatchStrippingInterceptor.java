package com.go.disney.disneycruise.network.interceptors;

import com.disney.wdpro.dlog.DLog;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: IfNoneMatchStrippingInterceptor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/network/interceptors/IfNoneMatchStrippingInterceptor;", "Lokhttp3/Interceptor;", "<init>", "()V", "value", "", "isEnabled", "()Z", "enable", "", "disable", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Instrumented
public final class IfNoneMatchStrippingInterceptor implements Interceptor {
    private volatile boolean isEnabled;

    /* JADX INFO: renamed from: isEnabled, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public final void enable() {
        this.isEnabled = true;
    }

    public final void disable() {
        this.isEnabled = false;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        if (this.isEnabled) {
            DLog.d("IfNoneMatchStrippingInterceptor: stripping If-None-Match=" + request.header("If-None-Match") + " from " + request.method() + SafeJsonPrimitive.NULL_CHAR + request.url(), new Object[0]);
            Request.Builder builderRemoveHeader = request.newBuilder().removeHeader("If-None-Match");
            request = builderRemoveHeader == null ? builderRemoveHeader.build() : OkHttp3Instrumentation.build(builderRemoveHeader);
        }
        return chain.proceed(request);
    }
}
