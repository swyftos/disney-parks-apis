package com.bumptech.glide;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import mh.p;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class c {
    private zg.k c;
    private ah.d d;
    private ah.b e;
    private bh.h f;
    private ch.a g;
    private ch.a h;
    private bh.a.InterfaceC0069a i;
    private bh.i j;
    private mh.d k;
    private p.b n;
    private ch.a o;
    private boolean p;
    private List<com.bumptech.glide.request.h<Object>> q;
    private final Map<Class<?>, l<?, ?>> a = new androidx.collection.a();
    private final com.bumptech.glide.e.a b = new com.bumptech.glide.e.a();
    private int l = 4;
    private com.bumptech.glide.b.a m = new a();

    class a implements com.bumptech.glide.b.a {
        a() {
        }

        @Override // com.bumptech.glide.b.a
        public com.bumptech.glide.request.i build() {
            return new com.bumptech.glide.request.i();
        }
    }

    static final class b {
        b() {
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.c$c, reason: collision with other inner class name */
    static final class C0119c {
        C0119c() {
        }
    }

    public static final class d {
    }

    public static final class e {
        private e() {
        }
    }

    com.bumptech.glide.b a(Context context) {
        if (this.g == null) {
            this.g = ch.a.K();
        }
        if (this.h == null) {
            this.h = ch.a.D();
        }
        if (this.o == null) {
            this.o = ch.a.u();
        }
        if (this.j == null) {
            this.j = new bh.i.a(context).a();
        }
        if (this.k == null) {
            this.k = new mh.f();
        }
        if (this.d == null) {
            int iB = this.j.b();
            if (iB > 0) {
                this.d = new ah.j(iB);
            } else {
                this.d = new ah.e();
            }
        }
        if (this.e == null) {
            this.e = new ah.i(this.j.a());
        }
        if (this.f == null) {
            this.f = new bh.g(this.j.d());
        }
        if (this.i == null) {
            this.i = new bh.f(context);
        }
        if (this.c == null) {
            this.c = new zg.k(this.f, this.i, this.h, this.g, ch.a.O(), this.o, this.p);
        }
        List<com.bumptech.glide.request.h<Object>> list = this.q;
        if (list == null) {
            this.q = Collections.EMPTY_LIST;
        } else {
            this.q = Collections.unmodifiableList(list);
        }
        com.bumptech.glide.e eVarB = this.b.b();
        return new com.bumptech.glide.b(context, this.c, this.f, this.d, this.e, new p(this.n, eVarB), this.k, this.l, this.m, this.a, this.q, eVarB);
    }

    void b(p.b bVar) {
        this.n = bVar;
    }
}
