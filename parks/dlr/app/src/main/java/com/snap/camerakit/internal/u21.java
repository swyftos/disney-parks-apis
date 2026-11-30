package com.snap.camerakit.internal;

import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class u21 {
    public static volatile u21 a;
    public static final Logger b;

    /* JADX WARN: Code duplicated, block: B:26:0x007b A[PHI: r3
  0x007b: PHI (r3v3 com.snap.camerakit.internal.u21) = (r3v1 com.snap.camerakit.internal.u21), (r3v4 com.snap.camerakit.internal.u21) binds: [B:65:0x015a, B:25:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x009d A[PHI: r1
  0x009d: PHI (r1v32 com.snap.camerakit.internal.u21) = 
  (r1v17 com.snap.camerakit.internal.u21)
  (r1v26 com.snap.camerakit.internal.u21)
  (r1v30 com.snap.camerakit.internal.u21)
  (r1v35 com.snap.camerakit.internal.u21)
 binds: [B:55:0x00eb, B:49:0x00dd, B:41:0x00bd, B:33:0x009b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:62:0x0104  */
    /* JADX WARN: Code duplicated, block: B:67:0x015e  */
    static {
        u21 ln0Var;
        String property;
        u21 u21Var;
        u21 cd0Var = null;
        if ("Dalvik".equals(System.getProperty("java.vm.name"))) {
            for (Map.Entry entry : dk.b.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                Logger logger = Logger.getLogger(str);
                if (dk.a.add(logger)) {
                    logger.setUseParentHandlers(false);
                    logger.setLevel(Log.isLoggable(str2, 3) ? Level.FINE : Log.isLoggable(str2, 4) ? Level.INFO : Level.WARNING);
                    logger.addHandler(tu.a);
                }
            }
            u21Var = q95.d ? new q95() : null;
            if (u21Var == null) {
                cd0Var = ef0.e ? new ef0() : null;
                vc0.d(cd0Var);
                u21Var = cd0Var;
            }
        } else if ("Conscrypt".equals(Security.getProviders()[0].getName())) {
            ln0Var = fa5.d ? new fa5() : null;
            if (ln0Var != null) {
                u21Var = ln0Var;
            } else if (!"BC".equals(Security.getProviders()[0].getName())) {
                if (go1.d) {
                    ln0Var = new go1();
                } else {
                    ln0Var = null;
                }
                if (ln0Var != null) {
                    u21Var = ln0Var;
                } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                    if (rl1.d) {
                        ln0Var = new rl1();
                    } else {
                        ln0Var = null;
                    }
                    if (ln0Var != null) {
                        u21Var = ln0Var;
                    } else {
                        if (ln0.c) {
                            ln0Var = new ln0();
                        } else {
                            ln0Var = null;
                        }
                        if (ln0Var != null) {
                            u21Var = ln0Var;
                        } else {
                            property = System.getProperty("java.specification.version", "unknown");
                            vc0.i(property, "jvmVersion");
                            if (Integer.parseInt(property) < 9) {
                                Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                Class<?> cls4 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                Method method = cls.getMethod("put", SSLSocket.class, cls2);
                                Method method2 = cls.getMethod("get", SSLSocket.class);
                                Method method3 = cls.getMethod("remove", SSLSocket.class);
                                vc0.i(method, "putMethod");
                                vc0.i(method2, "getMethod");
                                vc0.i(method3, "removeMethod");
                                vc0.i(cls3, "clientProviderClass");
                                vc0.i(cls4, "serverProviderClass");
                                cd0Var = new cd0(method, method2, method3, cls3, cls4);
                            }
                            if (cd0Var != null) {
                                u21Var = cd0Var;
                            } else {
                                u21Var = new u21();
                            }
                        }
                    }
                } else {
                    if (ln0.c) {
                        ln0Var = new ln0();
                    } else {
                        ln0Var = null;
                    }
                    if (ln0Var != null) {
                        u21Var = ln0Var;
                    } else {
                        property = System.getProperty("java.specification.version", "unknown");
                        vc0.i(property, "jvmVersion");
                        if (Integer.parseInt(property) < 9) {
                            Class<?> cls5 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            Class<?> cls6 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                            Class<?> cls7 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                            Class<?> cls8 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                            Method method4 = cls5.getMethod("put", SSLSocket.class, cls6);
                            Method method5 = cls5.getMethod("get", SSLSocket.class);
                            Method method6 = cls5.getMethod("remove", SSLSocket.class);
                            vc0.i(method4, "putMethod");
                            vc0.i(method5, "getMethod");
                            vc0.i(method6, "removeMethod");
                            vc0.i(cls7, "clientProviderClass");
                            vc0.i(cls8, "serverProviderClass");
                            cd0Var = new cd0(method4, method5, method6, cls7, cls8);
                        }
                        if (cd0Var != null) {
                            u21Var = cd0Var;
                        } else {
                            u21Var = new u21();
                        }
                    }
                }
            } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                if (ln0.c) {
                    ln0Var = new ln0();
                } else {
                    ln0Var = null;
                }
                if (ln0Var != null) {
                    u21Var = ln0Var;
                } else {
                    property = System.getProperty("java.specification.version", "unknown");
                    vc0.i(property, "jvmVersion");
                    if (Integer.parseInt(property) < 9) {
                        Class<?> cls9 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                        Class<?> cls10 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                        Class<?> cls11 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                        Class<?> cls12 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                        Method method7 = cls9.getMethod("put", SSLSocket.class, cls10);
                        Method method8 = cls9.getMethod("get", SSLSocket.class);
                        Method method9 = cls9.getMethod("remove", SSLSocket.class);
                        vc0.i(method7, "putMethod");
                        vc0.i(method8, "getMethod");
                        vc0.i(method9, "removeMethod");
                        vc0.i(cls11, "clientProviderClass");
                        vc0.i(cls12, "serverProviderClass");
                        cd0Var = new cd0(method7, method8, method9, cls11, cls12);
                    }
                    if (cd0Var != null) {
                        u21Var = cd0Var;
                    } else {
                        u21Var = new u21();
                    }
                }
            } else {
                if (rl1.d) {
                    ln0Var = new rl1();
                } else {
                    ln0Var = null;
                }
                if (ln0Var != null) {
                    u21Var = ln0Var;
                } else {
                    if (ln0.c) {
                        ln0Var = new ln0();
                    } else {
                        ln0Var = null;
                    }
                    if (ln0Var != null) {
                        u21Var = ln0Var;
                    } else {
                        property = System.getProperty("java.specification.version", "unknown");
                        vc0.i(property, "jvmVersion");
                        if (Integer.parseInt(property) < 9) {
                            Class<?> cls13 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            Class<?> cls14 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                            Class<?> cls15 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                            Class<?> cls16 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                            Method method10 = cls13.getMethod("put", SSLSocket.class, cls14);
                            Method method11 = cls13.getMethod("get", SSLSocket.class);
                            Method method12 = cls13.getMethod("remove", SSLSocket.class);
                            vc0.i(method10, "putMethod");
                            vc0.i(method11, "getMethod");
                            vc0.i(method12, "removeMethod");
                            vc0.i(cls15, "clientProviderClass");
                            vc0.i(cls16, "serverProviderClass");
                            cd0Var = new cd0(method10, method11, method12, cls15, cls16);
                        }
                        if (cd0Var != null) {
                            u21Var = cd0Var;
                        } else {
                            u21Var = new u21();
                        }
                    }
                }
            }
        } else if (!"BC".equals(Security.getProviders()[0].getName())) {
            if (go1.d) {
                ln0Var = new go1();
            } else {
                ln0Var = null;
            }
            if (ln0Var != null) {
                u21Var = ln0Var;
            } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                if (ln0.c) {
                    ln0Var = new ln0();
                } else {
                    ln0Var = null;
                }
                if (ln0Var != null) {
                    u21Var = ln0Var;
                } else {
                    property = System.getProperty("java.specification.version", "unknown");
                    vc0.i(property, "jvmVersion");
                    if (Integer.parseInt(property) < 9) {
                        Class<?> cls17 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                        Class<?> cls18 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                        Class<?> cls19 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                        Class<?> cls110 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                        Method method13 = cls17.getMethod("put", SSLSocket.class, cls18);
                        Method method14 = cls17.getMethod("get", SSLSocket.class);
                        Method method15 = cls17.getMethod("remove", SSLSocket.class);
                        vc0.i(method13, "putMethod");
                        vc0.i(method14, "getMethod");
                        vc0.i(method15, "removeMethod");
                        vc0.i(cls19, "clientProviderClass");
                        vc0.i(cls110, "serverProviderClass");
                        cd0Var = new cd0(method13, method14, method15, cls19, cls110);
                    }
                    if (cd0Var != null) {
                        u21Var = cd0Var;
                    } else {
                        u21Var = new u21();
                    }
                }
            } else {
                if (rl1.d) {
                    ln0Var = new rl1();
                } else {
                    ln0Var = null;
                }
                if (ln0Var != null) {
                    u21Var = ln0Var;
                } else {
                    if (ln0.c) {
                        ln0Var = new ln0();
                    } else {
                        ln0Var = null;
                    }
                    if (ln0Var != null) {
                        u21Var = ln0Var;
                    } else {
                        property = System.getProperty("java.specification.version", "unknown");
                        vc0.i(property, "jvmVersion");
                        if (Integer.parseInt(property) < 9) {
                            Class<?> cls111 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            Class<?> cls112 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                            Class<?> cls113 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                            Class<?> cls114 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                            Method method16 = cls111.getMethod("put", SSLSocket.class, cls112);
                            Method method17 = cls111.getMethod("get", SSLSocket.class);
                            Method method18 = cls111.getMethod("remove", SSLSocket.class);
                            vc0.i(method16, "putMethod");
                            vc0.i(method17, "getMethod");
                            vc0.i(method18, "removeMethod");
                            vc0.i(cls113, "clientProviderClass");
                            vc0.i(cls114, "serverProviderClass");
                            cd0Var = new cd0(method16, method17, method18, cls113, cls114);
                        }
                        if (cd0Var != null) {
                            u21Var = cd0Var;
                        } else {
                            u21Var = new u21();
                        }
                    }
                }
            }
        } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
            if (ln0.c) {
                ln0Var = new ln0();
            } else {
                ln0Var = null;
            }
            if (ln0Var != null) {
                u21Var = ln0Var;
            } else {
                property = System.getProperty("java.specification.version", "unknown");
                try {
                    vc0.i(property, "jvmVersion");
                    if (Integer.parseInt(property) < 9) {
                        try {
                            Class<?> cls115 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            Class<?> cls116 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                            Class<?> cls117 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                            Class<?> cls118 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                            Method method19 = cls115.getMethod("put", SSLSocket.class, cls116);
                            Method method110 = cls115.getMethod("get", SSLSocket.class);
                            Method method111 = cls115.getMethod("remove", SSLSocket.class);
                            vc0.i(method19, "putMethod");
                            vc0.i(method110, "getMethod");
                            vc0.i(method111, "removeMethod");
                            vc0.i(cls117, "clientProviderClass");
                            vc0.i(cls118, "serverProviderClass");
                            cd0Var = new cd0(method19, method110, method111, cls117, cls118);
                        } catch (ClassNotFoundException | NoSuchMethodException unused) {
                        }
                    }
                } catch (NumberFormatException unused2) {
                }
                if (cd0Var != null) {
                    u21Var = cd0Var;
                } else {
                    u21Var = new u21();
                }
            }
        } else {
            if (rl1.d) {
                ln0Var = new rl1();
            } else {
                ln0Var = null;
            }
            if (ln0Var != null) {
                u21Var = ln0Var;
            } else {
                if (ln0.c) {
                    ln0Var = new ln0();
                } else {
                    ln0Var = null;
                }
                if (ln0Var != null) {
                    u21Var = ln0Var;
                } else {
                    property = System.getProperty("java.specification.version", "unknown");
                    vc0.i(property, "jvmVersion");
                    if (Integer.parseInt(property) < 9) {
                        Class<?> cls119 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                        Class<?> cls1110 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                        Class<?> cls1111 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                        Class<?> cls1112 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                        Method method112 = cls119.getMethod("put", SSLSocket.class, cls1110);
                        Method method113 = cls119.getMethod("get", SSLSocket.class);
                        Method method114 = cls119.getMethod("remove", SSLSocket.class);
                        vc0.i(method112, "putMethod");
                        vc0.i(method113, "getMethod");
                        vc0.i(method114, "removeMethod");
                        vc0.i(cls1111, "clientProviderClass");
                        vc0.i(cls1112, "serverProviderClass");
                        cd0Var = new cd0(method112, method113, method114, cls1111, cls1112);
                    }
                    if (cd0Var != null) {
                        u21Var = cd0Var;
                    } else {
                        u21Var = new u21();
                    }
                }
            }
        }
        a = u21Var;
        b = Logger.getLogger(e11.class.getName());
    }

    public static void d(String str, int i, Throwable th) {
        vc0.j(str, "message");
        b.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    public ah1 a(X509TrustManager x509TrustManager) {
        return new ts0(i(x509TrustManager));
    }

    public Object b() {
        if (b.isLoggable(Level.FINE)) {
            return new Throwable("response.body().close()");
        }
        return null;
    }

    public void c(Object obj, String str) {
        vc0.j(str, "message");
        if (obj == null) {
            str = str.concat(" To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
        }
        d(str, 5, (Throwable) obj);
    }

    public void e(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        vc0.j(inetSocketAddress, "address");
        socket.connect(inetSocketAddress, i);
    }

    public void f(SSLSocket sSLSocket) {
    }

    public void g(SSLSocket sSLSocket, String str, List list) {
        vc0.j(list, "protocols");
    }

    public boolean h(String str) {
        vc0.j(str, "hostname");
        return true;
    }

    public eq i(X509TrustManager x509TrustManager) {
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        vc0.i(acceptedIssuers, "trustManager.acceptedIssuers");
        return new cb3((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    public String j(SSLSocket sSLSocket) {
        return null;
    }

    public SSLContext k() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        vc0.i(sSLContext, "getInstance(\"TLS\")");
        return sSLContext;
    }

    public SSLSocketFactory l(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContextK = k();
            sSLContextK.init(null, new TrustManager[]{x509TrustManager}, null);
            SSLSocketFactory socketFactory = sSLContextK.getSocketFactory();
            vc0.i(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e) {
            throw new AssertionError("No System TLS: " + e, e);
        }
    }

    public X509TrustManager m() throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        vc0.d(trustManagers);
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                vc0.g(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                return (X509TrustManager) trustManager;
            }
        }
        String string = Arrays.toString(trustManagers);
        vc0.i(string, "toString(this)");
        throw new IllegalStateException("Unexpected default trust managers: ".concat(string).toString());
    }

    public final String toString() {
        return getClass().getSimpleName();
    }
}
