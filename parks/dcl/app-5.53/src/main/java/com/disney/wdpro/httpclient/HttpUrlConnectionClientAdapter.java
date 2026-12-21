package com.disney.wdpro.httpclient;

import com.disney.wdpro.dlog.DLog;
import com.google.common.base.Strings;
import com.google.common.io.CharStreams;
import com.google.common.io.Closeables;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Instrumented
public class HttpUrlConnectionClientAdapter extends HttpClientAdapter {
    private boolean isRedirect(int i) {
        return i >= 300 && i <= 399;
    }

    private boolean isSuccess(int i) {
        return i >= 200 && i <= 299;
    }

    protected HttpURLConnection openUrlConnection(URL url) throws IOException {
        return (HttpURLConnection) URLConnectionInstrumentation.openConnection(url.openConnection());
    }

    @Override // com.disney.wdpro.httpclient.HttpClientAdapter
    public <T> Response<T> submit(Request<T> request, Decoder decoder, Encoder encoder, List<RequestInterceptor> list, List<ResponseInterceptor> list2) throws IOException {
        HttpURLConnection httpURLConnectionOpenUrlConnection;
        Response<?> response;
        boolean zInterceptResponse;
        do {
            try {
                if (HttpApiClient.getLogLevel() != HttpApiClient.LogLevel.NONE) {
                    DLog.d("HttpClient submit attempt: %d, method: %s %s", new Object[]{Integer.valueOf(request.getRetryCount()), request.getMethod(), request.getUrl()});
                }
                Iterator<RequestInterceptor> it = list.iterator();
                while (it.hasNext()) {
                    it.next().intercept(request);
                }
                httpURLConnectionOpenUrlConnection = openUrlConnection(request.getUrl());
                if (request.getConnectTimeout() != null) {
                    httpURLConnectionOpenUrlConnection.setConnectTimeout(request.getConnectTimeout().intValue());
                }
                if (request.getReadTimeout() != null) {
                    httpURLConnectionOpenUrlConnection.setReadTimeout(request.getReadTimeout().intValue());
                }
                httpURLConnectionOpenUrlConnection.setRequestMethod(request.getMethod().name());
                for (Map.Entry<String, String> entry : request.getHttpHeaders().entrySet()) {
                    httpURLConnectionOpenUrlConnection.setRequestProperty(entry.getKey(), entry.getValue());
                }
                if (HttpApiClient.getLogLevel().ordinal() >= HttpApiClient.LogLevel.HEADERS.ordinal()) {
                    DLog.d("Headers: " + GsonInstrumentation.toJson(new Gson(), httpURLConnectionOpenUrlConnection.getRequestProperties()), new Object[0]);
                }
                writeRequestIfNeeded(request, encoder, httpURLConnectionOpenUrlConnection);
                Iterator<ResponseInterceptor> it2 = list2.iterator();
                while (it2.hasNext()) {
                    it2.next().responseBodyStart();
                }
                int responseCode = httpURLConnectionOpenUrlConnection.getResponseCode();
                if (!isSuccess(responseCode) && !isRedirect(responseCode)) {
                    response = new Response<>(processError(httpURLConnectionOpenUrlConnection, request.getErrorPayloadClass()), responseCode, httpURLConnectionOpenUrlConnection.getHeaderFields());
                    zInterceptResponse = interceptResponse(list2, response);
                    if (zInterceptResponse) {
                        request.incrementRetryCount();
                    }
                    Iterator<ResponseInterceptor> it3 = list2.iterator();
                    while (it3.hasNext()) {
                        it3.next().responseBodyEnd();
                    }
                }
                Response<T> response2 = new Response<>(processPayload(httpURLConnectionOpenUrlConnection, decoder, request.getResponsePayloadClass(), list2), responseCode, httpURLConnectionOpenUrlConnection.getHeaderFields());
                interceptResponse(list2, response2);
                Iterator<ResponseInterceptor> it4 = list2.iterator();
                while (it4.hasNext()) {
                    it4.next().responseBodyEnd();
                }
                return response2;
            } catch (IOException e) {
                interceptException(list2, e);
                throw e;
            }
        } while (zInterceptResponse);
        UnSuccessStatusException unSuccessStatusException = new UnSuccessStatusException(response.getStatusCode(), httpURLConnectionOpenUrlConnection.getResponseMessage(), response.getPayload(), httpURLConnectionOpenUrlConnection.getHeaderFields());
        DLog.e("HttpUrlConnectionClientAdapter server error", new Object[]{unSuccessStatusException});
        throw unSuccessStatusException;
    }

