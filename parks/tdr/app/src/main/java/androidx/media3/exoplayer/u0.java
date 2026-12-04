package androidx.media3.exoplayer;

import android.content.Context;
import android.net.wifi.WifiManager;

/* JADX INFO: compiled from: WifiLockManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f11343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WifiManager.WifiLock f11344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11346d;

    public u0(Context context) {
        this.f11343a = context.getApplicationContext();
    }

    private void c() {
        WifiManager.WifiLock wifiLock = this.f11344b;
        if (wifiLock == null) {
            return;
        }
        if (this.f11345c && this.f11346d) {
            wifiLock.acquire();
        } else {
            wifiLock.release();
        }
    }

    public void a(boolean z4) {
        if (z4 && this.f11344b == null) {
            WifiManager wifiManager = (WifiManager) this.f11343a.getApplicationContext().getSystemService("wifi");
            if (wifiManager == null) {
                N0.m.h("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            } else {
                WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                this.f11344b = wifiLockCreateWifiLock;
                wifiLockCreateWifiLock.setReferenceCounted(false);
            }
        }
        this.f11345c = z4;
        c();
    }

    public void b(boolean z4) {
        this.f11346d = z4;
        c();
    }
}
