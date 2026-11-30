package com.baidu.mapapi.http;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.text.TextUtils;
import com.baidu.mapapi.JNIInitializer;
import com.baidu.mapapi.common.Logger;
import com.baidu.mapapi.http.wrapper.FileWrapper;
import com.baidu.mapapi.http.wrapper.HttpManager;
import com.baidu.mapsdkplatform.comapi.util.g;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class HttpClient {
    public static final String BOUNDRYSTR = "bd_map_sdk_cc";
    public static final String ENDFLAG = "--";
    public static final String FILE_TEMPLATE = "Content-Disposition: form-data; name=\"%s\"; filename=\"%s\"";
    public static final String NEWLINE = "\r\n";
    public static final String PARAM_TEMPLATE = "Content-Disposition: form-data; name=\"%s\"";
    public static boolean isHttpsEnable = true;
    private HttpURLConnection c;
    private final String f;
    private ProtoResultCallback g;
    private HttpHeader h;
    private String a = null;
    private String b = null;
    private int d = androidx.media3.exoplayer.trackselection.a.DEFAULT_MIN_DURATION_FOR_QUALITY_INCREASE_MS;
    private int e = androidx.media3.exoplayer.trackselection.a.DEFAULT_MIN_DURATION_FOR_QUALITY_INCREASE_MS;

    public static class HttpHeader {
        private String a;
        private String b;
        private String c;
        private String d;
        private Map<String, Object> e;

        public HttpHeader() {
        }

        public String getAccept() {
            return this.d;
        }

        public String getCharset() {
            return this.b;
        }

        public String getConnection() {
            return this.a;
        }

        public String getContentType() {
            return this.c;
        }

        public Map<String, Object> getCustom() {
            return this.e;
        }

        public HttpHeader setAccept(String str) {
            this.d = str;
            return this;
        }

        public HttpHeader setCharset(String str) {
            this.b = str;
            return this;
        }

        public HttpHeader setConnection(String str) {
            this.a = str;
            return this;
        }

        public HttpHeader setContentType(String str) {
            this.c = str;
            return this;
        }

        public HttpHeader setCustom(Map<String, Object> map) {
            this.e = map;
            return this;
        }

        public HttpHeader(String str, String str2, String str3, String str4) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
        }
    }

    public enum HttpStateError {
        NO_ERROR,
        NETWORK_ERROR,
        INNER_ERROR,
        REQUEST_ERROR,
        SERVER_ERROR
    }

    public static abstract class ProtoResultCallback {
        public abstract void onFailed(HttpStateError httpStateError);

        public abstract void onSuccess(String str);
    }

    private static class b implements HostnameVerifier {
        private b() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession);
        }
    }

    public HttpClient(String str) {
        this.f = str;
    }

    private HttpURLConnection a() {
        HttpURLConnection httpURLConnection;
        try {
            URL url = new URL(this.a);
            if (isHttpsEnable) {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) URLConnectionInstrumentation.openConnection(url.openConnection());
                httpsURLConnection.setHostnameVerifier(new b());
                httpURLConnection = httpsURLConnection;
            } else {
                httpURLConnection = (HttpURLConnection) URLConnectionInstrumentation.openConnection(url.openConnection());
            }
            httpURLConnection.setRequestMethod(this.f);
            httpURLConnection.setDoOutput(!HttpManager.HTTP_GET.equalsIgnoreCase(this.f));
            httpURLConnection.setDoInput(true);
            httpURLConnection.setConnectTimeout(this.d);
            httpURLConnection.setReadTimeout(this.e);
            a(httpURLConnection);
            return httpURLConnection;
        } catch (Exception e) {
            LogInstrumentation.e("HttpClient", "url connect failed");
            if (Logger.debugEnable()) {
                e.printStackTrace();
            } else {
                Logger.logW("HttpClient", e.getMessage());
            }
            return null;
        }
    }

    public static String getAuthToken() {
        return g.F;
    }

    public static String getPhoneInfo() {
        return g.h();
    }

    public static Map<String, String> getPhoneInfoRaw() {
        return g.j();
    }

    protected boolean checkNetwork() {
        NetworkCapabilities networkCapabilities;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) JNIInitializer.getCachedContext().getSystemService("connectivity");
            return (connectivityManager == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) == null || !networkCapabilities.hasCapability(12)) ? false : true;
        } catch (Exception e) {
            if (Logger.debugEnable()) {
                e.printStackTrace();
            } else {
                Logger.logW("HttpClient", e.getMessage());
            }
            e.printStackTrace();
            return false;
        }
    }

    public void request(String str) throws Throwable {
        request(str, null, null, null);
    }

    public void setHeader(HttpHeader httpHeader) {
        this.h = httpHeader;
    }

    public void setMaxTimeOut(int i) {
        this.d = i;
    }

    public void setReadTimeOut(int i) {
        this.e = i;
    }

    /* JADX WARN: Code duplicated, block: B:88:0x0162 A[Catch: all -> 0x00aa, TryCatch #5 {all -> 0x00aa, blocks: (B:34:0x0099, B:35:0x009e, B:37:0x00a5, B:42:0x00b0, B:86:0x015c, B:88:0x0162, B:90:0x016d, B:92:0x0176, B:93:0x017b, B:89:0x0166), top: B:118:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0166 A[Catch: all -> 0x00aa, TryCatch #5 {all -> 0x00aa, blocks: (B:34:0x0099, B:35:0x009e, B:37:0x00a5, B:42:0x00b0, B:86:0x015c, B:88:0x0162, B:90:0x016d, B:92:0x0176, B:93:0x017b, B:89:0x0166), top: B:118:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0176 A[Catch: all -> 0x00aa, TryCatch #5 {all -> 0x00aa, blocks: (B:34:0x0099, B:35:0x009e, B:37:0x00a5, B:42:0x00b0, B:86:0x015c, B:88:0x0162, B:90:0x016d, B:92:0x0176, B:93:0x017b, B:89:0x0166), top: B:118:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0190 A[Catch: Exception -> 0x00bf, TryCatch #1 {Exception -> 0x00bf, blocks: (B:28:0x0072, B:44:0x00b8, B:47:0x00c2, B:49:0x00c6, B:103:0x0198, B:104:0x019e, B:106:0x01a2, B:107:0x01a5, B:96:0x0186, B:97:0x018c, B:99:0x0190, B:81:0x0150, B:83:0x0154), top: B:117:0x0072 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v15, types: [int] */
    /* JADX WARN: Type inference failed for: r6v23, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    public HttpResponse request(String str, String str2, String str3, Map<String, List<FileWrapper>> map) throws Throwable {
        BufferedReader bufferedReader;
        Throwable th2;
        ?? r10;
        ?? r11;
        Exception e;
        ?? inputStream;
        ProtoResultCallback protoResultCallback;
        HttpURLConnection httpURLConnection;
        HttpStateError httpStateError;
        this.a = str;
        if (str2 != null && !str2.isEmpty()) {
            this.a += "?" + str2;
        }
        if (!checkNetwork()) {
            ProtoResultCallback protoResultCallback2 = this.g;
            if (protoResultCallback2 != null) {
                protoResultCallback2.onFailed(HttpStateError.NETWORK_ERROR);
            }
            return new HttpResponse(HttpStateError.NETWORK_ERROR);
        }
        HttpURLConnection httpURLConnectionA = a();
        this.c = httpURLConnectionA;
        if (httpURLConnectionA == null) {
            LogInstrumentation.e("HttpClient", "url connection failed");
            ProtoResultCallback protoResultCallback3 = this.g;
            if (protoResultCallback3 != null) {
                protoResultCallback3.onFailed(HttpStateError.INNER_ERROR);
            }
            return new HttpResponse(HttpStateError.INNER_ERROR);
        }
        if (TextUtils.isEmpty(this.a)) {
            ProtoResultCallback protoResultCallback4 = this.g;
            if (protoResultCallback4 != null) {
                protoResultCallback4.onFailed(HttpStateError.REQUEST_ERROR);
            }
            return new HttpResponse(HttpStateError.REQUEST_ERROR);
        }
        try {
            this.c.connect();
            a(this.c, str3, map);
            try {
                ?? responseCode = this.c.getResponseCode();
                try {
                    if (200 != responseCode) {
                        LogInstrumentation.e("HttpClient", "responseCode is: " + responseCode);
                        if (responseCode >= 500) {
                            httpStateError = HttpStateError.SERVER_ERROR;
                        } else {
                            httpStateError = responseCode >= 400 ? HttpStateError.REQUEST_ERROR : HttpStateError.INNER_ERROR;
                        }
                        if (Logger.debugEnable()) {
                            Logger.logW("HttpClient", this.c.getErrorStream().toString());
                        } else {
                            Logger.logW("HttpClient", "Get response from server failed, http response code=" + responseCode + ", error=" + httpStateError);
                        }
                        ProtoResultCallback protoResultCallback5 = this.g;
                        if (protoResultCallback5 != null) {
                            protoResultCallback5.onFailed(httpStateError);
                        }
                        HttpResponse httpResponse = new HttpResponse(httpStateError);
                        HttpURLConnection httpURLConnection2 = this.c;
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        return httpResponse;
                    }
                    inputStream = this.c.getInputStream();
                    bufferedReader = new BufferedReader(new InputStreamReader((InputStream) inputStream, "UTF-8"));
                    try {
                        try {
                            StringBuffer stringBuffer = new StringBuffer();
                            while (true) {
                                int i = bufferedReader.read();
                                if (i == -1) {
                                    break;
                                }
                                stringBuffer.append((char) i);
                                th2 = th;
                                r10 = inputStream;
                                if (r10 != 0 && bufferedReader != null) {
                                    bufferedReader.close();
                                    r10.close();
                                }
                                HttpURLConnection httpURLConnection3 = this.c;
                                if (httpURLConnection3 != null) {
                                    httpURLConnection3.disconnect();
                                }
                                throw th2;
                            }
                            this.b = stringBuffer.toString();
                            if (inputStream != 0) {
                                bufferedReader.close();
                                inputStream.close();
                            }
                            HttpURLConnection httpURLConnection4 = this.c;
                            if (httpURLConnection4 != null) {
                                httpURLConnection4.disconnect();
                            }
                            ProtoResultCallback protoResultCallback6 = this.g;
                            if (protoResultCallback6 != null) {
                                protoResultCallback6.onSuccess(this.b);
                            }
                            return new HttpResponse(this.b);
                        } catch (Exception e2) {
                            e = e2;
                            inputStream = inputStream;
                            if (Logger.debugEnable()) {
                                e.printStackTrace();
                            } else {
                                Logger.logW("HttpClient", e.getMessage());
                            }
                            LogInstrumentation.e("HttpClient", "Catch exception. INNER_ERROR", e);
                            protoResultCallback = this.g;
                            if (protoResultCallback != null) {
                                protoResultCallback.onFailed(HttpStateError.INNER_ERROR);
                            }
                            HttpResponse httpResponse2 = new HttpResponse(HttpStateError.INNER_ERROR);
                            if (inputStream != 0 && bufferedReader != null) {
                                bufferedReader.close();
                                inputStream.close();
                            }
                            httpURLConnection = this.c;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            return httpResponse2;
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        r10 = inputStream;
                    }
                } catch (Exception e3) {
                    r11 = responseCode;
                    e = e3;
                    ?? r2 = r11;
                    bufferedReader = null;
                    e = e;
                    inputStream = r2;
                    if (Logger.debugEnable()) {
                        e.printStackTrace();
                    } else {
                        Logger.logW("HttpClient", e.getMessage());
                    }
                    LogInstrumentation.e("HttpClient", "Catch exception. INNER_ERROR", e);
                    protoResultCallback = this.g;
                    if (protoResultCallback != null) {
                        protoResultCallback.onFailed(HttpStateError.INNER_ERROR);
                    }
                    HttpResponse httpResponse3 = new HttpResponse(HttpStateError.INNER_ERROR);
                    if (inputStream != 0) {
                        bufferedReader.close();
                        inputStream.close();
                    }
                    httpURLConnection = this.c;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return httpResponse3;
                } catch (Throwable th4) {
                    bufferedReader = null;
                    th2 = th4;
                    r10 = responseCode;
                }
            } catch (Exception e4) {
                e = e4;
                r11 = 0;
            } catch (Throwable th5) {
                bufferedReader = null;
                th2 = th5;
                r10 = 0;
            }
        } catch (Exception e5) {
            if (Logger.debugEnable()) {
                e5.printStackTrace();
            } else {
                Logger.logW("HttpClient", e5.getMessage());
            }
            LogInstrumentation.e("HttpClient", "Catch connection exception, INNER_ERROR", e5);
            ProtoResultCallback protoResultCallback7 = this.g;
            if (protoResultCallback7 != null) {
                protoResultCallback7.onFailed(HttpStateError.INNER_ERROR);
            }
            return new HttpResponse(HttpStateError.INNER_ERROR);
        }
    }

    public static class HttpResponse {
        private String a;
        private HttpStateError b;

        public HttpResponse(String str) {
            this.a = str;
            this.b = HttpStateError.NO_ERROR;
        }

        public String getData() {
            return this.a;
        }

        public HttpStateError getError() {
            return this.b;
        }

        public void setData(String str) {
            this.a = str;
        }

        public void setError(HttpStateError httpStateError) {
            this.b = httpStateError;
        }

        public HttpResponse(HttpStateError httpStateError) {
            this.b = httpStateError;
        }
    }

    public HttpClient(String str, ProtoResultCallback protoResultCallback) {
        this.f = str;
        this.g = protoResultCallback;
    }

    private void a(HttpURLConnection httpURLConnection) {
        HttpHeader httpHeader = this.h;
        if (httpHeader == null || httpURLConnection == null) {
            return;
        }
        if (httpHeader.getConnection() != null && !this.h.getConnection().isEmpty()) {
            httpURLConnection.setRequestProperty("Connection", this.h.getConnection());
        }
        if (this.h.getCharset() != null && !this.h.getCharset().isEmpty()) {
            httpURLConnection.setRequestProperty("Charset", this.h.getCharset());
        }
        if (this.h.getContentType() != null && !this.h.getContentType().isEmpty()) {
            httpURLConnection.setRequestProperty("Content-Type", this.h.getContentType());
        }
        if (this.h.getAccept() != null && !this.h.getAccept().isEmpty()) {
            httpURLConnection.setRequestProperty("accept", this.h.getAccept());
        }
        Map<String, Object> custom = this.h.getCustom();
        if (custom == null || custom.isEmpty()) {
            return;
        }
        for (Map.Entry<String, Object> entry : custom.entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), String.valueOf(entry.getValue()));
        }
    }

    private void a(HttpURLConnection httpURLConnection, String str, Map<String, List<FileWrapper>> map) {
        if (HttpManager.HTTP_GET.equalsIgnoreCase(this.f)) {
            return;
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            a(str, outputStream);
            a(map, outputStream);
            if (TextUtils.equals(this.h.getContentType(), "multipart/form-data;boundary=bd_map_sdk_cc")) {
                outputStream.write("--bd_map_sdk_cc--\r\n".getBytes());
            }
            outputStream.flush();
            outputStream.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void a(String str, OutputStream outputStream) throws IOException {
        if (str == null || str.isEmpty()) {
            return;
        }
        outputStream.write(str.getBytes());
    }

    private void a(Map<String, List<FileWrapper>> map, OutputStream outputStream) throws IOException {
        if (map == null || map.isEmpty()) {
            return;
        }
        for (Map.Entry<String, List<FileWrapper>> entry : map.entrySet()) {
            for (FileWrapper fileWrapper : entry.getValue()) {
                if (fileWrapper.getRawFile() != null) {
                    File rawFile = fileWrapper.getRawFile();
                    outputStream.write(("--bd_map_sdk_cc\r\n" + String.format(FILE_TEMPLATE, entry.getKey(), rawFile.getName()) + NEWLINE + String.format("Content-Type: %s", URLConnection.getFileNameMap().getContentTypeFor(rawFile.getName())) + NEWLINE + NEWLINE).getBytes());
                    a(rawFile, outputStream);
                    outputStream.write(NEWLINE.getBytes());
                } else {
                    byte[] file = fileWrapper.getFile();
                    String mimeType = fileWrapper.getMimeType();
                    String name = fileWrapper.getName();
                    if (file != null && file.length > 0 && !TextUtils.isEmpty(mimeType) && !TextUtils.isEmpty(name)) {
                        outputStream.write(("--bd_map_sdk_cc\r\n" + String.format(FILE_TEMPLATE, entry.getKey(), name) + NEWLINE + String.format("Content-Type: %s", mimeType) + NEWLINE + NEWLINE).getBytes());
                        outputStream.write(file);
                        outputStream.write(NEWLINE.getBytes());
                    }
                }
            }
        }
    }

    private void a(File file, OutputStream outputStream) throws IOException {
        int i;
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[BmLocated.HALF_TOP];
        do {
            i = fileInputStream.read(bArr);
            if (i > 0) {
                outputStream.write(bArr, 0, i);
            }
        } while (i > 0);
        fileInputStream.close();
    }
}