    private <T> void writeRequestIfNeeded(Request<T> request, Encoder encoder, HttpURLConnection httpURLConnection) throws IOException {
        Object requestBody = request.getRequestBody();
        if (requestBody != null) {
            OutputStream outputStream = null;
            try {
                httpURLConnection.setDoOutput(true);
                outputStream = httpURLConnection.getOutputStream();
                encoder.encode(requestBody, outputStream);
            } finally {
                if (outputStream != null) {
                    Closeables.close(outputStream, true);
                }
            }
        }
    }

    private boolean interceptResponse(List<ResponseInterceptor> list, Response<?> response) throws InterceptException {
        while (true) {
            boolean z = false;
            for (ResponseInterceptor responseInterceptor : list) {
                if (responseInterceptor.interceptResponse(response.getStatusCode())) {
                    responseInterceptor.intercept(response);
                    if (responseInterceptor.shouldRetryRequest() || z) {
                        z = true;
                    }
                }
            }
            return z;
        }
    }

    private void interceptException(List<ResponseInterceptor> list, IOException iOException) {
        Iterator<ResponseInterceptor> it = list.iterator();
        while (it.hasNext()) {
            it.next().interceptException(iOException);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.disney.wdpro.httpclient.HttpUrlConnectionClientAdapter] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v2, types: [com.disney.wdpro.httpclient.HttpUrlConnectionClientAdapter] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    private Object processError(HttpURLConnection httpURLConnection, Class<?> cls) throws Throwable {
        ?? r11;
        ?? r10;
        Object objFromJson;
        Object objFromJson2;
        ?? r2 = 0;
        InputStream inputStream = null;
        try {
            InputStream errorStream = httpURLConnection.getErrorStream();
            try {
                InputStreamReader inputStreamReader = new InputStreamReader(errorStream);
                Gson gson = new Gson();
                if (ServerError.class.isAssignableFrom(cls)) {
                    String string = CharStreams.toString(inputStreamReader);
                    try {
                        Object objFromJson3 = GsonInstrumentation.fromJson(gson, string, cls);
                        string = httpURLConnection.getResponseMessage();
                        objFromJson2 = objFromJson3;
                    } catch (JsonParseException e) {
                        DLog.d(e, "JsonParseException caught, proceeding with different reader", new Object[0]);
                        objFromJson2 = GsonInstrumentation.fromJson(gson, "{}", cls);
                    }
                    boolean zIsNullOrEmpty = Strings.isNullOrEmpty(((ServerError) objFromJson2).getErrorMessage());
                    objFromJson = objFromJson2;
                    if (zIsNullOrEmpty) {
                        ((ServerError) objFromJson2).setErrorMessage(string);
                        objFromJson = objFromJson2;
                    }
                } else {
                    objFromJson = GsonInstrumentation.fromJson(gson, inputStreamReader, cls);
                }
                try {
                    closeConnection(errorStream, httpURLConnection);
                    r2 = objFromJson;
                    this = this;
                    httpURLConnection = httpURLConnection;
                } catch (IOException e2) {
                    Object[] objArr = new Object[0];
                    DLog.d(e2, "There was an error closing the connection", objArr);
                    r2 = objFromJson;
                    this = e2;
                    httpURLConnection = objArr;
                }
            } catch (Exception e3) {
                e = e3;
                inputStream = errorStream;
                DLog.d(e, "There was no valid server error JSON coming from the server.", new Object[0]);
                try {
                    closeConnection(inputStream, httpURLConnection);
                    this = this;
                    r11 = httpURLConnection;
                } catch (IOException e4) {
                    Object[] objArr2 = new Object[0];
                    DLog.d(e4, "There was an error closing the connection", objArr2);
                    r10 = e4;
                    r11 = objArr2;
                }
                r2 = 0;
                this = r10;
                httpURLConnection = r11;
            } catch (Throwable th) {
                th = th;
                r2 = errorStream;
                try {
                    this.closeConnection(r2, httpURLConnection);
                } catch (IOException e5) {
                    DLog.d(e5, "There was an error closing the connection", new Object[0]);
                }
                throw th;
            }
        } catch (Exception e6) {
            e = e6;
        }
        return r2;
    }

    private <T> T processPayload(HttpURLConnection httpURLConnection, Decoder decoder, Class<T> cls, List<ResponseInterceptor> list) throws Throwable {
        InputStream inputStream;
        try {
            inputStream = httpURLConnection.getInputStream();
            try {
                T t = (T) decoder.decode(inputStream, cls);
                closeConnection(inputStream, httpURLConnection);
                return t;
            } catch (Throwable th) {
                th = th;
                closeConnection(inputStream, httpURLConnection);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
    }

    private void closeConnection(InputStream inputStream, HttpURLConnection httpURLConnection) throws IOException {
        if (inputStream != null) {
            Closeables.close(inputStream, true);
            httpURLConnection.disconnect();
        }
    }
}
