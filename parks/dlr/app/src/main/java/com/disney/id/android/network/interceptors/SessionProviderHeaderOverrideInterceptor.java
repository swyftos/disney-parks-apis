package com.disney.id.android.network.interceptors;

import com.couchbase.lite.internal.core.C4Constants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/id/android/network/interceptors/SessionProviderHeaderOverrideInterceptor;", "Lokhttp3/Interceptor;", "<init>", "()V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nSessionProviderHeaderOverrideInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionProviderHeaderOverrideInterceptor.kt\ncom/disney/id/android/network/interceptors/SessionProviderHeaderOverrideInterceptor\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,41:1\n216#2,2:42\n*S KotlinDebug\n*F\n+ 1 SessionProviderHeaderOverrideInterceptor.kt\ncom/disney/id/android/network/interceptors/SessionProviderHeaderOverrideInterceptor\n*L\n34#1:42,2\n*E\n"})
public final class SessionProviderHeaderOverrideInterceptor implements Interceptor {
    public static final int $stable = 0;

    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        SessionProviderHeaderOverride sessionProviderHeaderOverride = (SessionProviderHeaderOverride) request.tag(SessionProviderHeaderOverride.class);
        Map<String, String> headers = sessionProviderHeaderOverride != null ? sessionProviderHeaderOverride.getHeaders() : null;
        if (headers != null && !headers.isEmpty()) {
            Request.Builder builderNewBuilder = request.newBuilder();
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                builderNewBuilder.header(entry.getKey(), entry.getValue());
            }
            request = builderNewBuilder == null ? builderNewBuilder.build() : OkHttp3Instrumentation.build(builderNewBuilder);
        }
        return chain.proceed(request);
    }
}
