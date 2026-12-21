package com.bumptech.glide;

import android.content.Context;
import com.bumptech.glide.manager.n;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: GlideBuilder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.load.engine.j f25022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p330z3.d f25023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p330z3.b f25024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private A3.h f25025f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private B3.a f25026g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private B3.a f25027h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private A3.a.InterfaceC0001a f25028i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private A3.i f25029j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.bumptech.glide.manager.c f25030k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private n.b f25033n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private B3.a f25034o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f25035p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List<M3.h<Object>> f25036q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, l<?, ?>> f25020a = new S.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f.a f25021b = new f.a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f25031l = 4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.bumptech.glide.c.a f25032m = new a();

    /* JADX INFO: compiled from: GlideBuilder.java */
    class a implements com.bumptech.glide.c.a {
        a() {
        }

        @Override // com.bumptech.glide.c.a
        public M3.i build() {
            return new M3.i();
        }
    }

    /* JADX INFO: compiled from: GlideBuilder.java */
    static final class b {
        b() {
        }
    }

    /* JADX INFO: compiled from: GlideBuilder.java */
    public static final class c {
    }

    com.bumptech.glide.c a(Context context, List<K3.b> list, K3.a aVar) {
        if (this.f25026g == null) {
            this.f25026g = B3.a.K();
        }
        if (this.f25027h == null) {
            this.f25027h = B3.a.H();
        }
        if (this.f25034o == null) {
            this.f25034o = B3.a.k();
        }
        if (this.f25029j == null) {
            this.f25029j = new A3.i.a(context).a();
        }
        if (this.f25030k == null) {
            this.f25030k = new com.bumptech.glide.manager.e();
        }
        if (this.f25023d == null) {
            int iB = this.f25029j.b();
            if (iB > 0) {
                this.f25023d = new p330z3.j(iB);
            } else {
                this.f25023d = new p330z3.e();
            }
        }
        if (this.f25024e == null) {
            this.f25024e = new p330z3.i(this.f25029j.a());
        }
        if (this.f25025f == null) {
            this.f25025f = new A3.g(this.f25029j.d());
        }
        if (this.f25028i == null) {
            this.f25028i = new A3.f(context);
        }
        if (this.f25022c == null) {
            this.f25022c = new com.bumptech.glide.load.engine.j(this.f25025f, this.f25028i, this.f25027h, this.f25026g, B3.a.R(), this.f25034o, this.f25035p);
        }
        List<M3.h<Object>> list2 = this.f25036q;
        if (list2 == null) {
            this.f25036q = Collections.EMPTY_LIST;
        } else {
            this.f25036q = Collections.unmodifiableList(list2);
        }
        return new com.bumptech.glide.c(context, this.f25022c, this.f25025f, this.f25023d, this.f25024e, new n(this.f25033n), this.f25030k, this.f25031l, this.f25032m, this.f25020a, this.f25036q, list, aVar, this.f25021b.b());
    }

    public d b(A3.a.InterfaceC0001a interfaceC0001a) {
        this.f25028i = interfaceC0001a;
        return this;
    }

    void c(n.b bVar) {
        this.f25033n = bVar;
    }
}
