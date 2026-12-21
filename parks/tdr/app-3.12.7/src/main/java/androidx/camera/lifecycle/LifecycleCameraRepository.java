package androidx.camera.lifecycle;

import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.p013lifecycle.AbstractC2335h;
import androidx.p013lifecycle.InterfaceC2339l;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.v;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p146l0.h;
import p261u.AbstractC5138j;
import p261u.o0;
import p261u.p0;
import p300x.n0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class LifecycleCameraRepository {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f17024a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<a, LifecycleCamera> f17025b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<LifecycleCameraRepositoryObserver, Set<a>> f17026c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayDeque<InterfaceC2340m> f17027d = new ArrayDeque<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    p274v.a f17028e;

    private static class LifecycleCameraRepositoryObserver implements InterfaceC2339l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final LifecycleCameraRepository f17029a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InterfaceC2340m f17030b;

        LifecycleCameraRepositoryObserver(InterfaceC2340m interfaceC2340m, LifecycleCameraRepository lifecycleCameraRepository) {
            this.f17030b = interfaceC2340m;
            this.f17029a = lifecycleCameraRepository;
        }

        InterfaceC2340m a() {
            return this.f17030b;
        }

        @v(AbstractC2335h.a.ON_DESTROY)
        public void onDestroy(InterfaceC2340m interfaceC2340m) {
            this.f17029a.m(interfaceC2340m);
        }

        @v(AbstractC2335h.a.ON_START)
        public void onStart(InterfaceC2340m interfaceC2340m) {
            this.f17029a.h(interfaceC2340m);
        }

        @v(AbstractC2335h.a.ON_STOP)
        public void onStop(InterfaceC2340m interfaceC2340m) {
            this.f17029a.i(interfaceC2340m);
        }
    }

    static abstract class a {
        a() {
        }

        static a a(InterfaceC2340m interfaceC2340m, CameraUseCaseAdapter.a aVar) {
            return new androidx.camera.lifecycle.a(interfaceC2340m, aVar);
        }

        public abstract CameraUseCaseAdapter.a b();

        public abstract InterfaceC2340m c();
    }

    LifecycleCameraRepository() {
    }

    private LifecycleCameraRepositoryObserver d(InterfaceC2340m interfaceC2340m) {
        synchronized (this.f17024a) {
            try {
                for (LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserver : this.f17026c.keySet()) {
                    if (interfaceC2340m.equals(lifecycleCameraRepositoryObserver.a())) {
                        return lifecycleCameraRepositoryObserver;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean f(InterfaceC2340m interfaceC2340m) {
        synchronized (this.f17024a) {
            try {
                LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserverD = d(interfaceC2340m);
                if (lifecycleCameraRepositoryObserverD == null) {
                    return false;
                }
                Iterator<a> it = this.f17026c.get(lifecycleCameraRepositoryObserverD).iterator();
                while (it.hasNext()) {
                    if (!((LifecycleCamera) h.g(this.f17025b.get(it.next()))).t().isEmpty()) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void g(LifecycleCamera lifecycleCamera) {
        synchronized (this.f17024a) {
            try {
                InterfaceC2340m interfaceC2340mR = lifecycleCamera.r();
                a aVarA = a.a(interfaceC2340mR, CameraUseCaseAdapter.B((n0) lifecycleCamera.b(), (n0) lifecycleCamera.s()));
                LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserverD = d(interfaceC2340mR);
                Set<a> hashSet = lifecycleCameraRepositoryObserverD != null ? this.f17026c.get(lifecycleCameraRepositoryObserverD) : new HashSet<>();
                hashSet.add(aVarA);
                this.f17025b.put(aVarA, lifecycleCamera);
                if (lifecycleCameraRepositoryObserverD == null) {
                    LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserver = new LifecycleCameraRepositoryObserver(interfaceC2340mR, this);
                    this.f17026c.put(lifecycleCameraRepositoryObserver, hashSet);
                    interfaceC2340mR.getLifecycle().a(lifecycleCameraRepositoryObserver);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void j(InterfaceC2340m interfaceC2340m) {
        synchronized (this.f17024a) {
            try {
                LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserverD = d(interfaceC2340m);
                if (lifecycleCameraRepositoryObserverD == null) {
                    return;
                }
                Iterator<a> it = this.f17026c.get(lifecycleCameraRepositoryObserverD).iterator();
                while (it.hasNext()) {
                    ((LifecycleCamera) h.g(this.f17025b.get(it.next()))).v();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void n(InterfaceC2340m interfaceC2340m) {
        synchronized (this.f17024a) {
            try {
                Iterator<a> it = this.f17026c.get(d(interfaceC2340m)).iterator();
                while (it.hasNext()) {
                    LifecycleCamera lifecycleCamera = this.f17025b.get(it.next());
                    if (!((LifecycleCamera) h.g(lifecycleCamera)).t().isEmpty()) {
                        lifecycleCamera.y();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void a(LifecycleCamera lifecycleCamera, p0 p0Var, List<AbstractC5138j> list, Collection<o0> collection, p274v.a aVar) {
        synchronized (this.f17024a) {
            try {
                h.a(!collection.isEmpty());
                this.f17028e = aVar;
                InterfaceC2340m interfaceC2340mR = lifecycleCamera.r();
                LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserverD = d(interfaceC2340mR);
                if (lifecycleCameraRepositoryObserverD == null) {
                    return;
                }
                Set<a> set = this.f17026c.get(lifecycleCameraRepositoryObserverD);
                p274v.a aVar2 = this.f17028e;
                if (aVar2 == null || aVar2.b() != 2) {
                    Iterator<a> it = set.iterator();
                    while (it.hasNext()) {
                        LifecycleCamera lifecycleCamera2 = (LifecycleCamera) h.g(this.f17025b.get(it.next()));
                        if (!lifecycleCamera2.equals(lifecycleCamera) && !lifecycleCamera2.t().isEmpty()) {
                            throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner.");
                        }
                    }
                }
                try {
                    lifecycleCamera.o().b0(p0Var);
                    lifecycleCamera.o().Z(list);
                    lifecycleCamera.g(collection);
                    if (interfaceC2340mR.getLifecycle().getState().b(AbstractC2335h.b.STARTED)) {
                        h(interfaceC2340mR);
                    }
                } catch (CameraUseCaseAdapter.CameraException e10) {
                    throw new IllegalArgumentException(e10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    LifecycleCamera b(InterfaceC2340m interfaceC2340m, CameraUseCaseAdapter cameraUseCaseAdapter) {
        synchronized (this.f17024a) {
            try {
                h.b(this.f17025b.get(a.a(interfaceC2340m, cameraUseCaseAdapter.D())) == null, "LifecycleCamera already exists for the given LifecycleOwner and set of cameras");
                LifecycleCamera lifecycleCamera = new LifecycleCamera(interfaceC2340m, cameraUseCaseAdapter);
                if (cameraUseCaseAdapter.J().isEmpty()) {
                    lifecycleCamera.v();
                }
                if (interfaceC2340m.getLifecycle().getState() == AbstractC2335h.b.DESTROYED) {
                    return lifecycleCamera;
                }
                g(lifecycleCamera);
                return lifecycleCamera;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    LifecycleCamera c(InterfaceC2340m interfaceC2340m, CameraUseCaseAdapter.a aVar) {
        LifecycleCamera lifecycleCamera;
        synchronized (this.f17024a) {
            lifecycleCamera = this.f17025b.get(a.a(interfaceC2340m, aVar));
        }
        return lifecycleCamera;
    }

    Collection<LifecycleCamera> e() {
        Collection<LifecycleCamera> collectionUnmodifiableCollection;
        synchronized (this.f17024a) {
            collectionUnmodifiableCollection = Collections.unmodifiableCollection(this.f17025b.values());
        }
        return collectionUnmodifiableCollection;
    }

    void h(InterfaceC2340m interfaceC2340m) {
        synchronized (this.f17024a) {
            try {
                if (f(interfaceC2340m)) {
                    if (this.f17027d.isEmpty()) {
                        this.f17027d.push(interfaceC2340m);
                    } else {
                        p274v.a aVar = this.f17028e;
                        if (aVar == null || aVar.b() != 2) {
                            InterfaceC2340m interfaceC2340mPeek = this.f17027d.peek();
                            if (!interfaceC2340m.equals(interfaceC2340mPeek)) {
                                j(interfaceC2340mPeek);
                                this.f17027d.remove(interfaceC2340m);
                                this.f17027d.push(interfaceC2340m);
                            }
                        }
                    }
                    n(interfaceC2340m);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void i(InterfaceC2340m interfaceC2340m) {
        synchronized (this.f17024a) {
            try {
                this.f17027d.remove(interfaceC2340m);
                j(interfaceC2340m);
                if (!this.f17027d.isEmpty()) {
                    n(this.f17027d.peek());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void k(Collection<o0> collection) {
        synchronized (this.f17024a) {
            try {
                Iterator<a> it = this.f17025b.keySet().iterator();
                while (it.hasNext()) {
                    LifecycleCamera lifecycleCamera = this.f17025b.get(it.next());
                    boolean zIsEmpty = lifecycleCamera.t().isEmpty();
                    lifecycleCamera.w(collection);
                    if (!zIsEmpty && lifecycleCamera.t().isEmpty()) {
                        i(lifecycleCamera.r());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void l() {
        synchronized (this.f17024a) {
            try {
                Iterator<a> it = this.f17025b.keySet().iterator();
                while (it.hasNext()) {
                    LifecycleCamera lifecycleCamera = this.f17025b.get(it.next());
                    lifecycleCamera.x();
                    i(lifecycleCamera.r());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void m(InterfaceC2340m interfaceC2340m) {
        synchronized (this.f17024a) {
            try {
                LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserverD = d(interfaceC2340m);
                if (lifecycleCameraRepositoryObserverD == null) {
                    return;
                }
                i(interfaceC2340m);
                Iterator<a> it = this.f17026c.get(lifecycleCameraRepositoryObserverD).iterator();
                while (it.hasNext()) {
                    this.f17025b.remove(it.next());
                }
                this.f17026c.remove(lifecycleCameraRepositoryObserverD);
                lifecycleCameraRepositoryObserverD.a().getLifecycle().c(lifecycleCameraRepositoryObserverD);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
