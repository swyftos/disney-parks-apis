package androidx.camera.lifecycle;

import android.annotation.SuppressLint;
import androidx.camera.core.CameraControl;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.p013lifecycle.AbstractC2335h;
import androidx.p013lifecycle.InterfaceC2339l;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p261u.InterfaceC5137i;
import p261u.InterfaceC5142n;
import p261u.o0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@SuppressLint({"UsesNonDefaultVisibleForTesting"})
public final class LifecycleCamera implements InterfaceC2339l, InterfaceC5137i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC2340m f17019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CameraUseCaseAdapter f17020c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f17018a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f17021d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f17022e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f17023f = false;

    LifecycleCamera(InterfaceC2340m interfaceC2340m, CameraUseCaseAdapter cameraUseCaseAdapter) {
        this.f17019b = interfaceC2340m;
        this.f17020c = cameraUseCaseAdapter;
        if (interfaceC2340m.getLifecycle().getState().b(AbstractC2335h.b.STARTED)) {
            cameraUseCaseAdapter.o();
        } else {
            cameraUseCaseAdapter.A();
        }
        interfaceC2340m.getLifecycle().a(this);
    }

    @Override // p261u.InterfaceC5137i
    public CameraControl a() {
        return this.f17020c.a();
    }

    @Override // p261u.InterfaceC5137i
    public InterfaceC5142n b() {
        return this.f17020c.b();
    }

    void g(Collection<o0> collection) throws CameraUseCaseAdapter.CameraException {
        synchronized (this.f17018a) {
            this.f17020c.h(collection);
        }
    }

    public CameraUseCaseAdapter o() {
        return this.f17020c;
    }

    @v(AbstractC2335h.a.ON_DESTROY)
    public void onDestroy(InterfaceC2340m interfaceC2340m) {
        synchronized (this.f17018a) {
            CameraUseCaseAdapter cameraUseCaseAdapter = this.f17020c;
            cameraUseCaseAdapter.X(cameraUseCaseAdapter.J());
        }
    }

    @v(AbstractC2335h.a.ON_PAUSE)
    public void onPause(InterfaceC2340m interfaceC2340m) {
        this.f17020c.f(false);
    }

    @v(AbstractC2335h.a.ON_RESUME)
    public void onResume(InterfaceC2340m interfaceC2340m) {
        this.f17020c.f(true);
    }

    @v(AbstractC2335h.a.ON_START)
    public void onStart(InterfaceC2340m interfaceC2340m) {
        synchronized (this.f17018a) {
            try {
                if (!this.f17022e && !this.f17023f) {
                    this.f17020c.o();
                    this.f17021d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @v(AbstractC2335h.a.ON_STOP)
    public void onStop(InterfaceC2340m interfaceC2340m) {
        synchronized (this.f17018a) {
            try {
                if (!this.f17022e && !this.f17023f) {
                    this.f17020c.A();
                    this.f17021d = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public InterfaceC2340m r() {
        InterfaceC2340m interfaceC2340m;
        synchronized (this.f17018a) {
            interfaceC2340m = this.f17019b;
        }
        return interfaceC2340m;
    }

    InterfaceC5142n s() {
        return this.f17020c.G();
    }

    public List<o0> t() {
        List<o0> listUnmodifiableList;
        synchronized (this.f17018a) {
            listUnmodifiableList = Collections.unmodifiableList(this.f17020c.J());
        }
        return listUnmodifiableList;
    }

    public boolean u(o0 o0Var) {
        boolean zContains;
        synchronized (this.f17018a) {
            zContains = this.f17020c.J().contains(o0Var);
        }
        return zContains;
    }

    public void v() {
        synchronized (this.f17018a) {
            try {
                if (this.f17022e) {
                    return;
                }
                onStop(this.f17019b);
                this.f17022e = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void w(Collection<o0> collection) {
        synchronized (this.f17018a) {
            ArrayList arrayList = new ArrayList(collection);
            arrayList.retainAll(this.f17020c.J());
            this.f17020c.X(arrayList);
        }
    }

    void x() {
        synchronized (this.f17018a) {
            CameraUseCaseAdapter cameraUseCaseAdapter = this.f17020c;
            cameraUseCaseAdapter.X(cameraUseCaseAdapter.J());
        }
    }

    public void y() {
        synchronized (this.f17018a) {
            try {
                if (this.f17022e) {
                    this.f17022e = false;
                    if (this.f17019b.getLifecycle().getState().b(AbstractC2335h.b.STARTED)) {
                        onStart(this.f17019b);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
