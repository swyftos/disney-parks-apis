package com.disney.wdpro.photopassdownloads.network;

import com.disney.wdpro.photopassdownloads.annotations.RequiresAuth;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.lang.reflect.Method;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import retrofit2.Invocation;

/* JADX INFO: compiled from: AuthInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/network/AuthInterceptor;", "Lokhttp3/Interceptor;", "tokenProvider", "Lcom/disney/wdpro/photopassdownloads/network/TokenProvider;", "<init>", "(Lcom/disney/wdpro/photopassdownloads/network/TokenProvider;)V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Instrumented
public final class AuthInterceptor implements Interceptor {
    private final TokenProvider tokenProvider;

    @Inject
    public AuthInterceptor(TokenProvider tokenProvider) {
        Intrinsics.checkNotNullParameter(tokenProvider, "tokenProvider");
        this.tokenProvider = tokenProvider;
    }

    public Response intercept(Interceptor.Chain chain) {
        Method method;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        if (request.tag(AuthRequired.class) == null) {
            Invocation invocation = (Invocation) request.tag(Invocation.class);
            if (((invocation == null || (method = invocation.method()) == null) ? null : (RequiresAuth) method.getAnnotation(RequiresAuth.class)) == null) {
                return chain.proceed(request);
            }
        }
        String authToken = this.tokenProvider.getAuthToken();
        Request.Builder builderHeader = request.newBuilder().header("Authorization", "Bearer " + authToken);
        return chain.proceed(builderHeader == null ? builderHeader.build() : OkHttp3Instrumentation.build(builderHeader));
    }
}
