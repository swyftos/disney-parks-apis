package D3;

import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ModelLoaderRegistry.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f736b;

    /* JADX INFO: compiled from: ModelLoaderRegistry.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<Class<?>, C0014a<?>> f737a = new HashMap();

        /* JADX INFO: renamed from: D3.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ModelLoaderRegistry.java */
        private static class C0014a<Model> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final List<o<Model, ?>> f738a;

            public C0014a(List<o<Model, ?>> list) {
                this.f738a = list;
            }
        }

        a() {
        }

        public void a() {
            this.f737a.clear();
        }

        public <Model> List<o<Model, ?>> b(Class<Model> cls) {
            C0014a<?> c0014a = this.f737a.get(cls);
            if (c0014a == null) {
                return null;
            }
            return (List<o<Model, ?>>) c0014a.f738a;
        }

        public <Model> void c(Class<Model> cls, List<o<Model, ?>> list) {
            if (this.f737a.put(cls, new C0014a<>(list)) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    public q(p062m0.e<List<Throwable>> eVar) {
        this(new s(eVar));
    }

    private static <A> Class<A> b(A a5) {
        return (Class<A>) a5.getClass();
    }

    private synchronized <A> List<o<A, ?>> e(Class<A> cls) {
        List<o<A, ?>> listB;
        listB = this.f736b.b(cls);
        if (listB == null) {
            listB = Collections.unmodifiableList(this.f735a.e(cls));
            this.f736b.c(cls, listB);
        }
        return listB;
    }

    public synchronized <Model, Data> void a(Class<Model> cls, Class<Data> cls2, p<? extends Model, ? extends Data> pVar) {
        this.f735a.b(cls, cls2, pVar);
        this.f736b.a();
    }

    public synchronized List<Class<?>> c(Class<?> cls) {
        return this.f735a.g(cls);
    }

    public <A> List<o<A, ?>> d(A a5) {
        List<o<A, ?>> listE = e(b(a5));
        if (listE.isEmpty()) {
            throw new Registry.NoModelLoaderAvailableException(a5);
        }
        int size = listE.size();
        List<o<A, ?>> arrayList = Collections.EMPTY_LIST;
        boolean z4 = true;
        for (int i5 = 0; i5 < size; i5++) {
            o<A, ?> oVar = listE.get(i5);
            if (oVar.b(a5)) {
                if (z4) {
                    arrayList = new ArrayList<>(size - i5);
                    z4 = false;
                }
                arrayList.add(oVar);
            }
        }
        if (arrayList.isEmpty()) {
            throw new Registry.NoModelLoaderAvailableException(a5, listE);
        }
        return arrayList;
    }

    private q(s sVar) {
        this.f736b = new a();
        this.f735a = sVar;
    }
}
