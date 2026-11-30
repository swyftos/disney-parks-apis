package co.ujet.android.api.lib;

import android.net.Uri;
import co.ujet.android.UjetErrorCode;
import co.ujet.android.UjetVersion;
import co.ujet.android.api.lib.exception.AuthorizationException;
import co.ujet.android.api.lib.exception.JwtSigningException;
import co.ujet.android.api.lib.exception.NetworkException;
import co.ujet.android.api.response.MessageResponse;
import co.ujet.android.clean.presentation.general.UjetErrorHandler;
import co.ujet.android.clean.util.AppExecutors;
import co.ujet.android.commons.libs.uson.Serializer;
import co.ujet.android.commons.libs.uson.Uson;
import co.ujet.android.commons.util.FileUtil;
import co.ujet.android.commons.util.IOUtil;
import co.ujet.android.data.model.ChatTranscriptResponse;
import co.ujet.android.data.model.MediaContentResponse;
import co.ujet.android.internal.Configuration;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.libs.logger.LoggerPrinter;
import com.couchbase.lite.internal.replicator.AbstractCBLWebSocket;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lco/ujet/android/api/lib/ApiRunner;", "Lco/ujet/android/api/lib/Authenticator$OnAuthenticationListener;", "Companion", "RequestEntry", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ApiRunner implements Authenticator.OnAuthenticationListener {
    public static ApiRunner h;
    public final Configuration a;
    public final Serializer b;
    public final AppExecutors c;
    public final Authenticator d;
    public final UjetErrorHandler e;
    public final ArrayDeque f = new ArrayDeque();
    public final AtomicInteger g = new AtomicInteger();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lco/ujet/android/api/lib/ApiRunner$Companion;", "", "", "HTTP_RESPONSE_HEADERS_CONTENT_TYPE", "Ljava/lang/String;", "HTTP_RESPONSE_HEADERS_FILE_NAME", "HTTP_RESPONSE_HEADERS_PDF_TYPE", "", "MAX_CONCURRENT_REQUEST_COUNT", "I", "RETRY_COUNT", "Lco/ujet/android/api/lib/ApiRunner;", "instance", "Lco/ujet/android/api/lib/ApiRunner;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0086\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/api/lib/ApiRunner$RequestEntry;", "T", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public final class RequestEntry<T> {
        public final HttpRequest a;
        public final Class b;
        public ApiCallback c;
        public int d;

        public RequestEntry(HttpRequest httpRequest, Class type, ApiCallback apiCallback) {
            Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
            Intrinsics.checkNotNullParameter(type, "type");
            this.a = httpRequest;
            this.b = type;
            this.c = apiCallback;
        }

        public final synchronized int a() {
            int i;
            i = this.d + 1;
            this.d = i;
            return i;
        }
    }

    public ApiRunner(Configuration configuration, Uson uson, AppExecutors appExecutors, Authenticator authenticator, UjetErrorHandler ujetErrorHandler) {
        this.a = configuration;
        this.b = uson;
        this.c = appExecutors;
        this.d = authenticator;
        this.e = ujetErrorHandler;
        synchronized (authenticator) {
            Intrinsics.checkNotNullParameter(this, "listener");
            authenticator.n.add(this);
        }
    }

    public static final void b(RequestEntry requestEntry, Throwable throwable) {
        Intrinsics.checkNotNullParameter(requestEntry, "$requestEntry");
        Intrinsics.checkNotNullParameter(throwable, "$throwable");
        ApiCallback apiCallback = requestEntry.c;
        if (apiCallback != null) {
            apiCallback.a(requestEntry.a, throwable);
        }
        requestEntry.c = null;
    }

    public final void c(final RequestEntry requestEntry, final Throwable th) {
        this.c.b.execute(new Runnable() { // from class: co.ujet.android.api.lib.ApiRunner$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                ApiRunner.a(this.f$0, th, requestEntry);
            }
        });
    }

    public final void a(HttpRequest httpRequest, Class cls, ApiCallback apiCallback) {
        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
        Intrinsics.checkNotNullParameter(cls, "cls");
        synchronized (this.f) {
            this.f.add(new RequestEntry(httpRequest, cls, apiCallback));
        }
        Object[] args = {httpRequest.b, httpRequest.a};
        int i = Logger.a;
        Intrinsics.checkNotNullParameter(args, "args");
        LoggerPrinter loggerPrinter = Logger.b;
        Object[] args2 = Arrays.copyOf(args, 2);
        loggerPrinter.getClass();
        Intrinsics.checkNotNullParameter(args2, "args");
        a();
    }

    public final void a(final RequestEntry requestEntry, final Throwable th) {
        this.c.b.execute(new Runnable() { // from class: co.ujet.android.api.lib.ApiRunner$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                ApiRunner.b(requestEntry, th);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0072  */
    /* JADX WARN: Code duplicated, block: B:33:0x0078  */
    /* JADX WARN: Code duplicated, block: B:35:0x007c  */
    public static final void a(ApiRunner this$0, Throwable t, RequestEntry requestEntry) {
        int errorCode;
        UjetErrorCode ujetErrorCode;
        ApiCallback apiCallback;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(t, "$t");
        Intrinsics.checkNotNullParameter(requestEntry, "$requestEntry");
        this$0.getClass();
        if ((t instanceof ConnectException) || (t instanceof SocketTimeoutException) || (t instanceof UnknownHostException) || (t.getCause() instanceof ConnectException) || (t.getCause() instanceof SocketTimeoutException)) {
            t = new NetworkException();
        }
        if (!(t instanceof AuthorizationException)) {
            if (t instanceof JwtSigningException) {
                ujetErrorCode = UjetErrorCode.AUTHENTICATION_JWT_ERROR;
            } else if (t instanceof NetworkException) {
                String str = requestEntry.a.a;
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) "rating", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "calls", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "chats", false, 2, (Object) null)) {
                    errorCode = 0;
                } else {
                    errorCode = UjetErrorCode.NETWORK_ERROR.getErrorCode();
                }
            } else {
                errorCode = 0;
            }
            if (errorCode > 0) {
                this$0.e.a(errorCode);
                return;
            }
            apiCallback = requestEntry.c;
            if (apiCallback != null) {
                apiCallback.a(requestEntry.a, t);
            }
            requestEntry.c = null;
        }
        ujetErrorCode = UjetErrorCode.AUTHENTICATION_ERROR;
        errorCode = ujetErrorCode.getErrorCode();
        if (errorCode > 0) {
            this$0.e.a(errorCode);
            return;
        }
        apiCallback = requestEntry.c;
        if (apiCallback != null) {
            apiCallback.a(requestEntry.a, t);
        }
        requestEntry.c = null;
    }

    public final void a(final RequestEntry requestEntry, final int i, final Object obj, final HttpHeaders httpHeaders) {
        if (requestEntry.c != null) {
            this.c.b.execute(new Runnable() { // from class: co.ujet.android.api.lib.ApiRunner$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ApiRunner.a(i, obj, httpHeaders, requestEntry, this);
                }
            });
        }
    }

    public static final void a(int i, Object obj, HttpHeaders httpHeaders, RequestEntry requestEntry, ApiRunner this$0) {
        Intrinsics.checkNotNullParameter(httpHeaders, "$httpHeaders");
        Intrinsics.checkNotNullParameter(requestEntry, "$requestEntry");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (i == 200) {
            ApiResponse apiResponse = new ApiResponse(i, "", obj, httpHeaders);
            ApiCallback apiCallback = requestEntry.c;
            if (apiCallback != null) {
                apiCallback.a(requestEntry.a, apiResponse);
            }
            requestEntry.c = null;
            return;
        }
        this$0.c(requestEntry, new IOException());
    }

    public final void a(final RequestEntry requestEntry, final int i, final String str, final HttpHeaders httpHeaders) {
        if (requestEntry.c == null || str == null) {
            return;
        }
        this.c.b.execute(new Runnable() { // from class: co.ujet.android.api.lib.ApiRunner$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ApiRunner.a(i, this, str, requestEntry, httpHeaders);
            }
        });
    }

    public static final void a(int i, ApiRunner this$0, String str, RequestEntry requestEntry, HttpHeaders httpHeaders) {
        ApiResponse apiResponse;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(requestEntry, "$requestEntry");
        Intrinsics.checkNotNullParameter(httpHeaders, "$httpHeaders");
        if (i < 400) {
            apiResponse = new ApiResponse(i, str, this$0.b.deserialize(str, requestEntry.b), httpHeaders);
        } else {
            MessageResponse messageResponse = (MessageResponse) this$0.b.deserialize(str, MessageResponse.class);
            String message = messageResponse != null ? messageResponse.getMessage() : null;
            apiResponse = new ApiResponse(i, str, message, httpHeaders);
            HttpRequest httpRequest = requestEntry.a;
            Logger.d("%s %s => %d %s", httpRequest.b, httpRequest.a, Integer.valueOf(i), message);
        }
        ApiCallback apiCallback = requestEntry.c;
        if (apiCallback != null) {
            apiCallback.a(requestEntry.a, apiResponse);
        }
        requestEntry.c = null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0053 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:28:0x0047, B:29:0x004d, B:31:0x0053, B:33:0x0061, B:35:0x006b, B:44:0x008c, B:39:0x0075, B:41:0x007f, B:43:0x0087, B:45:0x0090), top: B:50:0x0047 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0075 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:28:0x0047, B:29:0x004d, B:31:0x0053, B:33:0x0061, B:35:0x006b, B:44:0x008c, B:39:0x0075, B:41:0x007f, B:43:0x0087, B:45:0x0090), top: B:50:0x0047 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0085 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x004d A[SYNTHETIC] */
    @Override // co.ujet.android.api.lib.Authenticator.OnAuthenticationListener
    public final void a(Throwable throwable) {
        int errorCode;
        UjetErrorCode ujetErrorCode;
        ApiCallback apiCallback;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Throwable networkException = ((throwable instanceof ConnectException) || (throwable instanceof SocketTimeoutException) || (throwable instanceof UnknownHostException) || (throwable.getCause() instanceof ConnectException) || (throwable.getCause() instanceof SocketTimeoutException)) ? new NetworkException() : throwable;
        if (networkException instanceof AuthorizationException) {
            ujetErrorCode = UjetErrorCode.AUTHENTICATION_ERROR;
        } else {
            if (!(networkException instanceof JwtSigningException)) {
                if (networkException instanceof NetworkException) {
                    ujetErrorCode = UjetErrorCode.NETWORK_ERROR;
                } else {
                    errorCode = 0;
                }
                synchronized (this.f) {
                    try {
                        for (RequestEntry requestEntry : this.f) {
                            apiCallback = requestEntry.c;
                            HttpRequest httpRequest = requestEntry.a;
                            if (errorCode <= 0 && StringsKt.contains$default((CharSequence) httpRequest.a, (CharSequence) "forms/verify", false, 2, (Object) null)) {
                                Intrinsics.checkNotNullExpressionValue(requestEntry, "requestEntry");
                            } else if (errorCode <= 0 && !StringsKt.contains$default((CharSequence) httpRequest.a, (CharSequence) "rating", false, 2, (Object) null)) {
                                this.e.a(errorCode);
                            } else if (apiCallback != null) {
                                Intrinsics.checkNotNullExpressionValue(requestEntry, "requestEntry");
                            }
                            a(requestEntry, throwable);
                        }
                        this.f.clear();
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            ujetErrorCode = UjetErrorCode.AUTHENTICATION_JWT_ERROR;
        }
        errorCode = ujetErrorCode.getErrorCode();
        synchronized (this.f) {
            while (r3.hasNext()) {
                apiCallback = requestEntry.c;
                HttpRequest httpRequest2 = requestEntry.a;
                if (errorCode <= 0) {
                    if (errorCode <= 0) {
                    }
                    if (apiCallback != null) {
                        Intrinsics.checkNotNullExpressionValue(requestEntry, "requestEntry");
                        a(requestEntry, throwable);
                    }
                } else {
                    if (errorCode <= 0) {
                    }
                    if (apiCallback != null) {
                        Intrinsics.checkNotNullExpressionValue(requestEntry, "requestEntry");
                        a(requestEntry, throwable);
                    }
                }
            }
            this.f.clear();
            Unit unit2 = Unit.INSTANCE;
        }
    }

    @Override // co.ujet.android.api.lib.Authenticator.OnAuthenticationListener
    public final void a(AuthToken authToken) {
        Intrinsics.checkNotNullParameter(authToken, "authToken");
        a();
    }

    public final void a(final AuthToken authToken, final RequestEntry requestEntry) {
        HttpRequest httpRequest = requestEntry.a;
        if (StringsKt.startsWith$default(httpRequest.a, this.a.c, false, 2, (Object) null)) {
            Intrinsics.checkNotNullParameter("Ujet-Sdk-Version", "key");
            Intrinsics.checkNotNullParameter(UjetVersion.BUILD, "value");
            HashMap map = httpRequest.c;
            if (map == null) {
                map = new HashMap();
            }
            map.put("Ujet-Sdk-Version", UjetVersion.BUILD);
            httpRequest.c = map;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String value = a.a(new Object[]{authToken.getAuthToken()}, 1, "Bearer %s", "format(...)");
            Intrinsics.checkNotNullParameter(AbstractCBLWebSocket.HEADER_AUTH, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            HashMap map2 = httpRequest.c;
            if (map2 == null) {
                map2 = new HashMap();
            }
            map2.put(AbstractCBLWebSocket.HEADER_AUTH, value);
            httpRequest.c = map2;
            AuthTokenPayload payload = authToken.getPayload();
            String oldValue = Uri.encode("<device_id>");
            Intrinsics.checkNotNullExpressionValue(oldValue, "encodedDeviceId");
            String newValue = String.valueOf(payload != null ? payload.getDeviceId() : null);
            Intrinsics.checkNotNullParameter(oldValue, "oldValue");
            Intrinsics.checkNotNullParameter(newValue, "newValue");
            httpRequest.a = new Regex(oldValue).replace(httpRequest.a, newValue);
            String newValue2 = String.valueOf(payload != null ? payload.getDeviceId() : null);
            Intrinsics.checkNotNullParameter(oldValue, "oldValue");
            Intrinsics.checkNotNullParameter(newValue2, "newValue");
            String str = httpRequest.d;
            httpRequest.d = str != null ? new Regex(oldValue).replace(str, newValue2) : null;
        }
        HttpCallback httpCallback = new HttpCallback() { // from class: co.ujet.android.api.lib.ApiRunner$process$processor$1
            @Override // co.ujet.android.api.lib.HttpCallback
            public final void a(HttpRequest httpRequest2, IOException exception) {
                int i;
                Intrinsics.checkNotNullParameter(httpRequest2, "httpRequest");
                Intrinsics.checkNotNullParameter(exception, "exception");
                this.a.g.decrementAndGet();
                ApiRunner.RequestEntry requestEntry2 = requestEntry;
                synchronized (requestEntry2) {
                    i = requestEntry2.d + 1;
                    requestEntry2.d = i;
                }
                if (i < 3) {
                    Logger.a("Retry request [%s] %s", httpRequest2.b, httpRequest2.a);
                    this.a.a(authToken, requestEntry);
                } else {
                    Logger.a("Request failed [%s] %s", httpRequest2.b, httpRequest2.a);
                    this.a.c(requestEntry, exception);
                    this.a.a();
                }
            }

            @Override // co.ujet.android.api.lib.HttpCallback
            public final void a(HttpRequest httpRequest2, HttpResponse response) {
                InputStream c;
                Intrinsics.checkNotNullParameter(httpRequest2, "httpRequest");
                Intrinsics.checkNotNullParameter(response, "response");
                this.a.g.decrementAndGet();
                int a = response.getA();
                if (a == 401) {
                    ArrayDeque arrayDeque = this.a.f;
                    ApiRunner apiRunner = this.a;
                    ApiRunner.RequestEntry requestEntry2 = requestEntry;
                    synchronized (arrayDeque) {
                        apiRunner.f.addFirst(requestEntry2);
                        Unit unit = Unit.INSTANCE;
                    }
                    Logger.b("Unauthorized! This request will be ran after authentication", new Object[0]);
                    if (requestEntry.a() >= 3) {
                        this.a.a(new AuthorizationException("Failed to authenticate"));
                        return;
                    } else {
                        this.a.d.d();
                        this.a.a();
                        return;
                    }
                }
                String strB = response.getB().b("X-File-Name");
                if (strB == null) {
                    strB = "";
                }
                if (strB.length() <= 0) {
                    List listA = response.getB().a("content-type");
                    if (listA != null && listA.contains("application/pdf")) {
                        Logger.a("%s %s\n => [%d]", httpRequest2.getB(), httpRequest2.getA(), Integer.valueOf(a));
                        c = response.getC();
                        File g = httpRequest2.getG();
                        String str2 = "Chat Transcript with " + this.a.a.getB() + " on " + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                        File file = new File(g, str2);
                        try {
                            try {
                                FileUtil.copyInputStreamToFile(c, file);
                                ChatTranscriptResponse chatTranscriptResponse = new ChatTranscriptResponse("finished", null, null, null, null, 30, null);
                                chatTranscriptResponse.a(file);
                                chatTranscriptResponse.a(str2);
                                this.a.a(requestEntry, a, chatTranscriptResponse, response.getB());
                            } catch (Exception e) {
                                Logger.b(e, "Failed to write file %s", file);
                                this.a.c(requestEntry, new IOException());
                            }
                        } catch (Throwable th) {
                            IOUtil.closeQuietly(c);
                            throw th;
                        }
                    } else {
                        String string = IOUtil.readString(response.getC());
                        Logger.a("%s %s\n => [%d] %s", httpRequest2.getB(), httpRequest2.getA(), Integer.valueOf(a), string);
                        this.a.a(requestEntry, a, string, response.getB());
                    }
                    this.a.a();
                }
                Logger.a("%s %s\n => [%d]", httpRequest2.getB(), httpRequest2.getA(), Integer.valueOf(a));
                c = response.getC();
                File file2 = new File(httpRequest2.getG(), strB);
                try {
                    try {
                        FileUtil.copyInputStreamToFile(c, file2);
                        this.a.a(requestEntry, a, new MediaContentResponse(strB, file2), response.getB());
                    } catch (Exception e2) {
                        Logger.b(e2, "Failed to write file %s", file2);
                        this.a.c(requestEntry, new IOException());
                    }
                } catch (Throwable th2) {
                    IOUtil.closeQuietly(c);
                    throw th2;
                }
                IOUtil.closeQuietly(c);
                this.a.a();
            }
        };
        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
        HttpProcessor httpProcessor = new HttpProcessor(httpRequest, true, httpCallback);
        this.g.incrementAndGet();
        this.c.a.execute(httpProcessor);
    }

    public final void a() {
        Authenticator authenticator = this.d;
        authenticator.k.readLock().lock();
        try {
            AuthToken authToken = authenticator.h;
            authenticator.k.readLock().unlock();
            if (authToken == null) {
                this.d.a();
                return;
            }
            synchronized (this.f) {
                while (this.f.size() > 0 && this.g.get() < 2) {
                    try {
                        RequestEntry requestEntry = (RequestEntry) this.f.poll();
                        if (requestEntry != null) {
                            Intrinsics.checkNotNullExpressionValue(requestEntry, "poll()");
                            a(authToken, requestEntry);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
        } catch (Throwable th2) {
            authenticator.k.readLock().unlock();
            throw th2;
        }
    }
}
