package androidx.media3.exoplayer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* JADX INFO: renamed from: androidx.media3.exoplayer.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AudioBecomingNoisyManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C0869a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RunnableC0114a f10267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f10268c;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AudioBecomingNoisyManager.java */
    private final class RunnableC0114a extends BroadcastReceiver implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f10269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Handler f10270b;

        public RunnableC0114a(Handler handler, b bVar) {
            this.f10270b = handler;
            this.f10269a = bVar;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f10270b.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C0869a.this.f10268c) {
                this.f10269a.s();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.a$b */
    /* JADX INFO: compiled from: AudioBecomingNoisyManager.java */
    public interface b {
        void s();
    }

    public C0869a(Context context, Handler handler, b bVar) {
        this.f10266a = context.getApplicationContext();
        this.f10267b = new RunnableC0114a(handler, bVar);
    }

    public void b(boolean z4) {
        if (z4 && !this.f10268c) {
            this.f10266a.registerReceiver(this.f10267b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.f10268c = true;
        } else {
            if (z4 || !this.f10268c) {
                return;
            }
            this.f10266a.unregisterReceiver(this.f10267b);
            this.f10268c = false;
        }
    }
}
