package androidx.media3.exoplayer.audio;

import J0.C0884c;
import M0.C1466a;
import M0.G;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Handler;

/* JADX INFO: compiled from: AudioCapabilitiesReceiver.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f19761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f19762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f19763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f19764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BroadcastReceiver f19765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d f19766f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private androidx.media3.exoplayer.audio.a f19767g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private androidx.media3.exoplayer.audio.c f19768h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private C0884c f19769i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f19770j;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.audio.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AudioCapabilitiesReceiver.java */
    private static final class C0232b {
        public static void a(Context context, AudioDeviceCallback audioDeviceCallback, Handler handler) {
            ((AudioManager) C1466a.e((AudioManager) context.getSystemService("audio"))).registerAudioDeviceCallback(audioDeviceCallback, handler);
        }

        public static void b(Context context, AudioDeviceCallback audioDeviceCallback) {
            ((AudioManager) C1466a.e((AudioManager) context.getSystemService("audio"))).unregisterAudioDeviceCallback(audioDeviceCallback);
        }
    }

    /* JADX INFO: compiled from: AudioCapabilitiesReceiver.java */
    private final class c extends AudioDeviceCallback {
        private c() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            b bVar = b.this;
            bVar.f(androidx.media3.exoplayer.audio.a.f(bVar.f19761a, b.this.f19769i, b.this.f19768h));
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (G.r(audioDeviceInfoArr, b.this.f19768h)) {
                b.this.f19768h = null;
            }
            b bVar = b.this;
            bVar.f(androidx.media3.exoplayer.audio.a.f(bVar.f19761a, b.this.f19769i, b.this.f19768h));
        }
    }

    /* JADX INFO: compiled from: AudioCapabilitiesReceiver.java */
    private final class d extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f19772a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f19773b;

        public d(Handler handler, ContentResolver contentResolver, Uri uri) {
            super(handler);
            this.f19772a = contentResolver;
            this.f19773b = uri;
        }

        public void a() {
            this.f19772a.registerContentObserver(this.f19773b, false, this);
        }

        public void b() {
            this.f19772a.unregisterContentObserver(this);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            b bVar = b.this;
            bVar.f(androidx.media3.exoplayer.audio.a.f(bVar.f19761a, b.this.f19769i, b.this.f19768h));
        }
    }

    /* JADX INFO: compiled from: AudioCapabilitiesReceiver.java */
    private final class e extends BroadcastReceiver {
        private e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            b bVar = b.this;
            bVar.f(androidx.media3.exoplayer.audio.a.g(context, intent, bVar.f19769i, b.this.f19768h));
        }
    }

    /* JADX INFO: compiled from: AudioCapabilitiesReceiver.java */
    public interface f {
        void a(androidx.media3.exoplayer.audio.a aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    b(Context context, f fVar, C0884c c0884c, androidx.media3.exoplayer.audio.c cVar) {
        Context applicationContext = context.getApplicationContext();
        this.f19761a = applicationContext;
        this.f19762b = (f) C1466a.e(fVar);
        this.f19769i = c0884c;
        this.f19768h = cVar;
        Handler handlerB = G.B();
        this.f19763c = handlerB;
        int i10 = G.f7399a;
        Object[] objArr = 0;
        this.f19764d = i10 >= 23 ? new c() : null;
        this.f19765e = i10 >= 21 ? new e() : null;
        Uri uriJ = androidx.media3.exoplayer.audio.a.j();
        this.f19766f = uriJ != null ? new d(handlerB, applicationContext.getContentResolver(), uriJ) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(androidx.media3.exoplayer.audio.a aVar) {
        if (!this.f19770j || aVar.equals(this.f19767g)) {
            return;
        }
        this.f19767g = aVar;
        this.f19762b.a(aVar);
    }

    public androidx.media3.exoplayer.audio.a g() {
        c cVar;
        if (this.f19770j) {
            return (androidx.media3.exoplayer.audio.a) C1466a.e(this.f19767g);
        }
        this.f19770j = true;
        d dVar = this.f19766f;
        if (dVar != null) {
            dVar.a();
        }
        if (G.f7399a >= 23 && (cVar = this.f19764d) != null) {
            C0232b.a(this.f19761a, cVar, this.f19763c);
        }
        androidx.media3.exoplayer.audio.a aVarG = androidx.media3.exoplayer.audio.a.g(this.f19761a, this.f19765e != null ? this.f19761a.registerReceiver(this.f19765e, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, this.f19763c) : null, this.f19769i, this.f19768h);
        this.f19767g = aVarG;
        return aVarG;
    }

    public void h(C0884c c0884c) {
        this.f19769i = c0884c;
        f(androidx.media3.exoplayer.audio.a.f(this.f19761a, c0884c, this.f19768h));
    }

    public void i(AudioDeviceInfo audioDeviceInfo) {
        androidx.media3.exoplayer.audio.c cVar = this.f19768h;
        if (G.c(audioDeviceInfo, cVar == null ? null : cVar.f19776a)) {
            return;
        }
        androidx.media3.exoplayer.audio.c cVar2 = audioDeviceInfo != null ? new androidx.media3.exoplayer.audio.c(audioDeviceInfo) : null;
        this.f19768h = cVar2;
        f(androidx.media3.exoplayer.audio.a.f(this.f19761a, this.f19769i, cVar2));
    }

    public void j() {
        c cVar;
        if (this.f19770j) {
            this.f19767g = null;
            if (G.f7399a >= 23 && (cVar = this.f19764d) != null) {
                C0232b.b(this.f19761a, cVar);
            }
            BroadcastReceiver broadcastReceiver = this.f19765e;
            if (broadcastReceiver != null) {
                this.f19761a.unregisterReceiver(broadcastReceiver);
            }
            d dVar = this.f19766f;
            if (dVar != null) {
                dVar.b();
            }
            this.f19770j = false;
        }
    }
}
