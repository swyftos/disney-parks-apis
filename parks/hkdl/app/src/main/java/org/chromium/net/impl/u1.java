package org.chromium.net.impl;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.wdpr.ee.ra.rahybrid.server.HybridContentServer;
import java.nio.ByteBuffer;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Instrumented
public class u1 extends org.chromium.net.k.a {
    private static final String x = "u1";
    private final f0 a;
    private final String b;
    private final org.chromium.net.j0.b c;
    private final Executor d;
    private String e;
    private boolean g;
    private boolean h;
    private Collection<Object> j;
    private org.chromium.net.h0 k;
    private Executor l;
    private boolean m;
    private boolean n;
    private int o;
    private boolean p;
    private int q;
    private org.chromium.net.f0.a r;
    private byte[] s;
    private ByteBuffer t;
    private final ArrayList<Map.Entry<String, String>> f = new ArrayList<>();
    private int i = 3;
    private String u = "";
    private long v = -1;
    private int w = 0;

    u1(String str, org.chromium.net.j0.b bVar, Executor executor, f0 f0Var) {
        Objects.requireNonNull(str, "URL is required.");
        this.b = str;
        Objects.requireNonNull(bVar, "Callback is required.");
        this.c = bVar;
        Objects.requireNonNull(executor, "Executor is required.");
        this.d = executor;
        Objects.requireNonNull(f0Var, "CronetEngine is required.");
        this.a = f0Var;
    }

    @Override // org.chromium.net.k.a, org.chromium.net.j0.a
    /* JADX INFO: renamed from: g */
    public org.chromium.net.k b() {
        f0 f0Var = this.a;
        String str = this.b;
        org.chromium.net.j0.b bVar = this.c;
        Executor executor = this.d;
        int i = this.i;
        Collection<Object> collection = this.j;
        boolean z = this.g;
        boolean z2 = this.h;
        boolean z3 = this.m;
        boolean z4 = this.n;
        int i2 = this.o;
        boolean z5 = this.p;
        int i3 = this.q;
        org.chromium.net.f0.a aVar = this.r;
        int i4 = this.w;
        long j = this.v;
        String str2 = this.e;
        if (str2 == null) {
            str2 = HybridContentServer.WebRequestMethodType.GET;
        }
        return f0Var.f(str, bVar, executor, i, collection, z, z2, z3, z4, i2, z5, i3, aVar, i4, j, str2, this.f, this.k, this.l, this.s, this.t, this.u);
    }

    @Override // org.chromium.net.k.a, org.chromium.net.j0.a
    /* JADX INFO: renamed from: i */
    public org.chromium.net.k.a c(String str) {
        Objects.requireNonNull(str, "Method is required.");
        this.e = str;
        return this;
    }

    @Override // org.chromium.net.k.a
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public u1 a(String str, String str2) {
        Objects.requireNonNull(str, "Invalid header name.");
        Objects.requireNonNull(str2, "Invalid header value.");
        if (!"Accept-Encoding".equalsIgnoreCase(str)) {
            this.f.add(new AbstractMap.SimpleEntry(str, str2));
            return this;
        }
        String str3 = x;
        if (Log.isLoggable(str3, 3)) {
            LogInstrumentation.d(str3, "It's not necessary to set Accept-Encoding on requests - cronet will do this automatically for you, and setting it yourself has no effect. See https://crbug.com/581399 for details.", new Exception());
        }
        return this;
    }

    @Override // org.chromium.net.k.a
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public u1 h() {
        this.g = true;
        return this;
    }

    @Override // org.chromium.net.k.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public u1 d(int i) {
        this.i = i;
        return this;
    }

    @Override // org.chromium.net.k.a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public u1 k(int i) {
        this.n = true;
        this.o = i;
        return this;
    }

    @Override // org.chromium.net.k.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public u1 l(int i) {
        this.p = true;
        this.q = i;
        return this;
    }

    @Override // org.chromium.net.k.a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public u1 e(org.chromium.net.h0 h0Var, Executor executor) {
        Objects.requireNonNull(h0Var, "Invalid UploadDataProvider.");
        this.k = h0Var;
        Objects.requireNonNull(executor, "Invalid UploadDataProvider Executor.");
        this.l = executor;
        if (this.e == null) {
            this.e = HybridContentServer.WebRequestMethodType.POST;
        }
        return this;
    }
}
