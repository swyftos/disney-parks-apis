package z5;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.os.PowerManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f24945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f24946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r f24947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f24948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f24949e;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f24950a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private PowerManager.WakeLock f24951b;

        public a(Context context) {
            this.f24950a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(final AtomicBoolean atomicBoolean) {
            if (atomicBoolean.get()) {
                new Thread(new Runnable() { // from class: z5.x0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f24943a.e(atomicBoolean);
                    }
                }, "ExoPlayer:WakeLockManager").start();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void e(AtomicBoolean atomicBoolean) {
            PowerManager.WakeLock wakeLock;
            if (atomicBoolean.get() && (wakeLock = this.f24951b) != null) {
                wakeLock.release();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SuppressLint({"WakelockTimeout"})
        public synchronized void f(boolean z6, boolean z7) {
            if (z6) {
                if (this.f24951b == null) {
                    if (this.f24950a.checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                        v.h("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                        return;
                    }
                    PowerManager powerManager = (PowerManager) this.f24950a.getSystemService("power");
                    if (powerManager == null) {
                        v.h("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                        return;
                    } else {
                        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                        this.f24951b = wakeLockNewWakeLock;
                        wakeLockNewWakeLock.setReferenceCounted(false);
                    }
                }
            }
            if (this.f24951b == null) {
                return;
            }
            if (y0.h(z6, z7)) {
                this.f24951b.acquire();
            } else {
                this.f24951b.release();
            }
        }
    }

    public y0(Context context, Looper looper, i iVar) {
        this.f24945a = new a(context.getApplicationContext());
        this.f24946b = iVar.c(looper, null);
        this.f24947c = iVar.c(Looper.getMainLooper(), null);
    }

    public static /* synthetic */ void a(y0 y0Var, AtomicBoolean atomicBoolean, boolean z6, boolean z7) {
        y0Var.getClass();
        atomicBoolean.set(false);
        y0Var.f24945a.f(z6, z7);
    }

    private void e(final boolean z6, final boolean z7) {
        if (h(z6, z7)) {
            this.f24946b.j(new Runnable() { // from class: z5.u0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f24922a.f24945a.f(z6, z7);
                }
            });
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        this.f24947c.k(new Runnable() { // from class: z5.v0
            @Override // java.lang.Runnable
            public final void run() {
                this.f24930a.f24945a.d(atomicBoolean);
            }
        }, 1000L);
        this.f24946b.j(new Runnable() { // from class: z5.w0
            @Override // java.lang.Runnable
            public final void run() {
                y0.a(this.f24934a, atomicBoolean, z6, z7);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean h(boolean z6, boolean z7) {
        return z6 && z7;
    }

    public void f(boolean z6) {
        if (this.f24948d == z6) {
            return;
        }
        this.f24948d = z6;
        e(z6, this.f24949e);
    }

    public void g(boolean z6) {
        if (this.f24949e == z6) {
            return;
        }
        this.f24949e = z6;
        if (this.f24948d) {
            e(true, z6);
        }
    }
}
