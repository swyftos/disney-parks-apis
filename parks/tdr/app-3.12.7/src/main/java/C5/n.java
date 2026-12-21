package C5;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InvalidRegistrarException;
import com.google.firebase.components.MissingDependencyException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ComponentRuntime.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class n implements d, S5.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final p007a6.b<Set<Object>> f1040i = new p007a6.b() { // from class: C5.j
        @Override // p007a6.b
        public final Object get() {
            return Collections.EMPTY_SET;
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<c<?>, p007a6.b<?>> f1041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<A<?>, p007a6.b<?>> f1042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<A<?>, u<?>> f1043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<p007a6.b<ComponentRegistrar>> f1044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Set<String> f1045e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final s f1046f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicReference<Boolean> f1047g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final i f1048h;

    public static /* synthetic */ Object j(n nVar, c cVar) {
        nVar.getClass();
        return cVar.h().a(new B(cVar, nVar));
    }

    public static b m(Executor executor) {
        return new b(executor);
    }

    private void n(List<c<?>> list) {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<p007a6.b<ComponentRegistrar>> it = this.f1044d.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = it.next().get();
                    if (componentRegistrar != null) {
                        list.addAll(this.f1048h.a(componentRegistrar));
                        it.remove();
                    }
                } catch (InvalidRegistrarException e10) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e10);
                }
            }
            Iterator<c<?>> it2 = list.iterator();
            while (it2.hasNext()) {
                for (Object obj : it2.next().j().toArray()) {
                    if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                        if (this.f1045e.contains(obj.toString())) {
                            it2.remove();
                            break;
                        }
                        this.f1045e.add(obj.toString());
                    }
                }
            }
            if (this.f1041a.isEmpty()) {
                p.a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.f1041a.keySet());
                arrayList2.addAll(list);
                p.a(arrayList2);
            }
            for (final c<?> cVar : list) {
                this.f1041a.put(cVar, new t(new p007a6.b() { // from class: C5.k
                    @Override // p007a6.b
                    public final Object get() {
                        return n.j(this.f1034a, cVar);
                    }
                }));
            }
            arrayList.addAll(t(list));
            arrayList.addAll(u());
            s();
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            ((Runnable) it3.next()).run();
        }
        r();
    }

    private void o(Map<c<?>, p007a6.b<?>> map, boolean z10) {
        for (Map.Entry<c<?>, p007a6.b<?>> entry : map.entrySet()) {
            c<?> key = entry.getKey();
            p007a6.b<?> value = entry.getValue();
            if (key.n() || (key.o() && z10)) {
                value.get();
            }
        }
        this.f1046f.e();
    }

    private static <T> List<T> q(Iterable<T> iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    private void r() {
        Boolean bool = this.f1047g.get();
        if (bool != null) {
            o(this.f1041a, bool.booleanValue());
        }
    }

    private void s() {
        for (c<?> cVar : this.f1041a.keySet()) {
            for (q qVar : cVar.g()) {
                if (qVar.g() && !this.f1043c.containsKey(qVar.c())) {
                    this.f1043c.put(qVar.c(), u.b(Collections.EMPTY_SET));
                } else if (this.f1042b.containsKey(qVar.c())) {
                    continue;
                } else {
                    if (qVar.f()) {
                        throw new MissingDependencyException(String.format("Unsatisfied dependency for component %s: %s", cVar, qVar.c()));
                    }
                    if (!qVar.g()) {
                        this.f1042b.put(qVar.c(), y.e());
                    }
                }
            }
        }
    }

    private List<Runnable> t(List<c<?>> list) {
        ArrayList arrayList = new ArrayList();
        for (c<?> cVar : list) {
            if (cVar.p()) {
                final p007a6.b<?> bVar = this.f1041a.get(cVar);
                for (A<? super Object> a10 : cVar.j()) {
                    if (this.f1042b.containsKey(a10)) {
                        final y yVar = (y) this.f1042b.get(a10);
                        arrayList.add(new Runnable() { // from class: C5.l
                            @Override // java.lang.Runnable
                            public final void run() {
                                yVar.g(bVar);
                            }
                        });
                    } else {
                        this.f1042b.put(a10, bVar);
                    }
                }
            }
        }
        return arrayList;
    }

    private List<Runnable> u() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry<c<?>, p007a6.b<?>> entry : this.f1041a.entrySet()) {
            c<?> key = entry.getKey();
            if (!key.p()) {
                p007a6.b<?> value = entry.getValue();
                for (A<? super Object> a10 : key.j()) {
                    if (!map.containsKey(a10)) {
                        map.put(a10, new HashSet());
                    }
                    ((Set) map.get(a10)).add(value);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            if (this.f1043c.containsKey(entry2.getKey())) {
                final u<?> uVar = this.f1043c.get(entry2.getKey());
                for (final p007a6.b bVar : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: C5.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            uVar.a(bVar);
                        }
                    });
                }
            } else {
                this.f1043c.put((A) entry2.getKey(), u.b((Collection) entry2.getValue()));
            }
        }
        return arrayList;
    }

    @Override // C5.d
    public <T> p007a6.a<T> b(A<T> a10) {
        p007a6.b<T> bVarD = d(a10);
        if (bVarD == null) {
            return y.e();
        }
        return bVarD instanceof y ? (y) bVarD : y.f(bVarD);
    }

    @Override // C5.d
    public synchronized <T> p007a6.b<T> d(A<T> a10) {
        z.c(a10, "Null interface requested.");
        return (p007a6.b) this.f1042b.get(a10);
    }

    @Override // C5.d
    public synchronized <T> p007a6.b<Set<T>> f(A<T> a10) {
        u<?> uVar = this.f1043c.get(a10);
        if (uVar != null) {
            return uVar;
        }
        return (p007a6.b<Set<T>>) f1040i;
    }

    public void p(boolean z10) {
        HashMap map;
        if (O.d.a(this.f1047g, null, Boolean.valueOf(z10))) {
            synchronized (this) {
                map = new HashMap(this.f1041a);
            }
            o(map, z10);
        }
    }

    private n(Executor executor, Iterable<p007a6.b<ComponentRegistrar>> iterable, Collection<c<?>> collection, i iVar) {
        this.f1041a = new HashMap();
        this.f1042b = new HashMap();
        this.f1043c = new HashMap();
        this.f1045e = new HashSet();
        this.f1047g = new AtomicReference<>();
        s sVar = new s(executor);
        this.f1046f = sVar;
        this.f1048h = iVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(c.q(sVar, s.class, X5.d.class, X5.c.class));
        arrayList.add(c.q(this, S5.a.class, new Class[0]));
        for (c<?> cVar : collection) {
            if (cVar != null) {
                arrayList.add(cVar);
            }
        }
        this.f1044d = q(iterable);
        n(arrayList);
    }

    /* JADX INFO: compiled from: ComponentRuntime.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f1049a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<p007a6.b<ComponentRegistrar>> f1050b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<c<?>> f1051c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private i f1052d = i.f1033a;

        b(Executor executor) {
            this.f1049a = executor;
        }

        public b b(c<?> cVar) {
            this.f1051c.add(cVar);
            return this;
        }

        public b c(final ComponentRegistrar componentRegistrar) {
            this.f1050b.add(new p007a6.b() { // from class: C5.o
                @Override // p007a6.b
                public final Object get() {
                    return n.b.a(componentRegistrar);
                }
            });
            return this;
        }

        public b d(Collection<p007a6.b<ComponentRegistrar>> collection) {
            this.f1050b.addAll(collection);
            return this;
        }

        public n e() {
            return new n(this.f1049a, this.f1050b, this.f1051c, this.f1052d);
        }

        public b f(i iVar) {
            this.f1052d = iVar;
            return this;
        }

        public static /* synthetic */ ComponentRegistrar a(ComponentRegistrar componentRegistrar) {
            return componentRegistrar;
        }
    }
}
