package com.disney.hkdlcore.di.managers;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.hkdlcore.constants.NetworkConstant;
import com.disney.hkdlcore.di.interfaces.HKDLCoreEnvironmentProvider;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.squareup.moshi.adapters.Rfc3339DateJsonAdapter;
import com.squareup.moshi.q;
import java.io.File;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Cache;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.moshi.MoshiConverterFactory;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Singleton
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010JD\u0010\u0019\u001a\u00020\u00182\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0019\b\u0002\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0002\b\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ(\u0010\u001c\u001a\u00020\u001b2\u0019\b\u0002\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0002\b\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ(\u0010\u001e\u001a\u00020\u001b2\u0019\b\u0002\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0002\b\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ(\u0010\u001f\u001a\u00020\u001b2\u0019\b\u0002\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0002\b\u0016¢\u0006\u0004\b\u001f\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/disney/hkdlcore/di/managers/HKDLRetrofitManager;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlcore/di/interfaces/HKDLCoreEnvironmentProvider;", "env", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/hkdlcore/di/interfaces/HKDLCoreEnvironmentProvider;Landroid/content/Context;)V", C4Constants.LogDomain.DEFAULT, "Lokhttp3/Interceptor;", "networkInterceptors", "Lokhttp3/OkHttpClient;", "okHttpClient", "(Ljava/util/List;)Lokhttp3/OkHttpClient;", "Lokhttp3/logging/HttpLoggingInterceptor;", "getLoggingInterceptor", "()Lokhttp3/logging/HttpLoggingInterceptor;", C4Constants.LogDomain.DEFAULT, "baseURL", "Lkotlin/Function1;", "Lcom/squareup/moshi/q$b;", C4Constants.LogDomain.DEFAULT, "Lkotlin/ExtensionFunctionType;", "modifyMoshiBuilder", "Lretrofit2/Retrofit$Builder;", "sharedBuilder", "(Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lretrofit2/Retrofit$Builder;", "Lretrofit2/Retrofit;", "profile", "(Lkotlin/jvm/functions/Function1;)Lretrofit2/Retrofit;", "uds", "commonResource", "Lcom/disney/hkdlcore/di/interfaces/HKDLCoreEnvironmentProvider;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Companion", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nHKDLRetrofitManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HKDLRetrofitManager.kt\ncom/disney/hkdlcore/di/managers/HKDLRetrofitManager\n+ 2 OkHttpClient.kt\nokhttp3/OkHttpClient$Builder\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,166:1\n698#2:167\n698#2:168\n1869#3,2:169\n1#4:171\n*S KotlinDebug\n*F\n+ 1 HKDLRetrofitManager.kt\ncom/disney/hkdlcore/di/managers/HKDLRetrofitManager\n*L\n75#1:167\n83#1:168\n108#1:169,2\n*E\n"})
public final class HKDLRetrofitManager {
    private static final String ANDROID_LABEL = "Android";
    public static final String HEADER_A2S_ACCESS_TOKEN = "x-disney-hkdl-a2sAccessToken";
    public static final String HEADER_CACHE_LAST_UPDATED_AT = "HEADER_CACHE_LAST_UPDATED_AT";
    private static final String SLASH = "/";
    private final Context context;
    private final HKDLCoreEnvironmentProvider env;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static int API_TIMEOUT_SECONDS = 30;
    private static final SimpleDateFormat cacheDateFormatter = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/hkdlcore/di/managers/HKDLRetrofitManager$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", HKDLRetrofitManager.HEADER_CACHE_LAST_UPDATED_AT, C4Constants.LogDomain.DEFAULT, "HEADER_A2S_ACCESS_TOKEN", "API_TIMEOUT_SECONDS", C4Constants.LogDomain.DEFAULT, "getAPI_TIMEOUT_SECONDS", "()I", "setAPI_TIMEOUT_SECONDS", "(I)V", "cacheDateFormatter", "Ljava/text/SimpleDateFormat;", "getCacheDateFormatter", "()Ljava/text/SimpleDateFormat;", "convertDateForHeaderCache", MethodChannelParams.DATE, "Ljava/util/Date;", "convertHeaderCacheToDate", "SLASH", "ANDROID_LABEL", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String convertDateForHeaderCache(Date date) {
            Intrinsics.checkNotNullParameter(date, MethodChannelParams.DATE);
            String str = getCacheDateFormatter().format(date);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        public final Date convertHeaderCacheToDate(String date) {
            Intrinsics.checkNotNullParameter(date, MethodChannelParams.DATE);
            return getCacheDateFormatter().parse(date);
        }

        public final int getAPI_TIMEOUT_SECONDS() {
            return HKDLRetrofitManager.API_TIMEOUT_SECONDS;
        }

        public final SimpleDateFormat getCacheDateFormatter() {
            return HKDLRetrofitManager.cacheDateFormatter;
        }

        public final void setAPI_TIMEOUT_SECONDS(int i) {
            HKDLRetrofitManager.API_TIMEOUT_SECONDS = i;
        }

        private Companion() {
        }
    }

    @Inject
    public HKDLRetrofitManager(HKDLCoreEnvironmentProvider hKDLCoreEnvironmentProvider, Context context) {
        Intrinsics.checkNotNullParameter(hKDLCoreEnvironmentProvider, "env");
        Intrinsics.checkNotNullParameter(context, "context");
        this.env = hKDLCoreEnvironmentProvider;
        this.context = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Retrofit commonResource$default(HKDLRetrofitManager hKDLRetrofitManager, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = new Function1() { // from class: com.disney.hkdlcore.di.managers.b
                public final Object invoke(Object obj2) {
                    return HKDLRetrofitManager.commonResource$lambda$0((q.b) obj2);
                }
            };
        }
        return hKDLRetrofitManager.commonResource(function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit commonResource$lambda$0(q.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        return Unit.INSTANCE;
    }

    private final OkHttpClient okHttpClient(List<? extends Interceptor> networkInterceptors) throws PackageManager.NameNotFoundException {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        File cacheDir = this.context.getCacheDir();
        Intrinsics.checkNotNullExpressionValue(cacheDir, "getCacheDir(...)");
        OkHttpClient.Builder builderCallTimeout = builder.cache(new Cache(cacheDir, 5242880L)).callTimeout(API_TIMEOUT_SECONDS, TimeUnit.SECONDS);
        Duration durationOfSeconds = Duration.ofSeconds(API_TIMEOUT_SECONDS);
        Intrinsics.checkNotNullExpressionValue(durationOfSeconds, "ofSeconds(...)");
        OkHttpClient.Builder builderConnectTimeout = builderCallTimeout.connectTimeout(durationOfSeconds);
        Duration durationOfSeconds2 = Duration.ofSeconds(API_TIMEOUT_SECONDS);
        Intrinsics.checkNotNullExpressionValue(durationOfSeconds2, "ofSeconds(...)");
        OkHttpClient.Builder timeout = builderConnectTimeout.readTimeout(durationOfSeconds2);
        Duration durationOfSeconds3 = Duration.ofSeconds(API_TIMEOUT_SECONDS);
        Intrinsics.checkNotNullExpressionValue(durationOfSeconds3, "ofSeconds(...)");
        OkHttpClient.Builder builderWriteTimeout = timeout.writeTimeout(durationOfSeconds3);
        PackageInfo packageInfo = this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 0);
        StringBuilder sb = new StringBuilder();
        sb.append(Build.MANUFACTURER + " " + Build.MODEL);
        sb.append(SLASH);
        sb.append(Build.VERSION.RELEASE);
        final StringBuilder sb2 = new StringBuilder();
        sb2.append(packageInfo.packageName);
        sb2.append(SLASH);
        sb2.append(ANDROID_LABEL);
        sb2.append(SLASH);
        sb2.append(packageInfo.versionName);
        sb2.append(SLASH);
        sb2.append(sb.toString());
        builderWriteTimeout.addInterceptor(new Interceptor() { // from class: com.disney.hkdlcore.di.managers.HKDLRetrofitManager$okHttpClient$$inlined$-addInterceptor$1
            public final Response intercept(Interceptor.Chain chain) {
                Intrinsics.checkNotNullParameter(chain, "chain");
                Request.Builder builderNewBuilder = chain.request().newBuilder();
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Request.Builder builderHeader = builderNewBuilder.header("User-Agent", string);
                String string2 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                Request.Builder builderHeader2 = builderHeader.header(NetworkConstant.HEADER_CONVERSATION_ID, string2);
                return chain.proceed(builderHeader2 == null ? builderHeader2.build() : OkHttp3Instrumentation.build(builderHeader2));
            }
        });
        builderWriteTimeout.addInterceptor(new Interceptor() { // from class: com.disney.hkdlcore.di.managers.HKDLRetrofitManager$okHttpClient$$inlined$-addInterceptor$2
            public final Response intercept(Interceptor.Chain chain) {
                Intrinsics.checkNotNullParameter(chain, "chain");
                Request request = chain.request();
                Request.Builder builderNewBuilder = request.newBuilder();
                String str = request.headers().get(HKDLRetrofitManager.HEADER_CACHE_LAST_UPDATED_AT);
                Date dateConvertHeaderCacheToDate = str != null ? HKDLRetrofitManager.INSTANCE.convertHeaderCacheToDate(str) : null;
                if (dateConvertHeaderCacheToDate != null) {
                    if (new Date().getTime() > dateConvertHeaderCacheToDate.getTime()) {
                        builderNewBuilder.addHeader("Cache-Control", "public, max-age=604800");
                    }
                    builderNewBuilder.removeHeader(HKDLRetrofitManager.HEADER_CACHE_LAST_UPDATED_AT);
                }
                return chain.proceed(builderNewBuilder == null ? builderNewBuilder.build() : OkHttp3Instrumentation.build(builderNewBuilder));
            }
        });
        Iterator<T> it = networkInterceptors.iterator();
        while (it.hasNext()) {
            builderWriteTimeout.addInterceptor((Interceptor) it.next());
        }
        return builderWriteTimeout.build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Retrofit profile$default(HKDLRetrofitManager hKDLRetrofitManager, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = new Function1() { // from class: com.disney.hkdlcore.di.managers.d
                public final Object invoke(Object obj2) {
                    return HKDLRetrofitManager.profile$lambda$0((q.b) obj2);
                }
            };
        }
        return hKDLRetrofitManager.profile(function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit profile$lambda$0(q.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Retrofit.Builder sharedBuilder$default(HKDLRetrofitManager hKDLRetrofitManager, List list, String str, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: com.disney.hkdlcore.di.managers.c
                public final Object invoke(Object obj2) {
                    return HKDLRetrofitManager.sharedBuilder$lambda$0((q.b) obj2);
                }
            };
        }
        return hKDLRetrofitManager.sharedBuilder(list, str, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sharedBuilder$lambda$0(q.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Retrofit uds$default(HKDLRetrofitManager hKDLRetrofitManager, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = new Function1() { // from class: com.disney.hkdlcore.di.managers.e
                public final Object invoke(Object obj2) {
                    return HKDLRetrofitManager.uds$lambda$0((q.b) obj2);
                }
            };
        }
        return hKDLRetrofitManager.uds(function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit uds$lambda$0(q.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        return Unit.INSTANCE;
    }

    public final Retrofit commonResource(Function1<? super q.b, Unit> modifyMoshiBuilder) {
        Intrinsics.checkNotNullParameter(modifyMoshiBuilder, "modifyMoshiBuilder");
        Retrofit retrofitBuild = sharedBuilder(CollectionsKt.listOf(getLoggingInterceptor()), this.env.getHKDLBaseUrl() + SLASH, modifyMoshiBuilder).build();
        Intrinsics.checkNotNullExpressionValue(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Context getContext() {
        return this.context;
    }

    public final HttpLoggingInterceptor getLoggingInterceptor() {
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor((HttpLoggingInterceptor.Logger) null, 1, (DefaultConstructorMarker) null);
        httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.HEADERS);
        return httpLoggingInterceptor;
    }

    public final Retrofit profile(Function1<? super q.b, Unit> modifyMoshiBuilder) {
        Intrinsics.checkNotNullParameter(modifyMoshiBuilder, "modifyMoshiBuilder");
        Retrofit retrofitBuild = sharedBuilder(CollectionsKt.listOf(getLoggingInterceptor()), this.env.getHKDLBaseUrl(), modifyMoshiBuilder).build();
        Intrinsics.checkNotNullExpressionValue(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit.Builder sharedBuilder(List<? extends Interceptor> networkInterceptors, String baseURL, Function1<? super q.b, Unit> modifyMoshiBuilder) {
        Intrinsics.checkNotNullParameter(networkInterceptors, "networkInterceptors");
        Intrinsics.checkNotNullParameter(modifyMoshiBuilder, "modifyMoshiBuilder");
        q.b bVarC = new q.b().a(new com.squareup.moshi.kotlin.reflect.a()).c(Date.class, new Rfc3339DateJsonAdapter());
        Intrinsics.checkNotNull(bVarC);
        modifyMoshiBuilder.invoke(bVarC);
        Retrofit.Builder builderAddConverterFactory = new Retrofit.Builder().addConverterFactory(MoshiConverterFactory.create(bVarC.e())).client(okHttpClient(networkInterceptors)).addConverterFactory(MoshiConverterFactory.create().asLenient());
        if (baseURL == null) {
            baseURL = this.env.getHKDLBaseUrl();
        }
        Retrofit.Builder builderBaseUrl = builderAddConverterFactory.baseUrl(baseURL);
        Intrinsics.checkNotNullExpressionValue(builderBaseUrl, "baseUrl(...)");
        return builderBaseUrl;
    }

    public final Retrofit uds(Function1<? super q.b, Unit> modifyMoshiBuilder) {
        Intrinsics.checkNotNullParameter(modifyMoshiBuilder, "modifyMoshiBuilder");
        Retrofit retrofitBuild = sharedBuilder(CollectionsKt.listOf(getLoggingInterceptor()), this.env.getHKDLBaseUrl() + SLASH, modifyMoshiBuilder).build();
        Intrinsics.checkNotNullExpressionValue(retrofitBuild, "build(...)");
        return retrofitBuild;
    }
}
