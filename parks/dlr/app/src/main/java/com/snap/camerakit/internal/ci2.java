package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ci2 implements eo1 {
    public static final Logger d = Logger.getLogger(ci2.class.getName());
    public static final cy1 e = new cy1();
    public static final f82 f = new f82();
    public final f82 a;
    public final cy1 b;
    public final InetSocketAddress c;

    public ci2() {
        f82 f82Var = f;
        cy1 cy1Var = e;
        String str = System.getenv("GRPC_PROXY_EXP");
        f82Var.getClass();
        this.a = f82Var;
        cy1Var.getClass();
        this.b = cy1Var;
        if (str == null) {
            this.c = null;
            return;
        }
        String[] strArrSplit = str.split(":", 2);
        int i = strArrSplit.length > 1 ? Integer.parseInt(strArrSplit[1]) : 80;
        d.warning("Detected GRPC_PROXY_EXP and will honor it, but this feature will be removed in a future release. Use the JVM flags \"-Dhttps.proxyHost=HOST -Dhttps.proxyPort=PORT\" to set the https proxy for this JVM.");
        this.c = new InetSocketAddress(strArrSplit[0], i);
    }

    @Override // com.snap.camerakit.internal.eo1
    public final wv0 a(InetSocketAddress inetSocketAddress) {
        URL url;
        wv0 wv0Var;
        if (inetSocketAddress == null) {
            return null;
        }
        InetSocketAddress inetSocketAddress2 = this.c;
        if (inetSocketAddress2 != null) {
            int i = wv0.e;
            return new wv0(inetSocketAddress2, (InetSocketAddress) gt0.a(inetSocketAddress, "targetAddress"), null, null);
        }
        try {
            URI uri = new URI(Constants.HTTPS_SCHEME, null, inetSocketAddress.getHostString(), inetSocketAddress.getPort(), null, null, null);
            this.a.getClass();
            ProxySelector proxySelector = ProxySelector.getDefault();
            if (proxySelector == null) {
                d.log(Level.FINE, "proxy selector is null, so continuing without proxy lookup");
                return null;
            }
            List<Proxy> listSelect = proxySelector.select(uri);
            if (listSelect.size() > 1) {
                d.warning("More than 1 proxy detected, gRPC will select the first one");
            }
            Proxy proxy = listSelect.get(0);
            if (proxy.type() == Proxy.Type.DIRECT) {
                return null;
            }
            InetSocketAddress inetSocketAddress3 = (InetSocketAddress) proxy.address();
            cy1 cy1Var = this.b;
            String hostString = inetSocketAddress3.getHostString();
            InetAddress address = inetSocketAddress3.getAddress();
            int port = inetSocketAddress3.getPort();
            cy1Var.getClass();
            try {
                url = new URL(Constants.HTTPS_SCHEME, hostString, port, Utils.Str.EMPTY_STRING);
            } catch (MalformedURLException unused) {
                d.log(Level.WARNING, "failed to create URL for Authenticator: {0} {1}", new Object[]{Constants.HTTPS_SCHEME, hostString});
                url = null;
            }
            PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(hostString, address, port, Constants.HTTPS_SCHEME, Utils.Str.EMPTY_STRING, null, url, Authenticator.RequestorType.PROXY);
            if (inetSocketAddress3.isUnresolved()) {
                inetSocketAddress3 = new InetSocketAddress(InetAddress.getByName(inetSocketAddress3.getHostName()), inetSocketAddress3.getPort());
            }
            int i2 = wv0.e;
            if (passwordAuthenticationRequestPasswordAuthentication == null) {
                wv0Var = new wv0(inetSocketAddress3, inetSocketAddress, null, null);
            } else {
                wv0Var = new wv0(inetSocketAddress3, inetSocketAddress, passwordAuthenticationRequestPasswordAuthentication.getUserName(), passwordAuthenticationRequestPasswordAuthentication.getPassword() != null ? new String(passwordAuthenticationRequestPasswordAuthentication.getPassword()) : null);
            }
            return wv0Var;
        } catch (URISyntaxException e2) {
            d.log(Level.WARNING, "Failed to construct URI for proxy lookup, proceeding without proxy", (Throwable) e2);
            return null;
        }
    }
}
