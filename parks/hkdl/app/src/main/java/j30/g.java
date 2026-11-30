package j30;

import android.content.Context;
import android.os.Handler;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Instrumented
public class g {
    private static final String TAG = "g";
    private h cameraManager;
    private k cameraThread;
    private m displayConfiguration;
    private Handler mainHandler;
    private Handler readyHandler;
    private j surface;
    private boolean open = false;
    private boolean cameraClosed = true;
    private i cameraSettings = new i();
    private Runnable opener = new a();
    private Runnable configure = new b();
    private Runnable previewStarter = new c();
    private Runnable closer = new d();

    @Instrumented
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                LogInstrumentation.d(g.TAG, "Opening camera");
                g.this.cameraManager.l();
            } catch (Exception e) {
                g.this.t(e);
                LogInstrumentation.e(g.TAG, "Failed to open camera", e);
            }
        }
    }

    @Instrumented
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                LogInstrumentation.d(g.TAG, "Configuring camera");
                g.this.cameraManager.e();
                if (g.this.readyHandler != null) {
                    g.this.readyHandler.obtainMessage(pm.f.zxing_prewiew_size_ready, g.this.o()).sendToTarget();
                }
            } catch (Exception e) {
                g.this.t(e);
                LogInstrumentation.e(g.TAG, "Failed to configure camera", e);
            }
        }
    }

    @Instrumented
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                LogInstrumentation.d(g.TAG, "Starting preview");
                g.this.cameraManager.s(g.this.surface);
                g.this.cameraManager.u();
            } catch (Exception e) {
                g.this.t(e);
                LogInstrumentation.e(g.TAG, "Failed to start preview", e);
            }
        }
    }

    @Instrumented
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                LogInstrumentation.d(g.TAG, "Closing camera");
                g.this.cameraManager.v();
                g.this.cameraManager.d();
            } catch (Exception e) {
                LogInstrumentation.e(g.TAG, "Failed to close camera", e);
            }
            g.this.cameraClosed = true;
            g.this.readyHandler.sendEmptyMessage(pm.f.zxing_camera_closed);
            g.this.cameraThread.b();
        }
    }

    public g(Context context) {
        i30.m.a();
        this.cameraThread = k.d();
        h hVar = new h(context);
        this.cameraManager = hVar;
        hVar.o(this.cameraSettings);
        this.mainHandler = new Handler();
    }

    private void C() {
        if (!this.open) {
            throw new IllegalStateException("CameraInstance is not open");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public i30.k o() {
        return this.cameraManager.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(p pVar) {
        this.cameraManager.m(pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(final p pVar) {
        if (this.open) {
            this.cameraThread.c(new Runnable() { // from class: j30.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.q(pVar);
                }
            });
        } else {
            LogInstrumentation.d(TAG, "Camera is closed, not requesting preview");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(boolean z) {
        this.cameraManager.t(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(Exception exc) {
        Handler handler = this.readyHandler;
        if (handler != null) {
            handler.obtainMessage(pm.f.zxing_camera_error, exc).sendToTarget();
        }
    }

    public void A(final boolean z) {
        i30.m.a();
        if (this.open) {
            this.cameraThread.c(new Runnable() { // from class: j30.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.s(z);
                }
            });
        }
    }

    public void B() {
        i30.m.a();
        C();
        this.cameraThread.c(this.previewStarter);
    }

    public void l() {
        i30.m.a();
        if (this.open) {
            this.cameraThread.c(this.closer);
        } else {
            this.cameraClosed = true;
        }
        this.open = false;
    }

    public void m() {
        i30.m.a();
        C();
        this.cameraThread.c(this.configure);
    }

    public m n() {
        return this.displayConfiguration;
    }

    public boolean p() {
        return this.cameraClosed;
    }

    public void u() {
        i30.m.a();
        this.open = true;
        this.cameraClosed = false;
        this.cameraThread.e(this.opener);
    }

    public void v(final p pVar) {
        this.mainHandler.post(new Runnable() { // from class: j30.e
            @Override // java.lang.Runnable
            public final void run() {
                this.a.r(pVar);
            }
        });
    }

    public void w(i iVar) {
        if (this.open) {
            return;
        }
        this.cameraSettings = iVar;
        this.cameraManager.o(iVar);
    }

    public void x(m mVar) {
        this.displayConfiguration = mVar;
        this.cameraManager.q(mVar);
    }

    public void y(Handler handler) {
        this.readyHandler = handler;
    }

    public void z(j jVar) {
        this.surface = jVar;
    }
}
