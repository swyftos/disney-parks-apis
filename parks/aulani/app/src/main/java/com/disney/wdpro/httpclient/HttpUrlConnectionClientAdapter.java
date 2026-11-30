package com.disney.wdpro.httpclient;

import com.disney.wdpro.dlog.DLog;
import com.google.common.base.Strings;
import com.google.common.io.CharStreams;
import com.google.common.io.Closeables;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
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

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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
        String json;
        do {
            try {
                if (HttpApiClient.getLogLevel() != HttpApiClient.LogLevel.NONE) {
                    DLog.d("HttpClient submit attempt: %d, method: %s %s", Integer.valueOf(request.getRetryCount()), request.getMethod(), request.getUrl());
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
                    StringBuilder sbAppend = new StringBuilder().append("Headers: ");
                    Gson gson = new Gson();
                    Map<String, List<String>> requestProperties = httpURLConnectionOpenUrlConnection.getRequestProperties();
                    if (gson instanceof Gson) {
                        json = GsonInstrumentation.toJson(gson, requestProperties);
                    } else {
                        json = gson.toJson(requestProperties);
                    }
                    DLog.d(sbAppend.append(json).toString(), new Object[0]);
                }
                writeRequestIfNeeded(request, encoder, httpURLConnectionOpenUrlConnection);
                int responseCode = httpURLConnectionOpenUrlConnection.getResponseCode();
                if (!isSuccess(responseCode) && !isRedirect(responseCode)) {
                    response = new Response<>(processError(httpURLConnectionOpenUrlConnection, request.getErrorPayloadClass()), responseCode, httpURLConnectionOpenUrlConnection.getHeaderFields());
                    zInterceptResponse = interceptResponse(list2, response);
                    if (zInterceptResponse) {
                        request.incrementRetryCount();
                    }
                }
                Response<T> response2 = new Response<>(processPayload(httpURLConnectionOpenUrlConnection, decoder, request.getResponsePayloadClass(), list2), responseCode, httpURLConnectionOpenUrlConnection.getHeaderFields());
                interceptResponse(list2, response2);
                return response2;
            } catch (IOException e) {
                interceptException(list2, e);
                throw e;
            }
        } while (zInterceptResponse);
        UnSuccessStatusException unSuccessStatusException = new UnSuccessStatusException(response.getStatusCode(), httpURLConnectionOpenUrlConnection.getResponseMessage(), response.getPayload(), httpURLConnectionOpenUrlConnection.getHeaderFields());
        DLog.e("HttpUrlConnectionClientAdapter server error", unSuccessStatusException);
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

    private Object processError(HttpURLConnection httpURLConnection, Class<?> cls) throws Throwable {
        Object objFromJson;
        Object objFromJson2;
        Object objFromJson3;
        InputStream inputStream = null;
        try {
            InputStream errorStream = httpURLConnection.getErrorStream();
            try {
                InputStreamReader inputStreamReader = new InputStreamReader(errorStream);
                Gson gson = new Gson();
                if (ServerError.class.isAssignableFrom(cls)) {
                    String string = CharStreams.toString(inputStreamReader);
                    try {
                        if (gson instanceof Gson) {
                            objFromJson2 = GsonInstrumentation.fromJson(gson, string, cls);
                        } else {
                            objFromJson2 = gson.fromJson(string, cls);
                        }
                        string = httpURLConnection.getResponseMessage();
                    } catch (JsonParseException e) {
                        DLog.d(e, "JsonParseException caught, proceeding with different reader", new Object[0]);
                        if (!(gson instanceof Gson)) {
                            objFromJson3 = gson.fromJson("{}", cls);
                        } else {
                            objFromJson3 = GsonInstrumentation.fromJson(gson, "{}", cls);
                        }
                        objFromJson2 = objFromJson3;
                    }
                    if (Strings.isNullOrEmpty(((ServerError) objFromJson2).getErrorMessage())) {
                        ((ServerError) objFromJson2).setErrorMessage(string);
                    }
                } else {
                    if (gson instanceof Gson) {
                        objFromJson = GsonInstrumentation.fromJson(gson, inputStreamReader, cls);
                    } else {
                        objFromJson = gson.fromJson(inputStreamReader, cls);
                    }
                    objFromJson2 = objFromJson;
                }
                try {
                    closeConnection(errorStream, httpURLConnection);
                    return objFromJson2;
                } catch (IOException e2) {
                    DLog.d(e2, "There was an error closing the connection", new Object[0]);
                    return objFromJson2;
                }
            } catch (Exception e3) {
                e = e3;
                inputStream = errorStream;
                DLog.d(e, "There was no valid server error JSON coming from the server.", new Object[0]);
                try {
                    closeConnection(inputStream, httpURLConnection);
                } catch (IOException e4) {
                    DLog.d(e4, "There was an error closing the connection", new Object[0]);
                }
                return null;
            } catch (Throwable th) {
                th = th;
                inputStream = errorStream;
                try {
                    closeConnection(inputStream, httpURLConnection);
                } catch (IOException e5) {
                    DLog.d(e5, "There was an error closing the connection", new Object[0]);
                }
                throw th;
            }
        } catch (Exception e6) {
            e = e6;
        }
    }

    private <T> T processPayload(HttpURLConnection httpURLConnection, Decoder decoder, Class<T> cls, List<ResponseInterceptor> list) throws IOException {
        InputStream inputStream = null;
        try {
            Iterator<ResponseInterceptor> it = list.iterator();
            while (it.hasNext()) {
                it.next().responseBodyStart();
            }
            inputStream = httpURLConnection.getInputStream();
            return (T) decoder.decode(inputStream, cls);
        } finally {
            Iterator<ResponseInterceptor> it2 = list.iterator();
            while (it2.hasNext()) {
                it2.next().responseBodyEnd();
            }
            closeConnection(inputStream, httpURLConnection);
        }
    }

    private void closeConnection(InputStream inputStream, HttpURLConnection httpURLConnection) throws IOException {
        if (inputStream != null) {
            Closeables.close(inputStream, true);
            httpURLConnection.disconnect();
        }
    }
}
