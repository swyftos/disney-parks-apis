package androidx.media3.exoplayer;

import N0.C0574a;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: compiled from: StreamVolumeManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f10989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f10990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AudioManager f10991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f10992e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f10993f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f10994g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f10995h;

    /* JADX INFO: compiled from: StreamVolumeManager.java */
    public interface b {
        void E(int i5, boolean z4);

        void a(int i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: StreamVolumeManager.java */
    final class c extends BroadcastReceiver {
        private c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Handler handler = r0.this.f10989b;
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
        this.f10988a = applicationContext;
        this.f10989b = handler;
        this.f10990c = bVar;
        AudioManager audioManager = (AudioManager) C0574a.i((AudioManager) applicationContext.getSystemService("audio"));
        this.f10991d = audioManager;
        this.f10993f = 3;
        this.f10994g = f(audioManager, 3);
        this.f10995h = e(audioManager, this.f10993f);
        c cVar = new c();
        try {
            applicationContext.registerReceiver(cVar, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.f10992e = cVar;
        } catch (RuntimeException e5) {
            N0.m.i("StreamVolumeManager", "Error registering stream volume receiver", e5);
        }
    }

    private static boolean e(AudioManager audioManager, int i5) {
        if (N0.G.f3052a >= 23) {
            return audioManager.isStreamMute(i5);
        }
        return f(audioManager, i5) == 0;
    }

    private static int f(AudioManager audioManager, int i5) {
        try {
            return audioManager.getStreamVolume(i5);
        } catch (RuntimeException e5) {
            N0.m.i("StreamVolumeManager", "Could not retrieve stream volume for stream type " + i5, e5);
            return audioManager.getStreamMaxVolume(i5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        int iF = f(this.f10991d, this.f10993f);
        boolean zE = e(this.f10991d, this.f10993f);
        if (this.f10994g == iF && this.f10995h == zE) {
            return;
        }
        this.f10994g = iF;
        this.f10995h = zE;
        this.f10990c.E(iF, zE);
    }

    public int c() {
        return this.f10991d.getStreamMaxVolume(this.f10993f);
    }

    public int d() {
        if (N0.G.f3052a >= 28) {
            return this.f10991d.getStreamMinVolume(this.f10993f);
        }
        return 0;
    }

    public void g() {
        c cVar = this.f10992e;
        if (cVar != null) {
            try {
                this.f10988a.unregisterReceiver(cVar);
            } catch (RuntimeException e5) {
                N0.m.i("StreamVolumeManager", "Error unregistering stream volume receiver", e5);
            }
            this.f10992e = null;
        }
    }

    public void h(int i5) {
        if (this.f10993f == i5) {
            return;
        }
        this.f10993f = i5;
        i();
        this.f10990c.a(i5);
    }
}
