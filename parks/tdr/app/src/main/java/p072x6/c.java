package p072x6;

import com.google.android.gms.maps.model.LatLng;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p068w6.b;

/* JADX INFO: compiled from: NonHierarchicalDistanceBasedAlgorithm.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class c<T extends p068w6.b> extends p072x6.a<T> {
    private static final B6.b e = new B6.b(1.0d);
    private int b = 100;
    private final Collection<b<T>> c = new LinkedHashSet();
    private final C6.a<b<T>> d = new C6.a<>(0.0d, 1.0d, 0.0d, 1.0d);

    /* JADX INFO: compiled from: NonHierarchicalDistanceBasedAlgorithm.java */
    protected static class b<T extends p068w6.b> implements C6.a.InterfaceC0003a, p068w6.a<T> {
        private final T a;
        private final A6.b b;
        private final LatLng c;
        private Set<T> d;

        @Override // C6.a.InterfaceC0003a
        public A6.b b() {
            return this.b;
        }

        @Override // p068w6.a
        public int d() {
            return 1;
        }

        @Override // p068w6.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Set<T> a() {
            return this.d;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return ((b) obj).a.equals(this.a);
            }
            return false;
        }

        @Override // p068w6.a
        public LatLng getPosition() {
            return this.c;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        private b(T t) {
            this.a = t;
            LatLng position = t.getPosition();
            this.c = position;
            this.b = c.e.b(position);
            this.d = Collections.singleton(t);
        }
    }

    private A6.a j(A6.b bVar, double d) {
        double d2 = d / 2.0d;
        double d3 = bVar.a;
        double d4 = bVar.b;
        return new A6.a(d3 - d2, d3 + d2, d4 - d2, d4 + d2);
    }

    private double k(A6.b bVar, A6.b bVar2) {
        double d = bVar.a;
        double d2 = bVar2.a;
        double d3 = (d - d2) * (d - d2);
        double d4 = bVar.b;
        double d9 = bVar2.b;
        return d3 + ((d4 - d9) * (d4 - d9));
    }

    @Override // p072x6.b
    public Collection<T> a() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        synchronized (this.d) {
            try {
                Iterator<b<T>> it = this.c.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(((b) it.next()).a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return linkedHashSet;
    }

    @Override // p072x6.b
    public boolean c(Collection<T> collection) {
        Iterator<T> it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (i(it.next())) {
                z = true;
            }
        }
        return z;
    }

    @Override // p072x6.b
    public void d() {
        synchronized (this.d) {
            this.c.clear();
            this.d.b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p072x6.b
    public Set<? extends p068w6.a<T>> f(float f) {
        double dPow = (((double) this.b) / Math.pow(2.0d, (int) f)) / 256.0d;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        synchronized (this.d) {
            try {
                Iterator<b<T>> it = l(this.d, f).iterator();
                while (it.hasNext()) {
                    b<T> next = it.next();
                    if (!hashSet.contains(next)) {
                        Collection<T> collectionD = this.d.d(j(next.b(), dPow));
                        if (collectionD.size() == 1) {
                            hashSet2.add(next);
                            hashSet.add(next);
                            map.put(next, Double.valueOf(0.0d));
                        } else {
                            g gVar = new g(((b) next).a.getPosition());
                            hashSet2.add(gVar);
                            for (T t : collectionD) {
                                Double d = (Double) map.get(t);
                                Iterator<b<T>> it2 = it;
                                double dK = k(t.b(), next.b());
                                if (d == null) {
                                    map.put(t, Double.valueOf(dK));
                                    gVar.b(t.a);
                                    map2.put(t, gVar);
                                } else if (d.doubleValue() >= dK) {
                                    ((g) map2.get(t)).c(t.a);
                                    map.put(t, Double.valueOf(dK));
                                    gVar.b(t.a);
                                    map2.put(t, gVar);
                                }
                                it = it2;
                            }
                            hashSet.addAll(collectionD);
                            it = it;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hashSet2;
    }

    @Override // p072x6.b
    public int g() {
        return this.b;
    }

    public boolean i(T t) {
        boolean zAdd;
        b<T> bVar = new b<>(t);
        synchronized (this.d) {
            try {
                zAdd = this.c.add(bVar);
                if (zAdd) {
                    this.d.a(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zAdd;
    }

    protected Collection<b<T>> l(C6.a<b<T>> aVar, float f) {
        return this.c;
    }
}
