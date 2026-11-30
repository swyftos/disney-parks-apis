package bj;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lbj/c;", "Lbj/b;", "<init>", "()V", "Lbj/g;", "options", "Lbj/d;", "a", "(Lbj/g;)Lbj/d;", ResidentOffersDataFactory.EMPTY_STRING, "data", "b", "(Lbj/g;[B)Lbj/d;", "Ljava/net/HttpURLConnection;", "c", "(Lbj/g;)Ljava/net/HttpURLConnection;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHttpRequestHandlerDefault.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HttpRequestHandlerDefault.kt\ncom/contentsquare/android/core/features/http/HttpRequestHandlerDefault\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,92:1\n1#2:93\n215#3,2:94\n*S KotlinDebug\n*F\n+ 1 HttpRequestHandlerDefault.kt\ncom/contentsquare/android/core/features/http/HttpRequestHandlerDefault\n*L\n86#1:94,2\n*E\n"})
public final class c implements b {
    @Override // bj.b
    @NotNull
    public d a(g options) throws Throwable {
        Intrinsics.checkNotNullParameter(options, "options");
        d dVar = new d();
        dVar.j(options.getEndpoint());
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                HttpURLConnection httpURLConnectionC = c(options);
                try {
                    httpURLConnectionC.setRequestMethod("GET");
                    httpURLConnectionC.connect();
                    dVar.m(httpURLConnectionC.getResponseCode());
                    Map<String, List<String>> headerFields = httpURLConnectionC.getHeaderFields();
                    Intrinsics.checkNotNullExpressionValue(headerFields, "connection.headerFields");
                    dVar.l(headerFields);
                    InputStream inputStream = httpURLConnectionC.getInputStream();
                    Intrinsics.checkNotNullExpressionValue(inputStream, "connection.inputStream");
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), 8192);
                    try {
                        String text = TextStreamsKt.readText(bufferedReader);
                        CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                        dVar.n(text);
                        httpURLConnectionC.disconnect();
                        return dVar;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(bufferedReader, th2);
                            throw th3;
                        }
                    }
                } catch (Exception e) {
                    e = e;
                    httpURLConnection = httpURLConnectionC;
                    dVar.k(e);
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return dVar;
                } catch (Throwable th4) {
                    th = th4;
                    httpURLConnection = httpURLConnectionC;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    @Override // bj.b
    @NotNull
    public d b(g options, byte[] data) throws Throwable {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(data, "data");
        d dVar = new d();
        dVar.j(options.getEndpoint());
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                HttpURLConnection httpURLConnectionC = c(options);
                try {
                    httpURLConnectionC.setRequestMethod("POST");
                    httpURLConnectionC.setDoOutput(true);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    OutputStream outputStream = httpURLConnectionC.getOutputStream();
                    outputStream.write(data);
                    outputStream.flush();
                    outputStream.close();
                    dVar.m(httpURLConnectionC.getResponseCode());
                    dVar.i(data.length);
                    dVar.o(System.currentTimeMillis() - jCurrentTimeMillis);
                    InputStream inputStream = httpURLConnectionC.getInputStream();
                    Intrinsics.checkNotNullExpressionValue(inputStream, "connection.inputStream");
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), 8192);
                    try {
                        String text = TextStreamsKt.readText(bufferedReader);
                        CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                        dVar.n(text);
                        httpURLConnectionC.disconnect();
                        return dVar;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(bufferedReader, th2);
                            throw th3;
                        }
                    }
                } catch (Exception e) {
                    e = e;
                    httpURLConnection = httpURLConnectionC;
                    dVar.k(e);
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return dVar;
                } catch (Throwable th4) {
                    th = th4;
                    httpURLConnection = httpURLConnectionC;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    @NotNull
    public final HttpURLConnection c(g options) {
        Intrinsics.checkNotNullParameter(options, "options");
        URLConnection uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(new URL(options.getEndpoint()).openConnection());
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setRequestProperty("Charset", Charsets.UTF_8.name());
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setAllowUserInteraction(false);
        httpURLConnection.setConnectTimeout(options.getTimeoutConnect());
        httpURLConnection.setReadTimeout(options.getTimeoutRead());
        for (Map.Entry<String, String> entry : options.b().entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
        return httpURLConnection;
    }
}
