package com.snap.camerakit.internal;

import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e11 implements Cloneable {
    public static final List A = bf3.m(qj0.HTTP_2, qj0.HTTP_1_1);
    public static final List B = bf3.m(fo2.e, fo2.f);
    public final r06 a;
    public final ak1 b;
    public final List c;
    public final List d;
    public final yr5 e;
    public final boolean f;
    public final yc g;
    public final boolean h;
    public final boolean i;
    public final yj3 j;
    public final k7 k;
    public final ProxySelector l;
    public final yc m;
    public final SocketFactory n;
    public final SSLSocketFactory o;
    public final X509TrustManager p;
    public final List q;
    public final List r;
    public final f15 s;
    public final er1 t;
    public final ah1 u;
    public final int v;
    public final int w;
    public final int x;
    public final long y;
    public final g85 z;

    public e11(gr0 gr0Var) throws NoSuchAlgorithmException, KeyStoreException {
        this.a = gr0Var.a;
        this.b = gr0Var.b;
        ArrayList arrayList = gr0Var.c;
        vc0.j(arrayList, "<this>");
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(arrayList));
        vc0.i(listUnmodifiableList, "unmodifiableList(toMutableList())");
        this.c = listUnmodifiableList;
        ArrayList arrayList2 = gr0Var.d;
        vc0.j(arrayList2, "<this>");
        List listUnmodifiableList2 = Collections.unmodifiableList(new ArrayList(arrayList2));
        vc0.i(listUnmodifiableList2, "unmodifiableList(toMutableList())");
        this.d = listUnmodifiableList2;
        this.e = gr0Var.e;
        this.f = gr0Var.f;
        this.g = gr0Var.g;
        this.h = gr0Var.h;
        this.i = gr0Var.i;
        this.j = gr0Var.j;
        this.k = gr0Var.k;
        ProxySelector proxySelector = gr0Var.l;
        proxySelector = proxySelector == null ? ProxySelector.getDefault() : proxySelector;
        this.l = proxySelector == null ? b9.a : proxySelector;
        this.m = gr0Var.m;
        this.n = gr0Var.n;
        List list = gr0Var.q;
        this.q = list;
        this.r = gr0Var.r;
        this.s = gr0Var.s;
        this.v = gr0Var.v;
        this.w = gr0Var.w;
        this.x = gr0Var.x;
        this.y = gr0Var.y;
        g85 g85Var = gr0Var.z;
        this.z = g85Var == null ? new g85() : g85Var;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    this.o = null;
                    this.u = null;
                    this.p = null;
                    this.t = er1.c;
                    break;
                }
                if (((fo2) it.next()).a) {
                    SSLSocketFactory sSLSocketFactory = gr0Var.o;
                    if (sSLSocketFactory == null) {
                        u21 u21Var = u21.a;
                        X509TrustManager x509TrustManagerM = u21.a.m();
                        this.p = x509TrustManagerM;
                        this.o = u21.a.l(x509TrustManagerM);
                        ah1 ah1VarA = u21.a.a(x509TrustManagerM);
                        this.u = ah1VarA;
                        er1 er1Var = gr0Var.t;
                        er1Var.getClass();
                        this.t = vc0.f(er1Var.b, ah1VarA) ? er1Var : new er1(er1Var.a, ah1VarA);
                        break;
                    }
                    this.o = sSLSocketFactory;
                    ah1 ah1Var = gr0Var.u;
                    vc0.d(ah1Var);
                    this.u = ah1Var;
                    X509TrustManager x509TrustManager = gr0Var.p;
                    vc0.d(x509TrustManager);
                    this.p = x509TrustManager;
                    er1 er1Var2 = gr0Var.t;
                    er1Var2.getClass();
                    this.t = vc0.f(er1Var2.b, ah1Var) ? er1Var2 : new er1(er1Var2.a, ah1Var);
                    break;
                }
            }
        } else {
            this.o = null;
            this.u = null;
            this.p = null;
            this.t = er1.c;
            break;
        }
        List list2 = this.c;
        vc0.g(list2, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (list2.contains(null)) {
            throw new IllegalStateException(("Null interceptor: " + this.c).toString());
        }
        List list3 = this.d;
        vc0.g(list3, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (list3.contains(null)) {
            throw new IllegalStateException(("Null network interceptor: " + this.d).toString());
        }
        List list4 = this.q;
        if (!(list4 instanceof Collection) || !list4.isEmpty()) {
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                if (((fo2) it2.next()).a) {
                    if (this.o == null) {
                        throw new IllegalStateException("sslSocketFactory == null");
                    }
                    if (this.u == null) {
                        throw new IllegalStateException("certificateChainCleaner == null");
                    }
                    if (this.p == null) {
                        throw new IllegalStateException("x509TrustManager == null");
                    }
                    return;
                }
            }
        }
        if (this.o != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.u != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.p != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (!vc0.f(this.t, er1.c)) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final Object clone() {
        return super.clone();
    }
}
