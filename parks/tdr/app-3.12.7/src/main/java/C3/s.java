package C3;

import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: MultiModelLoaderFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f967e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final o<Object, Object> f968f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<b<?, ?>> f969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<b<?, ?>> f971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p146l0.e<List<Throwable>> f972d;

    /* JADX INFO: compiled from: MultiModelLoaderFactory.java */
    private static class a implements o<Object, Object> {
        a() {
        }

        @Override // C3.o
        public boolean a(Object obj) {
            return false;
        }

        @Override // C3.o
        public o.a<Object> b(Object obj, int i10, int i11, p291w3.h hVar) {
            return null;
        }
    }

    /* JADX INFO: compiled from: MultiModelLoaderFactory.java */
    private static class b<Model, Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<Model> f973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class<Data> f974b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final p<? extends Model, ? extends Data> f975c;

        public b(Class<Model> cls, Class<Data> cls2, p<? extends Model, ? extends Data> pVar) {
            this.f973a = cls;
            this.f974b = cls2;
            this.f975c = pVar;
        }

        public boolean a(Class<?> cls) {
            return this.f973a.isAssignableFrom(cls);
        }

        public boolean b(Class<?> cls, Class<?> cls2) {
            return a(cls) && this.f974b.isAssignableFrom(cls2);
        }
    }

    /* JADX INFO: compiled from: MultiModelLoaderFactory.java */
    static class c {
        c() {
        }

        public <Model, Data> r<Model, Data> a(List<o<Model, Data>> list, p146l0.e<List<Throwable>> eVar) {
            return new r<>(list, eVar);
        }
    }

    public s(p146l0.e<List<Throwable>> eVar) {
        this(eVar, f967e);
    }

    private <Model, Data> void a(Class<Model> cls, Class<Data> cls2, p<? extends Model, ? extends Data> pVar, boolean z10) {
        b<?, ?> bVar = new b<>(cls, cls2, pVar);
        List<b<?, ?>> list = this.f969a;
        list.add(z10 ? list.size() : 0, bVar);
    }

    private <Model, Data> o<Model, Data> c(b<?, ?> bVar) {
        return (o) Q3.k.d(bVar.f975c.d(this));
    }

    private static <Model, Data> o<Model, Data> f() {
        return (o<Model, Data>) f968f;
    }

    synchronized <Model, Data> void b(Class<Model> cls, Class<Data> cls2, p<? extends Model, ? extends Data> pVar) {
        a(cls, cls2, pVar, true);
    }

    public synchronized <Model, Data> o<Model, Data> d(Class<Model> cls, Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z10 = false;
            for (b<?, ?> bVar : this.f969a) {
                if (this.f971c.contains(bVar)) {
                    z10 = true;
                } else if (bVar.b(cls, cls2)) {
                    this.f971c.add(bVar);
                    arrayList.add(c(bVar));
                    this.f971c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.f970b.a(arrayList, this.f972d);
            }
            if (arrayList.size() == 1) {
                return (o) arrayList.get(0);
            }
            if (!z10) {
                throw new Registry.NoModelLoaderAvailableException((Class<?>) cls, (Class<?>) cls2);
            }
            return f();
        } catch (Throwable th) {
            this.f971c.clear();
            throw th;
        }
    }

    synchronized <Model> List<o<Model, ?>> e(Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b<?, ?> bVar : this.f969a) {
                if (!this.f971c.contains(bVar) && bVar.a(cls)) {
                    this.f971c.add(bVar);
                    arrayList.add(c(bVar));
                    this.f971c.remove(bVar);
                }
            }
        } catch (Throwable th) {
            this.f971c.clear();
            throw th;
        }
        return arrayList;
    }

    synchronized List<Class<?>> g(Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b<?, ?> bVar : this.f969a) {
            if (!arrayList.contains(bVar.f974b) && bVar.a(cls)) {
                arrayList.add(bVar.f974b);
            }
        }
        return arrayList;
    }

    s(p146l0.e<List<Throwable>> eVar, c cVar) {
        this.f969a = new ArrayList();
        this.f971c = new HashSet();
        this.f972d = eVar;
        this.f970b = cVar;
    }
}
