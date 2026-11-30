package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class d extends ContextWrapper {
    static final l<?, ?> k = new a();
    private final ah.b a;
    private final i b;
    private final ph.g c;
    private final b.a d;
    private final List<com.bumptech.glide.request.h<Object>> e;
    private final Map<Class<?>, l<?, ?>> f;
    private final zg.k g;
    private final e h;
    private final int i;
    private com.bumptech.glide.request.i j;

    public d(Context context, ah.b bVar, i iVar, ph.g gVar, b.a aVar, Map<Class<?>, l<?, ?>> map, List<com.bumptech.glide.request.h<Object>> list, zg.k kVar, e eVar, int i) {
        super(context.getApplicationContext());
        this.a = bVar;
        this.b = iVar;
        this.c = gVar;
        this.d = aVar;
        this.e = list;
        this.f = map;
        this.g = kVar;
        this.h = eVar;
        this.i = i;
    }

    public <X> ph.k<ImageView, X> a(ImageView imageView, Class<X> cls) {
        return this.c.a(imageView, cls);
    }

    public ah.b b() {
        return this.a;
    }

    public List<com.bumptech.glide.request.h<Object>> c() {
        return this.e;
    }

    public synchronized com.bumptech.glide.request.i d() {
        try {
            if (this.j == null) {
                this.j = this.d.build().R();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.j;
    }

    public <T> l<?, T> e(Class<T> cls) {
        l<?, T> lVar = (l) this.f.get(cls);
        if (lVar == null) {
            for (Map.Entry<Class<?>, l<?, ?>> entry : this.f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    lVar = (l) entry.getValue();
                }
            }
        }
        return lVar == null ? (l<?, T>) k : lVar;
    }

    public zg.k f() {
        return this.g;
    }

    public e g() {
        return this.h;
    }

    public int h() {
        return this.i;
    }

    public i i() {
        return this.b;
    }
}
