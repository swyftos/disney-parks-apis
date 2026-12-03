package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: GlideContext.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class e extends ContextWrapper {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final l<?, ?> f15560k = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A3.b f15561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final R3.f.b<Registry> f15562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final O3.f f15563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c.a f15564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<N3.h<Object>> f15565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<Class<?>, l<?, ?>> f15566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.j f15567g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f f15568h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f15569i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private N3.i f15570j;

    public e(Context context, A3.b bVar, R3.f.b<Registry> bVar2, O3.f fVar, c.a aVar, Map<Class<?>, l<?, ?>> map, List<N3.h<Object>> list, com.bumptech.glide.load.engine.j jVar, f fVar2, int i5) {
        super(context.getApplicationContext());
        this.f15561a = bVar;
        this.f15563c = fVar;
        this.f15564d = aVar;
        this.f15565e = list;
        this.f15566f = map;
        this.f15567g = jVar;
        this.f15568h = fVar2;
        this.f15569i = i5;
        this.f15562b = R3.f.a(bVar2);
    }

    public <X> O3.j<ImageView, X> a(ImageView imageView, Class<X> cls) {
        return this.f15563c.a(imageView, cls);
    }

    public A3.b b() {
        return this.f15561a;
    }

    public List<N3.h<Object>> c() {
        return this.f15565e;
    }

    public synchronized N3.i d() {
        try {
            if (this.f15570j == null) {
                this.f15570j = this.f15564d.build().b0();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f15570j;
    }

    public <T> l<?, T> e(Class<T> cls) {
        l<?, T> lVar = (l) this.f15566f.get(cls);
        if (lVar == null) {
            for (Map.Entry<Class<?>, l<?, ?>> entry : this.f15566f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    lVar = (l) entry.getValue();
                }
            }
        }
        return lVar == null ? (l<?, T>) f15560k : lVar;
    }

    public com.bumptech.glide.load.engine.j f() {
        return this.f15567g;
    }

    public f g() {
        return this.f15568h;
    }

    public int h() {
        return this.f15569i;
    }

    public Registry i() {
        return this.f15562b.get();
    }
}
