package gb0;

import a0.d1;
import com.google.firebase.components.ComponentRegistrar;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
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

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Instrumented
public class n implements d, jb0.a {
    private static final rb0.b<Set<Object>> i = new rb0.b() { // from class: gb0.j
        @Override // rb0.b
        public final Object get() {
            return Collections.EMPTY_SET;
        }
    };
    private final Map<c<?>, rb0.b<?>> a;
    private final Map<d0<?>, rb0.b<?>> b;
    private final Map<d0<?>, x<?>> c;
    private final List<rb0.b<ComponentRegistrar>> d;
    private Set<String> e;
    private final u f;
    private final AtomicReference<Boolean> g;
    private final i h;

    public static final class b {
        private final Executor a;
        private final List<rb0.b<ComponentRegistrar>> b = new ArrayList();
        private final List<c<?>> c = new ArrayList();
        private i d = i.a;

        b(Executor executor) {
            this.a = executor;
        }

        public static /* synthetic */ ComponentRegistrar a(ComponentRegistrar componentRegistrar) {
            return componentRegistrar;
        }

        public b b(c<?> cVar) {
            this.c.add(cVar);
            return this;
        }

        public b c(final ComponentRegistrar componentRegistrar) {
            this.b.add(new rb0.b() { // from class: gb0.o
                @Override // rb0.b
                public final Object get() {
                    return n.b.a(componentRegistrar);
                }
            });
            return this;
        }

        public b d(Collection<rb0.b<ComponentRegistrar>> collection) {
            this.b.addAll(collection);
            return this;
        }

        public n e() {
            return new n(this.a, this.b, this.c, this.d);
        }

        public b f(i iVar) {
            this.d = iVar;
            return this;
        }
    }

    public static /* synthetic */ Object g(n nVar, c cVar) {
        nVar.getClass();
        return cVar.h().a(new e0(cVar, nVar));
    }

    public static b j(Executor executor) {
        return new b(executor);
    }

    private void k(List<c<?>> list) {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<rb0.b<ComponentRegistrar>> it = this.d.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = it.next().get();
                    if (componentRegistrar != null) {
                        list.addAll(this.h.a(componentRegistrar));
                        it.remove();
                    }
                } catch (v e) {
                    it.remove();
                    LogInstrumentation.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator<c<?>> it2 = list.iterator();
            while (it2.hasNext()) {
                for (Object obj : it2.next().j().toArray()) {
                    if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                        if (this.e.contains(obj.toString())) {
                            it2.remove();
                            break;
                        }
                        this.e.add(obj.toString());
                    }
                }
            }
            if (this.a.isEmpty()) {
                p.a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.a.keySet());
                arrayList2.addAll(list);
                p.a(arrayList2);
            }
            for (final c<?> cVar : list) {
                this.a.put(cVar, new w(new rb0.b() { // from class: gb0.k
                    @Override // rb0.b
                    public final Object get() {
                        return n.g(this.a, cVar);
                    }
                }));
            }
            arrayList.addAll(q(list));
            arrayList.addAll(r());
            p();
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            ((Runnable) it3.next()).run();
        }
        o();
    }

    private void l(Map<c<?>, rb0.b<?>> map, boolean z) {
        for (Map.Entry<c<?>, rb0.b<?>> entry : map.entrySet()) {
            c<?> key = entry.getKey();
            rb0.b<?> value = entry.getValue();
            if (key.n() || (key.o() && z)) {
                value.get();
            }
        }
        this.f.d();
    }

    private static <T> List<T> n(Iterable<T> iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    private void o() {
        Boolean bool = this.g.get();
        if (bool != null) {
            l(this.a, bool.booleanValue());
        }
    }

    private void p() {
        for (c<?> cVar : this.a.keySet()) {
            for (q qVar : cVar.g()) {
                if (qVar.f() && !this.c.containsKey(qVar.b())) {
                    this.c.put(qVar.b(), x.b(Collections.EMPTY_SET));
                } else if (this.b.containsKey(qVar.b())) {
                    continue;
                } else {
                    if (qVar.e()) {
                        throw new y(String.format("Unsatisfied dependency for component %s: %s", cVar, qVar.b()));
                    }
                    if (!qVar.f()) {
                        this.b.put(qVar.b(), b0.c());
                    }
                }
            }
        }
    }

    private List<Runnable> q(List<c<?>> list) {
        ArrayList arrayList = new ArrayList();
        for (c<?> cVar : list) {
            if (cVar.p()) {
                final rb0.b<?> bVar = this.a.get(cVar);
                for (d0<? super Object> d0Var : cVar.j()) {
                    if (this.b.containsKey(d0Var)) {
                        final b0 b0Var = (b0) this.b.get(d0Var);
                        arrayList.add(new Runnable() { // from class: gb0.l
                            @Override // java.lang.Runnable
                            public final void run() {
                                b0Var.d(bVar);
                            }
                        });
                    } else {
                        this.b.put(d0Var, bVar);
                    }
                }
            }
        }
        return arrayList;
    }

    private List<Runnable> r() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry<c<?>, rb0.b<?>> entry : this.a.entrySet()) {
            c<?> key = entry.getKey();
            if (!key.p()) {
                rb0.b<?> value = entry.getValue();
                for (d0<? super Object> d0Var : key.j()) {
                    if (!map.containsKey(d0Var)) {
                        map.put(d0Var, new HashSet());
                    }
                    ((Set) map.get(d0Var)).add(value);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            if (this.c.containsKey(entry2.getKey())) {
                final x<?> xVar = this.c.get(entry2.getKey());
                for (final rb0.b bVar : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: gb0.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            xVar.a(bVar);
                        }
                    });
                }
            } else {
                this.c.put((d0) entry2.getKey(), x.b((Collection) entry2.getValue()));
            }
        }
        return arrayList;
    }

    @Override // gb0.d
    public synchronized <T> rb0.b<T> a(d0<T> d0Var) {
        c0.c(d0Var, "Null interface requested.");
        return (rb0.b) this.b.get(d0Var);
    }

    @Override // gb0.d
    public synchronized <T> rb0.b<Set<T>> e(d0<T> d0Var) {
        x<?> xVar = this.c.get(d0Var);
        if (xVar != null) {
            return xVar;
        }
        return (rb0.b<Set<T>>) i;
    }

    public void m(boolean z) {
        HashMap map;
        if (d1.a(this.g, (Object) null, Boolean.valueOf(z))) {
            synchronized (this) {
                map = new HashMap(this.a);
            }
            l(map, z);
        }
    }

    private n(Executor executor, Iterable<rb0.b<ComponentRegistrar>> iterable, Collection<c<?>> collection, i iVar) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.e = new HashSet();
        this.g = new AtomicReference<>();
        u uVar = new u(executor);
        this.f = uVar;
        this.h = iVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(c.q(uVar, u.class, ob0.d.class, ob0.c.class));
        arrayList.add(c.q(this, jb0.a.class, new Class[0]));
        for (c<?> cVar : collection) {
            if (cVar != null) {
                arrayList.add(cVar);
            }
        }
        this.d = n(iterable);
        k(arrayList);
    }
}
