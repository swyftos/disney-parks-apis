package com.bumptech.glide;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c {
    private wg.k c;
    private xg.d d;
    private xg.b e;
    private yg.h f;
    private zg.a g;
    private zg.a h;
    private yg.a.InterfaceC0312a i;
    private yg.i j;
    private jh.c k;
    private jh.o.b n;
    private zg.a o;
    private boolean p;
    private List<com.bumptech.glide.request.f<Object>> q;
    private final Map<Class<?>, p<?, ?>> a = new androidx.collection.a();
    private final e.a b = new e.a();
    private int l = 4;
    private com.bumptech.glide.b.a m = new a();

    class a implements com.bumptech.glide.b.a {
        a() {
        }

        @Override // com.bumptech.glide.b.a
        public com.bumptech.glide.request.g build() {
            return new com.bumptech.glide.request.g();
        }
    }

    static final class b {
        b() {
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.c$c, reason: collision with other inner class name */
    public static final class C0135c {
    }

    com.bumptech.glide.b a(Context context, List<kh.b> list, kh.a aVar) {
        if (this.g == null) {
            this.g = zg.a.y();
        }
        if (this.h == null) {
            this.h = zg.a.q();
        }
        if (this.o == null) {
            this.o = zg.a.i();
        }
        if (this.j == null) {
            this.j = new yg.i.a(context).a();
        }
        if (this.k == null) {
            this.k = new jh.e();
        }
        if (this.d == null) {
            int iB = this.j.b();
            if (iB > 0) {
                this.d = new xg.j(iB);
            } else {
                this.d = new xg.e();
            }
        }
        if (this.e == null) {
            this.e = new xg.i(this.j.a());
        }
        if (this.f == null) {
            this.f = new yg.g(this.j.d());
        }
        if (this.i == null) {
            this.i = new yg.f(context);
        }
        if (this.c == null) {
            this.c = new wg.k(this.f, this.i, this.h, this.g, zg.a.B(), this.o, this.p);
        }
        List<com.bumptech.glide.request.f<Object>> list2 = this.q;
        if (list2 == null) {
            this.q = Collections.EMPTY_LIST;
        } else {
            this.q = Collections.unmodifiableList(list2);
        }
        return new com.bumptech.glide.b(context, this.c, this.f, this.d, this.e, new jh.o(this.n), this.k, this.l, this.m, this.a, this.q, list, aVar, this.b.b());
    }

    void b(jh.o.b bVar) {
        this.n = bVar;
    }
}
