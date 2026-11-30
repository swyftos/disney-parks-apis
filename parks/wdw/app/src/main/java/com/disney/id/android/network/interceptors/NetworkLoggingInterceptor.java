package com.disney.id.android.network.interceptors;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Identity;
import com.disney.id.android.core.logging.LogCategory;
import com.disney.id.android.core.logging.LogLevel;
import com.disney.id.android.core.logging.LogType;
import com.disney.id.android.core.logging.NetworkStumper;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.lightbox.OneIDWebView;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.e;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u0000  2\u00020\u0001:\u0001 B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u000eH\u0002J \u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\u000eH\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u00020\u00078\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006!"}, d2 = {"Lcom/disney/id/android/network/interceptors/NetworkLoggingInterceptor;", "Lokhttp3/Interceptor;", "minimumLogLevel", "Lcom/disney/id/android/core/logging/LogLevel;", "<init>", "(Lcom/disney/id/android/core/logging/LogLevel;)V", "stumper", "Lcom/disney/id/android/core/logging/NetworkStumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/NetworkStumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/NetworkStumper;)V", "logType", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/disney/id/android/core/logging/LogType;", "getLogType", "()Ljava/util/concurrent/atomic/AtomicReference;", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "logRequest", C4Constants.LogDomain.DEFAULT, "request", "Lokhttp3/Request;", "logResponse", "response", "tookMs", C4Constants.LogDomain.DEFAULT, "shouldLog", C4Constants.LogDomain.DEFAULT, "currentLevel", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nNetworkLoggingInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkLoggingInterceptor.kt\ncom/disney/id/android/network/interceptors/NetworkLoggingInterceptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,168:1\n1869#2:169\n2746#2,3:170\n1870#2:173\n1869#2,2:174\n*S KotlinDebug\n*F\n+ 1 NetworkLoggingInterceptor.kt\ncom/disney/id/android/network/interceptors/NetworkLoggingInterceptor\n*L\n95#1:169\n96#1:170,3\n95#1:173\n129#1:174,2\n*E\n"})
public final class NetworkLoggingInterceptor implements Interceptor {

    @NotNull
    private final AtomicReference<LogType> logType;

    @NotNull
    private final LogLevel minimumLogLevel;

