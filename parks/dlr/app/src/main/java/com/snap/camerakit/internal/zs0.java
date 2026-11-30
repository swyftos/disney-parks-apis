package com.snap.camerakit.internal;

import java.lang.reflect.InvocationTargetException;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Security;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class zs0 {
    public static final Logger b = Logger.getLogger(zs0.class.getName());
    public static final String[] c = {"com.google.android.gms.org.conscrypt.OpenSSLProvider", "org.conscrypt.OpenSSLProvider", "com.android.org.conscrypt.OpenSSLProvider", "org.apache.harmony.xnet.provider.jsse.OpenSSLProvider", "com.google.android.libraries.stitch.sslguard.SslGuardProvider"};
    public static final zs0 d;
    public final Provider a;

    static {
        Provider provider;
        Provider provider2;
        zs0 zs0Var;
        oi0 oi0Var;
        Provider[] providers = Security.getProviders();
        int length = providers.length;
        int i = 0;
        loop0: while (true) {
            if (i >= length) {
                b.log(Level.WARNING, "Unable to find Conscrypt");
                provider = null;
                break;
            }
            Provider provider3 = providers[i];
            for (String str : c) {
                if (str.equals(provider3.getClass().getName())) {
                    b.log(Level.FINE, "Found registered provider {0}", str);
                    provider = provider3;
                    break loop0;
                }
            }
            i++;
        }
        if (provider != null) {
            s11 s11Var = new s11(null, "setUseSessionTickets", Boolean.TYPE);
            s11 s11Var2 = new s11(null, "setHostname", String.class);
            s11 s11Var3 = new s11(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
            s11 s11Var4 = new s11(null, "setAlpnProtocols", byte[].class);
            try {
                Class<?> cls = Class.forName("android.net.TrafficStats");
                cls.getMethod("tagSocket", Socket.class);
                cls.getMethod("untagSocket", Socket.class);
            } catch (ClassNotFoundException | NoSuchMethodException unused) {
            }
            if (provider.getName().equals("GmsCore_OpenSSL") || provider.getName().equals("Conscrypt") || provider.getName().equals("Ssl_Guard")) {
                oi0Var = oi0.ALPN_AND_NPN;
            } else {
                try {
                    zs0.class.getClassLoader().loadClass("android.net.Network");
                    oi0Var = oi0.ALPN_AND_NPN;
                } catch (ClassNotFoundException e) {
                    b.log(Level.FINE, "Can't find class", (Throwable) e);
                    try {
                        zs0.class.getClassLoader().loadClass("android.app.ActivityOptions");
                        oi0Var = oi0.NPN;
                    } catch (ClassNotFoundException e2) {
                        b.log(Level.FINE, "Can't find class", (Throwable) e2);
                        oi0Var = oi0.NONE;
                    }
                }
            }
            zs0Var = new l3(s11Var, s11Var2, s11Var3, s11Var4, provider, oi0Var);
        } else {
            try {
                Provider provider4 = SSLContext.getDefault().getProvider();
                try {
                    try {
                        SSLContext sSLContext = SSLContext.getInstance("TLS", provider4);
                        sSLContext.init(null, null, null);
                        SSLEngine.class.getMethod("getApplicationProtocol", null).invoke(sSLContext.createSSLEngine(), null);
                        zs0Var = new qn(provider4, SSLParameters.class.getMethod("setApplicationProtocols", String[].class), SSLSocket.class.getMethod("getApplicationProtocol", null));
                    } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException unused2) {
                        Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN");
                        try {
                            zs0Var = new fy(cls2.getMethod("put", SSLSocket.class, Class.forName("org.eclipse.jetty.alpn.ALPN$Provider")), cls2.getMethod("get", SSLSocket.class), cls2.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider"), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"), provider4);
                        } catch (ClassNotFoundException | NoSuchMethodException unused3) {
                            provider2 = provider4;
                            zs0Var = new zs0(provider2);
                        }
                    }
                } catch (ClassNotFoundException | NoSuchMethodException unused4) {
                    provider2 = provider4;
                    zs0Var = new zs0(provider2);
                }
            } catch (NoSuchAlgorithmException e3) {
                throw new RuntimeException(e3);
            }
        }
        d = zs0Var;
    }

    public zs0(Provider provider) {
        this.a = provider;
    }

    public oi0 a() {
        return oi0.NONE;
    }

    public void b(SSLSocket sSLSocket) {
    }

    public void c(SSLSocket sSLSocket, String str, List list) {
    }

    public String d(SSLSocket sSLSocket) {
        return null;
    }
}
