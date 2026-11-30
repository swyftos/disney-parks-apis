package com.disney.wdpro.qr_core.display.rest;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.CacheControl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0005\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lokhttp3/OkHttpClient$Builder;", "Lp50/a;", "authProvider", "a", "(Lokhttp3/OkHttpClient$Builder;Lp50/a;)Lokhttp3/OkHttpClient$Builder;", "b", "(Lokhttp3/OkHttpClient$Builder;)Lokhttp3/OkHttpClient$Builder;", "c", "profile-qr-core_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOkHttpFunctions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OkHttpFunctions.kt\ncom/disney/wdpro/qr_core/display/rest/OkHttpFunctionsKt\n+ 2 OkHttpClient.kt\nokhttp3/OkHttpClient$Builder\n*L\n1#1,44:1\n714#2:45\n714#2:46\n714#2:47\n*S KotlinDebug\n*F\n+ 1 OkHttpFunctions.kt\ncom/disney/wdpro/qr_core/display/rest/OkHttpFunctionsKt\n*L\n14#1:45\n26#1:46\n38#1:47\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: com.disney.wdpro.qr_core.display.rest.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @Instrumented
    @SourceDebugExtension({"SMAP\nOkHttpClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OkHttpClient.kt\nokhttp3/OkHttpClient$Builder$addNetworkInterceptor$2\n+ 2 OkHttpFunctions.kt\ncom/disney/wdpro/qr_core/display/rest/OkHttpFunctionsKt\n*L\n1#1,1397:1\n15#2,4:1398\n*E\n"})
    public static final class C0037a implements Interceptor {
        final /* synthetic */ p50.a $authProvider$inlined;

        public C0037a(p50.a aVar) {
            this.$authProvider$inlined = aVar;
        }

        public final Response intercept(Interceptor.Chain chain) {
            Intrinsics.checkNotNullParameter(chain, "chain");
            Request.Builder builderAddHeader = chain.request().newBuilder().addHeader("Authorization", "BEARER " + this.$authProvider$inlined.getAuthToken());
            return chain.proceed(builderAddHeader == null ? builderAddHeader.build() : OkHttp3Instrumentation.build(builderAddHeader));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @Instrumented
    @SourceDebugExtension({"SMAP\nOkHttpClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OkHttpClient.kt\nokhttp3/OkHttpClient$Builder$addNetworkInterceptor$2\n+ 2 OkHttpFunctions.kt\ncom/disney/wdpro/qr_core/display/rest/OkHttpFunctionsKt\n*L\n1#1,1397:1\n27#2,8:1398\n*E\n"})
    public static final class b implements Interceptor {
        public final Response intercept(Interceptor.Chain chain) {
            Intrinsics.checkNotNullParameter(chain, "chain");
            Request.Builder builderAddHeader = chain.request().newBuilder().addHeader("cache-control", new CacheControl.Builder().noCache().noStore().build().toString());
            return chain.proceed(builderAddHeader == null ? builderAddHeader.build() : OkHttp3Instrumentation.build(builderAddHeader));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @Instrumented
    @SourceDebugExtension({"SMAP\nOkHttpClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OkHttpClient.kt\nokhttp3/OkHttpClient$Builder$addNetworkInterceptor$2\n+ 2 OkHttpFunctions.kt\ncom/disney/wdpro/qr_core/display/rest/OkHttpFunctionsKt\n*L\n1#1,1397:1\n39#2,5:1398\n*E\n"})
    public static final class c implements Interceptor {
        public final Response intercept(Interceptor.Chain chain) {
            Intrinsics.checkNotNullParameter(chain, "chain");
            Request.Builder builderAddHeader = chain.request().newBuilder().addHeader("Accept", "application/json").addHeader("Content-Type", "application/json");
            return chain.proceed(builderAddHeader == null ? builderAddHeader.build() : OkHttp3Instrumentation.build(builderAddHeader));
        }
    }

    @NotNull
    public static final OkHttpClient.Builder a(@NotNull OkHttpClient.Builder builder, @NotNull p50.a aVar) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "authProvider");
        return builder.addNetworkInterceptor(new C0037a(aVar));
    }

    @NotNull
    public static final OkHttpClient.Builder b(@NotNull OkHttpClient.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        return builder.addNetworkInterceptor(new b());
    }

    @NotNull
    public static final OkHttpClient.Builder c(@NotNull OkHttpClient.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        return builder.addNetworkInterceptor(new c());
    }
}
