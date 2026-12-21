package p255t6;

import com.google.android.gms.maps.model.LatLng;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p242s6.b;

/* JADX INFO: compiled from: NonHierarchicalDistanceBasedAlgorithm.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class c<T extends p242s6.b> extends p255t6.a<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final p307x6.b f51881e = new p307x6.b(1.0d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f51882b = 100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Collection<b<T>> f51883c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p320y6.a<b<T>> f51884d = new p320y6.a<>(0.0d, 1.0d, 0.0d, 1.0d);

    /* JADX INFO: compiled from: NonHierarchicalDistanceBasedAlgorithm.java */
    protected static class b<T extends p242s6.b> implements p320y6.a.InterfaceC0583a, p242s6.a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final T f51885a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p294w6.b f51886b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final LatLng f51887c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Set<T> f51888d;

        @Override // p320y6.a.InterfaceC0583a
        public p294w6.b b() {
            return this.f51886b;
        }

        @Override // p242s6.a
        public int d() {
            return 1;
        }

        @Override // p242s6.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Set<T> a() {
            return this.f51888d;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return ((b) obj).f51885a.equals(this.f51885a);
            }
            return false;
        }

        @Override // p242s6.a
        public LatLng getPosition() {
            return this.f51887c;
        }

        public int hashCode() {
            return this.f51885a.hashCode();
        }

        private b(T t10) {
            this.f51885a = t10;
            LatLng latLng = t10.getLatLng();
            this.f51887c = latLng;
            this.f51886b = c.f51881e.b(latLng);
            this.f51888d = Collections.singleton(t10);
        }
    }

    private p294w6.a j(p294w6.b bVar, double d10) {
        double d11 = d10 / 2.0d;
        double d12 = bVar.f57996a;
        double d13 = bVar.f57997b;
        return new p294w6.a(d12 - d11, d12 + d11, d13 - d11, d13 + d11);
    }

    private double k(p294w6.b bVar, p294w6.b bVar2) {
        double d10 = bVar.f57996a;
        double d11 = bVar2.f57996a;
        double d12 = (d10 - d11) * (d10 - d11);
        double d13 = bVar.f57997b;
        double d14 = bVar2.f57997b;
        return d12 + ((d13 - d14) * (d13 - d14));
    }

    @Override // p255t6.b
    public Collection<T> a() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        synchronized (this.f51884d) {
            try {
                Iterator<b<T>> it = this.f51883c.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(((b) it.next()).f51885a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return linkedHashSet;
    }

    @Override // p255t6.b
    public boolean c(Collection<T> collection) {
        Iterator<T> it = collection.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            if (i(it.next())) {
                z10 = true;
            }
        }
        return z10;
    }

    @Override // p255t6.b
    public void d() {
        synchronized (this.f51884d) {
            this.f51883c.clear();
            this.f51884d.b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p255t6.b
    public Set<? extends p242s6.a<T>> f(float f10) {
        double dPow = (((double) this.f51882b) / Math.pow(2.0d, (int) f10)) / 256.0d;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        synchronized (this.f51884d) {
            try {
                Iterator<b<T>> it = l(this.f51884d, f10).iterator();
                while (it.hasNext()) {
                    b<T> next = it.next();
                    if (!hashSet.contains(next)) {
                        Collection<T> collectionD = this.f51884d.d(j(next.b(), dPow));
                        if (collectionD.size() == 1) {
                            hashSet2.add(next);
                            hashSet.add(next);
                            map.put(next, Double.valueOf(0.0d));
                        } else {
                            g gVar = new g(((b) next).f51885a.getLatLng());
                            hashSet2.add(gVar);
                            for (T t10 : collectionD) {
                                Double d10 = (Double) map.get(t10);
                                Iterator<b<T>> it2 = it;
                                double dK = k(t10.b(), next.b());
                                if (d10 == null) {
                                    map.put(t10, Double.valueOf(dK));
                                    gVar.b(t10.f51885a);
                                    map2.put(t10, gVar);
                                } else if (d10.doubleValue() >= dK) {
                                    ((g) map2.get(t10)).c(t10.f51885a);
                                    map.put(t10, Double.valueOf(dK));
                                    gVar.b(t10.f51885a);
                                    map2.put(t10, gVar);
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

    @Override // p255t6.b
    public int g() {
        return this.f51882b;
    }

    public boolean i(T t10) {
        boolean zAdd;
        b<T> bVar = new b<>(t10);
        synchronized (this.f51884d) {
            try {
                zAdd = this.f51883c.add(bVar);
                if (zAdd) {
                    this.f51884d.a(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zAdd;
    }

    protected Collection<b<T>> l(p320y6.a<b<T>> aVar, float f10) {
        return this.f51883c;
    }
}
