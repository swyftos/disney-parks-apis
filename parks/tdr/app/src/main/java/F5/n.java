package F5;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class n implements d, V5.a {
    private static final p008d6.b<Set<Object>> i = new p008d6.b() { // from class: F5.j
        @Override // p008d6.b
        public final Object get() {
            return Collections.EMPTY_SET;
        }
    };
    private final Map<c<?>, p008d6.b<?>> a;
    private final Map<A<?>, p008d6.b<?>> b;
    private final Map<A<?>, u<?>> c;
    private final List<p008d6.b<ComponentRegistrar>> d;
    private Set<String> e;
    private final s f;
    private final AtomicReference<Boolean> g;
    private final i h;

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
            Iterator<p008d6.b<ComponentRegistrar>> it = this.d.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = it.next().get();
                    if (componentRegistrar != null) {
                        list.addAll(this.h.a(componentRegistrar));
                        it.remove();
                    }
                } catch (InvalidRegistrarException e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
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
                this.a.put(cVar, new t(new p008d6.b() { // from class: F5.k
                    @Override // p008d6.b
                    public final Object get() {
                        return n.j(this.a, cVar);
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

    private void o(Map<c<?>, p008d6.b<?>> map, boolean z) {
        for (Map.Entry<c<?>, p008d6.b<?>> entry : map.entrySet()) {
            c<?> key = entry.getKey();
            p008d6.b<?> value = entry.getValue();
            if (key.n() || (key.o() && z)) {
                value.get();
            }
        }
        this.f.e();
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
        Boolean bool = this.g.get();
        if (bool != null) {
            o(this.a, bool.booleanValue());
        }
    }

    private void s() {
        for (c<?> cVar : this.a.keySet()) {
            for (q qVar : cVar.g()) {
                if (qVar.g() && !this.c.containsKey(qVar.c())) {
                    this.c.put(qVar.c(), u.b(Collections.EMPTY_SET));
                } else if (this.b.containsKey(qVar.c())) {
                    continue;
                } else {
                    if (qVar.f()) {
                        throw new MissingDependencyException(String.format("Unsatisfied dependency for component %s: %s", cVar, qVar.c()));
                    }
                    if (!qVar.g()) {
                        this.b.put(qVar.c(), y.e());
                    }
                }
            }
        }
    }

    private List<Runnable> t(List<c<?>> list) {
        ArrayList arrayList = new ArrayList();
        for (c<?> cVar : list) {
            if (cVar.p()) {
                final p008d6.b<?> bVar = this.a.get(cVar);
                for (A<? super Object> a2 : cVar.j()) {
                    if (this.b.containsKey(a2)) {
                        final y yVar = (y) this.b.get(a2);
                        arrayList.add(new Runnable() { // from class: F5.l
                            @Override // java.lang.Runnable
                            public final void run() {
                                yVar.g(bVar);
                            }
                        });
                    } else {
                        this.b.put(a2, bVar);
                    }
                }
            }
        }
        return arrayList;
    }

    private List<Runnable> u() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry<c<?>, p008d6.b<?>> entry : this.a.entrySet()) {
            c<?> key = entry.getKey();
            if (!key.p()) {
                p008d6.b<?> value = entry.getValue();
                for (A<? super Object> a2 : key.j()) {
                    if (!map.containsKey(a2)) {
                        map.put(a2, new HashSet());
                    }
                    ((Set) map.get(a2)).add(value);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            if (this.c.containsKey(entry2.getKey())) {
                final u<?> uVar = this.c.get(entry2.getKey());
                for (final p008d6.b bVar : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: F5.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            uVar.a(bVar);
                        }
                    });
                }
            } else {
                this.c.put((A) entry2.getKey(), u.b((Collection) entry2.getValue()));
            }
        }
        return arrayList;
    }

    @Override // F5.d
    public synchronized <T> p008d6.b<Set<T>> d(A<T> a2) {
        u<?> uVar = this.c.get(a2);
        if (uVar != null) {
            return uVar;
        }
        return (p008d6.b<Set<T>>) i;
    }

    @Override // F5.d
    public synchronized <T> p008d6.b<T> f(A<T> a2) {
        z.c(a2, "Null interface requested.");
        return (p008d6.b) this.b.get(a2);
    }

    @Override // F5.d
    public <T> p008d6.a<T> h(A<T> a2) {
        p008d6.b<T> bVarF = f(a2);
        if (bVarF == null) {
            return y.e();
        }
        return bVarF instanceof y ? (y) bVarF : y.f(bVarF);
    }

    public void p(boolean z) {
        HashMap map;
        if (O.d.a(this.g, (Object) null, Boolean.valueOf(z))) {
            synchronized (this) {
                map = new HashMap(this.a);
            }
            o(map, z);
        }
    }

    private n(Executor executor, Iterable<p008d6.b<ComponentRegistrar>> iterable, Collection<c<?>> collection, i iVar) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.e = new HashSet();
        this.g = new AtomicReference<>();
        s sVar = new s(executor);
        this.f = sVar;
        this.h = iVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(c.q(sVar, s.class, p001a6.d.class, p001a6.c.class));
        arrayList.add(c.q(this, V5.a.class, new Class[0]));
        for (c<?> cVar : collection) {
            if (cVar != null) {
                arrayList.add(cVar);
            }
        }
        this.d = q(iterable);
        n(arrayList);
    }

    /* JADX INFO: compiled from: ComponentRuntime.java */
    public static final class b {
        private final Executor a;
        private final List<p008d6.b<ComponentRegistrar>> b = new ArrayList();
        private final List<c<?>> c = new ArrayList();
        private i d = i.a;

        b(Executor executor) {
            this.a = executor;
        }

        public b b(c<?> cVar) {
            this.c.add(cVar);
            return this;
        }

        public b c(final ComponentRegistrar componentRegistrar) {
            this.b.add(new p008d6.b() { // from class: F5.o
                @Override // p008d6.b
                public final Object get() {
                    return n.b.a(componentRegistrar);
                }
            });
            return this;
        }

        public b d(Collection<p008d6.b<ComponentRegistrar>> collection) {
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

        public static /* synthetic */ ComponentRegistrar a(ComponentRegistrar componentRegistrar) {
            return componentRegistrar;
        }
    }
}
