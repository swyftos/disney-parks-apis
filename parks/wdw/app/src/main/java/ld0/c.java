package ld0;

import android.content.Context;
import android.os.AsyncTask;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.Marker;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.AsyncTaskInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import ld0.b;
import md0.h;

/* JADX INFO: loaded from: classes36.dex */
@Instrumented
public class c<T extends ld0.b> implements GoogleMap.OnCameraIdleListener, GoogleMap.OnMarkerClickListener, GoogleMap.OnInfoWindowClickListener {
    private final nd0.b.a mClusterMarkers;
    private GoogleMap mMap;
    private final nd0.b mMarkerManager;
    private final nd0.b.a mMarkers;
    private b<T> mOnClusterClickListener;
    private InterfaceC0016c<T> mOnClusterInfoWindowClickListener;
    private d<T> mOnClusterInfoWindowLongClickListener;
    private e<T> mOnClusterItemClickListener;
    private f<T> mOnClusterItemInfoWindowClickListener;
    private g<T> mOnClusterItemInfoWindowLongClickListener;
    private CameraPosition mPreviousCameraPosition;
    private md0.a<T> mRenderer;
    private final ReadWriteLock mClusterTaskLock = new ReentrantReadWriteLock();
    private com.google.maps.android.clustering.algo.f<T> mAlgorithm = new com.google.maps.android.clustering.algo.g(new com.google.maps.android.clustering.algo.e(new com.google.maps.android.clustering.algo.c()));
    private c<T>.a mClusterTask = new a();

    @Instrumented
    private class a extends AsyncTask implements TraceFieldInterface {
        public Trace b;

        public void _nr_setTrace(Trace trace) {
            try {
                this.b = trace;
            } catch (Exception unused) {
            }
        }

        protected Set<? extends ld0.a<T>> a(Float... fArr) {
            com.google.maps.android.clustering.algo.b<T> bVarF = c.this.f();
            bVarF.lock();
            try {
                return bVarF.h(fArr[0].floatValue());
            } finally {
                bVarF.unlock();
            }
        }

        protected void b(Set<? extends ld0.a<T>> set) {
            c.this.mRenderer.e(set);
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
            try {
                TraceMachine.enterMethod(this.b, "ClusterManager$ClusterTask#doInBackground", (ArrayList) null);
            } catch (NoSuchFieldError unused) {
                TraceMachine.enterMethod((Trace) null, "ClusterManager$ClusterTask#doInBackground", (ArrayList) null);
            }
            Set<? extends ld0.a<T>> setA = a((Float[]) objArr);
            TraceMachine.exitMethod();
            return setA;
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
            try {
                TraceMachine.enterMethod(this.b, "ClusterManager$ClusterTask#onPostExecute", (ArrayList) null);
            } catch (NoSuchFieldError unused) {
                TraceMachine.enterMethod((Trace) null, "ClusterManager$ClusterTask#onPostExecute", (ArrayList) null);
            }
            b((Set) obj);
            TraceMachine.exitMethod();
        }

        private a() {
        }
    }

    public interface b<T extends ld0.b> {
        boolean a(ld0.a<T> aVar);
    }

    /* JADX INFO: renamed from: ld0.c$c, reason: collision with other inner class name */
    public interface InterfaceC0016c<T extends ld0.b> {
    }

    public interface d<T extends ld0.b> {
    }

    public interface e<T extends ld0.b> {
        boolean a(T t);
    }

    public interface f<T extends ld0.b> {
    }

    public interface g<T extends ld0.b> {
    }

    public c(Context context, GoogleMap googleMap, nd0.b bVar) {
        this.mMap = googleMap;
        this.mMarkerManager = bVar;
        this.mClusterMarkers = bVar.d();
        this.mMarkers = bVar.d();
        this.mRenderer = new h(context, googleMap, this);
        this.mRenderer.h();
    }

    public boolean b(T t) {
        com.google.maps.android.clustering.algo.b<T> bVarF = f();
        bVarF.lock();
        try {
            return bVarF.a(t);
        } finally {
            bVarF.unlock();
        }
    }

    public void c() {
        com.google.maps.android.clustering.algo.b<T> bVarF = f();
        bVarF.lock();
        try {
            bVarF.f();
        } finally {
            bVarF.unlock();
        }
    }

