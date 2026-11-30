package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.id.android.ui.IdentityActivity;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class LegacyRequestHandler {
    private static final int BUF_SIZE = 1024;
    private static final int CONNECTION_TIMEOUT = 2000;
    private static final String DEFAULT_ENCODING = "UTF-8";
    private static final int MAX_REDIRECT_COUNT = 21;
    private static final int TO_MILLI = 1000;

    protected interface HeaderCallback {
        void call(Map<String, List<String>> map);
    }

    LegacyRequestHandler() {
    }

    protected static byte[] retrieveData(String str, final Map<String, String> map, int i, String str2) {
        Callable<Map<String, String>> callable = new Callable<Map<String, String>>() { // from class: com.adobe.marketing.mobile.LegacyRequestHandler.1
            @Override // java.util.concurrent.Callable
            public Map<String, String> call() throws Exception {
                return map;
            }
        };
        if (map == null) {
            callable = null;
        }
        return retrieveData(str, i, str2, callable, null);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x018b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0176 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x014f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0190 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0128 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0123  */
    /* JADX WARN: Code duplicated, block: B:81:0x014a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0171  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r11v0, types: [int] */
    protected static byte[] retrieveData(String str, int i, String str2, Callable<Map<String, String>> callable, HeaderCallback headerCallback) throws Throwable {
        InputStream inputStream;
        InputStream inputStream2;
        InputStream inputStream3;
        Map<String, String> mapCall;
        ?? r0 = 0;
        r0 = 0;
        String externalForm = str;
        HttpURLConnection httpURLConnection = null;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            try {
                if (i2 > MAX_REDIRECT_COUNT) {
                    LegacyStaticMethods.logErrorFormat("%s - Too many redirects for (%s) - %d", str2, str, Integer.valueOf(i2));
                    break;
                }
                try {
                    HttpURLConnection httpURLConnection2 = (HttpURLConnection) URLConnectionInstrumentation.openConnection(new URL(externalForm).openConnection());
                    try {
                        httpURLConnection2.setConnectTimeout(2000);
                        httpURLConnection2.setReadTimeout(i);
                        httpURLConnection2.setInstanceFollowRedirects(false);
                        httpURLConnection2.setRequestProperty("Accept-Language", LegacyStaticMethods.getDefaultAcceptLanguage());
                        httpURLConnection2.setRequestProperty("User-Agent", LegacyStaticMethods.getDefaultUserAgent());
                        if (callable != null && (mapCall = callable.call()) != null) {
                            for (Map.Entry<String, String> entry : mapCall.entrySet()) {
                                httpURLConnection2.setRequestProperty(entry.getKey(), entry.getValue());
                            }
                        }
                        int responseCode = httpURLConnection2.getResponseCode();
                        if (headerCallback != null) {
                            headerCallback.call(httpURLConnection2.getHeaderFields());
                        }
                        if (responseCode != 301 && responseCode != 302) {
                            i3 = responseCode;
                            httpURLConnection = httpURLConnection2;
                            break;
                        }
                        i2++;
                        externalForm = new URL(new URL(externalForm), httpURLConnection2.getHeaderField("Location")).toExternalForm();
                        i3 = responseCode;
                        httpURLConnection = httpURLConnection2;
                    } catch (IOException e) {
                        e = e;
                        inputStream3 = null;
                        httpURLConnection = httpURLConnection2;
                        LegacyStaticMethods.logWarningFormat("%s - IOException while sending request (%s)", str2, e.getLocalizedMessage());
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        if (inputStream3 != null) {
                            try {
                                inputStream3.close();
                            } catch (IOException e2) {
                                LegacyStaticMethods.logWarningFormat("%s - Unable to close stream (%s)", str2, e2.getLocalizedMessage());
                            }
                        }
                        return null;
                    } catch (Error e3) {
                        e = e3;
                        inputStream2 = null;
                        httpURLConnection = httpURLConnection2;
                        LegacyStaticMethods.logWarningFormat("%s - Unexpected error while sending request (%s)", str2, e.getLocalizedMessage());
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        if (inputStream2 != null) {
                            try {
                                inputStream2.close();
                            } catch (IOException e4) {
                                LegacyStaticMethods.logWarningFormat("%s - Unable to close stream (%s)", str2, e4.getLocalizedMessage());
                            }
                        }
                        return null;
                    } catch (Exception e5) {
                        e = e5;
                        inputStream = null;
                        httpURLConnection = httpURLConnection2;
                        LegacyStaticMethods.logWarningFormat("%s - Exception while sending request (%s)", str2, e.getLocalizedMessage());
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e6) {
                                LegacyStaticMethods.logWarningFormat("%s - Unable to close stream (%s)", str2, e6.getLocalizedMessage());
                            }
                        }
                        return null;
                    } catch (Throwable th) {
                        th = th;
                        httpURLConnection = httpURLConnection2;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        if (r0 != 0) {
                            try {
                                r0.close();
                            } catch (IOException e7) {
                                LegacyStaticMethods.logWarningFormat("%s - Unable to close stream (%s)", str2, e7.getLocalizedMessage());
                            }
                        }
                        throw th;
                    }
                } catch (IOException e8) {
                    e = e8;
                    inputStream3 = null;
                } catch (Error e9) {
                    e = e9;
                    inputStream2 = null;
                } catch (Exception e10) {
                    e = e10;
                    inputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                r0 = i;
            }
        }
        if (i3 != 200) {
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            return null;
        }
        InputStream inputStream4 = httpURLConnection.getInputStream();
        try {
            byte[] bArr = new byte[BUF_SIZE];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                int i4 = inputStream4.read(bArr);
                if (i4 == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i4);
            }
            inputStream4.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            if (inputStream4 != null) {
                try {
                    inputStream4.close();
                    return byteArray;
                } catch (IOException e11) {
                    LegacyStaticMethods.logWarningFormat("%s - Unable to close stream (%s)", str2, e11.getLocalizedMessage());
                }
            }
            return byteArray;
        } catch (IOException e12) {
            inputStream3 = inputStream4;
            e = e12;
            LegacyStaticMethods.logWarningFormat("%s - IOException while sending request (%s)", str2, e.getLocalizedMessage());
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            if (inputStream3 != null) {
                inputStream3.close();
            }
            return null;
        } catch (Error e13) {
            inputStream2 = inputStream4;
            e = e13;
            LegacyStaticMethods.logWarningFormat("%s - Unexpected error while sending request (%s)", str2, e.getLocalizedMessage());
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            if (inputStream2 != null) {
                inputStream2.close();
            }
            return null;
        } catch (Exception e14) {
            inputStream = inputStream4;
            e = e14;
            LegacyStaticMethods.logWarningFormat("%s - Exception while sending request (%s)", str2, e.getLocalizedMessage());
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            if (inputStream != null) {
                inputStream.close();
            }
            return null;
        } catch (Throwable th4) {
            r0 = inputStream4;
            th = th4;
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            if (r0 != 0) {
                r0.close();
            }
            throw th;
        }
    }

    protected static void sendGenericRequest(String str, Map<String, String> map, int i, String str2) {
        if (str == null) {
            return;
        }
        try {
            HttpURLConnection httpURLConnectionRequestConnect = requestConnect(str);
            if (httpURLConnectionRequestConnect != null) {
                httpURLConnectionRequestConnect.setConnectTimeout(i);
                httpURLConnectionRequestConnect.setReadTimeout(i);
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        String value = entry.getValue();
                        if (value.trim().length() > 0) {
                            httpURLConnectionRequestConnect.setRequestProperty(entry.getKey(), value);
                        }
                    }
                }
                LegacyStaticMethods.logDebugFormat("%s - Request Sent(%s)", str2, str);
                httpURLConnectionRequestConnect.getResponseCode();
                httpURLConnectionRequestConnect.getInputStream().close();
                httpURLConnectionRequestConnect.disconnect();
            }
        } catch (SocketTimeoutException unused) {
            LegacyStaticMethods.logWarningFormat("%s - Timed out sending request(%s)", str2, str);
        } catch (IOException e) {
            LegacyStaticMethods.logWarningFormat("%s - IOException while sending request, may retry(%s)", str2, e.getLocalizedMessage());
        } catch (Error e2) {
            LegacyStaticMethods.logWarningFormat("%s - Exception while attempting to send hit, will not retry(%s)", str2, e2.getLocalizedMessage());
        } catch (Exception e3) {
            LegacyStaticMethods.logWarningFormat("%s - Exception while attempting to send hit, will not retry(%s)", str2, e3.getLocalizedMessage());
        }
    }

    protected static byte[] retrieveAnalyticsRequestData(String str, String str2, Map<String, String> map, int i, String str3) {
        HttpURLConnection httpURLConnectionRequestConnect;
        if (str == null || (httpURLConnectionRequestConnect = requestConnect(str)) == null) {
            return null;
        }
        try {
            httpURLConnectionRequestConnect.setConnectTimeout(i);
            httpURLConnectionRequestConnect.setReadTimeout(i);
            httpURLConnectionRequestConnect.setRequestMethod(AssuranceConstants.BlobKeys.UPLOAD_HTTP_METHOD);
            if (!LegacyMobileConfig.getInstance().getSSL()) {
                httpURLConnectionRequestConnect.setRequestProperty("connection", "close");
            }
            byte[] bytes = str2.getBytes("UTF-8");
            httpURLConnectionRequestConnect.setFixedLengthStreamingMode(bytes.length);
            httpURLConnectionRequestConnect.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    httpURLConnectionRequestConnect.setRequestProperty(entry.getKey(), entry.getValue());
                }
            }
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnectionRequestConnect.getOutputStream());
            bufferedOutputStream.write(bytes);
            bufferedOutputStream.close();
            InputStream inputStream = httpURLConnectionRequestConnect.getInputStream();
            byte[] bArr = new byte[BUF_SIZE];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            if (LegacyMobileConfig.getInstance().getSSL() || httpURLConnectionRequestConnect.getResponseCode() == 200) {
                while (true) {
                    int i2 = inputStream.read(bArr);
                    if (i2 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i2);
                }
            }
            inputStream.close();
            LegacyStaticMethods.logDebugFormat("%s - Request Sent(%s)", str3, str2);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            LegacyStaticMethods.logDebugFormat("%s - IOException while sending request, may retry(%s)", str3, e.getLocalizedMessage());
            return null;
        } catch (Exception e2) {
            LegacyStaticMethods.logErrorFormat("%s - Exception while attempting to send hit, will not retry(%s)", str3, e2.getLocalizedMessage());
            return new byte[0];
        } catch (Error e3) {
            LegacyStaticMethods.logErrorFormat("%s - Exception while attempting to send hit, will not retry(%s)", str3, e3.getLocalizedMessage());
            return new byte[0];
        } catch (SocketTimeoutException unused) {
            LegacyStaticMethods.logDebugFormat("%s - Timed out sending request(%s)", str3, str2);
            return null;
        } finally {
            if (!LegacyMobileConfig.getInstance().getSSL()) {
                httpURLConnectionRequestConnect.disconnect();
            }
        }
    }

    protected static boolean sendThirdPartyRequest(String str, String str2, Map<String, String> map, int i, String str3, String str4) {
        HttpURLConnection httpURLConnectionRequestConnect;
        if (str == null || (httpURLConnectionRequestConnect = requestConnect(str)) == null) {
            return false;
        }
        try {
            httpURLConnectionRequestConnect.setConnectTimeout(i);
            httpURLConnectionRequestConnect.setReadTimeout(i);
            httpURLConnectionRequestConnect.setRequestMethod("GET");
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    httpURLConnectionRequestConnect.setRequestProperty(entry.getKey(), entry.getValue());
                }
            }
            if (str2 != null && str2.length() > 0) {
                httpURLConnectionRequestConnect.setRequestMethod(AssuranceConstants.BlobKeys.UPLOAD_HTTP_METHOD);
                String str5 = (str3 == null || str3.length() <= 0) ? "application/x-www-form-urlencoded" : str3;
                byte[] bytes = str2.getBytes("UTF-8");
                httpURLConnectionRequestConnect.setFixedLengthStreamingMode(bytes.length);
                httpURLConnectionRequestConnect.setRequestProperty("Content-Type", str5);
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnectionRequestConnect.getOutputStream());
                bufferedOutputStream.write(bytes);
                bufferedOutputStream.close();
            }
            InputStream inputStream = httpURLConnectionRequestConnect.getInputStream();
            while (inputStream.read(new byte[10]) > 0) {
            }
            inputStream.close();
            LegacyStaticMethods.logDebugFormat("%s - Successfully forwarded hit (%s body: %s type: %s)", str4, str, str2, str3);
            return true;
        } catch (Error e) {
            LegacyStaticMethods.logErrorFormat("%s - Exception while attempting to send hit, will not retry (%s)", str4, e.getLocalizedMessage());
            return true;
        } catch (SocketTimeoutException unused) {
            LegacyStaticMethods.logDebugFormat("%s - Timed out sending request (%s)", str4, str2);
            return false;
        } catch (IOException e2) {
            LegacyStaticMethods.logDebugFormat("%s - IOException while sending request, will not retry (%s)", str4, e2.getLocalizedMessage());
            return true;
        } catch (Exception e3) {
            LegacyStaticMethods.logErrorFormat("%s - Exception while attempting to send hit, will not retry (%s)", str4, e3.getLocalizedMessage());
            return true;
        }
    }

    protected static HttpURLConnection requestConnect(String str) {
        try {
            return (HttpURLConnection) URLConnectionInstrumentation.openConnection(new URL(str).openConnection());
        } catch (Exception e) {
            LegacyStaticMethods.logErrorFormat("Adobe Mobile - Exception opening URL(%s)", e.getLocalizedMessage());
            return null;
        }
    }

    protected static LegacyNetworkObject retrieveNetworkObject(String str, String str2, String str3, String str4, int i, String str5, String str6, String str7) {
        HttpURLConnection httpURLConnectionRequestConnect = requestConnect(str);
        InputStream inputStream = null;
        if (httpURLConnectionRequestConnect == null) {
            return null;
        }
        LegacyNetworkObject legacyNetworkObject = new LegacyNetworkObject();
        try {
            try {
                try {
                    try {
                        httpURLConnectionRequestConnect.setRequestMethod(str2);
                        int i2 = i * 1000;
                        httpURLConnectionRequestConnect.setReadTimeout(i2);
                        httpURLConnectionRequestConnect.setConnectTimeout(i2);
                        if (str5 != null && !str5.isEmpty()) {
                            httpURLConnectionRequestConnect.setRequestProperty("Content-Type", str5);
                        }
                        if (str3 != null && !str3.isEmpty()) {
                            httpURLConnectionRequestConnect.setRequestProperty("Accept", str3);
                        }
                        httpURLConnectionRequestConnect.setRequestProperty("Accept-Encoding", IdentityActivity.ROOT_VIEW_DESCRIPTION);
                        httpURLConnectionRequestConnect.setRequestProperty("Accept-Language", LegacyStaticMethods.getDefaultAcceptLanguage());
                        httpURLConnectionRequestConnect.setRequestProperty("User-Agent", LegacyStaticMethods.getDefaultUserAgent());
                        if (str7 != null && !str7.isEmpty()) {
                            httpURLConnectionRequestConnect.setRequestProperty("session-id", str7);
                        }
                        if (str2 != null && (str2.equalsIgnoreCase(AssuranceConstants.BlobKeys.UPLOAD_HTTP_METHOD) || str2.equalsIgnoreCase("PUT"))) {
                            httpURLConnectionRequestConnect.setDoOutput(true);
                        }
                        if (str4 != null && !str4.isEmpty()) {
                            byte[] bytes = str4.getBytes("UTF-8");
                            httpURLConnectionRequestConnect.setFixedLengthStreamingMode(bytes.length);
                            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnectionRequestConnect.getOutputStream());
                            bufferedOutputStream.write(bytes);
                            bufferedOutputStream.close();
                        }
                        legacyNetworkObject.responseCode = httpURLConnectionRequestConnect.getResponseCode();
                        inputStream = httpURLConnectionRequestConnect.getInputStream();
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            sb.append(line);
                        }
                        legacyNetworkObject.response = sb.toString();
                        legacyNetworkObject.responseHeaders = httpURLConnectionRequestConnect.getHeaderFields();
                        httpURLConnectionRequestConnect.disconnect();
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                                return legacyNetworkObject;
                            } catch (IOException e) {
                                LegacyStaticMethods.logWarningFormat("%s - Unable to close stream (%s)", str6, e.getLocalizedMessage());
                            }
                        }
                    } catch (ProtocolException e2) {
                        LegacyStaticMethods.logErrorFormat("%s - ProtocolException while trying to get content (%s)", str6, e2);
                        httpURLConnectionRequestConnect.disconnect();
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e3) {
                                LegacyStaticMethods.logWarningFormat("%s - Unable to close stream (%s)", str6, e3.getLocalizedMessage());
                            }
                        }
                    }
                } catch (Error e4) {
                    LegacyStaticMethods.logErrorFormat("%s - Exception while trying to get content (%s)", str6, e4);
                    httpURLConnectionRequestConnect.disconnect();
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e5) {
                            LegacyStaticMethods.logWarningFormat("%s - Unable to close stream (%s)", str6, e5.getLocalizedMessage());
                        }
                    }
                } catch (Exception e6) {
                    LegacyStaticMethods.logErrorFormat("%s - Exception while trying to get content (%s)", str6, e6.getLocalizedMessage());
                    httpURLConnectionRequestConnect.disconnect();
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e7) {
                            LegacyStaticMethods.logWarningFormat("%s - Unable to close stream (%s)", str6, e7.getLocalizedMessage());
                        }
                    }
                }
            } catch (IOException e8) {
                LegacyStaticMethods.logErrorFormat("%s - IOException while trying to get content (%s)", str6, e8);
                httpURLConnectionRequestConnect.disconnect();
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e9) {
                        LegacyStaticMethods.logWarningFormat("%s - Unable to close stream (%s)", str6, e9.getLocalizedMessage());
                    }
                }
            } catch (NullPointerException e10) {
                LegacyStaticMethods.logErrorFormat("%s - NullPointerException while trying to get content (%s)", str6, e10);
                httpURLConnectionRequestConnect.disconnect();
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e11) {
                        LegacyStaticMethods.logWarningFormat("%s - Unable to close stream (%s)", str6, e11.getLocalizedMessage());
                    }
                }
            }
            return legacyNetworkObject;
        } catch (Throwable th) {
            httpURLConnectionRequestConnect.disconnect();
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e12) {
                    LegacyStaticMethods.logWarningFormat("%s - Unable to close stream (%s)", str6, e12.getLocalizedMessage());
                }
            }
            throw th;
        }
    }
}
