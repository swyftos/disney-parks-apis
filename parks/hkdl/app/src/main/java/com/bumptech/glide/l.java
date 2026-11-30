package com.bumptech.glide;

import ah.q;
import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import wg.t;
import wg.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class l {
    private final q a;
    private final lh.a b;
    private final lh.e c;
    private final lh.f d;
    private final com.bumptech.glide.load.data.f e;
    private final ih.f f;
    private final lh.b g;
    private final lh.d h = new lh.d();
    private final lh.c i = new lh.c();
    private final t4.g<List<Throwable>> j;

    public static class a extends RuntimeException {
        public a(String str) {
            super(str);
        }
    }

    public static final class b extends a {
        public b() {
            super("Failed to find image header parser.");
        }
    }

    public static class c extends a {
        public c(Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> c(M m, List<ah.o<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m);
        }

        public c(Class<?> cls, Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    public static class d extends a {
        public d(Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    public static class e extends a {
        public e(Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public l() {
        t4.g<List<Throwable>> gVarE = qh.a.e();
        this.j = gVarE;
        this.a = new q(gVarE);
        this.b = new lh.a();
        this.c = new lh.e();
        this.d = new lh.f();
        this.e = new com.bumptech.glide.load.data.f();
        this.f = new ih.f();
        this.g = new lh.b();
        s(Arrays.asList("Animation", "Bitmap", "BitmapDrawable"));
    }

    private <Data, TResource, Transcode> List<wg.i<Data, TResource, Transcode>> f(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.c.d(cls, cls2)) {
            for (Class cls5 : this.f.b(cls4, cls3)) {
                arrayList.add(new wg.i(cls, cls4, cls5, this.c.b(cls, cls4), this.f.a(cls4, cls5), this.j));
            }
        }
        return arrayList;
    }

    public <Model, Data> l a(Class<Model> cls, Class<Data> cls2, ah.p<Model, Data> pVar) {
        this.a.a(cls, cls2, pVar);
        return this;
    }

    public <Data, TResource> l b(Class<Data> cls, Class<TResource> cls2, ug.k<Data, TResource> kVar) {
        e("legacy_append", cls, cls2, kVar);
        return this;
    }

    public <Data> l c(Class<Data> cls, ug.d<Data> dVar) {
        this.b.a(cls, dVar);
        return this;
    }

    public <TResource> l d(Class<TResource> cls, ug.l<TResource> lVar) {
        this.d.a(cls, lVar);
        return this;
    }

    public <Data, TResource> l e(String str, Class<Data> cls, Class<TResource> cls2, ug.k<Data, TResource> kVar) {
        this.c.a(str, kVar, cls, cls2);
        return this;
    }

    public List<ImageHeaderParser> g() {
        List<ImageHeaderParser> listB = this.g.b();
        if (listB.isEmpty()) {
            throw new b();
        }
        return listB;
    }

    public <Data, TResource, Transcode> t<Data, TResource, Transcode> h(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        Class<Data> cls4;
        Class<TResource> cls5;
        Class<Transcode> cls6;
        t<Data, TResource, Transcode> tVarA = this.i.a(cls, cls2, cls3);
        t<Data, TResource, Transcode> tVar = null;
        if (this.i.c(tVarA)) {
            return null;
        }
        if (tVarA != null) {
            return tVarA;
        }
        List<wg.i<Data, TResource, Transcode>> listF = f(cls, cls2, cls3);
        if (listF.isEmpty()) {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
        } else {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
            tVar = new t<>(cls4, cls5, cls6, listF, this.j);
        }
        this.i.d(cls4, cls5, cls6, tVar);
        return tVar;
    }

    public <Model> List<ah.o<Model, ?>> i(Model model) {
        return this.a.d(model);
    }

    public <Model, TResource, Transcode> List<Class<?>> j(Class<Model> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        List<Class<?>> listA = this.h.a(cls, cls2, cls3);
        if (listA == null) {
            listA = new ArrayList<>();
            Iterator<Class<?>> it = this.a.c(cls).iterator();
            while (it.hasNext()) {
                for (Class<?> cls4 : this.c.d(it.next(), cls2)) {
                    if (!this.f.b(cls4, cls3).isEmpty() && !listA.contains(cls4)) {
                        listA.add(cls4);
                    }
                }
            }
            this.h.b(cls, cls2, cls3, Collections.unmodifiableList(listA));
        }
        return listA;
    }

    public <X> ug.l<X> k(v<X> vVar) throws d {
        ug.l<X> lVarB = this.d.b(vVar.b());
        if (lVarB != null) {
            return lVarB;
        }
        throw new d(vVar.b());
    }

    public <X> com.bumptech.glide.load.data.e<X> l(X x) {
        return this.e.a(x);
    }

    public <X> ug.d<X> m(X x) throws e {
        ug.d<X> dVarB = this.b.b(x.getClass());
        if (dVarB != null) {
            return dVarB;
        }
        throw new e(x.getClass());
    }

    public boolean n(v<?> vVar) {
        return this.d.b(vVar.b()) != null;
    }

    public l o(ImageHeaderParser imageHeaderParser) {
        this.g.a(imageHeaderParser);
        return this;
    }

    public l p(com.bumptech.glide.load.data.e.a<?> aVar) {
        this.e.b(aVar);
        return this;
    }

    public <TResource, Transcode> l q(Class<TResource> cls, Class<Transcode> cls2, ih.e<TResource, Transcode> eVar) {
        this.f.c(cls, cls2, eVar);
        return this;
    }

    public <Model, Data> l r(Class<Model> cls, Class<Data> cls2, ah.p<? extends Model, ? extends Data> pVar) {
        this.a.f(cls, cls2, pVar);
        return this;
    }

    public final l s(List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        arrayList.add("legacy_append");
        this.c.e(arrayList);
        return this;
    }
}
