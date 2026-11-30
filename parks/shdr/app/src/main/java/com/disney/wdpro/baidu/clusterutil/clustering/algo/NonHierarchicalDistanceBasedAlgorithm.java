package com.disney.wdpro.baidu.clusterutil.clustering.algo;

import com.baidu.mapapi.model.LatLng;
import com.disney.wdpro.baidu.clusterutil.clustering.Cluster;
import com.disney.wdpro.baidu.clusterutil.clustering.ClusterItem;
import com.disney.wdpro.baidu.clusterutil.projection.Bounds;
import com.disney.wdpro.baidu.clusterutil.projection.Point;
import com.disney.wdpro.baidu.clusterutil.projection.SphericalMercatorProjection;
import com.disney.wdpro.baidu.clusterutil.quadtree.PointQuadTree;
import com.disney.wdpro.tangram.util.TangramUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class NonHierarchicalDistanceBasedAlgorithm implements Algorithm {
    public static final int MAX_DISTANCE_AT_ZOOM = 200;
    private static final SphericalMercatorProjection PROJECTION = new SphericalMercatorProjection(1.0d);
    private final Collection<QuadItem> mItems = new ArrayList();
    private final PointQuadTree mQuadTree = new PointQuadTree(TangramUtils.DEFAULT_ZERO_MARGIN, 1.0d, TangramUtils.DEFAULT_ZERO_MARGIN, 1.0d);

    private static class QuadItem implements PointQuadTree.Item, Cluster {
        private final ClusterItem mClusterItem;
        private final Point mPoint;
        private final LatLng mPosition;
        private Set<ClusterItem> singletonSet;

        private QuadItem(ClusterItem clusterItem) {
            this.mClusterItem = clusterItem;
            LatLng position = clusterItem.getPosition();
            this.mPosition = position;
            this.mPoint = NonHierarchicalDistanceBasedAlgorithm.PROJECTION.toPoint(position);
            this.singletonSet = Collections.singleton(clusterItem);
        }

        @Override // com.disney.wdpro.baidu.clusterutil.clustering.Cluster
        public Set getItems() {
            return this.singletonSet;
        }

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
    public void addItem(ClusterItem clusterItem) {
        QuadItem quadItem = new QuadItem(clusterItem);
        synchronized (this.mQuadTree) {
            this.mItems.add(quadItem);
            this.mQuadTree.add(quadItem);
        }
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.algo.Algorithm
    public void addItems(Collection<ClusterItem> collection) {
        Iterator<ClusterItem> it = collection.iterator();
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

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.algo.Algorithm
    public Set getClusters(double d) {
        double d2;
        double d3;
        double d4 = TangramUtils.DEFAULT_ZERO_MARGIN;
        Double dValueOf = Double.valueOf(TangramUtils.DEFAULT_ZERO_MARGIN);
        double dPow = (200.0d / Math.pow(2.0d, (int) d)) / 256.0d;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        synchronized (this.mQuadTree) {
            try {
                for (QuadItem quadItem : this.mItems) {
                    if (!hashSet.contains(quadItem)) {
                        Collection<QuadItem> collectionSearch = this.mQuadTree.search(createBoundsFromSpan(quadItem.getPoint(), dPow));
                        if (collectionSearch.size() == 1) {
                            hashSet2.add(quadItem);
                            hashSet.add(quadItem);
                            map.put(quadItem, dValueOf);
                        } else {
                            StaticCluster staticCluster = new StaticCluster(quadItem.mClusterItem.getPosition());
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
                                for (QuadItem quadItem3 : collectionSearch) {
                                    if (((Double) map.get(quadItem3)) != null) {
                                        ((StaticCluster) map2.get(quadItem3)).remove(quadItem3.mClusterItem);
                                    }
                                    map.put(quadItem3, dValueOf);
                                }
                            } else {
                                for (QuadItem quadItem4 : collectionSearch) {
                                    Double d5 = (Double) map.get(quadItem4);
                                    double dDistanceSquared = distanceSquared(quadItem4.getPoint(), quadItem.getPoint());
                                    if (d5 != null) {
                                        if (d5.doubleValue() >= dDistanceSquared) {
                                            ((StaticCluster) map2.get(quadItem4)).remove(quadItem4.mClusterItem);
                                        }
                                    }
                                    map.put(quadItem4, Double.valueOf(dDistanceSquared));
                                    staticCluster.add(quadItem4.mClusterItem);
                                    map2.put(quadItem4, staticCluster);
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
    public Collection<ClusterItem> getItems() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.mQuadTree) {
            try {
                Iterator<QuadItem> it = this.mItems.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().mClusterItem);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.algo.Algorithm
    public void removeItem(ClusterItem clusterItem) {
        QuadItem quadItem = new QuadItem(clusterItem);
        synchronized (this.mQuadTree) {
            this.mItems.remove(quadItem);
            this.mQuadTree.remove(quadItem);
        }
    }
}
