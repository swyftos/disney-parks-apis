package f6;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Looper;

/* JADX INFO: loaded from: classes13.dex */
public final class c {
    private final Context a;
    private final b b;
    private final h6.p c;
    private boolean d;

    /* JADX INFO: Access modifiers changed from: private */
    final class b extends BroadcastReceiver {
        private final InterfaceC0198c a;
        private final h6.p b;

        /* JADX INFO: Access modifiers changed from: private */
        public void b() {
            if (c.this.d) {
                this.a.onAudioBecomingNoisy();
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.b.post(new Runnable() { // from class: f6.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.b();
                    }
                });
            }
        }

        private b(h6.p pVar, InterfaceC0198c interfaceC0198c) {
            this.b = pVar;
            this.a = interfaceC0198c;
        }
    }

    /* JADX INFO: renamed from: f6.c$c, reason: collision with other inner class name */
    public interface InterfaceC0198c {
        void onAudioBecomingNoisy();
    }

    public c(Context context, Looper looper, Looper looper2, InterfaceC0198c interfaceC0198c, h6.g gVar) {
        this.a = context.getApplicationContext();
        this.c = gVar.createHandler(looper, null);
        this.b = new b(gVar.createHandler(looper2, null), interfaceC0198c);
    }

    @SuppressLint({"UnprotectedReceiver"})
    public void d(boolean z) {
        if (z == this.d) {
            return;
        }
        if (z) {
            this.c.post(new Runnable() { // from class: f6.a
                @Override // java.lang.Runnable
                public final void run() {
                    c cVar = this.a;
                    cVar.a.registerReceiver(cVar.b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
                }
            });
            this.d = true;
        } else {
            this.c.post(new Runnable() { // from class: f6.b
                @Override // java.lang.Runnable
                public final void run() {
                    c cVar = this.a;
                    cVar.a.unregisterReceiver(cVar.b);
                }
            });
            this.d = false;
        }
    }
}
