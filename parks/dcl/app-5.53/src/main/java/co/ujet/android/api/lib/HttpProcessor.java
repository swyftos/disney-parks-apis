package co.ujet.android.api.lib;

import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.URLUtil;
import co.ujet.android.api.constant.HttpMethod;
import co.ujet.android.api.helper.MultipartWriter;
import co.ujet.android.commons.util.IOUtil;
import co.ujet.android.libs.logger.Logger;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/api/lib/HttpProcessor;", "Ljava/lang/Runnable;", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@Instrumented
public final class HttpProcessor implements Runnable {
    public final HttpRequest a;
    public final HttpCallback b;
    public final boolean c;

    /* JADX INFO: renamed from: co.ujet.android.api.lib.HttpProcessor$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"co/ujet/android/api/lib/HttpProcessor$1", "Lco/ujet/android/api/lib/HttpCallback;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public final class AnonymousClass1 implements HttpCallback {
        @Override // co.ujet.android.api.lib.HttpCallback
        public final void a(HttpRequest httpRequest, IOException iOException) {
            Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
            Intrinsics.checkNotNullParameter(iOException, "exception");
            throw null;
        }

        @Override // co.ujet.android.api.lib.HttpCallback
        public final void a(HttpRequest httpRequest, HttpResponse httpResponse) {
            Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
            Intrinsics.checkNotNullParameter(httpResponse, "response");
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/api/lib/HttpProcessor$Companion;", "", "", "CONNECT_AND_READ_TIMEOUT", "I", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    public HttpProcessor(HttpRequest httpRequest, boolean z, HttpCallback httpCallback) {
        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
        this.a = httpRequest;
        this.b = httpCallback;
        this.c = z;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x018f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0194  */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        HttpURLConnection httpURLConnection;
        IOException e;
        int i;
        byte[] bytes;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        InputStream errorStream = null;
        try {
            URL url = new URL(this.a.a);
            if (URLUtil.isHttpUrl(this.a.a)) {
                URLConnection uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(url.openConnection());
                Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            } else {
                URLConnection uRLConnectionOpenConnection2 = URLConnectionInstrumentation.openConnection(url.openConnection());
                Intrinsics.checkNotNull(uRLConnectionOpenConnection2, "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
                httpURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection2;
            }
            try {
                try {
                    httpURLConnection.setDoInput(true);
                    int i2 = this.a.f;
                    if (i2 > 0) {
                        httpURLConnection.setReadTimeout(i2);
                        i = this.a.f;
                    } else {
                        i = 60000;
                        httpURLConnection.setReadTimeout(60000);
                    }
                    httpURLConnection.setConnectTimeout(i);
                    httpURLConnection.setRequestMethod(this.a.b.a);
                    HashMap map = this.a.c;
                    if (map != null) {
                        for (Map.Entry entry : map.entrySet()) {
                            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                    if (this.a.b == HttpMethod.Patch) {
                        httpURLConnection.setRequestProperty("X-HTTP-Method-Override", "PATCH");
                    }
                    List list = this.a.e;
                    if (list != null && !list.isEmpty()) {
                        MultipartWriter multipartWriter = new MultipartWriter(httpURLConnection, "UTF-8");
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            multipartWriter.a((MultipartContent) it.next());
                        }
                        multipartWriter.a();
                    } else if (!TextUtils.isEmpty(this.a.d)) {
                        httpURLConnection.setDoOutput(true);
                        OutputStream outputStream = httpURLConnection.getOutputStream();
                        String str = this.a.d;
                        if (str != null) {
                            Charset charset = StandardCharsets.UTF_8;
                            Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
                            bytes = str.getBytes(charset);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        } else {
                            bytes = null;
                        }
                        outputStream.write(bytes);
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    errorStream = (200 > responseCode || responseCode >= 300) ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
                    if (this.c) {
                        HttpRequest httpRequest = this.a;
                        Logger.b("%s %s => %d (%.2fs)", httpRequest.b, httpRequest.a, Integer.valueOf(responseCode), Float.valueOf((SystemClock.elapsedRealtime() - jElapsedRealtime) / 1000.0f));
                    }
                    HttpCallback httpCallback = this.b;
                    if (httpCallback != null) {
                        HttpRequest httpRequest2 = this.a;
                        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                        Intrinsics.checkNotNullExpressionValue(headerFields, "connection.headerFields");
                        httpCallback.a(httpRequest2, new HttpResponse(responseCode, errorStream, headerFields));
                    }
                    if (errorStream != null) {
                        IOUtil.closeQuietly(errorStream);
                    }
                } catch (IOException e2) {
                    e = e2;
                    e.printStackTrace();
                    HttpCallback httpCallback2 = this.b;
                    if (httpCallback2 != null) {
                        httpCallback2.a(this.a, e);
                    }
                    if (this.c) {
                        String message = e.getMessage();
                        HttpRequest httpRequest3 = this.a;
                        Logger.f("[Failed %s] %s %s (%.2fs)", message, httpRequest3.b, httpRequest3.a, Float.valueOf((SystemClock.elapsedRealtime() - jElapsedRealtime) / 1000.0f));
                    }
                    if (errorStream != null) {
                        IOUtil.closeQuietly(errorStream);
                    }
                    if (httpURLConnection == null) {
                        return;
                    }
                }
            } catch (Throwable th) {
                th = th;
                if (errorStream != null) {
                    IOUtil.closeQuietly(errorStream);
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
            httpURLConnection = null;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection = null;
            if (errorStream != null) {
                IOUtil.closeQuietly(errorStream);
            }
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            throw th;
        }
        httpURLConnection.disconnect();
    }
}
