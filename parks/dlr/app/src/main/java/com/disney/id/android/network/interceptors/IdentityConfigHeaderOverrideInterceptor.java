package com.disney.id.android.network.interceptors;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.logging.LogCategory;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/disney/id/android/network/interceptors/IdentityConfigHeaderOverrideInterceptor;", "Lokhttp3/Interceptor;", "<init>", "()V", "identityConfig", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "getIdentityConfig$IdentitySDK_release", "()Lcom/disney/id/android/core/configuration/IdentityConfig;", "setIdentityConfig$IdentitySDK_release", "(Lcom/disney/id/android/core/configuration/IdentityConfig;)V", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nIdentityConfigHeaderOverrideInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityConfigHeaderOverrideInterceptor.kt\ncom/disney/id/android/network/interceptors/IdentityConfigHeaderOverrideInterceptor\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,100:1\n216#2,2:101\n*S KotlinDebug\n*F\n+ 1 IdentityConfigHeaderOverrideInterceptor.kt\ncom/disney/id/android/network/interceptors/IdentityConfigHeaderOverrideInterceptor\n*L\n89#1:101,2\n*E\n"})
public final class IdentityConfigHeaderOverrideInterceptor implements Interceptor {

    @NotNull
    private static final String TAG = "IdentityConfigHeaderOverrideInterceptor";

    @Inject
    public IdentityConfig identityConfig;

    @Inject
    public Stumper stumper;
    public static final int $stable = 8;

    public IdentityConfigHeaderOverrideInterceptor() {
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
    }

    @NotNull
    public final IdentityConfig getIdentityConfig$IdentitySDK_release() {
        IdentityConfig identityConfig = this.identityConfig;
        if (identityConfig != null) {
            return identityConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("identityConfig");
        return null;
    }

    @NotNull
    public final Stumper getStumper$IdentitySDK_release() {
        Stumper stumper = this.stumper;
        if (stumper != null) {
            return stumper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stumper");
        return null;
    }

    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Map<String, String> headerOverrides = getIdentityConfig$IdentitySDK_release().getHeaderOverrides();
        if (headerOverrides == null || headerOverrides.isEmpty()) {
            return chain.proceed(chain.request());
        }
        Request request = chain.request();
        String string = request.url().toString();
        Request.Builder builderNewBuilder = request.newBuilder();
        for (Map.Entry<String, String> entry : headerOverrides.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            String lowerCase = key.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "applying " + lowerCase + " = " + value + " on " + string, LogCategory.REQUEST, null, 8, null);
            builderNewBuilder.removeHeader(lowerCase);
            builderNewBuilder.addHeader(lowerCase, value);
        }
        return chain.proceed(builderNewBuilder == null ? builderNewBuilder.build() : OkHttp3Instrumentation.build(builderNewBuilder));
    }

    public final void setIdentityConfig$IdentitySDK_release(@NotNull IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<set-?>");
        this.identityConfig = identityConfig;
    }

    public final void setStumper$IdentitySDK_release(@NotNull Stumper stumper) {
        Intrinsics.checkNotNullParameter(stumper, "<set-?>");
        this.stumper = stumper;
    }
}
