package n6;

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

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class c {
    private final Context a;
    private final e b;
    private final Handler c;
    private final b d;
    private final BroadcastReceiver e;
    private final C0267c f;
    private n6.b g;
    private AudioDeviceInfo h;
    private e6.c i;
    private boolean j;

    private final class b extends AudioDeviceCallback {
        private b() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            c cVar = c.this;
            cVar.f(n6.b.g(cVar.a, c.this.i, c.this.h));
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (h6.q0.r(audioDeviceInfoArr, c.this.h)) {
                c.this.h = null;
            }
            c cVar = c.this;
            cVar.f(n6.b.g(cVar.a, c.this.i, c.this.h));
        }
    }

    /* JADX INFO: renamed from: n6.c$c, reason: collision with other inner class name */
    private final class C0267c extends ContentObserver {
        private final ContentResolver a;
        private final Uri b;

        public C0267c(Handler handler, ContentResolver contentResolver, Uri uri) {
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
            cVar.f(n6.b.g(cVar.a, c.this.i, c.this.h));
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
            cVar.f(n6.b.f(context, intent, cVar.i, c.this.h));
        }
    }

    public interface e {
        void a(n6.b bVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(Context context, e eVar, e6.c cVar, AudioDeviceInfo audioDeviceInfo) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = (e) com.google.common.base.s.s(eVar);
        this.i = cVar;
        this.h = audioDeviceInfo;
        Handler handlerB = h6.q0.B();
        this.c = handlerB;
        this.d = new b();
        this.e = new d();
        Uri uriJ = n6.b.j();
        this.f = uriJ != null ? new C0267c(handlerB, applicationContext.getContentResolver(), uriJ) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(n6.b bVar) {
        if (!this.j || bVar.equals(this.g)) {
            return;
        }
        this.g = bVar;
        this.b.a(bVar);
    }

    public void g(n6.b bVar) {
        f(bVar);
    }

    public n6.b h() {
        if (this.j) {
            return (n6.b) com.google.common.base.s.s(this.g);
        }
        this.j = true;
        C0267c c0267c = this.f;
        if (c0267c != null) {
            c0267c.a();
        }
        f6.j.c(this.a).registerAudioDeviceCallback(this.d, this.c);
        n6.b bVarF = n6.b.f(this.a, this.a.registerReceiver(this.e, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, this.c), this.i, this.h);
        this.g = bVarF;
        return bVarF;
    }

    public void i(e6.c cVar) {
        if (Objects.equals(cVar, this.i)) {
            return;
        }
        this.i = cVar;
        f(n6.b.g(this.a, cVar, this.h));
    }

    public void j(AudioDeviceInfo audioDeviceInfo) {
        if (Objects.equals(audioDeviceInfo, this.h)) {
            return;
        }
        this.h = audioDeviceInfo;
        f(n6.b.g(this.a, this.i, audioDeviceInfo));
    }

    public void k() {
        if (this.j) {
            this.g = null;
            f6.j.c(this.a).unregisterAudioDeviceCallback(this.d);
            this.a.unregisterReceiver(this.e);
            C0267c c0267c = this.f;
            if (c0267c != null) {
                c0267c.b();
            }
            this.j = false;
        }
    }
}
