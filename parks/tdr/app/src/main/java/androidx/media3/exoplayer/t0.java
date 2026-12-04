package androidx.media3.exoplayer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.PowerManager;

/* JADX INFO: compiled from: WakeLockManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f11338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PowerManager.WakeLock f11339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11341d;

    public t0(Context context) {
        this.f11338a = context.getApplicationContext();
    }

    @SuppressLint({"WakelockTimeout"})
    private void c() {
        PowerManager.WakeLock wakeLock = this.f11339b;
        if (wakeLock == null) {
            return;
        }
        if (this.f11340c && this.f11341d) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    public void a(boolean z4) {
        if (z4 && this.f11339b == null) {
            PowerManager powerManager = (PowerManager) this.f11338a.getSystemService("power");
            if (powerManager == null) {
                N0.m.h("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                return;
            } else {
                PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                this.f11339b = wakeLockNewWakeLock;
                wakeLockNewWakeLock.setReferenceCounted(false);
            }
        }
        this.f11340c = z4;
        c();
    }

    public void b(boolean z4) {
        this.f11341d = z4;
        c();
    }
}
