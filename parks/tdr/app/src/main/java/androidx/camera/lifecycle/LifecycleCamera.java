package androidx.camera.lifecycle;

import android.annotation.SuppressLint;
import androidx.camera.core.CameraControl;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.p005lifecycle.AbstractC0862h;
import androidx.p005lifecycle.InterfaceC0866l;
import androidx.p005lifecycle.InterfaceC0867m;
import androidx.p005lifecycle.v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p098u.InterfaceC1388i;
import p098u.InterfaceC1393n;
import p098u.o0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@SuppressLint({"UsesNonDefaultVisibleForTesting"})
public final class LifecycleCamera implements InterfaceC0866l, InterfaceC1388i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0867m f7667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CameraUseCaseAdapter f7668c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f7666a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f7669d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f7670e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f7671f = false;

    LifecycleCamera(InterfaceC0867m interfaceC0867m, CameraUseCaseAdapter cameraUseCaseAdapter) {
        this.f7667b = interfaceC0867m;
        this.f7668c = cameraUseCaseAdapter;
        if (interfaceC0867m.getLifecycle().getState().b(AbstractC0862h.b.STARTED)) {
            cameraUseCaseAdapter.o();
        } else {
            cameraUseCaseAdapter.A();
        }
        interfaceC0867m.getLifecycle().a(this);
    }

    @Override // p098u.InterfaceC1388i
    public CameraControl a() {
        return this.f7668c.a();
    }

    @Override // p098u.InterfaceC1388i
    public InterfaceC1393n b() {
        return this.f7668c.b();
    }

    void g(Collection<o0> collection) throws CameraUseCaseAdapter.CameraException {
        synchronized (this.f7666a) {
            this.f7668c.h(collection);
        }
    }

    public CameraUseCaseAdapter o() {
        return this.f7668c;
    }

    @v(AbstractC0862h.a.ON_DESTROY)
    public void onDestroy(InterfaceC0867m interfaceC0867m) {
        synchronized (this.f7666a) {
            CameraUseCaseAdapter cameraUseCaseAdapter = this.f7668c;
            cameraUseCaseAdapter.X(cameraUseCaseAdapter.J());
        }
    }

    @v(AbstractC0862h.a.ON_PAUSE)
    public void onPause(InterfaceC0867m interfaceC0867m) {
        this.f7668c.f(false);
    }

    @v(AbstractC0862h.a.ON_RESUME)
    public void onResume(InterfaceC0867m interfaceC0867m) {
        this.f7668c.f(true);
    }

    @v(AbstractC0862h.a.ON_START)
    public void onStart(InterfaceC0867m interfaceC0867m) {
        synchronized (this.f7666a) {
            try {
                if (!this.f7670e && !this.f7671f) {
                    this.f7668c.o();
                    this.f7669d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @v(AbstractC0862h.a.ON_STOP)
    public void onStop(InterfaceC0867m interfaceC0867m) {
        synchronized (this.f7666a) {
            try {
                if (!this.f7670e && !this.f7671f) {
                    this.f7668c.A();
                    this.f7669d = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public InterfaceC0867m r() {
        InterfaceC0867m interfaceC0867m;
        synchronized (this.f7666a) {
            interfaceC0867m = this.f7667b;
        }
        return interfaceC0867m;
    }

    InterfaceC1393n s() {
        return this.f7668c.G();
    }

    public List<o0> t() {
        List<o0> listUnmodifiableList;
        synchronized (this.f7666a) {
            listUnmodifiableList = Collections.unmodifiableList(this.f7668c.J());
        }
        return listUnmodifiableList;
    }

    public boolean u(o0 o0Var) {
        boolean zContains;
        synchronized (this.f7666a) {
            zContains = this.f7668c.J().contains(o0Var);
        }
        return zContains;
    }

    public void v() {
        synchronized (this.f7666a) {
            try {
                if (this.f7670e) {
                    return;
                }
                onStop(this.f7667b);
                this.f7670e = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void w(Collection<o0> collection) {
        synchronized (this.f7666a) {
            ArrayList arrayList = new ArrayList(collection);
            arrayList.retainAll(this.f7668c.J());
            this.f7668c.X(arrayList);
        }
    }

    void x() {
        synchronized (this.f7666a) {
            CameraUseCaseAdapter cameraUseCaseAdapter = this.f7668c;
            cameraUseCaseAdapter.X(cameraUseCaseAdapter.J());
        }
    }

    public void y() {
        synchronized (this.f7666a) {
            try {
                if (this.f7670e) {
                    this.f7670e = false;
                    if (this.f7667b.getLifecycle().getState().b(AbstractC0862h.b.STARTED)) {
                        onStart(this.f7667b);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
