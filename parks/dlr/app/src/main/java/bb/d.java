package bb;

import android.content.Context;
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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\b\u0002\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005\u0012\f\b\u0002\u0010\u0007\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\f2\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010\"J\u0017\u0010$\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010\"J\u0017\u0010&\u001a\u00020%2\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020%H\u0016¢\u0006\u0004\b(\u0010)J\u001b\u0010+\u001a\u00020*2\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001aH\u0016¢\u0006\u0004\b+\u0010,R\u0018\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010-R\u0018\u0010\u0007\u001a\u00060\u0004j\u0002`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010-R\u0014\u0010/\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010.¨\u00060"}, d2 = {"Lbb/d;", "Lbb/o;", "Landroid/content/Context;", "context", "", "Lapptentive/com/android/core/TimeInterval;", "connectTimeout", "readTimeout", "<init>", "(Landroid/content/Context;DD)V", "Ljava/net/URL;", "url", "Ljava/net/HttpURLConnection;", "i", "(Ljava/net/URL;)Ljava/net/HttpURLConnection;", "c", "connection", "Lbb/j;", "headers", "", "k", "(Ljava/net/HttpURLConnection;Lbb/j;)V", "Lbb/n;", "method", "l", "(Ljava/net/HttpURLConnection;Lbb/n;)V", "Lbb/q;", "request", "j", "(Ljava/net/HttpURLConnection;Lbb/q;)V", "d", "(Ljava/net/HttpURLConnection;)Lbb/j;", "Ljava/io/InputStream;", "e", "(Ljava/net/HttpURLConnection;)Ljava/io/InputStream;", "f", "g", "", "h", "(Ljava/net/HttpURLConnection;)Z", "b", "()Z", "Lbb/p;", "a", "(Lbb/q;)Lbb/p;", "D", "Landroid/content/Context;", "applicationContext", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class d implements o {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final double connectTimeout;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final double readTimeout;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final Context applicationContext;

    public d(@NotNull Context context, double d, double d2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.connectTimeout = d;
        this.readTimeout = d2;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.applicationContext = applicationContext;
    }

    private final HttpURLConnection c(URL url) {
        URLConnection uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(url.openConnection());
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        return httpURLConnection;
    }

    private final j d(HttpURLConnection connection) {
        v vVar = new v();
        Map<String, List<String>> headerFields = connection.getHeaderFields();
        Intrinsics.checkNotNullExpressionValue(headerFields, "connection.headerFields");
        for (Map.Entry<String, List<String>> entry : headerFields.entrySet()) {
            String key = entry.getKey();
            if (key != null) {
                List<String> value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "values");
                vVar.h(key, CollectionsKt.joinToString$default(value, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
            }
        }
        return vVar;
    }

    private final InputStream e(HttpURLConnection connection) {
        return f(connection);
    }

    private final InputStream f(HttpURLConnection connection) {
        InputStream inputStreamG = g(connection);
        return h(connection) ? new GZIPInputStream(inputStreamG) : inputStreamG;
    }

    private final InputStream g(HttpURLConnection connection) {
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

    private final boolean h(HttpURLConnection connection) {
        List<String> list = connection.getHeaderFields().get("Content-Encoding");
        return list != null && list.contains("gzip");
    }

    private final HttpURLConnection i(URL url) {
        HttpURLConnection httpURLConnectionC = c(url);
        httpURLConnectionC.setConnectTimeout((int) apptentive.com.android.core.w.f(this.connectTimeout));
        httpURLConnectionC.setReadTimeout((int) apptentive.com.android.core.w.f(this.readTimeout));
        httpURLConnectionC.setUseCaches(false);
        httpURLConnectionC.setDoInput(true);
        return httpURLConnectionC;
    }

    private final void j(HttpURLConnection connection, q<?> request) throws IOException {
        r requestBody = request.getRequestBody();
        if (requestBody != null) {
            connection.setDoOutput(true);
            connection.setRequestProperty("Content-Type", requestBody.getContentType());
            OutputStream outputStream = connection.getOutputStream();
            Intrinsics.checkNotNullExpressionValue(outputStream, "connection.outputStream");
            requestBody.a(outputStream);
        }
    }

    private final void k(HttpURLConnection connection, j headers) {
        for (i iVar : headers) {
            connection.setRequestProperty(iVar.getName(), iVar.getValue());
        }
    }

    private final void l(HttpURLConnection connection, n method) throws ProtocolException {
        connection.setRequestMethod(method.toString());
    }

    @Override // bb.o
    @NotNull
    public HttpNetworkResponse a(@NotNull q<?> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        long jCurrentTimeMillis = System.currentTimeMillis();
        HttpURLConnection httpURLConnectionI = i(request.getUrl());
        try {
            k(httpURLConnectionI, request.getHeaders());
            l(httpURLConnectionI, request.getMethod());
            j(httpURLConnectionI, request);
            int responseCode = httpURLConnectionI.getResponseCode();
            if (responseCode == -1) {
                throw new IOException("Could not retrieve response code from the connection.");
            }
            String responseMessage = httpURLConnectionI.getResponseMessage();
            j jVarD = d(httpURLConnectionI);
            InputStream inputStreamE = e(httpURLConnectionI);
            double dG = apptentive.com.android.core.w.g(System.currentTimeMillis() - jCurrentTimeMillis);
            Intrinsics.checkNotNullExpressionValue(responseMessage, "responseMessage");
            HttpNetworkResponse httpNetworkResponse = new HttpNetworkResponse(responseCode, responseMessage, ByteStreamsKt.readBytes(inputStreamE), jVarD, dG);
            inputStreamE.close();
            httpURLConnectionI.disconnect();
            return httpNetworkResponse;
        } catch (Throwable th) {
            httpURLConnectionI.disconnect();
            throw th;
        }
    }

    @Override // bb.o
    public boolean b() {
        return fb.j.a.a(this.applicationContext);
    }

    public /* synthetic */ d(Context context, double d, double d2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? 60.0d : d, (i & 4) != 0 ? 60.0d : d2);
    }
}
