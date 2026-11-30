package z5;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f24753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f24754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r f24755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f24756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f24757e;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f24758a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private WifiManager.WifiLock f24759b;

        public a(Context context) {
            this.f24758a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c(final AtomicBoolean atomicBoolean) {
            if (atomicBoolean.get()) {
                new Thread(new Runnable() { // from class: z5.c1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f24745a.d(atomicBoolean);
                    }
                }, "ExoPlayer:WifiLockManager").start();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void d(AtomicBoolean atomicBoolean) {
            WifiManager.WifiLock wifiLock;
            if (atomicBoolean.get() && (wifiLock = this.f24759b) != null) {
                wifiLock.release();
            }
        }

        public void e(boolean z6, boolean z7) {
            if (z6 && this.f24759b == null) {
                if (this.f24758a.checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    v.h("WifiLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                WifiManager wifiManager = (WifiManager) this.f24758a.getApplicationContext().getSystemService("wifi");
                if (wifiManager == null) {
                    v.h("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                    return;
                } else {
                    WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                    this.f24759b = wifiLockCreateWifiLock;
                    wifiLockCreateWifiLock.setReferenceCounted(false);
                }
            }
            if (this.f24759b == null) {
                return;
            }
            if (d1.h(z6, z7)) {
                this.f24759b.acquire();
            } else {
                this.f24759b.release();
            }
        }
    }

    public d1(Context context, Looper looper, i iVar) {
        this.f24753a = new a(context.getApplicationContext());
        this.f24754b = iVar.c(looper, null);
        this.f24755c = iVar.c(Looper.getMainLooper(), null);
    }

    public static /* synthetic */ void a(d1 d1Var, AtomicBoolean atomicBoolean, boolean z6, boolean z7) {
        d1Var.getClass();
        atomicBoolean.set(false);
        d1Var.f24753a.e(z6, z7);
    }

    private void e(final boolean z6, final boolean z7) {
        if (h(z6, z7)) {
            this.f24754b.j(new Runnable() { // from class: z5.z0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f24954a.f24753a.e(z6, z7);
                }
            });
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        this.f24755c.k(new Runnable() { // from class: z5.a1
            @Override // java.lang.Runnable
            public final void run() {
                this.f24731a.f24753a.c(atomicBoolean);
            }
        }, 1000L);
        this.f24754b.j(new Runnable() { // from class: z5.b1
            @Override // java.lang.Runnable
            public final void run() {
                d1.a(this.f24738a, atomicBoolean, z6, z7);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean h(boolean z6, boolean z7) {
        return z6 && z7;
    }

    public void f(boolean z6) {
        if (this.f24756d == z6) {
            return;
        }
        this.f24756d = z6;
        e(z6, this.f24757e);
    }

    public void g(boolean z6) {
        if (this.f24757e == z6) {
            return;
        }
        this.f24757e = z6;
        if (this.f24756d) {
            e(true, z6);
        }
    }
}
