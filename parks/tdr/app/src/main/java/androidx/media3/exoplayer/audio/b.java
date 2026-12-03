package androidx.media3.exoplayer.audio;

import K0.C0396c;
import N0.C0574a;
import N0.G;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f10410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f10411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f10412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BroadcastReceiver f10413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d f10414f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private androidx.media3.exoplayer.audio.a f10415g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private androidx.media3.exoplayer.audio.c f10416h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private C0396c f10417i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f10418j;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.audio.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AudioCapabilitiesReceiver.java */
    private static final class C0116b {
        public static void a(Context context, AudioDeviceCallback audioDeviceCallback, Handler handler) {
            ((AudioManager) C0574a.e((AudioManager) context.getSystemService("audio"))).registerAudioDeviceCallback(audioDeviceCallback, handler);
        }

        public static void b(Context context, AudioDeviceCallback audioDeviceCallback) {
            ((AudioManager) C0574a.e((AudioManager) context.getSystemService("audio"))).unregisterAudioDeviceCallback(audioDeviceCallback);
        }
    }

    /* JADX INFO: compiled from: AudioCapabilitiesReceiver.java */
    private final class c extends AudioDeviceCallback {
        private c() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            b bVar = b.this;
            bVar.f(androidx.media3.exoplayer.audio.a.f(bVar.f10409a, b.this.f10417i, b.this.f10416h));
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (G.r(audioDeviceInfoArr, b.this.f10416h)) {
                b.this.f10416h = null;
            }
            b bVar = b.this;
            bVar.f(androidx.media3.exoplayer.audio.a.f(bVar.f10409a, b.this.f10417i, b.this.f10416h));
        }
    }

    /* JADX INFO: compiled from: AudioCapabilitiesReceiver.java */
    private final class d extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f10420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f10421b;

        public d(Handler handler, ContentResolver contentResolver, Uri uri) {
            super(handler);
            this.f10420a = contentResolver;
            this.f10421b = uri;
        }

        public void a() {
            this.f10420a.registerContentObserver(this.f10421b, false, this);
        }

        public void b() {
            this.f10420a.unregisterContentObserver(this);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z4) {
            b bVar = b.this;
            bVar.f(androidx.media3.exoplayer.audio.a.f(bVar.f10409a, b.this.f10417i, b.this.f10416h));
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
            bVar.f(androidx.media3.exoplayer.audio.a.g(context, intent, bVar.f10417i, b.this.f10416h));
        }
    }

    /* JADX INFO: compiled from: AudioCapabilitiesReceiver.java */
    public interface f {
        void a(androidx.media3.exoplayer.audio.a aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    b(Context context, f fVar, C0396c c0396c, androidx.media3.exoplayer.audio.c cVar) {
        Context applicationContext = context.getApplicationContext();
        this.f10409a = applicationContext;
        this.f10410b = (f) C0574a.e(fVar);
        this.f10417i = c0396c;
        this.f10416h = cVar;
        Handler handlerB = G.B();
        this.f10411c = handlerB;
        int i5 = G.f3052a;
        Object[] objArr = 0;
        this.f10412d = i5 >= 23 ? new c() : null;
        this.f10413e = i5 >= 21 ? new e() : null;
        Uri uriJ = androidx.media3.exoplayer.audio.a.j();
        this.f10414f = uriJ != null ? new d(handlerB, applicationContext.getContentResolver(), uriJ) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(androidx.media3.exoplayer.audio.a aVar) {
        if (!this.f10418j || aVar.equals(this.f10415g)) {
            return;
        }
        this.f10415g = aVar;
        this.f10410b.a(aVar);
    }

    public androidx.media3.exoplayer.audio.a g() {
        c cVar;
        if (this.f10418j) {
            return (androidx.media3.exoplayer.audio.a) C0574a.e(this.f10415g);
        }
        this.f10418j = true;
        d dVar = this.f10414f;
        if (dVar != null) {
            dVar.a();
        }
        if (G.f3052a >= 23 && (cVar = this.f10412d) != null) {
            C0116b.a(this.f10409a, cVar, this.f10411c);
        }
        androidx.media3.exoplayer.audio.a aVarG = androidx.media3.exoplayer.audio.a.g(this.f10409a, this.f10413e != null ? this.f10409a.registerReceiver(this.f10413e, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, this.f10411c) : null, this.f10417i, this.f10416h);
        this.f10415g = aVarG;
        return aVarG;
    }

    public void h(C0396c c0396c) {
        this.f10417i = c0396c;
        f(androidx.media3.exoplayer.audio.a.f(this.f10409a, c0396c, this.f10416h));
    }

    public void i(AudioDeviceInfo audioDeviceInfo) {
        androidx.media3.exoplayer.audio.c cVar = this.f10416h;
        if (G.c(audioDeviceInfo, cVar == null ? null : cVar.f10424a)) {
            return;
        }
        androidx.media3.exoplayer.audio.c cVar2 = audioDeviceInfo != null ? new androidx.media3.exoplayer.audio.c(audioDeviceInfo) : null;
        this.f10416h = cVar2;
        f(androidx.media3.exoplayer.audio.a.f(this.f10409a, this.f10417i, cVar2));
    }

    public void j() {
        c cVar;
        if (this.f10418j) {
            this.f10415g = null;
            if (G.f3052a >= 23 && (cVar = this.f10412d) != null) {
                C0116b.b(this.f10409a, cVar);
            }
            BroadcastReceiver broadcastReceiver = this.f10413e;
            if (broadcastReceiver != null) {
                this.f10409a.unregisterReceiver(broadcastReceiver);
            }
            d dVar = this.f10414f;
            if (dVar != null) {
                dVar.b();
            }
            this.f10418j = false;
        }
    }
}
