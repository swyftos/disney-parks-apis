package com.bumptech.glide.load.engine;

import com.bumptech.glide.Registry;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DecodeHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class g<Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<C3.o.a<?>> f25179a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<p291w3.e> f25180b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.e f25181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f25182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f25183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f25184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Class<?> f25185g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private h.e f25186h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private p291w3.h f25187i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map<Class<?>, p291w3.l<?>> f25188j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Class<Transcode> f25189k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f25190l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f25191m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private p291w3.e f25192n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.bumptech.glide.h f25193o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private p317y3.a f25194p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f25195q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f25196r;

    g() {
    }

    void a() {
        this.f25181c = null;
        this.f25182d = null;
        this.f25192n = null;
        this.f25185g = null;
        this.f25189k = null;
        this.f25187i = null;
        this.f25193o = null;
        this.f25188j = null;
        this.f25194p = null;
        this.f25179a.clear();
        this.f25190l = false;
        this.f25180b.clear();
        this.f25191m = false;
    }

    p330z3.b b() {
        return this.f25181c.b();
    }

    List<p291w3.e> c() {
        if (!this.f25191m) {
            this.f25191m = true;
            this.f25180b.clear();
            List<C3.o.a<?>> listG = g();
            int size = listG.size();
            for (int i10 = 0; i10 < size; i10++) {
                C3.o.a<?> aVar = listG.get(i10);
                if (!this.f25180b.contains(aVar.f951a)) {
                    this.f25180b.add(aVar.f951a);
                }
                for (int i11 = 0; i11 < aVar.f952b.size(); i11++) {
                    if (!this.f25180b.contains(aVar.f952b.get(i11))) {
                        this.f25180b.add(aVar.f952b.get(i11));
                    }
                }
            }
        }
        return this.f25180b;
    }

    A3.a d() {
        return this.f25186h.a();
    }

    p317y3.a e() {
        return this.f25194p;
    }

    int f() {
        return this.f25184f;
    }

    List<C3.o.a<?>> g() {
        if (!this.f25190l) {
            this.f25190l = true;
            this.f25179a.clear();
            List listI = this.f25181c.i().i(this.f25182d);
            int size = listI.size();
            for (int i10 = 0; i10 < size; i10++) {
                C3.o.a<?> aVarB = ((C3.o) listI.get(i10)).b(this.f25182d, this.f25183e, this.f25184f, this.f25187i);
                if (aVarB != null) {
                    this.f25179a.add(aVarB);
                }
            }
        }
        return this.f25179a;
    }

    <Data> q<Data, ?, Transcode> h(Class<Data> cls) {
        return this.f25181c.i().h(cls, this.f25185g, this.f25189k);
    }

    Class<?> i() {
        return this.f25182d.getClass();
    }

    List<C3.o<File, ?>> j(File file) throws Registry.NoModelLoaderAvailableException {
        return this.f25181c.i().i(file);
    }

    p291w3.h k() {
        return this.f25187i;
    }

    com.bumptech.glide.h l() {
        return this.f25193o;
    }

    List<Class<?>> m() {
        return this.f25181c.i().j(this.f25182d.getClass(), this.f25185g, this.f25189k);
    }

    <Z> p291w3.k<Z> n(p317y3.c<Z> cVar) {
        return this.f25181c.i().k(cVar);
    }

    <T> com.bumptech.glide.load.data.e<T> o(T t10) {
        return this.f25181c.i().l(t10);
    }

    p291w3.e p() {
        return this.f25192n;
    }

    <X> p291w3.d<X> q(X x10) throws Registry.NoSourceEncoderAvailableException {
        return this.f25181c.i().m(x10);
    }

    Class<?> r() {
        return this.f25189k;
    }

    <Z> p291w3.l<Z> s(Class<Z> cls) {
        p291w3.l<Z> lVar = (p291w3.l) this.f25188j.get(cls);
        if (lVar == null) {
            for (Map.Entry<Class<?>, p291w3.l<?>> entry : this.f25188j.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    lVar = (p291w3.l) entry.getValue();
                    break;
                }
            }
        }
        if (lVar != null) {
            return lVar;
        }
        if (!this.f25188j.isEmpty() || !this.f25195q) {
            return E3.c.c();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    int t() {
        return this.f25183e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    boolean u(Class<?> cls) {
        return h(cls) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    <R> void v(com.bumptech.glide.e eVar, Object obj, p291w3.e eVar2, int i10, int i11, p317y3.a aVar, Class<?> cls, Class<R> cls2, com.bumptech.glide.h hVar, p291w3.h hVar2, Map<Class<?>, p291w3.l<?>> map, boolean z10, boolean z11, h.e eVar3) {
        this.f25181c = eVar;
        this.f25182d = obj;
        this.f25192n = eVar2;
        this.f25183e = i10;
        this.f25184f = i11;
        this.f25194p = aVar;
        this.f25185g = cls;
        this.f25186h = eVar3;
        this.f25189k = cls2;
        this.f25193o = hVar;
        this.f25187i = hVar2;
        this.f25188j = map;
        this.f25195q = z10;
        this.f25196r = z11;
    }

    boolean w(p317y3.c<?> cVar) {
        return this.f25181c.i().n(cVar);
    }

    boolean x() {
        return this.f25196r;
    }

    boolean y(p291w3.e eVar) {
        List<C3.o.a<?>> listG = g();
        int size = listG.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (listG.get(i10).f951a.equals(eVar)) {
                return true;
            }
        }
        return false;
    }
}
