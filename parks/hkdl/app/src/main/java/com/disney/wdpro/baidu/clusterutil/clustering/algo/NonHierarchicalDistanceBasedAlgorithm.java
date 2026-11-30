package com.disney.wdpro.baidu.clusterutil.clustering.algo;

import com.baidu.mapapi.model.LatLng;
import com.disney.wdpro.baidu.clusterutil.clustering.Cluster;
import com.disney.wdpro.baidu.clusterutil.clustering.ClusterItem;
import com.disney.wdpro.baidu.clusterutil.projection.Bounds;
import com.disney.wdpro.baidu.clusterutil.projection.Point;
import com.disney.wdpro.baidu.clusterutil.projection.SphericalMercatorProjection;
import com.disney.wdpro.baidu.clusterutil.quadtree.PointQuadTree;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class NonHierarchicalDistanceBasedAlgorithm<T extends ClusterItem> implements Algorithm<T> {
    public static final int MAX_DISTANCE_AT_ZOOM = 200;
    private static final SphericalMercatorProjection PROJECTION = new SphericalMercatorProjection(1.0d);
    private final Collection<QuadItem<T>> mItems = new ArrayList();
    private final PointQuadTree<QuadItem<T>> mQuadTree = new PointQuadTree<>(0.0d, 1.0d, 0.0d, 1.0d);

    private static class QuadItem<T extends ClusterItem> implements PointQuadTree.Item, Cluster<T> {
        private final T mClusterItem;
        private final Point mPoint;
        private final LatLng mPosition;
        private Set<T> singletonSet;

        @Override // com.disney.wdpro.baidu.clusterutil.quadtree.PointQuadTree.Item
        public Point getPoint() {
            return this.mPoint;
        }

        @Override // com.disney.wdpro.baidu.clusterutil.clustering.Cluster
        public LatLng getPosition() {
            return this.mPosition;
        }

        @Override // com.disney.wdpro.baidu.clusterutil.clustering.Cluster
        public int getSize() {
            return 1;
        }

        private QuadItem(T t) {
            this.mClusterItem = t;
            LatLng position = t.getPosition();
            this.mPosition = position;
            this.mPoint = NonHierarchicalDistanceBasedAlgorithm.PROJECTION.toPoint(position);
            this.singletonSet = Collections.singleton(t);
        }

        @Override // com.disney.wdpro.baidu.clusterutil.clustering.Cluster
        public Set<T> getItems() {
            return this.singletonSet;
        }
    }

    private Bounds createBoundsFromSpan(Point point, double d) {
        double d2 = d / 2.0d;
        double d3 = point.x;
        double d4 = point.y;
        return new Bounds(d3 - d2, d3 + d2, d4 - d2, d4 + d2);
    }

    private double distanceSquared(Point point, Point point2) {
        double d = point.x;
        double d2 = point2.x;
        double d3 = (d - d2) * (d - d2);
        double d4 = point.y;
        double d5 = point2.y;
        return d3 + ((d4 - d5) * (d4 - d5));
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.algo.Algorithm
    public void addItem(T t) {
        QuadItem<T> quadItem = new QuadItem<>(t);
        synchronized (this.mQuadTree) {
            this.mItems.add(quadItem);
            this.mQuadTree.add(quadItem);
        }
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.algo.Algorithm
    public void addItems(Collection<T> collection) {
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            addItem(it.next());
        }
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.algo.Algorithm
    public void clearItems() {
        synchronized (this.mQuadTree) {
            this.mItems.clear();
            this.mQuadTree.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.baidu.clusterutil.clustering.algo.Algorithm
    public Set<? extends Cluster<T>> getClusters(double d) {
        double d2;
        double d3;
        double d4 = 0.0d;
        Double dValueOf = Double.valueOf(0.0d);
        double dPow = (200.0d / Math.pow(2.0d, (int) d)) / 256.0d;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        synchronized (this.mQuadTree) {
            try {
                for (QuadItem<T> quadItem : this.mItems) {
                    if (!hashSet.contains(quadItem)) {
                        Collection<T> collectionSearch = this.mQuadTree.search(createBoundsFromSpan(quadItem.getPoint(), dPow));
                        if (collectionSearch.size() == 1) {
                            hashSet2.add(quadItem);
                            hashSet.add(quadItem);
                            map.put(quadItem, dValueOf);
                        } else {
                            StaticCluster staticCluster = new StaticCluster(((QuadItem) quadItem).mClusterItem.getPosition());
                            hashSet2.add(staticCluster);
                            ArrayList arrayList = new ArrayList();
                            Iterator it = collectionSearch.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    d2 = d4;
                                    d3 = dPow;
                                    break;
                                }
                                d2 = d4;
                                QuadItem quadItem2 = (QuadItem) it.next();
                                d3 = dPow;
                                if (distanceSquared(quadItem2.getPoint(), quadItem.getPoint()) > d2) {
                                    break;
                                }
                                arrayList.add(quadItem2);
                                dPow = d3;
                                d4 = d2;
                            }
                            if (arrayList.size() == collectionSearch.size()) {
                                hashSet2.addAll(collectionSearch);
                                hashSet.addAll(collectionSearch);
                                for (T t : collectionSearch) {
                                    if (((Double) map.get(t)) != null) {
                                        ((StaticCluster) map2.get(t)).remove(t.mClusterItem);
                                    }
                                    map.put(t, dValueOf);
                                }
                            } else {
                                for (T t2 : collectionSearch) {
                                    Double d5 = (Double) map.get(t2);
                                    double dDistanceSquared = distanceSquared(t2.getPoint(), quadItem.getPoint());
                                    if (d5 != null) {
                                        if (d5.doubleValue() >= dDistanceSquared) {
                                            ((StaticCluster) map2.get(t2)).remove(t2.mClusterItem);
                                        }
                                    }
                                    map.put(t2, Double.valueOf(dDistanceSquared));
                                    staticCluster.add(t2.mClusterItem);
                                    map2.put(t2, staticCluster);
                                }
                                hashSet.addAll(collectionSearch);
                            }
                            dPow = d3;
                            d4 = d2;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hashSet2;
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.algo.Algorithm
    public Collection<T> getItems() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.mQuadTree) {
            try {
                Iterator<QuadItem<T>> it = this.mItems.iterator();
                while (it.hasNext()) {
                    arrayList.add(((QuadItem) it.next()).mClusterItem);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.algo.Algorithm
    public void removeItem(T t) {
        QuadItem quadItem = new QuadItem(t);
        synchronized (this.mQuadTree) {
            this.mItems.remove(quadItem);
            this.mQuadTree.remove(quadItem);
        }
    }
}
