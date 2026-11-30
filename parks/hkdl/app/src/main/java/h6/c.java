package h6;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Handler;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c {
    private final Context a;
    private final e b;
    private final Handler c;
    private final b d;
    private final BroadcastReceiver e;
    private final C0182c f;
    private h6.b g;
    private AudioDeviceInfo h;
    private x5.c i;
    private boolean j;

    private final class b extends AudioDeviceCallback {
        private b() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            c cVar = c.this;
            cVar.f(h6.b.i(cVar.a, c.this.i, c.this.h));
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (z5.t0.r(audioDeviceInfoArr, c.this.h)) {
                c.this.h = null;
            }
            c cVar = c.this;
            cVar.f(h6.b.i(cVar.a, c.this.i, c.this.h));
        }
    }

    /* JADX INFO: renamed from: h6.c$c, reason: collision with other inner class name */
    private final class C0182c extends ContentObserver {
        private final ContentResolver a;
        private final Uri b;

        public C0182c(Handler handler, ContentResolver contentResolver, Uri uri) {
            super(handler);
            this.a = contentResolver;
            this.b = uri;
        }

        public void a() {
            this.a.registerContentObserver(this.b, false, this);
        }

        public void b() {
            this.a.unregisterContentObserver(this);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            c cVar = c.this;
            cVar.f(h6.b.i(cVar.a, c.this.i, c.this.h));
        }
    }

    private final class d extends BroadcastReceiver {
        private d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            c cVar = c.this;
            cVar.f(h6.b.h(context, intent, cVar.i, c.this.h));
        }
    }

    public interface e {
        void a(h6.b bVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(Context context, e eVar, x5.c cVar, AudioDeviceInfo audioDeviceInfo) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = (e) com.google.common.base.p.s(eVar);
        this.i = cVar;
        this.h = audioDeviceInfo;
        Handler handlerB = z5.t0.B();
        this.c = handlerB;
        this.d = new b();
        this.e = new d();
        Uri uriL = h6.b.l();
        this.f = uriL != null ? new C0182c(handlerB, applicationContext.getContentResolver(), uriL) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(h6.b bVar) {
        if (!this.j || bVar.equals(this.g)) {
            return;
        }
        this.g = bVar;
        this.b.a(bVar);
    }

    public void g(h6.b bVar) {
        f(bVar);
    }

    public h6.b h() {
        if (this.j) {
            return (h6.b) com.google.common.base.p.s(this.g);
        }
        this.j = true;
        C0182c c0182c = this.f;
        if (c0182c != null) {
            c0182c.a();
        }
        androidx.media3.common.audio.j.c(this.a).registerAudioDeviceCallback(this.d, this.c);
        h6.b bVarH = h6.b.h(this.a, this.a.registerReceiver(this.e, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, this.c), this.i, this.h);
        this.g = bVarH;
        return bVarH;
    }

    public void i(x5.c cVar) {
        if (Objects.equals(cVar, this.i)) {
            return;
        }
        this.i = cVar;
        f(h6.b.i(this.a, cVar, this.h));
    }

    public void j(AudioDeviceInfo audioDeviceInfo) {
        if (Objects.equals(audioDeviceInfo, this.h)) {
            return;
        }
        this.h = audioDeviceInfo;
        f(h6.b.i(this.a, this.i, audioDeviceInfo));
    }

    public void k() {
        if (this.j) {
            this.g = null;
            androidx.media3.common.audio.j.c(this.a).unregisterAudioDeviceCallback(this.d);
            this.a.unregisterReceiver(this.e);
            C0182c c0182c = this.f;
            if (c0182c != null) {
                c0182c.b();
            }
            this.j = false;
        }
    }
}
