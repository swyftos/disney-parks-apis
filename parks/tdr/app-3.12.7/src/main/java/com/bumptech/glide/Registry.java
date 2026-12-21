package com.bumptech.glide;

import C3.o;
import C3.p;
import C3.q;
import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class Registry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f24998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final L3.a f24999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final L3.e f25000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final L3.f f25001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.bumptech.glide.load.data.f f25002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final J3.f f25003f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final L3.b f25004g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final L3.d f25005h = new L3.d();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final L3.c f25006i = new L3.c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p146l0.e<List<Throwable>> f25007j;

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

        public <M> NoModelLoaderAvailableException(M m10, List<o<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m10);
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
        p146l0.e<List<Throwable>> eVarE = R3.a.e();
        this.f25007j = eVarE;
        this.f24998a = new q(eVarE);
        this.f24999b = new L3.a();
        this.f25000c = new L3.e();
        this.f25001d = new L3.f();
        this.f25002e = new com.bumptech.glide.load.data.f();
        this.f25003f = new J3.f();
        this.f25004g = new L3.b();
        r(Arrays.asList("Animation", "Bitmap", "BitmapDrawable"));
    }

    private <Data, TResource, Transcode> List<com.bumptech.glide.load.engine.i<Data, TResource, Transcode>> f(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f25000c.d(cls, cls2)) {
            for (Class cls5 : this.f25003f.b(cls4, cls3)) {
                arrayList.add(new com.bumptech.glide.load.engine.i(cls, cls4, cls5, this.f25000c.b(cls, cls4), this.f25003f.a(cls4, cls5), this.f25007j));
            }
        }
        return arrayList;
    }

    public <Model, Data> Registry a(Class<Model> cls, Class<Data> cls2, p<Model, Data> pVar) {
        this.f24998a.a(cls, cls2, pVar);
        return this;
    }

    public <Data, TResource> Registry b(Class<Data> cls, Class<TResource> cls2, p291w3.j<Data, TResource> jVar) {
        e("legacy_append", cls, cls2, jVar);
        return this;
    }

    public <Data> Registry c(Class<Data> cls, p291w3.d<Data> dVar) {
        this.f24999b.a(cls, dVar);
        return this;
    }

    public <TResource> Registry d(Class<TResource> cls, p291w3.k<TResource> kVar) {
        this.f25001d.a(cls, kVar);
        return this;
    }

    public <Data, TResource> Registry e(String str, Class<Data> cls, Class<TResource> cls2, p291w3.j<Data, TResource> jVar) {
        this.f25000c.a(str, jVar, cls, cls2);
        return this;
    }

    public List<ImageHeaderParser> g() {
        List<ImageHeaderParser> listB = this.f25004g.b();
        if (listB.isEmpty()) {
            throw new NoImageHeaderParserException();
        }
        return listB;
    }

    public <Data, TResource, Transcode> com.bumptech.glide.load.engine.q<Data, TResource, Transcode> h(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        Class<Data> cls4;
        Class<TResource> cls5;
        Class<Transcode> cls6;
        com.bumptech.glide.load.engine.q<Data, TResource, Transcode> qVarA = this.f25006i.a(cls, cls2, cls3);
        com.bumptech.glide.load.engine.q<Data, TResource, Transcode> qVar = null;
        if (this.f25006i.c(qVarA)) {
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
            qVar = new com.bumptech.glide.load.engine.q<>(cls4, cls5, cls6, listF, this.f25007j);
        }
        this.f25006i.d(cls4, cls5, cls6, qVar);
        return qVar;
    }

    public <Model> List<o<Model, ?>> i(Model model) {
        return this.f24998a.d(model);
    }

    public <Model, TResource, Transcode> List<Class<?>> j(Class<Model> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        List<Class<?>> listA = this.f25005h.a(cls, cls2, cls3);
        if (listA == null) {
            listA = new ArrayList<>();
            Iterator<Class<?>> it = this.f24998a.c(cls).iterator();
            while (it.hasNext()) {
                for (Class<?> cls4 : this.f25000c.d(it.next(), cls2)) {
                    if (!this.f25003f.b(cls4, cls3).isEmpty() && !listA.contains(cls4)) {
                        listA.add(cls4);
                    }
                }
            }
            this.f25005h.b(cls, cls2, cls3, Collections.unmodifiableList(listA));
        }
        return listA;
    }

    public <X> p291w3.k<X> k(p317y3.c<X> cVar) throws NoResultEncoderAvailableException {
        p291w3.k<X> kVarB = this.f25001d.b(cVar.c());
        if (kVarB != null) {
            return kVarB;
        }
        throw new NoResultEncoderAvailableException(cVar.c());
    }

    public <X> com.bumptech.glide.load.data.e<X> l(X x10) {
        return this.f25002e.a(x10);
    }

    public <X> p291w3.d<X> m(X x10) throws NoSourceEncoderAvailableException {
        p291w3.d<X> dVarB = this.f24999b.b(x10.getClass());
        if (dVarB != null) {
            return dVarB;
        }
        throw new NoSourceEncoderAvailableException(x10.getClass());
    }

    public boolean n(p317y3.c<?> cVar) {
        return this.f25001d.b(cVar.c()) != null;
    }

    public Registry o(ImageHeaderParser imageHeaderParser) {
        this.f25004g.a(imageHeaderParser);
        return this;
    }

    public Registry p(com.bumptech.glide.load.data.e.a<?> aVar) {
        this.f25002e.b(aVar);
        return this;
    }

    public <TResource, Transcode> Registry q(Class<TResource> cls, Class<Transcode> cls2, J3.e<TResource, Transcode> eVar) {
        this.f25003f.c(cls, cls2, eVar);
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
        this.f25000c.e(arrayList);
        return this;
    }
}
