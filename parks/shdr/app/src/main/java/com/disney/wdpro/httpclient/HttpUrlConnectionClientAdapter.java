package com.disney.wdpro.httpclient;

import com.google.common.base.Strings;
import com.google.common.io.Closeables;
import com.google.gson.Gson;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class HttpUrlConnectionClientAdapter extends HttpClientAdapter {
    private void interceptException(List list, IOException iOException) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
        }
    }

    private boolean interceptResponse(List list, Response response) {
        Iterator it = list.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                ResponseInterceptor responseInterceptor = (ResponseInterceptor) it.next();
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

    private Object processError(HttpURLConnection httpURLConnection, Class cls) throws Throwable {
        Object obj;
        InputStream inputStream = null;
        Object objFromJson = null;
        InputStream inputStream2 = null;
        try {
            String responseMessage = httpURLConnection.getResponseMessage();
            InputStream errorStream = httpURLConnection.getErrorStream();
            try {
                objFromJson = new Gson().fromJson((Reader) new InputStreamReader(errorStream), cls);
                if ((objFromJson instanceof ServerError) && Strings.isNullOrEmpty(((ServerError) objFromJson).getErrorMessage())) {
                    ((ServerError) objFromJson).setErrorMessage(responseMessage);
                }
                try {
                    Closeables.close(errorStream, true);
                    httpURLConnection.disconnect();
                    return objFromJson;
                } catch (IOException unused) {
                    return objFromJson;
                }
            } catch (Exception unused2) {
                obj = objFromJson;
                inputStream2 = errorStream;
                try {
                    Closeables.close(inputStream2, true);
                    httpURLConnection.disconnect();
                } catch (IOException unused3) {
                }
                return obj;
            } catch (Throwable th) {
                th = th;
                inputStream = errorStream;
                try {
                    Closeables.close(inputStream, true);
                    httpURLConnection.disconnect();
                } catch (IOException unused4) {
                }
                throw th;
            }
        } catch (Exception unused5) {
            obj = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private Object processPayload(HttpURLConnection httpURLConnection, Decoder decoder, Class cls) throws Throwable {
        InputStream inputStream;
        try {
            inputStream = httpURLConnection.getInputStream();
            try {
                Object objDecode = decoder.decode(inputStream, cls);
                Closeables.close(inputStream, true);
                httpURLConnection.disconnect();
                return objDecode;
            } catch (Throwable th) {
                th = th;
                Closeables.close(inputStream, true);
                httpURLConnection.disconnect();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
    }

    protected abstract HttpURLConnection openUrlConnection(URL url);

    @Override // com.disney.wdpro.httpclient.HttpClientAdapter
    public <T> Response submit(Request request, Decoder decoder, Encoder encoder, List<RequestInterceptor> list, List<ResponseInterceptor> list2) throws IOException {
        HttpURLConnection httpURLConnectionOpenUrlConnection;
        Response response;
        boolean zInterceptResponse;
        do {
            try {
                if (HttpApiClient.getLogLevel() != HttpApiClient.LogLevel.NONE) {
                    request.getRetryCount();
                    request.getMethod();
                    request.getUrl();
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
                for (Map.Entry entry : request.getHttpHeaders().entrySet()) {
                    httpURLConnectionOpenUrlConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                if (HttpApiClient.getLogLevel().ordinal() >= HttpApiClient.LogLevel.HEADERS.ordinal()) {
                    new Gson().toJson(httpURLConnectionOpenUrlConnection.getRequestProperties());
                }
                Object requestBody = request.getRequestBody();
                boolean z = true;
                if (requestBody != null) {
                    OutputStream outputStream = null;
                    try {
                        httpURLConnectionOpenUrlConnection.setDoOutput(true);
                        outputStream = httpURLConnectionOpenUrlConnection.getOutputStream();
                        encoder.encode(requestBody, outputStream);
                        Closeables.close(outputStream, true);
                    } catch (Throwable th) {
                        Closeables.close(outputStream, true);
                        throw th;
                    }
                }
                int responseCode = httpURLConnectionOpenUrlConnection.getResponseCode();
                boolean z2 = responseCode >= 200 && responseCode <= 299;
                if (responseCode < 300 || responseCode > 399) {
                    z = false;
                }
                if (!z2 && !z) {
                    response = new Response(processError(httpURLConnectionOpenUrlConnection, request.getErrorPayloadClass()), responseCode, httpURLConnectionOpenUrlConnection.getHeaderFields());
                    zInterceptResponse = interceptResponse(list2, response);
                    if (zInterceptResponse) {
                        request.incrementRetryCount();
                    }
                }
                Response response2 = new Response(processPayload(httpURLConnectionOpenUrlConnection, decoder, request.getResponsePayloadClass()), responseCode, httpURLConnectionOpenUrlConnection.getHeaderFields());
                interceptResponse(list2, response2);
                return response2;
            } catch (IOException e) {
                interceptException(list2, e);
                throw e;
            }
        } while (zInterceptResponse);
        throw new UnSuccessStatusException(response.getStatusCode(), httpURLConnectionOpenUrlConnection.getResponseMessage(), response.getPayload());
    }
}