    public void d() {
        this.mClusterTaskLock.writeLock().lock();
        try {
            this.mClusterTask.cancel(true);
            c<T>.a aVar = new a();
            this.mClusterTask = aVar;
            AsyncTaskInstrumentation.executeOnExecutor(aVar, AsyncTask.THREAD_POOL_EXECUTOR, new Float[]{Float.valueOf(this.mMap.getCameraPosition().zoom)});
        } finally {
            this.mClusterTaskLock.writeLock().unlock();
        }
    }

    public void e(Collection<T> collection, Collection<T> collection2, Collection<T> collection3) {
        com.google.maps.android.clustering.algo.b<T> bVarF = f();
        bVarF.lock();
        if (collection != null) {
            try {
                Iterator<T> it = collection.iterator();
                while (it.hasNext()) {
                    bVarF.a(it.next());
                }
            } finally {
                bVarF.unlock();
            }
        }
        if (collection2 != null) {
            bVarF.c(collection2);
        }
        if (collection3 != null) {
            Iterator<T> it2 = collection3.iterator();
            while (it2.hasNext()) {
                p(it2.next());
            }
        }
    }

    public com.google.maps.android.clustering.algo.b<T> f() {
        return this.mAlgorithm;
    }

    public nd0.b.a g() {
        return this.mClusterMarkers;
    }

    public nd0.b.a h() {
        return this.mMarkers;
    }

    public nd0.b i() {
        return this.mMarkerManager;
    }

    public md0.a<T> j() {
        return this.mRenderer;
    }

    public void k(com.google.maps.android.clustering.algo.b<T> bVar) {
        if (bVar instanceof com.google.maps.android.clustering.algo.f) {
            l((com.google.maps.android.clustering.algo.f) bVar);
        } else {
            l(new com.google.maps.android.clustering.algo.g(bVar));
        }
    }

    public void l(com.google.maps.android.clustering.algo.f<T> fVar) {
        fVar.lock();
        try {
            com.google.maps.android.clustering.algo.b<T> bVarF = f();
            this.mAlgorithm = fVar;
            if (bVarF != null) {
                bVarF.lock();
                try {
                    fVar.e(bVarF.getItems());
                    bVarF.unlock();
                } catch (Throwable th) {
                    bVarF.unlock();
                    throw th;
                }
            }
            fVar.unlock();
            if (this.mAlgorithm.g()) {
                this.mAlgorithm.onCameraChange(this.mMap.getCameraPosition());
            }
            d();
        } catch (Throwable th2) {
            fVar.unlock();
            throw th2;
        }
    }

    public void m(b<T> bVar) {
        this.mOnClusterClickListener = bVar;
        this.mRenderer.k(bVar);
    }

    public void n(e<T> eVar) {
        this.mOnClusterItemClickListener = eVar;
        this.mRenderer.a(eVar);
    }

    public void o(md0.a<T> aVar) {
        this.mRenderer.k(null);
        this.mRenderer.a(null);
        this.mClusterMarkers.b();
        this.mMarkers.b();
        this.mRenderer.i();
        this.mRenderer = aVar;
        aVar.h();
        this.mRenderer.k(this.mOnClusterClickListener);
        this.mRenderer.f(null);
        this.mRenderer.b(null);
        this.mRenderer.a(this.mOnClusterItemClickListener);
        this.mRenderer.d(null);
        this.mRenderer.g(null);
        d();
    }

    public void onCameraIdle() {
        GoogleMap.OnCameraIdleListener onCameraIdleListener = this.mRenderer;
        if (onCameraIdleListener instanceof GoogleMap.OnCameraIdleListener) {
            onCameraIdleListener.onCameraIdle();
        }
        this.mAlgorithm.onCameraChange(this.mMap.getCameraPosition());
        if (this.mAlgorithm.g()) {
            d();
            return;
        }
        CameraPosition cameraPosition = this.mPreviousCameraPosition;
        if (cameraPosition == null || cameraPosition.zoom != this.mMap.getCameraPosition().zoom) {
            this.mPreviousCameraPosition = this.mMap.getCameraPosition();
            d();
        }
    }

    public void onInfoWindowClick(Marker marker) {
        i().onInfoWindowClick(marker);
    }

    public boolean onMarkerClick(Marker marker) {
        return i().onMarkerClick(marker);
    }

    public boolean p(T t) {
        com.google.maps.android.clustering.algo.b<T> bVarF = f();
        bVarF.lock();
        try {
            return bVarF.b(t);
        } finally {
            bVarF.unlock();
        }
    }
}