    @Inject
    public NetworkStumper stumper;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final Set<String> IGNORED_REQUEST_HEADERS = SetsKt.setOf("g-recaptcha-token");

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/disney/id/android/network/interceptors/NetworkLoggingInterceptor$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "IGNORED_REQUEST_HEADERS", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LogLevel.values().length];
            try {
                iArr[LogLevel.TRACE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LogLevel.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkLoggingInterceptor() {
        LogLevel logLevel = null;
        this(logLevel, 1, logLevel);
    }

    private final void logRequest(Request request, LogType logType) {
        Object obj;
        Function1 function1 = new Function1() { // from class: com.disney.id.android.network.interceptors.b
            public final Object invoke(Object obj2) {
                return NetworkLoggingInterceptor.logRequest$lambda$0(this.a, (String) obj2);
            }
        };
        function1.invoke("URLRequest Info");
        function1.invoke("--> " + request.method() + " " + request.url());
        if (logType == LogType.HEADERS || logType == LogType.BODY) {
            function1.invoke("Request Headers");
            for (Pair pair : request.headers()) {
                String str = (String) pair.component1();
                String str2 = (String) pair.component2();
                Set<String> set = IGNORED_REQUEST_HEADERS;
                if (!(set instanceof Collection) || !set.isEmpty()) {
                    Iterator<T> it = set.iterator();
                    do {
                        if (it.hasNext()) {
                        }
                    } while (!StringsKt.equals((String) it.next(), str, true));
                }
                function1.invoke(str + ": " + str2);
            }
        }
        if (logType != LogType.BODY || request.body() == null) {
            function1.invoke("--> END " + request.method());
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            function1.invoke("Request Body");
            e eVar = new e();
            RequestBody requestBodyBody = request.body();
            if (requestBodyBody != null) {
                requestBodyBody.writeTo(eVar);
            }
            function1.invoke(eVar.p0());
            String strMethod = request.method();
            RequestBody requestBodyBody2 = request.body();
            function1.invoke("--> END " + strMethod + " (" + (requestBodyBody2 != null ? Long.valueOf(requestBodyBody2.contentLength()) : null) + "-byte body)");
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Result.box-impl(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit logRequest$lambda$0(NetworkLoggingInterceptor networkLoggingInterceptor, String str) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(str, "message");
        networkLoggingInterceptor.getStumper$IdentitySDK_release().getCategory().set(LogCategory.REQUEST);
        networkLoggingInterceptor.getStumper$IdentitySDK_release().log(str);
        return Unit.INSTANCE;
    }

    private final void logResponse(Response response, long tookMs, LogType logType) {
        Charset charset;
        Object obj;
        Function1 function1 = new Function1() { // from class: com.disney.id.android.network.interceptors.a
            public final Object invoke(Object obj2) {
                return NetworkLoggingInterceptor.logResponse$lambda$4(this.a, (String) obj2);
            }
        };
        function1.invoke("URLResponse Info");
        long jContentLength = response.body().contentLength();
        function1.invoke("<--- " + response.code() + " " + response.request().url() + " (elapsed: " + tookMs + ", " + (jContentLength != -1 ? jContentLength + "-byte" : "unknown-length") + "-byte body)");
        if (logType == LogType.HEADERS || logType == LogType.BODY) {
            function1.invoke("Response Headers");
            for (Pair pair : response.headers()) {
                function1.invoke(((String) pair.component1()) + ": " + ((String) pair.component2()));
            }
        }
        if (logType != LogType.BODY) {
            function1.invoke("<-- END HTTP");
            return;
        }
        function1.invoke("Response Body");
        ResponseBody responseBodyBody = response.body();
        BufferedSource bufferedSourceSource = responseBodyBody.source();
        bufferedSourceSource.request(OneIDWebView.SHOW_PAGE_REQUEST_CODE);
        e buffer = bufferedSourceSource.getBuffer();
        MediaType mediaTypeContentType = responseBodyBody.contentType();
        if (mediaTypeContentType == null || (charset = mediaTypeContentType.charset(Charsets.UTF_8)) == null) {
            charset = Charsets.UTF_8;
        }
        long size = buffer.size();
        try {
            Result.Companion companion = Result.Companion;
            function1.invoke(buffer.n().e0(charset));
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            function1.invoke("Failed to decode response body: " + th2.getMessage());
        }
        function1.invoke("<-- END HTTP (" + size + ")-byte body)");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit logResponse$lambda$4(NetworkLoggingInterceptor networkLoggingInterceptor, String str) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(str, "message");
        networkLoggingInterceptor.getStumper$IdentitySDK_release().getCategory().set(LogCategory.RESPONSE);
        networkLoggingInterceptor.getStumper$IdentitySDK_release().log(str);
        return Unit.INSTANCE;
    }

    private final boolean shouldLog(LogLevel currentLevel) {
        int i = WhenMappings.$EnumSwitchMapping$0[this.minimumLogLevel.ordinal()];
        if (i != 1) {
            return i != 2 && currentLevel.ordinal() <= this.minimumLogLevel.ordinal();
        }
        return currentLevel == LogLevel.TRACE;
    }

    @NotNull
    public final AtomicReference<LogType> getLogType() {
        return this.logType;
    }

    @NotNull
    public final NetworkStumper getStumper$IdentitySDK_release() {
        NetworkStumper networkStumper = this.stumper;
        if (networkStumper != null) {
            return networkStumper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stumper");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws Exception {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        LogLevel logLevel = Identity.INSTANCE.getLogLevel();
        LogType logType = this.logType.get();
        if (logLevel == LogLevel.NONE || !shouldLog(logLevel)) {
            return chain.proceed(request);
        }
        getStumper$IdentitySDK_release().getLogLevel().set(logLevel);
        Intrinsics.checkNotNull(logType);
        logRequest(request, logType);
        long jNanoTime = System.nanoTime();
        try {
            Response responseProceed = chain.proceed(request);
            logResponse(responseProceed, TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime), logType);
            return responseProceed;
        } catch (Exception e) {
            getStumper$IdentitySDK_release().getCategory().set(LogCategory.RESPONSE);
            getStumper$IdentitySDK_release().log("HTTP Failed: " + e);
            throw e;
        }
    }

    public final void setStumper$IdentitySDK_release(@NotNull NetworkStumper networkStumper) {
        Intrinsics.checkNotNullParameter(networkStumper, "<set-?>");
        this.stumper = networkStumper;
    }

    public NetworkLoggingInterceptor(@NotNull LogLevel logLevel) {
        Intrinsics.checkNotNullParameter(logLevel, "minimumLogLevel");
        this.minimumLogLevel = logLevel;
        this.logType = new AtomicReference<>(LogType.BODY);
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
    }

    public /* synthetic */ NetworkLoggingInterceptor(LogLevel logLevel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? LogLevel.DEBUG : logLevel);
    }
}
