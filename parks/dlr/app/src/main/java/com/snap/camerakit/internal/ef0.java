package com.snap.camerakit.internal;

import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ef0 extends u21 {
    public static final boolean e;
    public final ArrayList c;
    public final ht d;

    static {
        e = "Dalvik".equals(System.getProperty("java.vm.name")) && Build.VERSION.SDK_INT < 30;
    }

    public ef0() throws NoSuchMethodException {
        dn dnVar;
        Method method;
        Method method2;
        Method method3 = null;
        try {
            dnVar = new dn(Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketImpl")), Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketFactoryImpl")), Class.forName("com.android.org.conscrypt".concat(".SSLParametersImpl")));
        } catch (Exception e2) {
            u21.a.getClass();
            u21.d("unable to load android socket classes", 5, e2);
            dnVar = null;
        }
        List list = (List) me2.e(new bv3[]{dnVar, new k5(qd2.f), new k5(cu5.a), new k5(g82.a)}, new ArrayList());
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((bv3) obj).a()) {
                arrayList.add(obj);
            }
        }
        this.c = arrayList;
        try {
            Class<?> cls = Class.forName("dalvik.system.CloseGuard");
            Method method4 = cls.getMethod("get", null);
            method2 = cls.getMethod("open", String.class);
            method = cls.getMethod("warnIfOpen", null);
            method3 = method4;
        } catch (Exception unused) {
            method = null;
            method2 = null;
        }
        this.d = new ht(method3, method2, method);
    }

    @Override // com.snap.camerakit.internal.u21
    public final ah1 a(X509TrustManager x509TrustManager) {
        z9 z9VarA = i0.a(x509TrustManager);
        return z9VarA != null ? z9VarA : new ts0(i(x509TrustManager));
    }

    @Override // com.snap.camerakit.internal.u21
    public final Object b() {
        ht htVar = this.d;
        htVar.getClass();
        Method method = htVar.a;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(null, null);
                Method method2 = htVar.b;
                vc0.d(method2);
                method2.invoke(objInvoke, "response.body().close()");
                return objInvoke;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // com.snap.camerakit.internal.u21
    public final void c(Object obj, String str) {
        vc0.j(str, "message");
        ht htVar = this.d;
        htVar.getClass();
        if (obj != null) {
            try {
                Method method = htVar.c;
                vc0.d(method);
                method.invoke(obj, null);
                return;
            } catch (Exception unused) {
            }
        }
        u21.d(str, 5, null);
    }

    @Override // com.snap.camerakit.internal.u21
    public final void e(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        vc0.j(inetSocketAddress, "address");
        socket.connect(inetSocketAddress, i);
    }

    @Override // com.snap.camerakit.internal.u21
    public final void g(SSLSocket sSLSocket, String str, List list) {
        Object next;
        vc0.j(list, "protocols");
        Iterator it = this.c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((bv3) next).b(sSLSocket));
        bv3 bv3Var = (bv3) next;
        if (bv3Var != null) {
            bv3Var.c(sSLSocket, str, list);
        }
    }

    @Override // com.snap.camerakit.internal.u21
    public final boolean h(String str) {
        vc0.j(str, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    @Override // com.snap.camerakit.internal.u21
    public final eq i(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new h50(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.i(x509TrustManager);
        }
    }

    @Override // com.snap.camerakit.internal.u21
    public final String j(SSLSocket sSLSocket) {
        Object next;
        Iterator it = this.c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((bv3) next).b(sSLSocket));
        bv3 bv3Var = (bv3) next;
        if (bv3Var != null) {
            return bv3Var.a(sSLSocket);
        }
        return null;
    }
}
