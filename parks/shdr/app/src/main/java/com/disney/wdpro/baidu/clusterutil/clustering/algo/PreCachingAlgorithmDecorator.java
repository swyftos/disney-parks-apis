package com.disney.wdpro.baidu.clusterutil.clustering.algo;

import android.util.LruCache;
import com.disney.wdpro.baidu.clusterutil.clustering.Cluster;
import com.disney.wdpro.baidu.clusterutil.clustering.ClusterItem;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Collection;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PreCachingAlgorithmDecorator implements Algorithm {
    private final Algorithm mAlgorithm;
    private final LruCache<Integer, Set<? extends Cluster>> mCache = new LruCache<>(5);
    private final ReadWriteLock mCacheLock = new ReentrantReadWriteLock();

    private class PrecacheRunnable implements Runnable {
        private final int mZoom;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public PrecacheRunnable(int i) {
            this.mZoom = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                Thread.sleep((long) ((Math.random() * 500.0d) + 500.0d));
            } catch (InterruptedException unused) {
            }
            PreCachingAlgorithmDecorator.this.getClustersInternal(this.mZoom);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public PreCachingAlgorithmDecorator(Algorithm algorithm) {
        this.mAlgorithm = algorithm;
    }

    private void clearCache() {
        this.mCache.evictAll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public Set getClustersInternal(int i) {
        this.mCacheLock.readLock().lock();
        Set clusters = this.mCache.get(Integer.valueOf(i));
        this.mCacheLock.readLock().unlock();
        if (clusters == null) {
            this.mCacheLock.writeLock().lock();
            clusters = this.mCache.get(Integer.valueOf(i));
            if (clusters == null) {
                clusters = this.mAlgorithm.getClusters(i);
                this.mCache.put(Integer.valueOf(i), clusters);
            }
            this.mCacheLock.writeLock().unlock();
        }
        return clusters;
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.algo.Algorithm
    public void addItem(ClusterItem clusterItem) {
        this.mAlgorithm.addItem(clusterItem);
        clearCache();
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.algo.Algorithm
    public void addItems(Collection collection) {
        this.mAlgorithm.addItems(collection);
        clearCache();
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.algo.Algorithm
    public void clearItems() {
        this.mAlgorithm.clearItems();
        clearCache();
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.algo.Algorithm
    public Set getClusters(double d) {
        int i = (int) d;
        Set clustersInternal = getClustersInternal(i);
        int i2 = i + 1;
        if (this.mCache.get(Integer.valueOf(i2)) == null) {
            new Thread(new PrecacheRunnable(i2)).start();
        }
        int i3 = i - 1;
        if (this.mCache.get(Integer.valueOf(i3)) == null) {
            new Thread(new PrecacheRunnable(i3)).start();
        }
        return clustersInternal;
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.algo.Algorithm
    public Collection getItems() {
        return this.mAlgorithm.getItems();
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.algo.Algorithm
    public void removeItem(ClusterItem clusterItem) {
        this.mAlgorithm.removeItem(clusterItem);
        clearCache();
    }
}
