package D3;

import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: MultiModelLoaderFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f748e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final o<Object, Object> f749f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<b<?, ?>> f750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<b<?, ?>> f752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p062m0.e<List<Throwable>> f753d;

    /* JADX INFO: compiled from: MultiModelLoaderFactory.java */
    private static class a implements o<Object, Object> {
        a() {
        }

        @Override // D3.o
        public o.a<Object> a(Object obj, int i5, int i6, p116x3.h hVar) {
            return null;
        }

        @Override // D3.o
        public boolean b(Object obj) {
            return false;
        }
    }

    /* JADX INFO: compiled from: MultiModelLoaderFactory.java */
    private static class b<Model, Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<Model> f754a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class<Data> f755b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final p<? extends Model, ? extends Data> f756c;

        public b(Class<Model> cls, Class<Data> cls2, p<? extends Model, ? extends Data> pVar) {
            this.f754a = cls;
            this.f755b = cls2;
            this.f756c = pVar;
        }

        public boolean a(Class<?> cls) {
            return this.f754a.isAssignableFrom(cls);
        }

        public boolean b(Class<?> cls, Class<?> cls2) {
            return a(cls) && this.f755b.isAssignableFrom(cls2);
        }
    }

    /* JADX INFO: compiled from: MultiModelLoaderFactory.java */
    static class c {
        c() {
        }

        public <Model, Data> r<Model, Data> a(List<o<Model, Data>> list, p062m0.e<List<Throwable>> eVar) {
            return new r<>(list, eVar);
        }
    }

    public s(p062m0.e<List<Throwable>> eVar) {
        this(eVar, f748e);
    }

    private <Model, Data> void a(Class<Model> cls, Class<Data> cls2, p<? extends Model, ? extends Data> pVar, boolean z4) {
        b<?, ?> bVar = new b<>(cls, cls2, pVar);
        List<b<?, ?>> list = this.f750a;
        list.add(z4 ? list.size() : 0, bVar);
    }

    private <Model, Data> o<Model, Data> c(b<?, ?> bVar) {
        return (o) R3.k.d(bVar.f756c.d(this));
    }

    private static <Model, Data> o<Model, Data> f() {
        return (o<Model, Data>) f749f;
    }

    synchronized <Model, Data> void b(Class<Model> cls, Class<Data> cls2, p<? extends Model, ? extends Data> pVar) {
        a(cls, cls2, pVar, true);
    }

    public synchronized <Model, Data> o<Model, Data> d(Class<Model> cls, Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z4 = false;
            for (b<?, ?> bVar : this.f750a) {
                if (this.f752c.contains(bVar)) {
                    z4 = true;
                } else if (bVar.b(cls, cls2)) {
                    this.f752c.add(bVar);
                    arrayList.add(c(bVar));
                    this.f752c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.f751b.a(arrayList, this.f753d);
            }
            if (arrayList.size() == 1) {
                return (o) arrayList.get(0);
            }
            if (!z4) {
                throw new Registry.NoModelLoaderAvailableException((Class<?>) cls, (Class<?>) cls2);
            }
            return f();
        } catch (Throwable th) {
            this.f752c.clear();
            throw th;
        }
    }

    synchronized <Model> List<o<Model, ?>> e(Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b<?, ?> bVar : this.f750a) {
                if (!this.f752c.contains(bVar) && bVar.a(cls)) {
                    this.f752c.add(bVar);
                    arrayList.add(c(bVar));
                    this.f752c.remove(bVar);
                }
            }
        } catch (Throwable th) {
            this.f752c.clear();
            throw th;
        }
        return arrayList;
    }

    synchronized List<Class<?>> g(Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b<?, ?> bVar : this.f750a) {
            if (!arrayList.contains(bVar.f755b) && bVar.a(cls)) {
                arrayList.add(bVar.f755b);
            }
        }
        return arrayList;
    }

    s(p062m0.e<List<Throwable>> eVar, c cVar) {
        this.f750a = new ArrayList();
        this.f752c = new HashSet();
        this.f753d = eVar;
        this.f751b = cVar;
    }
}
