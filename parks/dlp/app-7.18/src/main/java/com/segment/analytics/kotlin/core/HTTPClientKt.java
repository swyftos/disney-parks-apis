package com.segment.analytics.kotlin.core;

import com.appdynamics.eumagent.runtime.InstrumentationCallbacks;
import com.google.common.net.HttpHeaders;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\f\u0010\u0004\u001a\u00020\u0005*\u00020\u0003H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0005*\u00020\u0003H\u0000¨\u0006\u0007"}, d2 = {"safeGetInputStream", "Ljava/io/InputStream;", "connection", "Ljava/net/HttpURLConnection;", "createGetConnection", "Lcom/segment/analytics/kotlin/core/Connection;", "createPostConnection", "core"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HTTPClientKt {
    @Nullable
    public static final InputStream safeGetInputStream(@NotNull HttpURLConnection httpURLConnection) {
        Intrinsics.checkNotNullParameter(httpURLConnection, "connection");
        try {
            return InstrumentationCallbacks.getInputStream(httpURLConnection);
        } catch (IOException unused) {
            return InstrumentationCallbacks.getErrorStream(httpURLConnection);
        }
    }

    @NotNull
    public static final Connection createGetConnection(@NotNull HttpURLConnection httpURLConnection) {
        Intrinsics.checkNotNullParameter(httpURLConnection, "<this>");
        return new Connection(httpURLConnection, safeGetInputStream(httpURLConnection)) { // from class: com.segment.analytics.kotlin.core.HTTPClientKt.createGetConnection.1
            @Override // com.segment.analytics.kotlin.core.Connection, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                super.close();
                InputStream inputStream = getInputStream();
                if (inputStream != null) {
                    inputStream.close();
                }
            }
        };
    }

    @NotNull
    public static final Connection createPostConnection(@NotNull HttpURLConnection httpURLConnection) throws IOException {
        OutputStream outputStream;
        Intrinsics.checkNotNullParameter(httpURLConnection, "<this>");
        String requestProperty = httpURLConnection.getRequestProperty(HttpHeaders.CONTENT_ENCODING);
        if (requestProperty == null) {
            requestProperty = "";
        }
        if (StringsKt.contains$default(requestProperty, "gzip", false, 2, (Object) null)) {
            InstrumentationCallbacks.requestAboutToBeSent(httpURLConnection);
            try {
                OutputStream outputStream2 = httpURLConnection.getOutputStream();
                InstrumentationCallbacks.requestSent(httpURLConnection);
                outputStream = new GZIPOutputStream(outputStream2);
            } catch (IOException e) {
                InstrumentationCallbacks.networkError(httpURLConnection, e);
                throw e;
            }
        } else {
            InstrumentationCallbacks.requestAboutToBeSent(httpURLConnection);
            try {
                outputStream = httpURLConnection.getOutputStream();
                InstrumentationCallbacks.requestSent(httpURLConnection);
                Intrinsics.checkNotNullExpressionValue(outputStream, "{\n            this.outputStream\n        }");
            } catch (IOException e2) {
                InstrumentationCallbacks.networkError(httpURLConnection, e2);
                throw e2;
            }
        }
        return new Connection(httpURLConnection, outputStream) { // from class: com.segment.analytics.kotlin.core.HTTPClientKt.createPostConnection.1
            /* JADX WARN: Code duplicated, block: B:47:0x00a2 A[Catch: all -> 0x0046, TryCatch #4 {all -> 0x0046, blocks: (B:2:0x0000, B:3:0x0007, B:23:0x0042, B:34:0x006a, B:35:0x0073, B:36:0x007a, B:37:0x0086, B:38:0x008d, B:39:0x0095, B:41:0x0097, B:42:0x009a, B:44:0x009c, B:45:0x009f, B:47:0x00a2, B:48:0x00a5, B:54:0x00b4, B:55:0x00b7), top: B:66:0x0000, inners: #2, #3, #9 }] */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.segment.analytics.kotlin.core.Connection, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                Throwable th;
                InputStream inputStreamSafeGetInputStream;
                IOException e3;
                HttpURLConnection connection;
                HttpURLConnection connection2;
                try {
                    HttpURLConnection connection3 = getConnection();
                    InstrumentationCallbacks.requestAboutToBeSent(connection3);
                    try {
                        int responseCode = connection3.getResponseCode();
                        InstrumentationCallbacks.requestHarvestable(connection3);
                        if (responseCode >= 300) {
                            String str = null;
                            Object[] objArr = 0;
                            try {
                                try {
                                    inputStreamSafeGetInputStream = HTTPClientKt.safeGetInputStream(getConnection());
                                    if (inputStreamSafeGetInputStream != null) {
                                        try {
                                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamSafeGetInputStream, Charsets.UTF_8), 8192);
                                            try {
                                                String text = TextStreamsKt.readText(bufferedReader);
                                                CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                                                str = text;
                                            } catch (Throwable th2) {
                                                try {
                                                    throw th2;
                                                } catch (Throwable th3) {
                                                    CloseableKt.closeFinally(bufferedReader, th2);
                                                    throw th3;
                                                }
                                            }
                                        } catch (IOException e4) {
                                            e3 = e4;
                                            ErrorsKt.reportInternalError(Analytics.INSTANCE, e3);
                                            str = "Could not read response body for rejected message: " + e3;
                                            if (inputStreamSafeGetInputStream != null) {
                                            }
                                            connection = getConnection();
                                            InstrumentationCallbacks.requestAboutToBeSent(connection);
                                            String responseMessage = connection.getResponseMessage();
                                            InstrumentationCallbacks.requestHarvestable(connection);
                                            Intrinsics.checkNotNullExpressionValue(responseMessage, "connection.responseMessage");
                                            connection2 = getConnection();
                                            InstrumentationCallbacks.requestAboutToBeSent(connection2);
                                            try {
                                                Map<String, List<String>> headerFields = connection2.getHeaderFields();
                                                InstrumentationCallbacks.requestHarvestable(connection2);
                                                Intrinsics.checkNotNullExpressionValue(headerFields, "connection.headerFields");
                                                throw new HTTPException(responseCode, responseMessage, str, headerFields);
                                            } catch (IOException e5) {
                                                InstrumentationCallbacks.networkError(connection2, e5);
                                                throw e5;
                                            }
                                        }
                                    }
                                    if (inputStreamSafeGetInputStream != null) {
                                        inputStreamSafeGetInputStream.close();
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    if (0 != 0) {
                                        (objArr == true ? 1 : 0).close();
                                    }
                                    throw th;
                                }
                            } catch (IOException e6) {
                                inputStreamSafeGetInputStream = null;
                                e3 = e6;
                            } catch (Throwable th5) {
                                th = th5;
                                if (0 != 0) {
                                    (objArr == true ? 1 : 0).close();
                                }
                                throw th;
                            }
                            connection = getConnection();
                            InstrumentationCallbacks.requestAboutToBeSent(connection);
                            try {
                                String responseMessage2 = connection.getResponseMessage();
                                InstrumentationCallbacks.requestHarvestable(connection);
                                Intrinsics.checkNotNullExpressionValue(responseMessage2, "connection.responseMessage");
                                connection2 = getConnection();
                                InstrumentationCallbacks.requestAboutToBeSent(connection2);
                                Map<String, List<String>> headerFields2 = connection2.getHeaderFields();
                                InstrumentationCallbacks.requestHarvestable(connection2);
                                Intrinsics.checkNotNullExpressionValue(headerFields2, "connection.headerFields");
                                throw new HTTPException(responseCode, responseMessage2, str, headerFields2);
                            } catch (IOException e7) {
                                InstrumentationCallbacks.networkError(connection, e7);
                                throw e7;
                            }
                        }
                        super.close();
                        OutputStream outputStream3 = getOutputStream();
                        if (outputStream3 != null) {
                            outputStream3.close();
                        }
                    } catch (IOException e8) {
                        InstrumentationCallbacks.networkError(connection3, e8);
                        throw e8;
                    }
                } catch (Throwable th6) {
                    super.close();
                    OutputStream outputStream4 = getOutputStream();
                    if (outputStream4 != null) {
                        outputStream4.close();
                    }
                    throw th6;
                }
            }
        };
    }
}
