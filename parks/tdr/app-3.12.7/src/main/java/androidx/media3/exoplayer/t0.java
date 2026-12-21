package androidx.media3.exoplayer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.PowerManager;

/* JADX INFO: compiled from: WakeLockManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f20690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PowerManager.WakeLock f20691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f20692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f20693d;

    public t0(Context context) {
        this.f20690a = context.getApplicationContext();
    }

    @SuppressLint({"WakelockTimeout"})
    private void c() {
        PowerManager.WakeLock wakeLock = this.f20691b;
        if (wakeLock == null) {
            return;
        }
        if (this.f20692c && this.f20693d) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    public void a(boolean z10) {
        if (z10 && this.f20691b == null) {
            PowerManager powerManager = (PowerManager) this.f20690a.getSystemService("power");
            if (powerManager == null) {
                M0.m.h("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                return;
            } else {
                PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                this.f20691b = wakeLockNewWakeLock;
                wakeLockNewWakeLock.setReferenceCounted(false);
            }
        }
        this.f20692c = z10;
        c();
    }

    public void b(boolean z10) {
        this.f20693d = z10;
        c();
    }
}
