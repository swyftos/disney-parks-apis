package apptentive.com.android.network;

import android.content.Context;
import apptentive.com.android.core.TypeAliasesKt;
import apptentive.com.android.util.NetworkUtils;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpNetwork.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\b\u0002\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\f\b\u0002\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0002\u0010\bJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000bH\u0002J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000bH\u0002J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000bH\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000bH\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0014\u0010\u0019\u001a\u00020\u001a2\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001cH\u0016J\u001c\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\u000b2\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001cH\u0002J\u0018\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000fH\u0002J\u0018\u0010!\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020#H\u0002R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lapptentive/com/android/network/DefaultHttpNetwork;", "Lapptentive/com/android/network/HttpNetwork;", "context", "Landroid/content/Context;", "connectTimeout", "", "Lapptentive/com/android/core/TimeInterval;", "readTimeout", "(Landroid/content/Context;DD)V", "applicationContext", "createConnection", "Ljava/net/HttpURLConnection;", "url", "Ljava/net/URL;", "getResponseHeaders", "Lapptentive/com/android/network/HttpHeaders;", "connection", "getResponseStream", "Ljava/io/InputStream;", "inputStreamForConnection", "inputStreamForConnectionRespectingContentEncoding", "isGzipContentEncoding", "", "isNetworkConnected", "openConnection", "performRequest", "Lapptentive/com/android/network/HttpNetworkResponse;", "request", "Lapptentive/com/android/network/HttpRequest;", "setRequestBody", "", "setRequestHeaders", AnalyticsConstants.EventDataKeys.Analytics.HEADERS_RESPONSE, "setRequestMethod", "method", "Lapptentive/com/android/network/HttpMethod;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class DefaultHttpNetwork implements HttpNetwork {
    private final Context applicationContext;
    private final double connectTimeout;
    private final double readTimeout;

    public DefaultHttpNetwork(Context context, double d, double d2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.connectTimeout = d;
        this.readTimeout = d2;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.applicationContext = applicationContext;
    }

    public /* synthetic */ DefaultHttpNetwork(Context context, double d, double d2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? 60.0d : d, (i & 4) != 0 ? 60.0d : d2);
    }

    @Override // apptentive.com.android.network.HttpNetwork
    public boolean isNetworkConnected() {
        return NetworkUtils.INSTANCE.isNetworkConnected(this.applicationContext);
    }

    @Override // apptentive.com.android.network.HttpNetwork
    public HttpNetworkResponse performRequest(HttpRequest<?> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        long jCurrentTimeMillis = System.currentTimeMillis();
        HttpURLConnection httpURLConnectionOpenConnection = openConnection(request.getUrl());
        try {
            setRequestHeaders(httpURLConnectionOpenConnection, request.getHeaders());
            setRequestMethod(httpURLConnectionOpenConnection, request.getMethod());
            setRequestBody(httpURLConnectionOpenConnection, request);
            int responseCode = httpURLConnectionOpenConnection.getResponseCode();
            if (responseCode == -1) {
                throw new IOException("Could not retrieve response code from the connection.");
            }
            String responseMessage = httpURLConnectionOpenConnection.getResponseMessage();
            HttpHeaders responseHeaders = getResponseHeaders(httpURLConnectionOpenConnection);
            InputStream responseStream = getResponseStream(httpURLConnectionOpenConnection);
            double seconds = TypeAliasesKt.toSeconds(System.currentTimeMillis() - jCurrentTimeMillis);
            Intrinsics.checkNotNullExpressionValue(responseMessage, "responseMessage");
            HttpNetworkResponse httpNetworkResponse = new HttpNetworkResponse(responseCode, responseMessage, ByteStreamsKt.readBytes(responseStream), responseHeaders, seconds);
            responseStream.close();
            httpURLConnectionOpenConnection.disconnect();
            return httpNetworkResponse;
        } catch (Throwable th) {
            httpURLConnectionOpenConnection.disconnect();
            throw th;
        }
    }

    private final HttpURLConnection openConnection(URL url) {
        HttpURLConnection httpURLConnectionCreateConnection = createConnection(url);
        httpURLConnectionCreateConnection.setConnectTimeout((int) TypeAliasesKt.toMilliseconds(this.connectTimeout));
        httpURLConnectionCreateConnection.setReadTimeout((int) TypeAliasesKt.toMilliseconds(this.readTimeout));
        httpURLConnectionCreateConnection.setUseCaches(false);
        httpURLConnectionCreateConnection.setDoInput(true);
        return httpURLConnectionCreateConnection;
    }

    private final HttpURLConnection createConnection(URL url) {
        URLConnection uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(url.openConnection());
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        return httpURLConnection;
    }

    private final void setRequestHeaders(HttpURLConnection connection, HttpHeaders headers) {
        for (HttpHeader httpHeader : headers) {
            connection.setRequestProperty(httpHeader.getName(), httpHeader.getValue());
        }
    }

    private final void setRequestMethod(HttpURLConnection connection, HttpMethod method) throws ProtocolException {
        connection.setRequestMethod(method.toString());
    }

    private final void setRequestBody(HttpURLConnection connection, HttpRequest<?> request) throws IOException {
        HttpRequestBody requestBody = request.getRequestBody();
        if (requestBody != null) {
            connection.setDoOutput(true);
            connection.setRequestProperty("Content-Type", requestBody.getContentType());
            OutputStream outputStream = connection.getOutputStream();
            Intrinsics.checkNotNullExpressionValue(outputStream, "connection.outputStream");
            requestBody.write(outputStream);
        }
    }

    private final HttpHeaders getResponseHeaders(HttpURLConnection connection) {
        MutableHttpHeaders mutableHttpHeaders = new MutableHttpHeaders();
        Map<String, List<String>> headerFields = connection.getHeaderFields();
        Intrinsics.checkNotNullExpressionValue(headerFields, "connection.headerFields");
        for (Map.Entry<String, List<String>> entry : headerFields.entrySet()) {
            String key = entry.getKey();
            if (key != null) {
                List<String> value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "values");
                mutableHttpHeaders.set(key, CollectionsKt.joinToString$default(value, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
            }
        }
        return mutableHttpHeaders;
    }

    private final InputStream getResponseStream(HttpURLConnection connection) {
        return inputStreamForConnection(connection);
    }

    private final InputStream inputStreamForConnection(HttpURLConnection connection) {
        InputStream inputStreamInputStreamForConnectionRespectingContentEncoding = inputStreamForConnectionRespectingContentEncoding(connection);
        return isGzipContentEncoding(connection) ? new GZIPInputStream(inputStreamInputStreamForConnectionRespectingContentEncoding) : inputStreamInputStreamForConnectionRespectingContentEncoding;
    }

    private final InputStream inputStreamForConnectionRespectingContentEncoding(HttpURLConnection connection) {
        try {
            InputStream inputStream = connection.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "{\n            connection.inputStream\n        }");
            return inputStream;
        } catch (IOException unused) {
            InputStream errorStream = connection.getErrorStream();
            Intrinsics.checkNotNullExpressionValue(errorStream, "{\n            connection.errorStream\n        }");
            return errorStream;
        }
    }

    private final boolean isGzipContentEncoding(HttpURLConnection connection) {
        List<String> list = connection.getHeaderFields().get("Content-Encoding");
        return list != null && list.contains("gzip");
    }
}
