package com.snap.camerakit.internal;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.security.Provider;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fy extends zs0 {
    public final Method e;
    public final Method f;
    public final Method g;
    public final Class h;
    public final Class i;

    public fy(Method method, Method method2, Method method3, Class cls, Class cls2, Provider provider) {
        super(provider);
        this.e = method;
        this.f = method2;
        this.g = method3;
        this.h = cls;
        this.i = cls2;
    }

    @Override // com.snap.camerakit.internal.zs0
    public final oi0 a() {
        return oi0.ALPN_AND_NPN;
    }

    @Override // com.snap.camerakit.internal.zs0
    public final void b(SSLSocket sSLSocket) {
        try {
            this.g.invoke(null, sSLSocket);
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        } catch (InvocationTargetException e) {
            zs0.b.log(Level.FINE, "Failed to remove SSLSocket from Jetty ALPN", (Throwable) e);
        }
    }

    @Override // com.snap.camerakit.internal.zs0
    public final void c(SSLSocket sSLSocket, String str, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            eu0 eu0Var = (eu0) list.get(i);
            if (eu0Var != eu0.HTTP_1_0) {
                arrayList.add(eu0Var.toString());
            }
        }
        try {
            this.e.invoke(null, sSLSocket, Proxy.newProxyInstance(zs0.class.getClassLoader(), new Class[]{this.h, this.i}, new p80(arrayList)));
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        } catch (InvocationTargetException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // com.snap.camerakit.internal.zs0
    public final String d(SSLSocket sSLSocket) {
        try {
            p80 p80Var = (p80) Proxy.getInvocationHandler(this.f.invoke(null, sSLSocket));
            boolean z = p80Var.b;
            if (!z && p80Var.c == null) {
                zs0.b.log(Level.INFO, "ALPN callback dropped: SPDY and HTTP/2 are disabled. Is alpn-boot on the boot class path?");
                return null;
            }
            if (z) {
                return null;
            }
            return p80Var.c;
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        } catch (InvocationTargetException unused2) {
            throw new AssertionError();
        }
    }
}
