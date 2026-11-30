package com.threatmetrix.TrustDefenderMobile;

import android.content.Context;
import android.net.SSLCertificateSocketFactory;
import android.net.SSLSessionCache;
import android.net.http.AndroidHttpClient;
import com.newrelic.agent.android.instrumentation.ApacheInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.SSLPeerUnverifiedException;
import org.apache.http.HeaderElement;
import org.apache.http.HttpEntity;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpRequestBase;
import org.apache.http.client.params.HttpClientParams;
import org.apache.http.conn.scheme.LayeredSocketFactory;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.message.BasicHeader;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
class URLConnection {
    private static final String TAG = URLConnection.class.toString();
    private final AndroidHttpClient m_httpClient;
    private HttpResponse m_response;
    private final ArrayList<BasicHeader> m_headers = new ArrayList<>();
    private TrustDefenderMobile.THMStatusCode m_status = TrustDefenderMobile.THMStatusCode.THM_NotYet;
    private HttpRequestBase m_request = null;

    URLConnection(AndroidHttpClient androidHttpClient) {
        this.m_httpClient = androidHttpClient;
    }

    private void addHeader(String str, String str2) {
        this.m_headers.add(new BasicHeader(str, str2));
    }

    private static String getContentCharSet(HttpEntity httpEntity) {
        NameValuePair parameterByName;
        if (httpEntity.getContentType() == null) {
            return null;
        }
        HeaderElement[] elements = httpEntity.getContentType().getElements();
        if (elements.length <= 0 || (parameterByName = elements[0].getParameterByName("charset")) == null) {
            return null;
        }
        return parameterByName.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0045  */
    /* JADX WARN: Code duplicated, block: B:48:0x0091 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0092  */
    private String getResponseBody() throws Throwable {
        StringBuilder sb;
        IOException iOException;
        String value;
        NameValuePair parameterByName;
        HttpResponse httpResponse = this.m_response;
        if (httpResponse == null) {
            return Utils.Str.EMPTY_STRING;
        }
        HttpEntity entity = httpResponse.getEntity();
        InputStreamReader inputStreamReader = null;
        try {
            try {
                try {
                    InputStream content = entity.getContent();
                    if (content == null) {
                        return Utils.Str.EMPTY_STRING;
                    }
                    if (entity.getContentLength() > 2147483647L) {
                        throw new IllegalArgumentException("HTTP entity too large to be buffered in memory");
                    }
                    if (entity.getContentType() != null) {
                        HeaderElement[] elements = entity.getContentType().getElements();
                        if (elements.length <= 0 || (parameterByName = elements[0].getParameterByName("charset")) == null) {
                            value = null;
                        } else {
                            value = parameterByName.getValue();
                        }
                    } else {
                        value = null;
                    }
                    if (value == null) {
                        value = "ISO-8859-1";
                    }
                    InputStreamReader inputStreamReader2 = new InputStreamReader(content, value);
                    try {
                        try {
                            sb = new StringBuilder();
                            try {
                                char[] cArr = new char[1024];
                                while (true) {
                                    int i = inputStreamReader2.read(cArr);
                                    if (i == -1) {
                                        break;
                                    }
                                    sb.append(cArr, 0, i);
                                }
                                entity.consumeContent();
                                inputStreamReader2.close();
                            } catch (IOException e) {
                                iOException = e;
                                inputStreamReader = inputStreamReader2;
                                LogInstrumentation.e(TAG, "Failed to fetch", iOException);
                                iOException.printStackTrace();
                                if (inputStreamReader != null) {
                                    entity.consumeContent();
                                    inputStreamReader.close();
                                }
                                if (sb == null) {
                                    return Utils.Str.EMPTY_STRING;
                                }
                                return sb.toString();
                            }
                        } catch (Throwable th) {
                            th = th;
                            inputStreamReader = inputStreamReader2;
                            if (inputStreamReader != null) {
                                try {
                                    entity.consumeContent();
                                    inputStreamReader.close();
                                } catch (IOException unused) {
                                }
                            }
                            throw th;
                        }
                    } catch (IOException e2) {
                        iOException = e2;
                        sb = null;
                    }
                    if (sb == null) {
                        return Utils.Str.EMPTY_STRING;
                    }
                    return sb.toString();
                } catch (IOException e3) {
                    iOException = e3;
                    sb = null;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException unused2) {
        }
    }

    private void go(HttpRequestBase httpRequestBase) {
        synchronized (this) {
            this.m_request = httpRequestBase;
        }
        Iterator<BasicHeader> it = this.m_headers.iterator();
        while (it.hasNext()) {
            this.m_request.addHeader(it.next());
        }
        HttpClientParams.setRedirecting(this.m_request.getParams(), true);
        ProxyWrapper proxyWrapper = new ProxyWrapper();
        if (proxyWrapper.getHost() == null || proxyWrapper.getHost().isEmpty()) {
            this.m_httpClient.getParams().setParameter("http.route.default-proxy", null);
        } else {
            this.m_httpClient.getParams().setParameter("http.route.default-proxy", new HttpHost(proxyWrapper.getHost(), proxyWrapper.getPort()));
        }
        try {
            AndroidHttpClient androidHttpClient = this.m_httpClient;
            HttpRequestBase httpRequestBase2 = this.m_request;
            this.m_response = androidHttpClient == null ? androidHttpClient.execute(httpRequestBase2) : ApacheInstrumentation.execute(androidHttpClient, httpRequestBase2);
            this.m_status = TrustDefenderMobile.THMStatusCode.THM_OK;
        } catch (IOException e) {
            if ((e.getCause() instanceof CertificateException) || (e instanceof SSLPeerUnverifiedException)) {
                this.m_status = TrustDefenderMobile.THMStatusCode.THM_HostVerification_Error;
            } else if (e instanceof UnknownHostException) {
                this.m_status = TrustDefenderMobile.THMStatusCode.THM_HostNotFound_Error;
            } else if (e instanceof SocketTimeoutException) {
                this.m_status = TrustDefenderMobile.THMStatusCode.THM_NetworkTimeout_Error;
            } else if (this.m_status == TrustDefenderMobile.THMStatusCode.THM_NotYet) {
                this.m_status = TrustDefenderMobile.THMStatusCode.THM_Connection_Error;
            }
            LogInstrumentation.e(TAG, "Failed to retrieve URI", e);
        } catch (RuntimeException e2) {
            LogInstrumentation.e(TAG, "Caught runtime exception:", e2);
            this.m_status = TrustDefenderMobile.THMStatusCode.THM_Connection_Error;
        }
    }

    private void reset() {
        synchronized (this) {
            this.m_request = null;
        }
        this.m_response = null;
        this.m_headers.clear();
    }

    public static void setSSLSocketFactory(Context context, HttpClient httpClient, int i) {
        httpClient.getConnectionManager().getSchemeRegistry().register(new Scheme(Constants.HTTPS_SCHEME, SSLCertificateSocketFactory.getHttpSocketFactory(i, new SSLSessionCache(context)), n36.KIT_APP_APPLICATION_CLOSE_FIELD_NUMBER));
    }

    private static void setSSLTimeout(Context context, HttpClient httpClient, int i) {
        httpClient.getConnectionManager().getSchemeRegistry().register(new Scheme(Constants.HTTPS_SCHEME, SSLCertificateSocketFactory.getHttpSocketFactory(i, new SSLSessionCache(context)), n36.KIT_APP_APPLICATION_CLOSE_FIELD_NUMBER));
    }

    private static void workAroundReverseDnsBugInHoneycombAndEarlier(Context context, HttpClient httpClient, int i) {
        httpClient.getConnectionManager().getSchemeRegistry().register(new Scheme(Constants.HTTPS_SCHEME, new LayeredSocketFactory(i, context) { // from class: com.threatmetrix.TrustDefenderMobile.URLConnection.1
            final SSLSocketFactory delegate;
            final /* synthetic */ Context val$context;
            final /* synthetic */ int val$timeout_ms;

            {
                this.val$timeout_ms = i;
                this.val$context = context;
                this.delegate = SSLCertificateSocketFactory.getHttpSocketFactory(i, new SSLSessionCache(context));
            }

            private static void injectHostname(Socket socket, String str) {
                try {
                    Field declaredField = InetAddress.class.getDeclaredField("hostName");
                    declaredField.setAccessible(true);
                    declaredField.set(socket.getInetAddress(), str);
                } catch (Exception unused) {
                }
            }

            @Override // org.apache.http.conn.scheme.SocketFactory
            public final Socket connectSocket(Socket socket, String str, int i2, InetAddress inetAddress, int i3, HttpParams httpParams) throws IOException {
                return this.delegate.connectSocket(socket, str, i2, inetAddress, i3, httpParams);
            }

            @Override // org.apache.http.conn.scheme.SocketFactory
            public final Socket createSocket() throws IOException {
                return this.delegate.createSocket();
            }

            @Override // org.apache.http.conn.scheme.SocketFactory
            public final boolean isSecure(Socket socket) throws IllegalArgumentException {
                return this.delegate.isSecure(socket);
            }

            @Override // org.apache.http.conn.scheme.LayeredSocketFactory
            public final Socket createSocket(Socket socket, String str, int i2, boolean z) throws IOException {
                try {
                    Field declaredField = InetAddress.class.getDeclaredField("hostName");
                    declaredField.setAccessible(true);
                    declaredField.set(socket.getInetAddress(), str);
                } catch (Exception unused) {
                }
                return this.delegate.createSocket(socket, str, i2, z);
            }
        }, n36.KIT_APP_APPLICATION_CLOSE_FIELD_NUMBER));
    }

    public final void abort() {
        synchronized (this) {
            try {
                HttpRequestBase httpRequestBase = this.m_request;
                if (httpRequestBase != null) {
                    httpRequestBase.abort();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.m_status = TrustDefenderMobile.THMStatusCode.THM_Interrupted_Error;
    }

    final void addHeaders(Map<String, String> map) {
        if (map == null) {
            return;
        }
        for (String str : map.keySet()) {
            this.m_headers.add(new BasicHeader(str, map.get(str)));
        }
    }

    public final void consumeContent() {
        HttpEntity entity;
        HttpResponse httpResponse = this.m_response;
        if (httpResponse == null || (entity = httpResponse.getEntity()) == null) {
            return;
        }
        try {
            entity.consumeContent();
        } catch (IOException unused) {
        }
    }

    final long get(String str) {
        go(new HttpGet(str));
        HttpResponse httpResponse = this.m_response;
        if (httpResponse == null || this.m_status != TrustDefenderMobile.THMStatusCode.THM_OK) {
            return -1L;
        }
        return httpResponse.getStatusLine().getStatusCode();
    }

    public final String getHost() {
        HttpRequestBase httpRequestBase = this.m_request;
        return httpRequestBase != null ? httpRequestBase.getURI().getHost() : Utils.Str.EMPTY_STRING;
    }

    public final HttpResponse getResponse() {
        return this.m_response;
    }

    public final TrustDefenderMobile.THMStatusCode getStatus() {
        return this.m_status;
    }

    public final String getURL() {
        if (this.m_request == null) {
            return Utils.Str.EMPTY_STRING;
        }
        return this.m_request.getURI().getScheme() + "://" + this.m_request.getURI().getHost() + this.m_request.getURI().getPath();
    }

    final long post(String str, HttpEntity httpEntity) {
        HttpPost httpPost = new HttpPost(str);
        httpPost.setEntity(httpEntity);
        go(httpPost);
        HttpResponse httpResponse = this.m_response;
        if (httpResponse == null || this.m_status != TrustDefenderMobile.THMStatusCode.THM_OK) {
            return -1L;
        }
        return httpResponse.getStatusLine().getStatusCode();
    }
}
