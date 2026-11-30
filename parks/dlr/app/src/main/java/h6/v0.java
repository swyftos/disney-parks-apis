package h6;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.os.PowerManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class v0 {
    private final a a;
    private final p b;
    private final p c;
    private boolean d;
    private boolean e;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {
        private final Context a;
        private PowerManager.WakeLock b;

        public a(Context context) {
            this.a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(final AtomicBoolean atomicBoolean) {
            if (atomicBoolean.get()) {
                new Thread(new Runnable() { // from class: h6.u0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.e(atomicBoolean);
                    }
                }, "ExoPlayer:WakeLockManager").start();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void e(AtomicBoolean atomicBoolean) {
            PowerManager.WakeLock wakeLock;
            if (atomicBoolean.get() && (wakeLock = this.b) != null) {
                wakeLock.release();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SuppressLint({"WakelockTimeout"})
        public synchronized void f(boolean z, boolean z2) {
            if (z) {
                if (this.b == null) {
                    if (this.a.checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                        t.h("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                        return;
                    }
                    PowerManager powerManager = (PowerManager) this.a.getSystemService("power");
                    if (powerManager == null) {
                        t.h("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                        return;
                    } else {
                        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                        this.b = wakeLockNewWakeLock;
                        wakeLockNewWakeLock.setReferenceCounted(false);
                    }
                }
            }
            if (this.b == null) {
                return;
            }
            if (v0.h(z, z2)) {
                this.b.acquire();
            } else {
                this.b.release();
            }
        }
    }

    public v0(Context context, Looper looper, g gVar) {
        this.a = new a(context.getApplicationContext());
        this.b = gVar.createHandler(looper, null);
        this.c = gVar.createHandler(Looper.getMainLooper(), null);
    }

    public static /* synthetic */ void a(v0 v0Var, AtomicBoolean atomicBoolean, boolean z, boolean z2) {
        v0Var.getClass();
        atomicBoolean.set(false);
        v0Var.a.f(z, z2);
    }

    private void e(final boolean z, final boolean z2) {
        if (h(z, z2)) {
            this.b.post(new Runnable() { // from class: h6.r0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a.f(z, z2);
                }
            });
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        this.c.postDelayed(new Runnable() { // from class: h6.s0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a.d(atomicBoolean);
            }
        }, 1000L);
        this.b.post(new Runnable() { // from class: h6.t0
            @Override // java.lang.Runnable
            public final void run() {
                v0.a(this.a, atomicBoolean, z, z2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean h(boolean z, boolean z2) {
        return z && z2;
    }

    public void f(boolean z) {
        if (this.d == z) {
            return;
        }
        this.d = z;
        e(z, this.e);
    }

    public void g(boolean z) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        if (this.d) {
            e(true, z);
        }
    }
}
