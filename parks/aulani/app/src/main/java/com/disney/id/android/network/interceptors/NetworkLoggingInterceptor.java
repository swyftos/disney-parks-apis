package com.disney.id.android.network.interceptors;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.disney.id.android.Identity;
import com.disney.id.android.core.logging.LogCategory;
import com.disney.id.android.core.logging.LogLevel;
import com.disney.id.android.core.logging.LogType;
import com.disney.id.android.core.logging.NetworkStumper;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.lightbox.OneIDWebView;
import java.nio.charset.Charset;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;

/* JADX INFO: compiled from: NetworkLoggingInterceptor.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u000eH\u0002J \u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/id/android/network/interceptors/NetworkLoggingInterceptor;", "Lokhttp3/Interceptor;", "<init>", "()V", "stumper", "Lcom/disney/id/android/core/logging/NetworkStumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/NetworkStumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/NetworkStumper;)V", "logLevel", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/disney/id/android/core/logging/LogLevel;", "logType", "Lcom/disney/id/android/core/logging/LogType;", "getLogType", "()Ljava/util/concurrent/atomic/AtomicReference;", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "logRequest", "", "request", "Lokhttp3/Request;", "logResponse", "response", "tookMs", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class NetworkLoggingInterceptor implements Interceptor {
    public static final int $stable = 8;
    private final AtomicReference<LogLevel> logLevel = new AtomicReference<>(Identity.INSTANCE.getLogLevel());
    private final AtomicReference<LogType> logType = new AtomicReference<>(LogType.BODY);

    @Inject
    public NetworkStumper stumper;

    public NetworkLoggingInterceptor() {
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
    }

    public final NetworkStumper getStumper$IdentitySDK_release() {
        NetworkStumper networkStumper = this.stumper;
        if (networkStumper != null) {
            return networkStumper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stumper");
        return null;
    }

    public final void setStumper$IdentitySDK_release(NetworkStumper networkStumper) {
        Intrinsics.checkNotNullParameter(networkStumper, "<set-?>");
        this.stumper = networkStumper;
    }

    public final AtomicReference<LogType> getLogType() {
        return this.logType;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public Response intercept(Interceptor.Chain chain) throws Exception {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        LogLevel logLevel = this.logLevel.get();
        LogType logType = this.logType.get();
        if (logLevel == LogLevel.NONE) {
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

    private final void logRequest(Request request, LogType logType) {
        Object obj;
        Function1 function1 = new Function1() { // from class: com.disney.id.android.network.interceptors.NetworkLoggingInterceptor$$ExternalSyntheticLambda1
            public final Object invoke(Object obj2) {
                return NetworkLoggingInterceptor.logRequest$lambda$0(this.f$0, (String) obj2);
            }
        };
        function1.invoke("URLRequest Info");
        function1.invoke("--> " + request.method() + " " + request.url());
        if (logType == LogType.HEADERS || logType == LogType.BODY) {
            function1.invoke("Request Headers");
            for (Pair pair : request.headers()) {
                function1.invoke(((String) pair.component1()) + ": " + ((String) pair.component2()));
            }
        }
        if (logType != LogType.BODY || request.body() == null) {
            function1.invoke("--> END " + request.method());
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            NetworkLoggingInterceptor networkLoggingInterceptor = this;
            function1.invoke("Request Body");
            BufferedSink buffer = new Buffer();
            RequestBody requestBodyBody = request.body();
            if (requestBodyBody != null) {
                requestBodyBody.writeTo(buffer);
            }
            function1.invoke(buffer.readUtf8());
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
        Intrinsics.checkNotNullParameter(str, MessagingConstants.Inbox.UIKeys.MESSAGE);
        networkLoggingInterceptor.getStumper$IdentitySDK_release().getCategory().set(LogCategory.REQUEST);
        networkLoggingInterceptor.getStumper$IdentitySDK_release().log(str);
        return Unit.INSTANCE;
    }

    private final void logResponse(Response response, long tookMs, LogType logType) {
        Charset charset;
        Object obj;
        Function1 function1 = new Function1() { // from class: com.disney.id.android.network.interceptors.NetworkLoggingInterceptor$$ExternalSyntheticLambda0
            public final Object invoke(Object obj2) {
                return NetworkLoggingInterceptor.logResponse$lambda$3(this.f$0, (String) obj2);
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
        if (logType == LogType.BODY) {
            function1.invoke("Response Body");
            ResponseBody responseBodyBody = response.body();
            BufferedSource bufferedSourceSource = responseBodyBody.source();
            bufferedSourceSource.request(OneIDWebView.SHOW_PAGE_REQUEST_CODE);
            Buffer buffer = bufferedSourceSource.getBuffer();
            MediaType mediaTypeContentType = responseBodyBody.contentType();
            if (mediaTypeContentType == null || (charset = mediaTypeContentType.charset(Charsets.UTF_8)) == null) {
                charset = Charsets.UTF_8;
            }
            long size = buffer.size();
            try {
                Result.Companion companion = Result.Companion;
                NetworkLoggingInterceptor networkLoggingInterceptor = this;
                function1.invoke(buffer.clone().readString(charset));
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
            return;
        }
        function1.invoke("<-- END HTTP");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit logResponse$lambda$3(NetworkLoggingInterceptor networkLoggingInterceptor, String str) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(str, MessagingConstants.Inbox.UIKeys.MESSAGE);
        networkLoggingInterceptor.getStumper$IdentitySDK_release().getCategory().set(LogCategory.RESPONSE);
        networkLoggingInterceptor.getStumper$IdentitySDK_release().log(str);
        return Unit.INSTANCE;
    }
}
