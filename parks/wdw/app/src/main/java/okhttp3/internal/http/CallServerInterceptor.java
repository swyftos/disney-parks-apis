package okhttp3.internal.http;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.TrailersSource;
import okhttp3.internal.UnreadableResponseBody;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.url._UrlKt;
import okio.BufferedSource;
import okio.a0;
import okio.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002¨\u0006\f"}, d2 = {"Lokhttp3/internal/http/CallServerInterceptor;", "Lokhttp3/Interceptor;", "<init>", "()V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "shouldIgnoreAndWaitForRealResponse", _UrlKt.FRAGMENT_ENCODE_SET, "code", _UrlKt.FRAGMENT_ENCODE_SET, "okhttp"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class CallServerInterceptor implements Interceptor {

    @NotNull
    public static final CallServerInterceptor INSTANCE = new CallServerInterceptor();

    private CallServerInterceptor() {
    }

    private final boolean shouldIgnoreAndWaitForRealResponse(int code) {
        if (code == 100) {
            return true;
        }
        return 102 <= code && code < 200;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ac A[Catch: IOException -> 0x007d, TRY_LEAVE, TryCatch #2 {IOException -> 0x007d, blocks: (B:22:0x0068, B:24:0x006e, B:35:0x00a6, B:37:0x00ac, B:27:0x007f, B:28:0x008e, B:30:0x009b), top: B:109:0x003f }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object, okhttp3.Response$Builder] */
    /* JADX WARN: Type inference failed for: r0v9, types: [okhttp3.Response$Builder] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws IOException {
        boolean z;
        ?? r6;
        IOException iOException;
        ?? responseHeaders;
        Response responseBuild;
        Response.Builder builder;
        Intrinsics.checkNotNullParameter(chain, "chain");
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        final Exchange exchange = realInterceptorChain.getExchange();
        Intrinsics.checkNotNull(exchange);
        Request request = realInterceptorChain.getRequest();
        RequestBody requestBodyBody = request.body();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = false;
        ?? r7 = (!HttpMethod.permitsRequestBody(request.method()) || requestBodyBody == null) ? 0 : 1;
        boolean zEquals = StringsKt.equals("upgrade", request.header("Connection"), true);
        try {
            exchange.writeRequestHeaders(request);
            try {
                if (zEquals) {
                    z = true;
                    r7 = 0;
                } else if (r7 != 0) {
                    if (StringsKt.equals("100-continue", request.header("Expect"), true)) {
                        exchange.flushRequest();
                        Response.Builder responseHeaders2 = exchange.readResponseHeaders(true);
                        try {
                            exchange.responseHeadersStart();
                            z = false;
                            builder = responseHeaders2;
                        } catch (IOException e) {
                            e = e;
                            z = true;
                            r6 = responseHeaders2;
                            if ((e instanceof ConnectionShutdownException) || !exchange.getHasFailure()) {
                                throw e;
                            }
                            ?? r17 = r6;
                            iOException = e;
                            responseHeaders = r17;
                        }
                    } else {
                        z = true;
                        builder = null;
                    }
                    if (builder != null) {
                        exchange.noRequestBody();
                        if (!exchange.getConnection$okhttp().isMultiplexed$okhttp()) {
                            r7 = builder;
                            exchange.noNewExchangesOnConnection();
                            r7 = builder;
                        }
                    } else if (requestBodyBody.isDuplex()) {
                        exchange.flushRequest();
                        requestBodyBody.writeTo(a0.b(exchange.createRequestBody(request, true)));
                    } else {
                        f fVarB = a0.b(exchange.createRequestBody(request, false));
                        requestBodyBody.writeTo(fVarB);
                        fVarB.close();
                    }
                } else {
                    exchange.noRequestBody();
                    z = true;
                    r7 = 0;
                }
                if (requestBodyBody != null) {
                    r7 = builder;
                    if (!requestBodyBody.isDuplex()) {
                        r7 = builder;
                        r7 = builder;
                        r7 = builder;
                        exchange.finishRequest();
                    }
                } else {
                    r7 = builder;
                    r7 = builder;
                    r7 = builder;
                    exchange.finishRequest();
                }
                r7 = builder;
                responseHeaders = r7;
                iOException = null;
            } catch (IOException e2) {
                e = e2;
                r6 = r7;
            }
        } catch (IOException e3) {
            e = e3;
            z = true;
            r6 = 0;
        }
        if (responseHeaders == 0) {
            try {
                responseHeaders = exchange.readResponseHeaders(false);
                Intrinsics.checkNotNull((Object) responseHeaders);
                if (z) {
                    exchange.responseHeadersStart();
                    z = false;
                }
            } catch (IOException e4) {
                if (iOException == null) {
                    throw e4;
                }
                ExceptionsKt.addSuppressed(iOException, e4);
                throw iOException;
            }
        }
        Response responseBuild2 = responseHeaders.request(request).handshake(exchange.getConnection$okhttp().getHandshake()).sentRequestAtMillis(jCurrentTimeMillis).receivedResponseAtMillis(System.currentTimeMillis()).build();
        int iCode = responseBuild2.code();
        while (shouldIgnoreAndWaitForRealResponse(iCode)) {
            Response.Builder responseHeaders3 = exchange.readResponseHeaders(z2);
            Intrinsics.checkNotNull(responseHeaders3);
            if (z) {
                exchange.responseHeadersStart();
            }
            responseBuild2 = responseHeaders3.request(request).handshake(exchange.getConnection$okhttp().getHandshake()).sentRequestAtMillis(jCurrentTimeMillis).receivedResponseAtMillis(System.currentTimeMillis()).build();
            iCode = responseBuild2.code();
            z2 = false;
        }
        exchange.responseHeadersEnd(responseBuild2);
        boolean z3 = iCode == 101;
        if (z3 && exchange.getConnection$okhttp().isMultiplexed$okhttp()) {
            throw new ProtocolException("Unexpected 101 code on HTTP/2 connection");
        }
        boolean z4 = z3 && StringsKt.equals("upgrade", Response.header$default(responseBuild2, "Connection", null, 2, null), true);
        if (zEquals && z4) {
            Response.Builder builderNewBuilder = responseBuild2.newBuilder();
            UnreadableResponseBody unreadableResponseBody = new UnreadableResponseBody(responseBuild2.body().getMediaType(), responseBuild2.body().getContentLength());
            responseBuild = (builderNewBuilder == null ? builderNewBuilder.body(unreadableResponseBody) : OkHttp3Instrumentation.body(builderNewBuilder, unreadableResponseBody)).socket(exchange.upgradeToSocket()).build();
        } else {
            if (zEquals) {
                exchange.noRequestBody();
            }
            final ResponseBody responseBodyOpenResponseBody = exchange.openResponseBody(responseBuild2);
            Response.Builder builderNewBuilder2 = responseBuild2.newBuilder();
            responseBuild = (builderNewBuilder2 == null ? builderNewBuilder2.body(responseBodyOpenResponseBody) : OkHttp3Instrumentation.body(builderNewBuilder2, responseBodyOpenResponseBody)).trailers(new TrailersSource() { // from class: okhttp3.internal.http.CallServerInterceptor.intercept.1
                @Override // okhttp3.TrailersSource
                public Headers get() throws IOException {
                    BufferedSource bodySource = responseBodyOpenResponseBody.getSource();
                    if (bodySource.isOpen()) {
                        _UtilJvmKt.skipAll(bodySource);
                    }
                    Headers headersPeek = peek();
                    if (headersPeek != null) {
                        return headersPeek;
                    }
                    throw new IllegalStateException("null trailers after exhausting response body?!");
                }

                @Override // okhttp3.TrailersSource
                public Headers peek() {
                    return exchange.peekTrailers();
                }
            }).build();
        }
        if (StringsKt.equals("close", responseBuild.request().header("Connection"), true) || StringsKt.equals("close", Response.header$default(responseBuild, "Connection", null, 2, null), true)) {
            exchange.noNewExchangesOnConnection();
        }
        if ((iCode != 204 && iCode != 205) || responseBuild.body().getContentLength() <= 0) {
            return responseBuild;
        }
        throw new ProtocolException("HTTP " + iCode + " had non-zero Content-Length: " + responseBuild.body().getContentLength());
    }
}
