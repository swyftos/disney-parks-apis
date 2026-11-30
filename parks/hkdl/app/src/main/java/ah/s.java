package ah;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class s {
    private static final c e = new c();
    private static final o<Object, Object> f = new a();
    private final List<b<?, ?>> a;
    private final c b;
    private final Set<b<?, ?>> c;
    private final t4.g<List<Throwable>> d;

    private static class a implements o<Object, Object> {
        a() {
        }

        @Override // ah.o
        public o.a<Object> a(Object obj, int i, int i2, ug.i iVar) {
            return null;
        }

        @Override // ah.o
        public boolean b(Object obj) {
            return false;
        }
    }

    private static class b<Model, Data> {
        private final Class<Model> a;
        final Class<Data> b;
        final p<? extends Model, ? extends Data> c;

        public b(Class<Model> cls, Class<Data> cls2, p<? extends Model, ? extends Data> pVar) {
            this.a = cls;
            this.b = cls2;
            this.c = pVar;
        }

        public boolean a(Class<?> cls) {
            return this.a.isAssignableFrom(cls);
        }

        public boolean b(Class<?> cls, Class<?> cls2) {
            return a(cls) && this.b.isAssignableFrom(cls2);
        }
    }

    static class c {
        c() {
        }

        public <Model, Data> r<Model, Data> a(List<o<Model, Data>> list, t4.g<List<Throwable>> gVar) {
            return new r<>(list, gVar);
        }
    }

    public s(t4.g<List<Throwable>> gVar) {
        this(gVar, e);
    }

    private <Model, Data> void a(Class<Model> cls, Class<Data> cls2, p<? extends Model, ? extends Data> pVar, boolean z) {
        b<?, ?> bVar = new b<>(cls, cls2, pVar);
        List<b<?, ?>> list = this.a;
        list.add(z ? list.size() : 0, bVar);
    }

    private <Model, Data> o<Model, Data> c(b<?, ?> bVar) {
        return (o) ph.k.e(bVar.c.e(this));
    }

    private static <Model, Data> o<Model, Data> f() {
        return (o<Model, Data>) f;
    }

    private <Model, Data> p<Model, Data> h(b<?, ?> bVar) {
        return (p<Model, Data>) bVar.c;
    }

    synchronized <Model, Data> void b(Class<Model> cls, Class<Data> cls2, p<? extends Model, ? extends Data> pVar) {
        a(cls, cls2, pVar, true);
    }

    public synchronized <Model, Data> o<Model, Data> d(Class<Model> cls, Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (b<?, ?> bVar : this.a) {
                if (this.c.contains(bVar)) {
                    z = true;
                } else if (bVar.b(cls, cls2)) {
                    this.c.add(bVar);
                    arrayList.add(c(bVar));
                    this.c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.b.a(arrayList, this.d);
            }
            if (arrayList.size() == 1) {
                return (o) arrayList.get(0);
            }
            if (!z) {
                throw new com.bumptech.glide.l.c((Class<?>) cls, (Class<?>) cls2);
            }
            return f();
        } catch (Throwable th2) {
            this.c.clear();
            throw th2;
        }
    }

    synchronized <Model> List<o<Model, ?>> e(Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b<?, ?> bVar : this.a) {
                if (!this.c.contains(bVar) && bVar.a(cls)) {
                    this.c.add(bVar);
                    arrayList.add(c(bVar));
                    this.c.remove(bVar);
                }
            }
        } catch (Throwable th2) {
            this.c.clear();
            throw th2;
        }
        return arrayList;
    }

    synchronized List<Class<?>> g(Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b<?, ?> bVar : this.a) {
            if (!arrayList.contains(bVar.b) && bVar.a(cls)) {
                arrayList.add(bVar.b);
            }
        }
        return arrayList;
    }

    synchronized <Model, Data> List<p<? extends Model, ? extends Data>> i(Class<Model> cls, Class<Data> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<b<?, ?>> it = this.a.iterator();
        while (it.hasNext()) {
            b<?, ?> next = it.next();
            if (next.b(cls, cls2)) {
                it.remove();
                arrayList.add(h(next));
            }
        }
        return arrayList;
    }

    synchronized <Model, Data> List<p<? extends Model, ? extends Data>> j(Class<Model> cls, Class<Data> cls2, p<? extends Model, ? extends Data> pVar) {
        List<p<? extends Model, ? extends Data>> listI;
        listI = i(cls, cls2);
        b(cls, cls2, pVar);
        return listI;
    }

    s(t4.g<List<Throwable>> gVar, c cVar) {
        this.a = new ArrayList();
        this.c = new HashSet();
        this.d = gVar;
        this.b = cVar;
    }
}
