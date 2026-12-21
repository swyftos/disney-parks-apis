package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: GlideContext.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class e extends ContextWrapper {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final l<?, ?> f25038k = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p330z3.b f25039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Q3.f.b<Registry> f25040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final N3.f f25041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c.a f25042d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<M3.h<Object>> f25043e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<Class<?>, l<?, ?>> f25044f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.j f25045g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f f25046h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f25047i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private M3.i f25048j;

    public e(Context context, p330z3.b bVar, Q3.f.b<Registry> bVar2, N3.f fVar, c.a aVar, Map<Class<?>, l<?, ?>> map, List<M3.h<Object>> list, com.bumptech.glide.load.engine.j jVar, f fVar2, int i10) {
        super(context.getApplicationContext());
        this.f25039a = bVar;
        this.f25041c = fVar;
        this.f25042d = aVar;
        this.f25043e = list;
        this.f25044f = map;
        this.f25045g = jVar;
        this.f25046h = fVar2;
        this.f25047i = i10;
        this.f25040b = Q3.f.a(bVar2);
    }

    public <X> N3.j<ImageView, X> a(ImageView imageView, Class<X> cls) {
        return this.f25041c.a(imageView, cls);
    }

    public p330z3.b b() {
        return this.f25039a;
    }

    public List<M3.h<Object>> c() {
        return this.f25043e;
    }

    public synchronized M3.i d() {
        try {
            if (this.f25048j == null) {
                this.f25048j = this.f25042d.build().b0();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f25048j;
    }

    public <T> l<?, T> e(Class<T> cls) {
        l<?, T> lVar = (l) this.f25044f.get(cls);
        if (lVar == null) {
            for (Map.Entry<Class<?>, l<?, ?>> entry : this.f25044f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    lVar = (l) entry.getValue();
                }
            }
        }
        return lVar == null ? (l<?, T>) f25038k : lVar;
    }

    public com.bumptech.glide.load.engine.j f() {
        return this.f25045g;
    }

    public f g() {
        return this.f25046h;
    }

    public int h() {
        return this.f25047i;
    }

    public Registry i() {
        return this.f25040b.get();
    }
}
