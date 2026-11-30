package h6;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class a1 {
    private final a a;
    private final p b;
    private final p c;
    private boolean d;
    private boolean e;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {
        private final Context a;
        private WifiManager.WifiLock b;

        public a(Context context) {
            this.a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c(final AtomicBoolean atomicBoolean) {
            if (atomicBoolean.get()) {
                new Thread(new Runnable() { // from class: h6.z0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.d(atomicBoolean);
                    }
                }, "ExoPlayer:WifiLockManager").start();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void d(AtomicBoolean atomicBoolean) {
            WifiManager.WifiLock wifiLock;
            if (atomicBoolean.get() && (wifiLock = this.b) != null) {
                wifiLock.release();
            }
        }

        public void e(boolean z, boolean z2) {
            if (z && this.b == null) {
                if (this.a.checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    t.h("WifiLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                WifiManager wifiManager = (WifiManager) this.a.getApplicationContext().getSystemService("wifi");
                if (wifiManager == null) {
                    t.h("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                    return;
                } else {
                    WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                    this.b = wifiLockCreateWifiLock;
                    wifiLockCreateWifiLock.setReferenceCounted(false);
                }
            }
            if (this.b == null) {
                return;
            }
            if (a1.h(z, z2)) {
                this.b.acquire();
            } else {
                this.b.release();
            }
        }
    }

    public a1(Context context, Looper looper, g gVar) {
        this.a = new a(context.getApplicationContext());
        this.b = gVar.createHandler(looper, null);
        this.c = gVar.createHandler(Looper.getMainLooper(), null);
    }

    public static /* synthetic */ void a(a1 a1Var, AtomicBoolean atomicBoolean, boolean z, boolean z2) {
        a1Var.getClass();
        atomicBoolean.set(false);
        a1Var.a.e(z, z2);
    }

    private void e(final boolean z, final boolean z2) {
        if (h(z, z2)) {
            this.b.post(new Runnable() { // from class: h6.w0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a.e(z, z2);
                }
            });
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        this.c.postDelayed(new Runnable() { // from class: h6.x0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a.c(atomicBoolean);
            }
        }, 1000L);
        this.b.post(new Runnable() { // from class: h6.y0
            @Override // java.lang.Runnable
            public final void run() {
                a1.a(this.a, atomicBoolean, z, z2);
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
