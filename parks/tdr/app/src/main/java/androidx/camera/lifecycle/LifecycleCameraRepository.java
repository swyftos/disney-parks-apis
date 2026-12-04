package androidx.camera.lifecycle;

import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.p005lifecycle.AbstractC0862h;
import androidx.p005lifecycle.InterfaceC0866l;
import androidx.p005lifecycle.InterfaceC0867m;
import androidx.p005lifecycle.v;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p062m0.h;
import p098u.AbstractC1389j;
import p098u.o0;
import p098u.p0;
import p112x.n0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class LifecycleCameraRepository {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f7672a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<a, LifecycleCamera> f7673b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<LifecycleCameraRepositoryObserver, Set<a>> f7674c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayDeque<InterfaceC0867m> f7675d = new ArrayDeque<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    p103v.a f7676e;

    private static class LifecycleCameraRepositoryObserver implements InterfaceC0866l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final LifecycleCameraRepository f7677a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InterfaceC0867m f7678b;

        LifecycleCameraRepositoryObserver(InterfaceC0867m interfaceC0867m, LifecycleCameraRepository lifecycleCameraRepository) {
            this.f7678b = interfaceC0867m;
            this.f7677a = lifecycleCameraRepository;
        }

        InterfaceC0867m a() {
            return this.f7678b;
        }

        @v(AbstractC0862h.a.ON_DESTROY)
        public void onDestroy(InterfaceC0867m interfaceC0867m) {
            this.f7677a.m(interfaceC0867m);
        }

        @v(AbstractC0862h.a.ON_START)
        public void onStart(InterfaceC0867m interfaceC0867m) {
            this.f7677a.h(interfaceC0867m);
        }

        @v(AbstractC0862h.a.ON_STOP)
        public void onStop(InterfaceC0867m interfaceC0867m) {
            this.f7677a.i(interfaceC0867m);
        }
    }

    static abstract class a {
        a() {
        }

        static a a(InterfaceC0867m interfaceC0867m, CameraUseCaseAdapter.a aVar) {
            return new androidx.camera.lifecycle.a(interfaceC0867m, aVar);
        }

        public abstract CameraUseCaseAdapter.a b();

        public abstract InterfaceC0867m c();
    }

    LifecycleCameraRepository() {
    }

    private LifecycleCameraRepositoryObserver d(InterfaceC0867m interfaceC0867m) {
        synchronized (this.f7672a) {
            try {
                for (LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserver : this.f7674c.keySet()) {
                    if (interfaceC0867m.equals(lifecycleCameraRepositoryObserver.a())) {
                        return lifecycleCameraRepositoryObserver;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean f(InterfaceC0867m interfaceC0867m) {
        synchronized (this.f7672a) {
            try {
                LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserverD = d(interfaceC0867m);
                if (lifecycleCameraRepositoryObserverD == null) {
                    return false;
                }
                Iterator<a> it = this.f7674c.get(lifecycleCameraRepositoryObserverD).iterator();
                while (it.hasNext()) {
                    if (!((LifecycleCamera) h.g(this.f7673b.get(it.next()))).t().isEmpty()) {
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
        synchronized (this.f7672a) {
            try {
                InterfaceC0867m interfaceC0867mR = lifecycleCamera.r();
                a aVarA = a.a(interfaceC0867mR, CameraUseCaseAdapter.B((n0) lifecycleCamera.b(), (n0) lifecycleCamera.s()));
                LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserverD = d(interfaceC0867mR);
                Set<a> hashSet = lifecycleCameraRepositoryObserverD != null ? this.f7674c.get(lifecycleCameraRepositoryObserverD) : new HashSet<>();
                hashSet.add(aVarA);
                this.f7673b.put(aVarA, lifecycleCamera);
                if (lifecycleCameraRepositoryObserverD == null) {
                    LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserver = new LifecycleCameraRepositoryObserver(interfaceC0867mR, this);
                    this.f7674c.put(lifecycleCameraRepositoryObserver, hashSet);
                    interfaceC0867mR.getLifecycle().a(lifecycleCameraRepositoryObserver);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void j(InterfaceC0867m interfaceC0867m) {
        synchronized (this.f7672a) {
            try {
                LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserverD = d(interfaceC0867m);
                if (lifecycleCameraRepositoryObserverD == null) {
                    return;
                }
                Iterator<a> it = this.f7674c.get(lifecycleCameraRepositoryObserverD).iterator();
                while (it.hasNext()) {
                    ((LifecycleCamera) h.g(this.f7673b.get(it.next()))).v();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void n(InterfaceC0867m interfaceC0867m) {
        synchronized (this.f7672a) {
            try {
                Iterator<a> it = this.f7674c.get(d(interfaceC0867m)).iterator();
                while (it.hasNext()) {
                    LifecycleCamera lifecycleCamera = this.f7673b.get(it.next());
                    if (!((LifecycleCamera) h.g(lifecycleCamera)).t().isEmpty()) {
                        lifecycleCamera.y();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void a(LifecycleCamera lifecycleCamera, p0 p0Var, List<AbstractC1389j> list, Collection<o0> collection, p103v.a aVar) {
        synchronized (this.f7672a) {
            try {
                h.a(!collection.isEmpty());
                this.f7676e = aVar;
                InterfaceC0867m interfaceC0867mR = lifecycleCamera.r();
                LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserverD = d(interfaceC0867mR);
                if (lifecycleCameraRepositoryObserverD == null) {
                    return;
                }
                Set<a> set = this.f7674c.get(lifecycleCameraRepositoryObserverD);
                p103v.a aVar2 = this.f7676e;
                if (aVar2 == null || aVar2.b() != 2) {
                    Iterator<a> it = set.iterator();
                    while (it.hasNext()) {
                        LifecycleCamera lifecycleCamera2 = (LifecycleCamera) h.g(this.f7673b.get(it.next()));
                        if (!lifecycleCamera2.equals(lifecycleCamera) && !lifecycleCamera2.t().isEmpty()) {
                            throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner.");
                        }
                    }
                }
                try {
                    lifecycleCamera.o().b0(p0Var);
                    lifecycleCamera.o().Z(list);
                    lifecycleCamera.g(collection);
                    if (interfaceC0867mR.getLifecycle().getState().b(AbstractC0862h.b.STARTED)) {
                        h(interfaceC0867mR);
                    }
                } catch (CameraUseCaseAdapter.CameraException e5) {
                    throw new IllegalArgumentException(e5);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    LifecycleCamera b(InterfaceC0867m interfaceC0867m, CameraUseCaseAdapter cameraUseCaseAdapter) {
        synchronized (this.f7672a) {
            try {
                h.b(this.f7673b.get(a.a(interfaceC0867m, cameraUseCaseAdapter.D())) == null, "LifecycleCamera already exists for the given LifecycleOwner and set of cameras");
                LifecycleCamera lifecycleCamera = new LifecycleCamera(interfaceC0867m, cameraUseCaseAdapter);
                if (cameraUseCaseAdapter.J().isEmpty()) {
                    lifecycleCamera.v();
                }
                if (interfaceC0867m.getLifecycle().getState() == AbstractC0862h.b.DESTROYED) {
                    return lifecycleCamera;
                }
                g(lifecycleCamera);
                return lifecycleCamera;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    LifecycleCamera c(InterfaceC0867m interfaceC0867m, CameraUseCaseAdapter.a aVar) {
        LifecycleCamera lifecycleCamera;
        synchronized (this.f7672a) {
            lifecycleCamera = this.f7673b.get(a.a(interfaceC0867m, aVar));
        }
        return lifecycleCamera;
    }

    Collection<LifecycleCamera> e() {
        Collection<LifecycleCamera> collectionUnmodifiableCollection;
        synchronized (this.f7672a) {
            collectionUnmodifiableCollection = Collections.unmodifiableCollection(this.f7673b.values());
        }
        return collectionUnmodifiableCollection;
    }

    void h(InterfaceC0867m interfaceC0867m) {
        synchronized (this.f7672a) {
            try {
                if (f(interfaceC0867m)) {
                    if (this.f7675d.isEmpty()) {
                        this.f7675d.push(interfaceC0867m);
                    } else {
                        p103v.a aVar = this.f7676e;
                        if (aVar == null || aVar.b() != 2) {
                            InterfaceC0867m interfaceC0867mPeek = this.f7675d.peek();
                            if (!interfaceC0867m.equals(interfaceC0867mPeek)) {
                                j(interfaceC0867mPeek);
                                this.f7675d.remove(interfaceC0867m);
                                this.f7675d.push(interfaceC0867m);
                            }
                        }
                    }
                    n(interfaceC0867m);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void i(InterfaceC0867m interfaceC0867m) {
        synchronized (this.f7672a) {
            try {
                this.f7675d.remove(interfaceC0867m);
                j(interfaceC0867m);
                if (!this.f7675d.isEmpty()) {
                    n(this.f7675d.peek());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void k(Collection<o0> collection) {
        synchronized (this.f7672a) {
            try {
                Iterator<a> it = this.f7673b.keySet().iterator();
                while (it.hasNext()) {
                    LifecycleCamera lifecycleCamera = this.f7673b.get(it.next());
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
        synchronized (this.f7672a) {
            try {
                Iterator<a> it = this.f7673b.keySet().iterator();
                while (it.hasNext()) {
                    LifecycleCamera lifecycleCamera = this.f7673b.get(it.next());
                    lifecycleCamera.x();
                    i(lifecycleCamera.r());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void m(InterfaceC0867m interfaceC0867m) {
        synchronized (this.f7672a) {
            try {
                LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserverD = d(interfaceC0867m);
                if (lifecycleCameraRepositoryObserverD == null) {
                    return;
                }
                i(interfaceC0867m);
                Iterator<a> it = this.f7674c.get(lifecycleCameraRepositoryObserverD).iterator();
                while (it.hasNext()) {
                    this.f7673b.remove(it.next());
                }
                this.f7674c.remove(lifecycleCameraRepositoryObserverD);
                lifecycleCameraRepositoryObserverD.a().getLifecycle().c(lifecycleCameraRepositoryObserverD);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
