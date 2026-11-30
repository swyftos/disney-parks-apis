package okhttp3.internal.cache;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.internal.http.HttpMethod;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0002¨\u0006\u0002"}, d2 = {"requestForCache", "Lokhttp3/Request;", "okhttp"}, k = 2, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class CacheInterceptorKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Request requestForCache(Request request) {
        HttpUrl httpUrlCacheUrlOverride = request.cacheUrlOverride();
        if (httpUrlCacheUrlOverride == null) {
            return request;
        }
        if (!HttpMethod.INSTANCE.isCacheable(request.method()) && !Intrinsics.areEqual(request.method(), "POST")) {
            return request;
        }
        Request.Builder builderCacheUrlOverride = request.newBuilder().get().url(httpUrlCacheUrlOverride).cacheUrlOverride((HttpUrl) null);
        return builderCacheUrlOverride == null ? builderCacheUrlOverride.build() : OkHttp3Instrumentation.build(builderCacheUrlOverride);
    }
}
