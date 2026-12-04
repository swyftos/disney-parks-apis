package com.bumptech.glide.load.engine;

import com.bumptech.glide.Registry;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DecodeHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class g<Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<D3.o.a<?>> f15701a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<p116x3.e> f15702b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.e f15703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f15704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f15705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f15706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Class<?> f15707g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private h.e f15708h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private p116x3.h f15709i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map<Class<?>, p116x3.l<?>> f15710j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Class<Transcode> f15711k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f15712l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f15713m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private p116x3.e f15714n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.bumptech.glide.h f15715o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private p126z3.a f15716p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f15717q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f15718r;

    g() {
    }

    void a() {
        this.f15703c = null;
        this.f15704d = null;
        this.f15714n = null;
        this.f15707g = null;
        this.f15711k = null;
        this.f15709i = null;
        this.f15715o = null;
        this.f15710j = null;
        this.f15716p = null;
        this.f15701a.clear();
        this.f15712l = false;
        this.f15702b.clear();
        this.f15713m = false;
    }

    A3.b b() {
        return this.f15703c.b();
    }

    List<p116x3.e> c() {
        if (!this.f15713m) {
            this.f15713m = true;
            this.f15702b.clear();
            List<D3.o.a<?>> listG = g();
            int size = listG.size();
            for (int i5 = 0; i5 < size; i5++) {
                D3.o.a<?> aVar = listG.get(i5);
                if (!this.f15702b.contains(aVar.f732a)) {
                    this.f15702b.add(aVar.f732a);
                }
                for (int i6 = 0; i6 < aVar.f733b.size(); i6++) {
                    if (!this.f15702b.contains(aVar.f733b.get(i6))) {
                        this.f15702b.add(aVar.f733b.get(i6));
                    }
                }
            }
        }
        return this.f15702b;
    }

    B3.a d() {
        return this.f15708h.a();
    }

    p126z3.a e() {
        return this.f15716p;
    }

    int f() {
        return this.f15706f;
    }

    List<D3.o.a<?>> g() {
        if (!this.f15712l) {
            this.f15712l = true;
            this.f15701a.clear();
            List listI = this.f15703c.i().i(this.f15704d);
            int size = listI.size();
            for (int i5 = 0; i5 < size; i5++) {
                D3.o.a<?> aVarA = ((D3.o) listI.get(i5)).a(this.f15704d, this.f15705e, this.f15706f, this.f15709i);
                if (aVarA != null) {
                    this.f15701a.add(aVarA);
                }
            }
        }
        return this.f15701a;
    }

    <Data> q<Data, ?, Transcode> h(Class<Data> cls) {
        return this.f15703c.i().h(cls, this.f15707g, this.f15711k);
    }

    Class<?> i() {
        return this.f15704d.getClass();
    }

    List<D3.o<File, ?>> j(File file) throws Registry.NoModelLoaderAvailableException {
        return this.f15703c.i().i(file);
    }

    p116x3.h k() {
        return this.f15709i;
    }

    com.bumptech.glide.h l() {
        return this.f15715o;
    }

    List<Class<?>> m() {
        return this.f15703c.i().j(this.f15704d.getClass(), this.f15707g, this.f15711k);
    }

    <Z> p116x3.k<Z> n(p126z3.c<Z> cVar) {
        return this.f15703c.i().k(cVar);
    }

    <T> com.bumptech.glide.load.data.e<T> o(T t5) {
        return this.f15703c.i().l(t5);
    }

    p116x3.e p() {
        return this.f15714n;
    }

    <X> p116x3.d<X> q(X x4) throws Registry.NoSourceEncoderAvailableException {
        return this.f15703c.i().m(x4);
    }

    Class<?> r() {
        return this.f15711k;
    }

    <Z> p116x3.l<Z> s(Class<Z> cls) {
        p116x3.l<Z> lVar = (p116x3.l) this.f15710j.get(cls);
        if (lVar == null) {
            for (Map.Entry<Class<?>, p116x3.l<?>> entry : this.f15710j.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    lVar = (p116x3.l) entry.getValue();
                    break;
                }
            }
        }
        if (lVar != null) {
            return lVar;
        }
        if (!this.f15710j.isEmpty() || !this.f15717q) {
            return F3.c.c();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    int t() {
        return this.f15705e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    boolean u(Class<?> cls) {
        return h(cls) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    <R> void v(com.bumptech.glide.e eVar, Object obj, p116x3.e eVar2, int i5, int i6, p126z3.a aVar, Class<?> cls, Class<R> cls2, com.bumptech.glide.h hVar, p116x3.h hVar2, Map<Class<?>, p116x3.l<?>> map, boolean z4, boolean z5, h.e eVar3) {
        this.f15703c = eVar;
        this.f15704d = obj;
        this.f15714n = eVar2;
        this.f15705e = i5;
        this.f15706f = i6;
        this.f15716p = aVar;
        this.f15707g = cls;
        this.f15708h = eVar3;
        this.f15711k = cls2;
        this.f15715o = hVar;
        this.f15709i = hVar2;
        this.f15710j = map;
        this.f15717q = z4;
        this.f15718r = z5;
    }

    boolean w(p126z3.c<?> cVar) {
        return this.f15703c.i().n(cVar);
    }

    boolean x() {
        return this.f15718r;
    }

    boolean y(p116x3.e eVar) {
        List<D3.o.a<?>> listG = g();
        int size = listG.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (listG.get(i5).f732a.equals(eVar)) {
                return true;
            }
        }
        return false;
    }
}
