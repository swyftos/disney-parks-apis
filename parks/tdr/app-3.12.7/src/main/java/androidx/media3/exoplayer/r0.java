package androidx.media3.exoplayer;

import M0.C1466a;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: compiled from: StreamVolumeManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f20340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f20341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f20342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AudioManager f20343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f20344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f20345f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f20346g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f20347h;

    /* JADX INFO: compiled from: StreamVolumeManager.java */
    public interface b {
        void E(int i10, boolean z10);

        void a(int i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: StreamVolumeManager.java */
    final class c extends BroadcastReceiver {
        private c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Handler handler = r0.this.f20341b;
            final r0 r0Var = r0.this;
            handler.post(new Runnable() { // from class: androidx.media3.exoplayer.s0
                @Override // java.lang.Runnable
                public final void run() {
                    r0Var.i();
                }
            });
        }
    }

    public r0(Context context, Handler handler, b bVar) {
        Context applicationContext = context.getApplicationContext();
        this.f20340a = applicationContext;
        this.f20341b = handler;
        this.f20342c = bVar;
        AudioManager audioManager = (AudioManager) C1466a.i((AudioManager) applicationContext.getSystemService("audio"));
        this.f20343d = audioManager;
        this.f20345f = 3;
        this.f20346g = f(audioManager, 3);
        this.f20347h = e(audioManager, this.f20345f);
        c cVar = new c();
        try {
            applicationContext.registerReceiver(cVar, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.f20344e = cVar;
        } catch (RuntimeException e10) {
            M0.m.i("StreamVolumeManager", "Error registering stream volume receiver", e10);
        }
    }

    private static boolean e(AudioManager audioManager, int i10) {
        if (M0.G.f7399a >= 23) {
            return audioManager.isStreamMute(i10);
        }
        return f(audioManager, i10) == 0;
    }

    private static int f(AudioManager audioManager, int i10) {
        try {
            return audioManager.getStreamVolume(i10);
        } catch (RuntimeException e10) {
            M0.m.i("StreamVolumeManager", "Could not retrieve stream volume for stream type " + i10, e10);
            return audioManager.getStreamMaxVolume(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        int iF = f(this.f20343d, this.f20345f);
        boolean zE = e(this.f20343d, this.f20345f);
        if (this.f20346g == iF && this.f20347h == zE) {
            return;
        }
        this.f20346g = iF;
        this.f20347h = zE;
        this.f20342c.E(iF, zE);
    }

    public int c() {
        return this.f20343d.getStreamMaxVolume(this.f20345f);
    }

    public int d() {
        if (M0.G.f7399a >= 28) {
            return this.f20343d.getStreamMinVolume(this.f20345f);
        }
        return 0;
    }

    public void g() {
        c cVar = this.f20344e;
        if (cVar != null) {
            try {
                this.f20340a.unregisterReceiver(cVar);
            } catch (RuntimeException e10) {
                M0.m.i("StreamVolumeManager", "Error unregistering stream volume receiver", e10);
            }
            this.f20344e = null;
        }
    }

    public void h(int i10) {
        if (this.f20345f == i10) {
            return;
        }
        this.f20345f = i10;
        i();
        this.f20342c.a(i10);
    }
}
