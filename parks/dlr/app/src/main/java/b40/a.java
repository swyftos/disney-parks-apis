package b40;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.settings.c;
import com.disney.wdpro.httpclient.u;
import com.google.common.base.y;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.security.KeyStore;
import java.security.SecureRandom;
import javax.inject.Inject;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import org.chromium.net.e;

/* JADX INFO: loaded from: classes21.dex */
public class a extends u {
    private o crashHelper;
    private Proxy proxy;
    private Integer serviceTimeout;

    @Inject
    public a(e eVar, c cVar, com.disney.wdpro.park.settings.u uVar, o oVar) {
        super(eVar);
        this.serviceTimeout = Integer.valueOf(uVar.getServiceTimeout());
        this.crashHelper = oVar;
        if (cVar.getProxyEnabled()) {
            B(uVar.getProxyIp(), uVar.getProxyPort());
        }
    }

    private void B(String str, String str2) {
        X509TrustManager x509TrustManager;
        if (y.b(str) || y.b(str2)) {
            return;
        }
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            int length = trustManagers.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    x509TrustManager = null;
                    break;
                }
                TrustManager trustManager = trustManagers[i];
                if (trustManager instanceof X509TrustManager) {
                    x509TrustManager = (X509TrustManager) trustManager;
                    break;
                }
                i++;
            }
            if (x509TrustManager == null) {
                this.crashHelper.recordHandledException(new UnsupportedOperationException("Cannot find an X509TrustManager"));
                return;
            }
            SSLContext sSLContext = SSLContext.getInstance("SSL");
            sSLContext.init(null, trustManagers, new SecureRandom());
            HttpsURLConnection.setDefaultSSLSocketFactory(sSLContext.getSocketFactory());
            this.proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(str, Integer.parseInt(str2)));
        } catch (Exception e) {
            this.crashHelper.recordHandledException(new UnsupportedOperationException("Cannot find the default trust manager", e));
        }
    }

    public HttpURLConnection p(URL url) throws IOException {
        HttpURLConnection httpURLConnectionH = h(url, this.proxy);
        httpURLConnectionH.setConnectTimeout(this.serviceTimeout.intValue() * com.disney.wdpro.park.checklist.adapters.c.MAXIMUM_GROUP_AMOUNT);
        httpURLConnectionH.setReadTimeout(this.serviceTimeout.intValue() * com.disney.wdpro.park.checklist.adapters.c.MAXIMUM_GROUP_AMOUNT);
        return httpURLConnectionH;
    }
}
