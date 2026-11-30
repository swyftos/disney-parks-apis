package com.snap.camerakit.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ov5 extends k56 {
    public static final s11 e;
    public static final s11 f;
    public static final s11 g;
    public static final s11 h;
    public static final s11 i;
    public static final s11 j;
    public static final Method k;
    public static final Method l;
    public static final Method m;
    public static final Method n;
    public static final Method o;
    public static final Method p;
    public static final Constructor q;

    static {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Method method6;
        Class cls = Boolean.TYPE;
        Constructor<?> constructor = null;
        e = new s11(null, "setUseSessionTickets", cls);
        f = new s11(null, "setHostname", String.class);
        g = new s11(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
        h = new s11(null, "setAlpnProtocols", byte[].class);
        i = new s11(byte[].class, "getNpnSelectedProtocol", new Class[0]);
        j = new s11(null, "setNpnProtocols", byte[].class);
        try {
            method = SSLParameters.class.getMethod("setApplicationProtocols", String[].class);
            try {
                method2 = SSLParameters.class.getMethod("getApplicationProtocols", null);
                try {
                    method3 = SSLSocket.class.getMethod("getApplicationProtocol", null);
                    try {
                        Class<?> cls2 = Class.forName("android.net.ssl.SSLSockets");
                        method4 = cls2.getMethod("isSupportedSocket", SSLSocket.class);
                        try {
                            method5 = cls2.getMethod("setUseSessionTickets", SSLSocket.class, cls);
                        } catch (ClassNotFoundException e2) {
                            e = e2;
                            k56.b.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                            method5 = null;
                        } catch (NoSuchMethodException e3) {
                            e = e3;
                            k56.b.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                            method5 = null;
                        }
                    } catch (ClassNotFoundException e4) {
                        e = e4;
                        method4 = null;
                    } catch (NoSuchMethodException e5) {
                        e = e5;
                        method4 = null;
                    }
                } catch (ClassNotFoundException e6) {
                    e = e6;
                    method3 = null;
                    method4 = method3;
                    k56.b.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                    method5 = null;
                    m = method;
                    n = method2;
                    o = method3;
                    k = method4;
                    l = method5;
                    method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                    try {
                        constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                    } catch (ClassNotFoundException e7) {
                        e = e7;
                        k56.b.log(Level.FINER, "Failed to find Android 7.0+ APIs", (Throwable) e);
                    } catch (NoSuchMethodException e8) {
                        e = e8;
                        k56.b.log(Level.FINER, "Failed to find Android 7.0+ APIs", (Throwable) e);
                    }
                    p = method6;
                    q = constructor;
                } catch (NoSuchMethodException e9) {
                    e = e9;
                    method3 = null;
                    method4 = method3;
                    k56.b.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                    method5 = null;
                    m = method;
                    n = method2;
                    o = method3;
                    k = method4;
                    l = method5;
                    method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                    constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                    p = method6;
                    q = constructor;
                }
            } catch (ClassNotFoundException e10) {
                e = e10;
                method2 = null;
                method3 = method2;
                method4 = method3;
                k56.b.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                method5 = null;
                m = method;
                n = method2;
                o = method3;
                k = method4;
                l = method5;
                method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                p = method6;
                q = constructor;
            } catch (NoSuchMethodException e11) {
                e = e11;
                method2 = null;
                method3 = method2;
                method4 = method3;
                k56.b.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                method5 = null;
                m = method;
                n = method2;
                o = method3;
                k = method4;
                l = method5;
                method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                p = method6;
                q = constructor;
            }
        } catch (ClassNotFoundException e12) {
            e = e12;
            method = null;
            method2 = null;
        } catch (NoSuchMethodException e13) {
            e = e13;
            method = null;
            method2 = null;
        }
        m = method;
        n = method2;
        o = method3;
        k = method4;
        l = method5;
        try {
            method6 = SSLParameters.class.getMethod("setServerNames", List.class);
            constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
        } catch (ClassNotFoundException e14) {
            e = e14;
            method6 = null;
        } catch (NoSuchMethodException e15) {
            e = e15;
            method6 = null;
        }
        p = method6;
        q = constructor;
    }

    public ov5(zs0 zs0Var) {
        super(zs0Var);
    }

    @Override // com.snap.camerakit.internal.k56
    public final String a(SSLSocket sSLSocket) {
        Method method = o;
        if (method != null) {
            try {
                return (String) method.invoke(sSLSocket, null);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException(e2);
            } catch (InvocationTargetException e3) {
                if (!(e3.getTargetException() instanceof UnsupportedOperationException)) {
                    throw new RuntimeException(e3);
                }
                k56.b.log(Level.FINER, "Socket unsupported for getApplicationProtocol, will try old methods");
            }
        }
        if (this.a.a() == oi0.ALPN_AND_NPN) {
            try {
                byte[] bArr = (byte[]) g.e(sSLSocket, new Object[0]);
                if (bArr != null) {
                    return new String(bArr, x43.b);
                }
            } catch (Exception e4) {
                k56.b.log(Level.FINE, "Failed calling getAlpnSelectedProtocol()", (Throwable) e4);
            }
        }
        if (this.a.a() != oi0.NONE) {
            try {
                byte[] bArr2 = (byte[]) i.e(sSLSocket, new Object[0]);
                if (bArr2 != null) {
                    return new String(bArr2, x43.b);
                }
            } catch (Exception e5) {
                k56.b.log(Level.FINE, "Failed calling getNpnSelectedProtocol()", (Throwable) e5);
            }
        }
        return null;
    }

    @Override // com.snap.camerakit.internal.k56
    public final void b(SSLSocket sSLSocket, String str, List list) {
        Constructor constructor;
        Method method;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((eu0) it.next()).toString());
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        boolean z = true;
        if (str != null) {
            try {
                try {
                    if (!str.contains("_")) {
                        try {
                            gt0.e(str, "Userinfo must not be present on authority: '%s'", hi2.d(str).getAuthority().indexOf(64) == -1);
                            Method method2 = k;
                            if (method2 == null || !((Boolean) method2.invoke(null, sSLSocket)).booleanValue()) {
                                e.d(sSLSocket, Boolean.TRUE);
                            } else {
                                l.invoke(null, sSLSocket, Boolean.TRUE);
                            }
                            Method method3 = p;
                            if (method3 == null || (constructor = q) == null) {
                                f.d(sSLSocket, str);
                            } else {
                                method3.invoke(sSLParameters, Collections.singletonList(constructor.newInstance(str)));
                            }
                        } catch (IllegalArgumentException unused) {
                        }
                    }
                } catch (InvocationTargetException e2) {
                    throw new RuntimeException(e2);
                }
            } catch (IllegalAccessException e3) {
                throw new RuntimeException(e3);
            } catch (InstantiationException e4) {
                throw new RuntimeException(e4);
            }
        }
        Method method4 = o;
        if (method4 != null) {
            try {
                method4.invoke(sSLSocket, null);
                m.invoke(sSLParameters, strArr);
            } catch (InvocationTargetException e5) {
                if (!(e5.getTargetException() instanceof UnsupportedOperationException)) {
                    throw e5;
                }
                k56.b.log(Level.FINER, "setApplicationProtocol unsupported, will try old methods");
                z = false;
            }
        } else {
            z = false;
        }
        sSLSocket.setSSLParameters(sSLParameters);
        if (z && (method = n) != null && Arrays.equals(strArr, (String[]) method.invoke(sSLSocket.getSSLParameters(), null))) {
            return;
        }
        Logger logger = zs0.b;
        ox3 ox3Var = new ox3();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            eu0 eu0Var = (eu0) list.get(i2);
            if (eu0Var != eu0.HTTP_1_0) {
                ox3Var.b0(eu0Var.toString().length());
                String string = eu0Var.toString();
                vc0.j(string, "string");
                ox3Var.u(string, 0, string.length());
            }
        }
        Object[] objArr = {ox3Var.d0(ox3Var.b)};
        if (this.a.a() == oi0.ALPN_AND_NPN) {
            h.e(sSLSocket, objArr);
        }
        if (this.a.a() == oi0.NONE) {
            throw new RuntimeException("We can not do TLS handshake on this Android version, please install the Google Play Services Dynamic Security Provider to use TLS");
        }
        j.e(sSLSocket, objArr);
    }

    @Override // com.snap.camerakit.internal.k56
    public final String c(SSLSocket sSLSocket, String str, List list) {
        String strA = a(sSLSocket);
        return strA == null ? super.c(sSLSocket, str, list) : strA;
    }
}
