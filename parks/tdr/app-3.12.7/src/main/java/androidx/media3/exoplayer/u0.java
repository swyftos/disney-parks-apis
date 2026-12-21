package androidx.media3.exoplayer;

import android.content.Context;
import android.net.wifi.WifiManager;

/* JADX INFO: compiled from: WifiLockManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f20695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WifiManager.WifiLock f20696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f20697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f20698d;

    public u0(Context context) {
        this.f20695a = context.getApplicationContext();
    }

    private void c() {
        WifiManager.WifiLock wifiLock = this.f20696b;
        if (wifiLock == null) {
            return;
        }
        if (this.f20697c && this.f20698d) {
            wifiLock.acquire();
        } else {
            wifiLock.release();
        }
    }

    public void a(boolean z10) {
        if (z10 && this.f20696b == null) {
            WifiManager wifiManager = (WifiManager) this.f20695a.getApplicationContext().getSystemService("wifi");
            if (wifiManager == null) {
                M0.m.h("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            } else {
                WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                this.f20696b = wifiLockCreateWifiLock;
                wifiLockCreateWifiLock.setReferenceCounted(false);
            }
        }
        this.f20697c = z10;
        c();
    }

    public void b(boolean z10) {
        this.f20698d = z10;
        c();
    }
}
