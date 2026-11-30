package androidx.media3.common.audio;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Looper;
import z5.r;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f8767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f8768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r f8769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f8770d;

    /* JADX INFO: Access modifiers changed from: private */
    final class b extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC0124c f8771a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final r f8772b;

        /* JADX INFO: Access modifiers changed from: private */
        public void b() {
            if (c.this.f8770d) {
                this.f8771a.m();
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f8772b.j(new Runnable() { // from class: androidx.media3.common.audio.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f8774a.b();
                    }
                });
            }
        }

        private b(r rVar, InterfaceC0124c interfaceC0124c) {
            this.f8772b = rVar;
            this.f8771a = interfaceC0124c;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.common.audio.c$c, reason: collision with other inner class name */
    public interface InterfaceC0124c {
        void m();
    }

    public c(Context context, Looper looper, Looper looper2, InterfaceC0124c interfaceC0124c, z5.i iVar) {
        this.f8767a = context.getApplicationContext();
        this.f8769c = iVar.c(looper, null);
        this.f8768b = new b(iVar.c(looper2, null), interfaceC0124c);
    }

    @SuppressLint({"UnprotectedReceiver"})
    public void d(boolean z6) {
        if (z6 == this.f8770d) {
            return;
        }
        if (z6) {
            this.f8769c.j(new Runnable() { // from class: androidx.media3.common.audio.a
                @Override // java.lang.Runnable
                public final void run() {
                    c cVar = this.f8765a;
                    cVar.f8767a.registerReceiver(cVar.f8768b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
                }
            });
            this.f8770d = true;
        } else {
            this.f8769c.j(new Runnable() { // from class: androidx.media3.common.audio.b
                @Override // java.lang.Runnable
                public final void run() {
                    c cVar = this.f8766a;
                    cVar.f8767a.unregisterReceiver(cVar.f8768b);
                }
            });
            this.f8770d = false;
        }
    }
}
