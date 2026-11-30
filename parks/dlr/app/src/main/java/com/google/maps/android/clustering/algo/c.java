package com.google.maps.android.clustering.algo;

import com.google.android.gms.maps.model.LatLng;
import dc0.b;
import gc0.Point;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public class c<T extends dc0.b> extends com.google.maps.android.clustering.algo.a<T> {
    private static final int DEFAULT_MAX_DISTANCE_AT_ZOOM = 100;
    private static final hc0.b PROJECTION = new hc0.b(1.0d);
    private int mMaxDistance = DEFAULT_MAX_DISTANCE_AT_ZOOM;
    protected final Collection<a<T>> mItems = new LinkedHashSet();
    protected final ic0.a<a<T>> mQuadTree = new ic0.a<>(0.0d, 1.0d, 0.0d, 1.0d);

    protected static class a<T extends dc0.b> implements ic0.a.b, dc0.a<T> {
        protected final T a;
        private final Point b;
        private final LatLng c;
        private Set<T> d;

        @Override // ic0.a.b
        public Point a() {
            return this.b;
        }

        @Override // dc0.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Set<T> getItems() {
            return this.d;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return ((a) obj).a.equals(this.a);
            }
            return false;
        }

        @Override // dc0.a
        public LatLng getPosition() {
            return this.c;
        }

        @Override // dc0.a
        public int getSize() {
            return 1;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        private a(T t) {
            this.a = t;
            LatLng position = t.getPosition();
            this.c = position;
            this.b = c.PROJECTION.b(position);
            this.d = Collections.singleton(t);
        }
    }

    @Override // com.google.maps.android.clustering.algo.b
    public boolean a(T t) {
        boolean zM;
        synchronized (this.mQuadTree) {
            try {
                zM = m(t);
                if (zM) {
                    zM = b(t);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zM;
    }

    @Override // com.google.maps.android.clustering.algo.b
    public boolean b(T t) {
        boolean zAdd;
        a<T> aVar = new a<>(t);
        synchronized (this.mQuadTree) {
            try {
                zAdd = this.mItems.add(aVar);
                if (zAdd) {
                    this.mQuadTree.a(aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zAdd;
    }

    @Override // com.google.maps.android.clustering.algo.b
    public boolean c(Collection<T> collection) {
        boolean z;
        synchronized (this.mQuadTree) {
            try {
                Iterator<T> it = collection.iterator();
                z = false;
                while (it.hasNext()) {
                    a aVar = new a(it.next());
                    if (this.mItems.remove(aVar)) {
                        this.mQuadTree.e(aVar);
                        z = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // com.google.maps.android.clustering.algo.b
    public int d() {
        return this.mMaxDistance;
    }

    @Override // com.google.maps.android.clustering.algo.b
    public boolean e(Collection<T> collection) {
        Iterator<T> it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (b(it.next())) {
                z = true;
            }
        }
        return z;
    }

    @Override // com.google.maps.android.clustering.algo.b
    public void f() {
        synchronized (this.mQuadTree) {
            this.mItems.clear();
            this.mQuadTree.b();
        }
    }

    @Override // com.google.maps.android.clustering.algo.b
    public Collection<T> getItems() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        synchronized (this.mQuadTree) {
            try {
                Iterator<a<T>> it = this.mItems.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(it.next().a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return linkedHashSet;
    }

    @Override // com.google.maps.android.clustering.algo.b
    public Set<? extends dc0.a<T>> h(float f) {
        double dPow = (((double) this.mMaxDistance) / Math.pow(2.0d, (int) f)) / 256.0d;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        synchronized (this.mQuadTree) {
            try {
                Iterator<a<T>> it = l(this.mQuadTree, f).iterator();
                while (it.hasNext()) {
                    a<T> next = it.next();
                    if (!hashSet.contains(next)) {
                        Collection<T> collectionF = this.mQuadTree.f(j(next.a(), dPow));
                        if (collectionF.size() == 1) {
                            hashSet2.add(next);
                            hashSet.add(next);
                            map.put(next, Double.valueOf(0.0d));
                        } else {
                            h hVar = new h(next.a.getPosition());
                            hashSet2.add(hVar);
                            for (T t : collectionF) {
                                Double d = (Double) map.get(t);
                                Iterator<a<T>> it2 = it;
                                double dK = k(t.a(), next.a());
                                if (d == null) {
                                    map.put(t, Double.valueOf(dK));
                                    hVar.a(t.a);
                                    map2.put(t, hVar);
                                } else if (d.doubleValue() >= dK) {
                                    ((h) map2.get(t)).b(t.a);
                                    map.put(t, Double.valueOf(dK));
                                    hVar.a(t.a);
                                    map2.put(t, hVar);
                                }
                                it = it2;
                            }
                            hashSet.addAll(collectionF);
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

    protected gc0.a j(Point point, double d) {
        double d2 = d / 2.0d;
        double d3 = point.x;
        double d4 = point.y;
        return new gc0.a(d3 - d2, d3 + d2, d4 - d2, d4 + d2);
    }

    protected double k(Point point, Point point2) {
        double d = point.x;
        double d2 = point2.x;
        double d3 = (d - d2) * (d - d2);
        double d4 = point.y;
        double d5 = point2.y;
        return d3 + ((d4 - d5) * (d4 - d5));
    }

    protected Collection<a<T>> l(ic0.a<a<T>> aVar, float f) {
        return this.mItems;
    }

    public boolean m(T t) {
        boolean zRemove;
        a aVar = new a(t);
        synchronized (this.mQuadTree) {
            try {
                zRemove = this.mItems.remove(aVar);
                if (zRemove) {
                    this.mQuadTree.e(aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zRemove;
    }
}
