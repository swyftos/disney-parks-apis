package com.bumptech.glide;

import android.content.Context;
import com.bumptech.glide.manager.n;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: GlideBuilder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.load.engine.j f15544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private A3.d f15545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private A3.b f15546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private B3.h f15547f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private C3.a f15548g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private C3.a f15549h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private B3.a.InterfaceC0001a f15550i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private B3.i f15551j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.bumptech.glide.manager.c f15552k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private n.b f15555n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private C3.a f15556o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f15557p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List<N3.h<Object>> f15558q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, l<?, ?>> f15542a = new S.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f.a f15543b = new f.a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f15553l = 4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.bumptech.glide.c.a f15554m = new a();

    /* JADX INFO: compiled from: GlideBuilder.java */
    class a implements com.bumptech.glide.c.a {
        a() {
        }

        @Override // com.bumptech.glide.c.a
        public N3.i build() {
            return new N3.i();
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

    com.bumptech.glide.c a(Context context, List<L3.b> list, L3.a aVar) {
        if (this.f15548g == null) {
            this.f15548g = C3.a.P();
        }
        if (this.f15549h == null) {
            this.f15549h = C3.a.G();
        }
        if (this.f15556o == null) {
            this.f15556o = C3.a.k();
        }
        if (this.f15551j == null) {
            this.f15551j = new B3.i.a(context).a();
        }
        if (this.f15552k == null) {
            this.f15552k = new com.bumptech.glide.manager.e();
        }
        if (this.f15545d == null) {
            int iB = this.f15551j.b();
            if (iB > 0) {
                this.f15545d = new A3.j(iB);
            } else {
                this.f15545d = new A3.e();
            }
        }
        if (this.f15546e == null) {
            this.f15546e = new A3.i(this.f15551j.a());
        }
        if (this.f15547f == null) {
            this.f15547f = new B3.g(this.f15551j.d());
        }
        if (this.f15550i == null) {
            this.f15550i = new B3.f(context);
        }
        if (this.f15544c == null) {
            this.f15544c = new com.bumptech.glide.load.engine.j(this.f15547f, this.f15550i, this.f15549h, this.f15548g, C3.a.R(), this.f15556o, this.f15557p);
        }
        List<N3.h<Object>> list2 = this.f15558q;
        if (list2 == null) {
            this.f15558q = Collections.EMPTY_LIST;
        } else {
            this.f15558q = Collections.unmodifiableList(list2);
        }
        return new com.bumptech.glide.c(context, this.f15544c, this.f15547f, this.f15545d, this.f15546e, new n(this.f15555n), this.f15552k, this.f15553l, this.f15554m, this.f15542a, this.f15558q, list, aVar, this.f15543b.b());
    }

    public d b(B3.a.InterfaceC0001a interfaceC0001a) {
        this.f15550i = interfaceC0001a;
        return this;
    }

    void c(n.b bVar) {
        this.f15555n = bVar;
    }
}
