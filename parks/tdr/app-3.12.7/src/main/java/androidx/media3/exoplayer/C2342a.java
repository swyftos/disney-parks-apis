package androidx.media3.exoplayer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* JADX INFO: renamed from: androidx.media3.exoplayer.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AudioBecomingNoisyManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C2342a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f19618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RunnableC0230a f19619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f19620c;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AudioBecomingNoisyManager.java */
    private final class RunnableC0230a extends BroadcastReceiver implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f19621a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Handler f19622b;

        public RunnableC0230a(Handler handler, b bVar) {
            this.f19622b = handler;
            this.f19621a = bVar;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f19622b.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C2342a.this.f19620c) {
                this.f19621a.A();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.a$b */
    /* JADX INFO: compiled from: AudioBecomingNoisyManager.java */
    public interface b {
        void A();
    }

    public C2342a(Context context, Handler handler, b bVar) {
        this.f19618a = context.getApplicationContext();
        this.f19619b = new RunnableC0230a(handler, bVar);
    }

    public void b(boolean z10) {
        if (z10 && !this.f19620c) {
            this.f19618a.registerReceiver(this.f19619b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.f19620c = true;
        } else {
            if (z10 || !this.f19620c) {
                return;
            }
            this.f19618a.unregisterReceiver(this.f19619b);
            this.f19620c = false;
        }
    }
}
