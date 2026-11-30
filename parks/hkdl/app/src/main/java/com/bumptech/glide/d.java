package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class d extends ContextWrapper {
    static final p<?, ?> k = new a();
    private final xg.b a;
    private final ph.f.b<l> b;
    private final mh.g c;
    private final b.a d;
    private final List<com.bumptech.glide.request.f<Object>> e;
    private final Map<Class<?>, p<?, ?>> f;
    private final wg.k g;
    private final e h;
    private final int i;
    private com.bumptech.glide.request.g j;

    public d(Context context, xg.b bVar, ph.f.b<l> bVar2, mh.g gVar, b.a aVar, Map<Class<?>, p<?, ?>> map, List<com.bumptech.glide.request.f<Object>> list, wg.k kVar, e eVar, int i) {
        super(context.getApplicationContext());
        this.a = bVar;
        this.c = gVar;
        this.d = aVar;
        this.e = list;
        this.f = map;
        this.g = kVar;
        this.h = eVar;
        this.i = i;
        this.b = ph.f.a(bVar2);
    }

    public <X> mh.j<ImageView, X> a(ImageView imageView, Class<X> cls) {
        return this.c.a(imageView, cls);
    }

    public xg.b b() {
        return this.a;
    }

    public List<com.bumptech.glide.request.f<Object>> c() {
        return this.e;
    }

    public synchronized com.bumptech.glide.request.g d() {
        try {
            if (this.j == null) {
                this.j = this.d.build().U();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.j;
    }

    public <T> p<?, T> e(Class<T> cls) {
        p<?, T> pVar = (p) this.f.get(cls);
        if (pVar == null) {
            for (Map.Entry<Class<?>, p<?, ?>> entry : this.f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    pVar = (p) entry.getValue();
                }
            }
        }
        return pVar == null ? (p<?, T>) k : pVar;
    }

    public wg.k f() {
        return this.g;
    }

    public e g() {
        return this.h;
    }

    public int h() {
        return this.i;
    }

    public l i() {
        return this.b.get();
    }
}
