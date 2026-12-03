package com.bumptech.glide;

import D3.o;
import D3.p;
import D3.q;
import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class Registry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f15520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final M3.a f15521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final M3.e f15522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final M3.f f15523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.bumptech.glide.load.data.f f15524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final K3.f f15525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final M3.b f15526g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final M3.d f15527h = new M3.d();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final M3.c f15528i = new M3.c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p062m0.e<List<Throwable>> f15529j;

    public static class MissingComponentException extends RuntimeException {
        public MissingComponentException(String str) {
            super(str);
        }
    }

    public static final class NoImageHeaderParserException extends MissingComponentException {
        public NoImageHeaderParserException() {
            super("Failed to find image header parser.");
        }
    }

    public static class NoModelLoaderAvailableException extends MissingComponentException {
        public NoModelLoaderAvailableException(Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> NoModelLoaderAvailableException(M m5, List<o<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m5);
        }

        public NoModelLoaderAvailableException(Class<?> cls, Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    public static class NoResultEncoderAvailableException extends MissingComponentException {
        public NoResultEncoderAvailableException(Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    public static class NoSourceEncoderAvailableException extends MissingComponentException {
        public NoSourceEncoderAvailableException(Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public Registry() {
        p062m0.e<List<Throwable>> eVarE = S3.a.e();
        this.f15529j = eVarE;
        this.f15520a = new q(eVarE);
        this.f15521b = new M3.a();
        this.f15522c = new M3.e();
        this.f15523d = new M3.f();
        this.f15524e = new com.bumptech.glide.load.data.f();
        this.f15525f = new K3.f();
        this.f15526g = new M3.b();
        r(Arrays.asList("Animation", "Bitmap", "BitmapDrawable"));
    }

    private <Data, TResource, Transcode> List<com.bumptech.glide.load.engine.i<Data, TResource, Transcode>> f(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f15522c.d(cls, cls2)) {
            for (Class cls5 : this.f15525f.b(cls4, cls3)) {
                arrayList.add(new com.bumptech.glide.load.engine.i(cls, cls4, cls5, this.f15522c.b(cls, cls4), this.f15525f.a(cls4, cls5), this.f15529j));
            }
        }
        return arrayList;
    }

    public <Model, Data> Registry a(Class<Model> cls, Class<Data> cls2, p<Model, Data> pVar) {
        this.f15520a.a(cls, cls2, pVar);
        return this;
    }

    public <Data, TResource> Registry b(Class<Data> cls, Class<TResource> cls2, p116x3.j<Data, TResource> jVar) {
        e("legacy_append", cls, cls2, jVar);
        return this;
    }

    public <Data> Registry c(Class<Data> cls, p116x3.d<Data> dVar) {
        this.f15521b.a(cls, dVar);
        return this;
    }

    public <TResource> Registry d(Class<TResource> cls, p116x3.k<TResource> kVar) {
        this.f15523d.a(cls, kVar);
        return this;
    }

    public <Data, TResource> Registry e(String str, Class<Data> cls, Class<TResource> cls2, p116x3.j<Data, TResource> jVar) {
        this.f15522c.a(str, jVar, cls, cls2);
        return this;
    }

    public List<ImageHeaderParser> g() {
        List<ImageHeaderParser> listB = this.f15526g.b();
        if (listB.isEmpty()) {
            throw new NoImageHeaderParserException();
        }
        return listB;
    }

    public <Data, TResource, Transcode> com.bumptech.glide.load.engine.q<Data, TResource, Transcode> h(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        Class<Data> cls4;
        Class<TResource> cls5;
        Class<Transcode> cls6;
        com.bumptech.glide.load.engine.q<Data, TResource, Transcode> qVarA = this.f15528i.a(cls, cls2, cls3);
        com.bumptech.glide.load.engine.q<Data, TResource, Transcode> qVar = null;
        if (this.f15528i.c(qVarA)) {
            return null;
        }
        if (qVarA != null) {
            return qVarA;
        }
        List<com.bumptech.glide.load.engine.i<Data, TResource, Transcode>> listF = f(cls, cls2, cls3);
        if (listF.isEmpty()) {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
        } else {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
            qVar = new com.bumptech.glide.load.engine.q<>(cls4, cls5, cls6, listF, this.f15529j);
        }
        this.f15528i.d(cls4, cls5, cls6, qVar);
        return qVar;
    }

    public <Model> List<o<Model, ?>> i(Model model) {
        return this.f15520a.d(model);
    }

    public <Model, TResource, Transcode> List<Class<?>> j(Class<Model> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        List<Class<?>> listA = this.f15527h.a(cls, cls2, cls3);
        if (listA == null) {
            listA = new ArrayList<>();
            Iterator<Class<?>> it = this.f15520a.c(cls).iterator();
            while (it.hasNext()) {
                for (Class<?> cls4 : this.f15522c.d(it.next(), cls2)) {
                    if (!this.f15525f.b(cls4, cls3).isEmpty() && !listA.contains(cls4)) {
                        listA.add(cls4);
                    }
                }
            }
            this.f15527h.b(cls, cls2, cls3, Collections.unmodifiableList(listA));
        }
        return listA;
    }

    public <X> p116x3.k<X> k(p126z3.c<X> cVar) throws NoResultEncoderAvailableException {
        p116x3.k<X> kVarB = this.f15523d.b(cVar.c());
        if (kVarB != null) {
            return kVarB;
        }
        throw new NoResultEncoderAvailableException(cVar.c());
    }

    public <X> com.bumptech.glide.load.data.e<X> l(X x4) {
        return this.f15524e.a(x4);
    }

    public <X> p116x3.d<X> m(X x4) throws NoSourceEncoderAvailableException {
        p116x3.d<X> dVarB = this.f15521b.b(x4.getClass());
        if (dVarB != null) {
            return dVarB;
        }
        throw new NoSourceEncoderAvailableException(x4.getClass());
    }

    public boolean n(p126z3.c<?> cVar) {
        return this.f15523d.b(cVar.c()) != null;
    }

    public Registry o(ImageHeaderParser imageHeaderParser) {
        this.f15526g.a(imageHeaderParser);
        return this;
    }

    public Registry p(com.bumptech.glide.load.data.e.a<?> aVar) {
        this.f15524e.b(aVar);
        return this;
    }

    public <TResource, Transcode> Registry q(Class<TResource> cls, Class<Transcode> cls2, K3.e<TResource, Transcode> eVar) {
        this.f15525f.c(cls, cls2, eVar);
        return this;
    }

    public final Registry r(List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        arrayList.add("legacy_append");
        this.f15522c.e(arrayList);
        return this;
    }
}
