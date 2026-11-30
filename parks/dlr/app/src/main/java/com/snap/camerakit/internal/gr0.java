package com.snap.camerakit.internal;

import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gr0 {
    public r06 a = new r06();
    public ak1 b = new ak1();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public yr5 e = bf3.i();
    public boolean f = true;
    public yc g;
    public boolean h;
    public boolean i;
    public yj3 j;
    public k7 k;
    public ProxySelector l;
    public yc m;
    public SocketFactory n;
    public SSLSocketFactory o;
    public X509TrustManager p;
    public List q;
    public List r;
    public f15 s;
    public er1 t;
    public ah1 u;
    public int v;
    public int w;
    public int x;
    public long y;
    public g85 z;

    public gr0() {
        yc ycVar = yc.a;
        this.g = ycVar;
        this.h = true;
        this.i = true;
        this.j = yj3.a;
        this.k = k7.a;
        this.m = ycVar;
        SocketFactory socketFactory = SocketFactory.getDefault();
        vc0.i(socketFactory, "getDefault()");
        this.n = socketFactory;
        this.q = e11.B;
        this.r = e11.A;
        this.s = f15.a;
        this.t = er1.c;
        this.v = 10000;
        this.w = 10000;
        this.x = 10000;
        this.y = 1024L;
    }
}
