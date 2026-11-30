package com.disney.wdpro.baidu.clusterutil.clustering.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import android.util.SparseArray;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.map.Marker;
import com.baidu.mapapi.map.MarkerOptions;
import com.baidu.mapapi.map.Projection;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.disney.wdpro.baidu.R$id;
import com.disney.wdpro.baidu.R$style;
import com.disney.wdpro.baidu.clusterutil.MarkerManager;
import com.disney.wdpro.baidu.clusterutil.clustering.Cluster;
import com.disney.wdpro.baidu.clusterutil.clustering.ClusterItem;
import com.disney.wdpro.baidu.clusterutil.clustering.ClusterManager;
import com.disney.wdpro.baidu.clusterutil.clustering.view.DefaultClusterRenderer.AnimationTask;
import com.disney.wdpro.baidu.clusterutil.clustering.view.DefaultClusterRenderer.CreateMarkerTask;
import com.disney.wdpro.baidu.clusterutil.clustering.view.DefaultClusterRenderer.MarkerModifier;
import com.disney.wdpro.baidu.clusterutil.clustering.view.DefaultClusterRenderer.RenderTask;
import com.disney.wdpro.baidu.clusterutil.clustering.view.DefaultClusterRenderer.ViewModifier;
import com.disney.wdpro.baidu.clusterutil.projection.Point;
import com.disney.wdpro.baidu.clusterutil.projection.SphericalMercatorProjection;
import com.disney.wdpro.baidu.clusterutil.ui.IconGenerator;
import com.disney.wdpro.baidu.clusterutil.ui.SquareTextView;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DefaultClusterRenderer implements ClusterRenderer {
    private static final int MIN_CLUSTER_SIZE = 4;
    private Marker lastMarker;
    private ClusterManager.OnClusterClickListener mClickListener;
    private final ClusterManager mClusterManager;
    private Set<? extends Cluster> mClusters;
    private ShapeDrawable mColoredCircleBackground;
    private final float mDensity;
    private final IconGenerator mIconGenerator;
    private ClusterManager.OnClusterInfoWindowClickListener mInfoWindowClickListener;
    private ClusterManager.OnClusterItemClickListener mItemClickListener;
    private ClusterManager.OnClusterItemInfoWindowClickListener mItemInfoWindowClickListener;
    private final BaiduMap mMap;
    private MarkerCache mMarkerCache;
    private MarkerModifier mMarkerModifier;
    private final ViewModifier mViewModifier;
    private float mZoom;
    private static final boolean SHOULD_ANIMATE = true;
    private static final int[] BUCKETS = {10, 20, 50, 100, 200, 500, 1000};
    private static final TimeInterpolator ANIMATION_INTERP = new DecelerateInterpolator();
    private Set<MarkerWithPosition> mMarkers = Collections.newSetFromMap(new ConcurrentHashMap());
    private SparseArray<BitmapDescriptor> mIcons = new SparseArray<>();
    private Map<Marker, Cluster> mMarkerToCluster = new HashMap();
    private Map<Cluster, Marker> mClusterToMarker = new HashMap();

    private class AnimationTask extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {
        private final LatLng from;
        private MarkerManager mMarkerManager;
        private boolean mRemoveOnComplete;
        private final Marker marker;
        private final MarkerWithPosition markerWithPosition;
        private final LatLng to;

        private AnimationTask(MarkerWithPosition markerWithPosition, LatLng latLng, LatLng latLng2) {
            this.markerWithPosition = markerWithPosition;
            this.marker = markerWithPosition.marker;
            this.from = latLng;
            this.to = latLng2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.mRemoveOnComplete) {
                DefaultClusterRenderer.this.mClusterToMarker.remove((Cluster) DefaultClusterRenderer.this.mMarkerToCluster.get(this.marker));
                DefaultClusterRenderer.this.mMarkerCache.remove(this.marker);
                DefaultClusterRenderer.this.mMarkerToCluster.remove(this.marker);
                this.mMarkerManager.remove(this.marker);
            }
            this.markerWithPosition.position = this.to;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            LatLng latLng = this.to;
            double d = latLng.latitude;
            LatLng latLng2 = this.from;
            double d2 = latLng2.latitude;
            double d3 = animatedFraction;
            double d4 = ((d - d2) * d3) + d2;
            double dSignum = latLng.longitude - latLng2.longitude;
            if (Math.abs(dSignum) > 180.0d) {
                dSignum -= Math.signum(dSignum) * 360.0d;
            }
            this.marker.setPosition(new LatLng(d4, (dSignum * d3) + this.from.longitude));
        }

        public void perform() {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setInterpolator(DefaultClusterRenderer.ANIMATION_INTERP);
            valueAnimatorOfFloat.addUpdateListener(this);
            valueAnimatorOfFloat.addListener(this);
            valueAnimatorOfFloat.start();
        }

        public void removeOnAnimationComplete(MarkerManager markerManager) {
            this.mMarkerManager = markerManager;
            this.mRemoveOnComplete = true;
        }
    }

    private class CreateMarkerTask {
        private final LatLng animateFrom;
        private final Cluster cluster;
        private final Set<MarkerWithPosition> newMarkers;

        public CreateMarkerTask(Cluster cluster, Set set, LatLng latLng) {
            this.cluster = cluster;
            this.newMarkers = set;
            this.animateFrom = latLng;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:30:0x009a A[PHI: r3
  0x009a: PHI (r3v8 com.baidu.mapapi.map.Marker) = (r3v7 com.baidu.mapapi.map.Marker), (r3v11 com.baidu.mapapi.map.Marker) binds: [B:28:0x0092, B:24:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
        public void perform(MarkerModifier markerModifier) {
            ClusterItem clusterItem;
            MarkerWithPosition markerWithPosition;
            Cluster cluster = this.cluster;
            if (cluster == null) {
                return;
            }
            if (DefaultClusterRenderer.this.shouldRenderAsCluster(cluster)) {
                if (this.cluster.getPosition() == null) {
                    return;
                }
                MarkerOptions markerOptions = new MarkerOptions();
                LatLng position = this.animateFrom;
                if (position == null) {
                    position = this.cluster.getPosition();
                }
                MarkerOptions markerOptionsPosition = markerOptions.position(position);
                DefaultClusterRenderer.this.onBeforeClusterRendered(this.cluster, markerOptionsPosition);
                Marker markerAddMarker = DefaultClusterRenderer.this.mClusterManager.getClusterMarkerCollection().addMarker(markerOptionsPosition);
                if (markerAddMarker != null) {
                    DefaultClusterRenderer.this.mMarkerToCluster.put(markerAddMarker, this.cluster);
                    DefaultClusterRenderer.this.mClusterToMarker.put(this.cluster, markerAddMarker);
                    MarkerWithPosition markerWithPosition2 = new MarkerWithPosition(markerAddMarker);
                    LatLng latLng = this.animateFrom;
                    if (latLng != null) {
                        markerModifier.animate(markerWithPosition2, latLng, this.cluster.getPosition());
                    }
                    DefaultClusterRenderer.this.onClusterRendered(this.cluster, markerAddMarker);
                    this.newMarkers.add(markerWithPosition2);
                    return;
                }
                return;
            }
            Iterator it = this.cluster.getItems().iterator();
            while (it.hasNext() && (clusterItem = (ClusterItem) it.next()) != null) {
                Marker markerAddMarker2 = DefaultClusterRenderer.this.mMarkerCache.get(clusterItem);
                if (markerAddMarker2 == null && clusterItem.getBitmapDescriptor() != null && clusterItem.getPosition() != null) {
                    MarkerOptions markerOptions2 = new MarkerOptions();
                    LatLng latLng2 = this.animateFrom;
                    if (latLng2 != null) {
                        markerOptions2.position(latLng2);
                        markerOptions2.icon(clusterItem.getBitmapDescriptor());
                    } else {
                        markerOptions2.position(clusterItem.getPosition());
                        markerOptions2.icon(clusterItem.getBitmapDescriptor());
                    }
                    DefaultClusterRenderer.this.onBeforeClusterItemRendered(clusterItem, markerOptions2);
                    markerAddMarker2 = DefaultClusterRenderer.this.mClusterManager.getMarkerCollection().addMarker(markerOptions2);
                    if (markerAddMarker2 != null) {
                        markerWithPosition = new MarkerWithPosition(markerAddMarker2);
                        DefaultClusterRenderer.this.mMarkerCache.put(clusterItem, markerAddMarker2);
                        LatLng latLng3 = this.animateFrom;
                        if (latLng3 != null) {
                            markerModifier.animate(markerWithPosition, latLng3, clusterItem.getPosition());
                        }
                    } else {
                        markerWithPosition = null;
                    }
                } else if (markerAddMarker2 != null) {
                    markerWithPosition = new MarkerWithPosition(markerAddMarker2);
                } else {
                    markerWithPosition = null;
                }
                DefaultClusterRenderer.this.onClusterItemRendered(clusterItem, markerAddMarker2);
                if (markerWithPosition != null) {
                    this.newMarkers.add(markerWithPosition);
                }
            }
        }
    }

    private static class MarkerCache {
        private Map<Object, Marker> mCache;
        private Map<Marker, Object> mCacheReverse;

        private MarkerCache() {
            this.mCache = new HashMap();
            this.mCacheReverse = new HashMap();
        }

        public Marker get(Object obj) {
            return this.mCache.get(obj);
        }

        public Object get(Marker marker) {
            return this.mCacheReverse.get(marker);
        }

        public void put(Object obj, Marker marker) {
            this.mCache.put(obj, marker);
            this.mCacheReverse.put(marker, obj);
        }

        public void remove(Marker marker) {
            Object obj = this.mCacheReverse.get(marker);
            this.mCacheReverse.remove(marker);
            this.mCache.remove(obj);
        }
    }

    private class MarkerModifier extends Handler implements MessageQueue.IdleHandler {
        private static final int BLANK = 0;
        private final Condition busyCondition;
        private final Lock lock;
        private Queue<AnimationTask> mAnimationTasks;
        private Queue<CreateMarkerTask> mCreateMarkerTasks;
        private boolean mListenerAdded;
        private Queue<CreateMarkerTask> mOnScreenCreateMarkerTasks;
        private Queue<Marker> mOnScreenRemoveMarkerTasks;
        private Queue<Marker> mRemoveMarkerTasks;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private MarkerModifier() {
            super(Looper.getMainLooper());
            ReentrantLock reentrantLock = new ReentrantLock();
            this.lock = reentrantLock;
            this.busyCondition = reentrantLock.newCondition();
            this.mCreateMarkerTasks = new LinkedList();
            this.mOnScreenCreateMarkerTasks = new LinkedList();
            this.mRemoveMarkerTasks = new LinkedList();
            this.mOnScreenRemoveMarkerTasks = new LinkedList();
            this.mAnimationTasks = new LinkedList();
        }

        private void performNextTask() {
            if (!this.mOnScreenRemoveMarkerTasks.isEmpty()) {
                removeMarker(this.mOnScreenRemoveMarkerTasks.poll());
                return;
            }
            if (!this.mAnimationTasks.isEmpty()) {
                this.mAnimationTasks.poll().perform();
                return;
            }
            if (!this.mOnScreenCreateMarkerTasks.isEmpty()) {
                this.mOnScreenCreateMarkerTasks.poll().perform(this);
            } else if (!this.mCreateMarkerTasks.isEmpty()) {
                this.mCreateMarkerTasks.poll().perform(this);
            } else {
                if (this.mRemoveMarkerTasks.isEmpty()) {
                    return;
                }
                removeMarker(this.mRemoveMarkerTasks.poll());
            }
        }

        private void removeMarker(Marker marker) {
            DefaultClusterRenderer.this.mClusterToMarker.remove((Cluster) DefaultClusterRenderer.this.mMarkerToCluster.get(marker));
            DefaultClusterRenderer.this.mMarkerCache.remove(marker);
            DefaultClusterRenderer.this.mMarkerToCluster.remove(marker);
            DefaultClusterRenderer.this.mClusterManager.getMarkerManager().remove(marker);
        }

        public void add(boolean z, CreateMarkerTask createMarkerTask) {
            this.lock.lock();
            sendEmptyMessage(0);
            if (z) {
                this.mOnScreenCreateMarkerTasks.add(createMarkerTask);
            } else {
                this.mCreateMarkerTasks.add(createMarkerTask);
            }
            this.lock.unlock();
        }

        public void animate(MarkerWithPosition markerWithPosition, LatLng latLng, LatLng latLng2) {
            this.lock.lock();
            this.mAnimationTasks.add(new AnimationTask(markerWithPosition, latLng, latLng2));
            this.lock.unlock();
        }

        public void animateThenRemove(MarkerWithPosition markerWithPosition, LatLng latLng, LatLng latLng2) {
            this.lock.lock();
            AnimationTask animationTask = new AnimationTask(markerWithPosition, latLng, latLng2);
            animationTask.removeOnAnimationComplete(DefaultClusterRenderer.this.mClusterManager.getMarkerManager());
            this.mAnimationTasks.add(animationTask);
            this.lock.unlock();
        }

        public void cancel() {
            this.lock.lock();
            try {
                this.mCreateMarkerTasks.clear();
                this.mOnScreenCreateMarkerTasks.clear();
                this.mRemoveMarkerTasks.clear();
                this.mOnScreenRemoveMarkerTasks.clear();
                this.mAnimationTasks.clear();
                removeMessages(0);
                if (this.mListenerAdded) {
                    Looper.myQueue().removeIdleHandler(this);
                    this.mListenerAdded = false;
                }
                this.busyCondition.signalAll();
            } finally {
                this.lock.unlock();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!this.mListenerAdded) {
                Looper.myQueue().addIdleHandler(this);
                this.mListenerAdded = true;
            }
            removeMessages(0);
            this.lock.lock();
            for (int i = 0; i < 10; i++) {
                try {
                    performNextTask();
                } catch (Throwable th) {
                    this.lock.unlock();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th;
                }
            }
            if (isBusy()) {
                sendEmptyMessageDelayed(0, 10L);
            } else {
                this.mListenerAdded = false;
                Looper.myQueue().removeIdleHandler(this);
                this.busyCondition.signalAll();
            }
            this.lock.unlock();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public boolean isBusy() {
            try {
                this.lock.lock();
                return (this.mCreateMarkerTasks.isEmpty() && this.mOnScreenCreateMarkerTasks.isEmpty() && this.mOnScreenRemoveMarkerTasks.isEmpty() && this.mRemoveMarkerTasks.isEmpty() && this.mAnimationTasks.isEmpty()) ? false : true;
            } finally {
                this.lock.unlock();
            }
        }

        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            sendEmptyMessage(0);
            return true;
        }

        public void remove(boolean z, Marker marker) {
            this.lock.lock();
            sendEmptyMessage(0);
            if (z) {
                this.mOnScreenRemoveMarkerTasks.add(marker);
            } else {
                this.mRemoveMarkerTasks.add(marker);
            }
            this.lock.unlock();
        }

        public void waitUntilFree() {
            while (isBusy()) {
                sendEmptyMessage(0);
                this.lock.lock();
                try {
                    try {
                        if (isBusy()) {
                            this.busyCondition.await();
                        }
                        this.lock.unlock();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                } catch (Throwable th) {
                    this.lock.unlock();
                    throw th;
                }
            }
        }
    }

    private static class MarkerWithPosition {
        private final Marker marker;
        private LatLng position;

        private MarkerWithPosition(Marker marker) {
            this.marker = marker;
            this.position = marker.getPosition();
        }

        public boolean equals(Object obj) {
            if (obj instanceof MarkerWithPosition) {
                return this.marker.equals(((MarkerWithPosition) obj).marker);
            }
            return false;
        }

        public int hashCode() {
            return this.marker.hashCode();
        }
    }

    private class RenderTask implements Runnable {
        final Set<? extends Cluster> clusters;
        private Runnable mCallback;
        private float mMapZoom;
        private Projection mProjection;
        private SphericalMercatorProjection mSphericalMercatorProjection;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private RenderTask(Set<? extends Cluster> set) {
            this.clusters = set;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        @SuppressLint({"NewApi"})
        public void run() {
            ArrayList arrayList;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.clusters.equals(DefaultClusterRenderer.this.mClusters)) {
                this.mCallback.run();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            ArrayList arrayList2 = null;
            MarkerModifier markerModifier = new MarkerModifier();
            DefaultClusterRenderer.this.mMarkerModifier = markerModifier;
            float f = this.mMapZoom;
            boolean z = f > DefaultClusterRenderer.this.mZoom;
            float f2 = f - DefaultClusterRenderer.this.mZoom;
            Set<MarkerWithPosition> set = DefaultClusterRenderer.this.mMarkers;
            LatLngBounds latLngBoundsBuild = DefaultClusterRenderer.this.mMap.getMapStatus() != null ? DefaultClusterRenderer.this.mMap.getMapStatus().bound : new LatLngBounds.Builder().build();
            if (DefaultClusterRenderer.this.mClusters == null || !DefaultClusterRenderer.SHOULD_ANIMATE) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                for (Cluster cluster : DefaultClusterRenderer.this.mClusters) {
                    if (DefaultClusterRenderer.this.shouldRenderAsCluster(cluster) && latLngBoundsBuild.contains(cluster.getPosition())) {
                        arrayList.add(this.mSphericalMercatorProjection.toPoint(cluster.getPosition()));
                    }
                }
            }
            Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
            for (Cluster cluster2 : this.clusters) {
                boolean zContains = latLngBoundsBuild.contains(cluster2.getPosition());
                if (z && zContains && DefaultClusterRenderer.SHOULD_ANIMATE) {
                    Point pointFindClosestCluster = DefaultClusterRenderer.findClosestCluster(arrayList, this.mSphericalMercatorProjection.toPoint(cluster2.getPosition()));
                    if (pointFindClosestCluster != null) {
                        markerModifier.add(true, DefaultClusterRenderer.this.new CreateMarkerTask(cluster2, setNewSetFromMap, this.mSphericalMercatorProjection.toLatLng(pointFindClosestCluster)));
                    } else {
                        markerModifier.add(true, DefaultClusterRenderer.this.new CreateMarkerTask(cluster2, setNewSetFromMap, null));
                    }
                } else {
                    markerModifier.add(zContains, DefaultClusterRenderer.this.new CreateMarkerTask(cluster2, setNewSetFromMap, null));
                }
            }
            markerModifier.waitUntilFree();
            set.removeAll(setNewSetFromMap);
            if (DefaultClusterRenderer.SHOULD_ANIMATE) {
                arrayList2 = new ArrayList();
                for (Cluster cluster3 : this.clusters) {
                    if (DefaultClusterRenderer.this.shouldRenderAsCluster(cluster3) && latLngBoundsBuild.contains(cluster3.getPosition())) {
                        arrayList2.add(this.mSphericalMercatorProjection.toPoint(cluster3.getPosition()));
                    }
                }
            }
            for (MarkerWithPosition markerWithPosition : set) {
                boolean zContains2 = latLngBoundsBuild.contains(markerWithPosition.position);
                if (z || f2 <= -3.0f || !zContains2 || !DefaultClusterRenderer.SHOULD_ANIMATE) {
                    markerModifier.remove(zContains2, markerWithPosition.marker);
                } else {
                    Point pointFindClosestCluster2 = DefaultClusterRenderer.findClosestCluster(arrayList2, this.mSphericalMercatorProjection.toPoint(markerWithPosition.position));
                    if (pointFindClosestCluster2 != null) {
                        markerModifier.animateThenRemove(markerWithPosition, markerWithPosition.position, this.mSphericalMercatorProjection.toLatLng(pointFindClosestCluster2));
                    } else {
                        markerModifier.remove(true, markerWithPosition.marker);
                    }
                }
            }
            markerModifier.waitUntilFree();
            DefaultClusterRenderer.this.mMarkers = setNewSetFromMap;
            DefaultClusterRenderer.this.mClusters = this.clusters;
            DefaultClusterRenderer.this.mZoom = f;
            this.mCallback.run();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public void setCallback(Runnable runnable) {
            this.mCallback = runnable;
        }

        public void setMapZoom(float f) {
            this.mMapZoom = f;
            this.mSphericalMercatorProjection = new SphericalMercatorProjection(Math.pow(2.0d, Math.min(f, DefaultClusterRenderer.this.mZoom)) * 256.0d);
        }

        public void setProjection(Projection projection) {
            this.mProjection = projection;
        }
    }

    private class ViewModifier extends Handler {
        private static final int RUN_TASK = 0;
        private static final int TASK_FINISHED = 1;
        private RenderTask mNextClusters;
        private boolean mViewModificationInProgress;
        public transient NBSRunnableInspect nbsHandler;
        final /* synthetic */ DefaultClusterRenderer this$0;

        private ViewModifier(DefaultClusterRenderer defaultClusterRenderer) {
            this.nbsHandler = new NBSRunnableInspect();
            this.this$0 = defaultClusterRenderer;
            this.mViewModificationInProgress = false;
            this.mNextClusters = null;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        /* synthetic */ ViewModifier(DefaultClusterRenderer defaultClusterRenderer, AnonymousClass1 anonymousClass1) {
            this(defaultClusterRenderer);
            this.nbsHandler = new NBSRunnableInspect();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            RenderTask renderTask;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (message.what == 1) {
                this.mViewModificationInProgress = false;
                if (this.mNextClusters != null) {
                    sendEmptyMessage(0);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            removeMessages(0);
            if (this.mViewModificationInProgress) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (this.mNextClusters == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            synchronized (this) {
                try {
                    renderTask = this.mNextClusters;
                    this.mNextClusters = null;
                    this.mViewModificationInProgress = true;
                } finally {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
            renderTask.setCallback(new Runnable() { // from class: com.disney.wdpro.baidu.clusterutil.clustering.view.DefaultClusterRenderer.ViewModifier.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    ViewModifier.this.sendEmptyMessage(1);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            renderTask.setProjection(this.this$0.mMap.getProjection());
            if (this.this$0.mMap.getMapStatus() != null) {
                renderTask.setMapZoom(this.this$0.mMap.getMapStatus().zoom);
            }
            new Thread((Runnable) renderTask).start();
        }

        public void queue(Set<? extends Cluster> set) {
            synchronized (this) {
                this.mNextClusters = new RenderTask(set);
            }
            sendEmptyMessage(0);
        }
    }

    public DefaultClusterRenderer(Context context, BaiduMap baiduMap, ClusterManager clusterManager) {
        AnonymousClass1 anonymousClass1 = null;
        this.mMarkerCache = new MarkerCache();
        this.mViewModifier = new ViewModifier(this, anonymousClass1);
        this.mMap = baiduMap;
        this.mDensity = context.getResources().getDisplayMetrics().density;
        IconGenerator iconGenerator = new IconGenerator(context);
        this.mIconGenerator = iconGenerator;
        iconGenerator.setContentView(makeSquareTextView(context));
        iconGenerator.setTextAppearance(R$style.ClusterIcon_TextAppearance);
        iconGenerator.setBackground(makeClusterBackground());
        this.mClusterManager = clusterManager;
    }

    private static double distanceSquared(Point point, Point point2) {
        double d = point.x;
        double d2 = point2.x;
        double d3 = (d - d2) * (d - d2);
        double d4 = point.y;
        double d5 = point2.y;
        return d3 + ((d4 - d5) * (d4 - d5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Point findClosestCluster(List list, Point point) {
        Point point2 = null;
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            double d = 40000.0d;
            while (it.hasNext()) {
                Point point3 = (Point) it.next();
                double dDistanceSquared = distanceSquared(point3, point);
                if (dDistanceSquared < d) {
                    point2 = point3;
                    d = dDistanceSquared;
                }
            }
        }
        return point2;
    }

    private int getColor(int i) {
        float fMin = 300.0f - Math.min(i, 300.0f);
        return Color.HSVToColor(new float[]{((fMin * fMin) / 90000.0f) * 220.0f, 1.0f, 0.6f});
    }

    private LayerDrawable makeClusterBackground() {
        this.mColoredCircleBackground = new ShapeDrawable(new OvalShape());
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(-2130706433);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, this.mColoredCircleBackground});
        int i = (int) (this.mDensity * 3.0f);
        layerDrawable.setLayerInset(1, i, i, i, i);
        return layerDrawable;
    }

    private SquareTextView makeSquareTextView(Context context) {
        SquareTextView squareTextView = new SquareTextView(context);
        squareTextView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        squareTextView.setId(R$id.text);
        int i = (int) (this.mDensity * 12.0f);
        squareTextView.setPadding(i, i, i, i);
        return squareTextView;
    }

    protected int getBucket(Cluster cluster) {
        int size = cluster.getSize();
        int i = 0;
        if (size <= BUCKETS[0]) {
            return size;
        }
        while (true) {
            int[] iArr = BUCKETS;
            if (i >= iArr.length - 1) {
                return iArr[iArr.length - 1];
            }
            int i2 = i + 1;
            if (size < iArr[i2]) {
                return iArr[i];
            }
            i = i2;
        }
    }

    public Cluster getCluster(Marker marker) {
        return this.mMarkerToCluster.get(marker);
    }

    public ClusterItem getClusterItem(Marker marker) {
        return (ClusterItem) this.mMarkerCache.get(marker);
    }

    protected String getClusterText(int i) {
        if (i < BUCKETS[0]) {
            return String.valueOf(i);
        }
        return String.valueOf(i) + "+";
    }

    public Marker getMarker(Cluster cluster) {
        return this.mClusterToMarker.get(cluster);
    }

    public Marker getMarker(ClusterItem clusterItem) {
        return this.mMarkerCache.get(clusterItem);
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.view.ClusterRenderer
    public void onAdd() {
        this.mClusterManager.getMarkerCollection().setOnMarkerClickListener(new BaiduMap.OnMarkerClickListener() { // from class: com.disney.wdpro.baidu.clusterutil.clustering.view.DefaultClusterRenderer.1
            @Override // com.baidu.mapapi.map.BaiduMap.OnMarkerClickListener
            public boolean onMarkerClick(Marker marker) {
                return DefaultClusterRenderer.this.mItemClickListener != null && DefaultClusterRenderer.this.mItemClickListener.onClusterItemClick((ClusterItem) DefaultClusterRenderer.this.mMarkerCache.get(marker));
            }
        });
        this.mClusterManager.getClusterMarkerCollection().setOnMarkerClickListener(new BaiduMap.OnMarkerClickListener() { // from class: com.disney.wdpro.baidu.clusterutil.clustering.view.DefaultClusterRenderer.2
            @Override // com.baidu.mapapi.map.BaiduMap.OnMarkerClickListener
            public boolean onMarkerClick(Marker marker) {
                return DefaultClusterRenderer.this.mClickListener != null && DefaultClusterRenderer.this.mClickListener.onClusterClick((Cluster) DefaultClusterRenderer.this.mMarkerToCluster.get(marker));
            }
        });
    }

    protected void onBeforeClusterItemRendered(ClusterItem clusterItem, MarkerOptions markerOptions) {
    }

    protected void onBeforeClusterRendered(Cluster cluster, MarkerOptions markerOptions) {
        int bucket = getBucket(cluster);
        BitmapDescriptor bitmapDescriptorFromBitmap = this.mIcons.get(bucket);
        if (bitmapDescriptorFromBitmap == null) {
            this.mColoredCircleBackground.getPaint().setColor(getColor(bucket));
            bitmapDescriptorFromBitmap = BitmapDescriptorFactory.fromBitmap(this.mIconGenerator.makeIcon(getClusterText(bucket)));
            this.mIcons.put(bucket, bitmapDescriptorFromBitmap);
        }
        markerOptions.icon(bitmapDescriptorFromBitmap);
    }

    protected void onClusterItemRendered(ClusterItem clusterItem, Marker marker) {
    }

    protected void onClusterRendered(Cluster cluster, Marker marker) {
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.view.ClusterRenderer
    public void onClustersChanged(Set<? extends Cluster> set) {
        this.mViewModifier.queue(set);
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.view.ClusterRenderer
    public void onRemove() {
        this.mClusterManager.getMarkerCollection().setOnMarkerClickListener(null);
        this.mClusterManager.getClusterMarkerCollection().setOnMarkerClickListener(null);
        this.mViewModifier.removeCallbacksAndMessages(null);
        MarkerModifier markerModifier = this.mMarkerModifier;
        if (markerModifier != null) {
            markerModifier.cancel();
        }
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.view.ClusterRenderer
    public void setOnClusterClickListener(ClusterManager.OnClusterClickListener onClusterClickListener) {
        this.mClickListener = onClusterClickListener;
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.view.ClusterRenderer
    public void setOnClusterInfoWindowClickListener(ClusterManager.OnClusterInfoWindowClickListener onClusterInfoWindowClickListener) {
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.view.ClusterRenderer
    public void setOnClusterItemClickListener(ClusterManager.OnClusterItemClickListener onClusterItemClickListener) {
        this.mItemClickListener = onClusterItemClickListener;
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.view.ClusterRenderer
    public void setOnClusterItemInfoWindowClickListener(ClusterManager.OnClusterItemInfoWindowClickListener onClusterItemInfoWindowClickListener) {
    }

    protected boolean shouldRenderAsCluster(Cluster cluster) {
        return cluster.getSize() > 4;
    }
}
