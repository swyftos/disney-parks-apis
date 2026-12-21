package C3;

import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ModelLoaderRegistry.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f955b;

    /* JADX INFO: compiled from: ModelLoaderRegistry.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<Class<?>, C0019a<?>> f956a = new HashMap();

        /* JADX INFO: renamed from: C3.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ModelLoaderRegistry.java */
        private static class C0019a<Model> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final List<o<Model, ?>> f957a;

            public C0019a(List<o<Model, ?>> list) {
                this.f957a = list;
            }
        }

        a() {
        }

        public void a() {
            this.f956a.clear();
        }

        public <Model> List<o<Model, ?>> b(Class<Model> cls) {
            C0019a<?> c0019a = this.f956a.get(cls);
            if (c0019a == null) {
                return null;
            }
            return (List<o<Model, ?>>) c0019a.f957a;
        }

        public <Model> void c(Class<Model> cls, List<o<Model, ?>> list) {
            if (this.f956a.put(cls, new C0019a<>(list)) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    public q(p146l0.e<List<Throwable>> eVar) {
        this(new s(eVar));
    }

    private static <A> Class<A> b(A a10) {
        return (Class<A>) a10.getClass();
    }

    private synchronized <A> List<o<A, ?>> e(Class<A> cls) {
        List<o<A, ?>> listB;
        listB = this.f955b.b(cls);
        if (listB == null) {
            listB = Collections.unmodifiableList(this.f954a.e(cls));
            this.f955b.c(cls, listB);
        }
        return listB;
    }

    public synchronized <Model, Data> void a(Class<Model> cls, Class<Data> cls2, p<? extends Model, ? extends Data> pVar) {
        this.f954a.b(cls, cls2, pVar);
        this.f955b.a();
    }

    public synchronized List<Class<?>> c(Class<?> cls) {
        return this.f954a.g(cls);
    }

    public <A> List<o<A, ?>> d(A a10) {
        List<o<A, ?>> listE = e(b(a10));
        if (listE.isEmpty()) {
            throw new Registry.NoModelLoaderAvailableException(a10);
        }
        int size = listE.size();
        List<o<A, ?>> arrayList = Collections.EMPTY_LIST;
        boolean z10 = true;
        for (int i10 = 0; i10 < size; i10++) {
            o<A, ?> oVar = listE.get(i10);
            if (oVar.a(a10)) {
                if (z10) {
                    arrayList = new ArrayList<>(size - i10);
                    z10 = false;
                }
                arrayList.add(oVar);
            }
        }
        if (arrayList.isEmpty()) {
            throw new Registry.NoModelLoaderAvailableException(a10, listE);
        }
        return arrayList;
    }

    private q(s sVar) {
        this.f955b = new a();
        this.f954a = sVar;
    }
}
