package ah;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class q {
    private final s a;
    private final a b;

    private static class a {
        private final Map<Class<?>, C0011a<?>> a = new HashMap();

        /* JADX INFO: renamed from: ah.q$a$a, reason: collision with other inner class name */
        private static class C0011a<Model> {
            final List<o<Model, ?>> a;

            public C0011a(List<o<Model, ?>> list) {
                this.a = list;
            }
        }

        a() {
        }

        public void a() {
            this.a.clear();
        }

        public <Model> List<o<Model, ?>> b(Class<Model> cls) {
            C0011a<?> c0011a = this.a.get(cls);
            if (c0011a == null) {
                return null;
            }
            return (List<o<Model, ?>>) c0011a.a;
        }

        public <Model> void c(Class<Model> cls, List<o<Model, ?>> list) {
            if (this.a.put(cls, new C0011a<>(list)) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    public q(t4.g<List<Throwable>> gVar) {
        this(new s(gVar));
    }

    private static <A> Class<A> b(A a2) {
        return (Class<A>) a2.getClass();
    }

    private synchronized <A> List<o<A, ?>> e(Class<A> cls) {
        List<o<A, ?>> listB;
        listB = this.b.b(cls);
        if (listB == null) {
            listB = Collections.unmodifiableList(this.a.e(cls));
            this.b.c(cls, listB);
        }
        return listB;
    }

    private <Model, Data> void g(List<p<? extends Model, ? extends Data>> list) {
        Iterator<p<? extends Model, ? extends Data>> it = list.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
    }

    public synchronized <Model, Data> void a(Class<Model> cls, Class<Data> cls2, p<? extends Model, ? extends Data> pVar) {
        this.a.b(cls, cls2, pVar);
        this.b.a();
    }

    public synchronized List<Class<?>> c(Class<?> cls) {
        return this.a.g(cls);
    }

    public <A> List<o<A, ?>> d(A a2) {
        List<o<A, ?>> listE = e(b(a2));
        if (listE.isEmpty()) {
            throw new com.bumptech.glide.l.c(a2);
        }
        int size = listE.size();
        List<o<A, ?>> arrayList = Collections.EMPTY_LIST;
        boolean z = true;
        for (int i = 0; i < size; i++) {
            o<A, ?> oVar = listE.get(i);
            if (oVar.b(a2)) {
                if (z) {
                    arrayList = new ArrayList<>(size - i);
                    z = false;
                }
                arrayList.add(oVar);
            }
        }
        if (arrayList.isEmpty()) {
            throw new com.bumptech.glide.l.c(a2, listE);
        }
        return arrayList;
    }

    public synchronized <Model, Data> void f(Class<Model> cls, Class<Data> cls2, p<? extends Model, ? extends Data> pVar) {
        g(this.a.j(cls, cls2, pVar));
        this.b.a();
    }

    private q(s sVar) {
        this.b = new a();
        this.a = sVar;
    }
}
