package vt;

import com.disney.wdpro.baidu.clusterutil.clustering.Cluster;
import com.disney.wdpro.baidu.clusterutil.clustering.ClusterItem;
import com.disney.wdpro.baidu.clusterutil.clustering.algo.NonHierarchicalDistanceBasedAlgorithm;
import com.disney.wdpro.baidu.clusterutil.clustering.algo.StaticCluster;
import com.disney.wdpro.facilityui.maps.r;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class a<T extends ClusterItem> extends NonHierarchicalDistanceBasedAlgorithm<T> {
    private final r mapConfiguration;

    public a(r rVar) {
        this.mapConfiguration = rVar;
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.algo.NonHierarchicalDistanceBasedAlgorithm, com.disney.wdpro.baidu.clusterutil.clustering.algo.Algorithm
    public Set<? extends Cluster<T>> getClusters(double d) {
        HashSet hashSet = new HashSet();
        if (d <= this.mapConfiguration.c()) {
            return super.getClusters(d);
        }
        for (T t : getItems()) {
            StaticCluster staticCluster = new StaticCluster(t.getPosition());
            staticCluster.add(t);
            hashSet.add(staticCluster);
        }
        return hashSet;
    }
}
