package com.amplitude.core.utilities.http;

import com.amazonaws.http.HttpHeader;
import com.amazonaws.services.s3.internal.Constants;
import com.amplitude.core.Configuration;
import com.appdynamics.eumagent.runtime.InstrumentationCallbacks;
import com.contentsquare.android.api.Currencies;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0002J\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amplitude/core/utilities/http/HttpClient;", "Lcom/amplitude/core/utilities/http/HttpClientInterface;", "configuration", "Lcom/amplitude/core/Configuration;", "(Lcom/amplitude/core/Configuration;)V", "getApiKey", "", "getApiKey$core", "getConnection", "Ljava/net/HttpURLConnection;", Constants.URL_ENCODING, "getInputStream", "Ljava/io/InputStream;", "connection", "upload", "Lcom/amplitude/core/utilities/http/AnalyticsResponse;", "events", "diagnostics", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHttpClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HttpClient.kt\ncom/amplitude/core/utilities/http/HttpClient\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1#2:77\n*E\n"})
public final class HttpClient implements HttpClientInterface {
    private final Configuration configuration;

    public HttpClient(@NotNull Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.configuration = configuration;
    }

    private final HttpURLConnection getConnection(String url) throws IOException {
        try {
            URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=utf-8");
            httpURLConnection.setRequestProperty(HttpHeader.ACCEPT, "application/json");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setConnectTimeout(15000);
            httpURLConnection.setReadTimeout(201000);
            return httpURLConnection;
        } catch (MalformedURLException e) {
            throw new IOException("Attempted to use malformed url: " + url, e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v6 */
    @Override // com.amplitude.core.utilities.http.HttpClientInterface
    @NotNull
    public AnalyticsResponse upload(@NotNull String events, @Nullable String diagnostics) throws Throwable {
        InputStream inputStream;
        Intrinsics.checkNotNullParameter(events, "events");
        HttpURLConnection connection = getConnection(this.configuration.getApiHost$core());
        String bodyStr = new AnalyticsRequest(getApiKey$core(), events, this.configuration.getMinIdLength(), diagnostics, 0L, 16, null).getBodyStr();
        Charset charset = Charsets.UTF_8;
        byte[] bytes = bodyStr.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        InstrumentationCallbacks.requestAboutToBeSent(connection);
        try {
            OutputStream outputStream = connection.getOutputStream();
            InstrumentationCallbacks.requestSent(connection);
            outputStream.write(bytes, 0, bytes.length);
            InstrumentationCallbacks.requestAboutToBeSent(connection);
            try {
                OutputStream outputStream2 = connection.getOutputStream();
                InstrumentationCallbacks.requestSent(connection);
                outputStream2.close();
                InstrumentationCallbacks.requestAboutToBeSent(connection);
                try {
                    int responseCode = connection.getResponseCode();
                    InstrumentationCallbacks.requestHarvestable(connection);
                    ?? r1 = 0;
                    try {
                        try {
                            inputStream = getInputStream(connection);
                            try {
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, charset), 8192);
                                try {
                                    String text = TextStreamsKt.readText(bufferedReader);
                                    CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                                    AnalyticsResponse analyticsResponseCreate = AnalyticsResponse.INSTANCE.create(responseCode, text);
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    connection.disconnect();
                                    return analyticsResponseCreate;
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        CloseableKt.closeFinally(bufferedReader, th);
                                        throw th2;
                                    }
                                }
                            } catch (IOException unused) {
                                AnalyticsResponse analyticsResponseCreate2 = AnalyticsResponse.INSTANCE.create(Currencies.KPW, null);
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                connection.disconnect();
                                return analyticsResponseCreate2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            r1 = this;
                            if (r1 != 0) {
                                r1.close();
                            }
                            connection.disconnect();
                            throw th;
                        }
                    } catch (IOException unused2) {
                        inputStream = null;
                    } catch (Throwable th4) {
                        th = th4;
                        if (r1 != 0) {
                            r1.close();
                        }
                        connection.disconnect();
                        throw th;
                    }
                } catch (IOException e) {
                    InstrumentationCallbacks.networkError(connection, e);
                    throw e;
                }
            } catch (IOException e2) {
                InstrumentationCallbacks.networkError(connection, e2);
                throw e2;
            }
        } catch (IOException e3) {
            InstrumentationCallbacks.networkError(connection, e3);
            throw e3;
        }
    }

    @NotNull
    public final String getApiKey$core() {
        return this.configuration.getApiKey();
    }

    private final InputStream getInputStream(HttpURLConnection connection) {
        try {
            InputStream inputStream = InstrumentationCallbacks.getInputStream(connection);
            Intrinsics.checkNotNullExpressionValue(inputStream, "{\n            connection.inputStream\n        }");
            return inputStream;
        } catch (IOException unused) {
            InputStream errorStream = InstrumentationCallbacks.getErrorStream(connection);
            Intrinsics.checkNotNullExpressionValue(errorStream, "{\n            connection.errorStream\n        }");
            return errorStream;
        }
    }
}
