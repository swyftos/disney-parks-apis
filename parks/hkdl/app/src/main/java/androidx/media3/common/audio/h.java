package androidx.media3.common.audio;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f8786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AudioManager.OnAudioFocusChangeListener f8787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f8788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x5.c f8789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f8790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f8791f;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f8792a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private AudioManager.OnAudioFocusChangeListener f8793b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Handler f8794c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private x5.c f8795d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f8796e;

        public h a() {
            AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.f8793b;
            if (onAudioFocusChangeListener != null) {
                return new h(this.f8792a, onAudioFocusChangeListener, (Handler) com.google.common.base.p.s(this.f8794c), this.f8795d, this.f8796e);
            }
            throw new IllegalStateException("Can't build an AudioFocusRequestCompat instance without a listener");
        }

        public b b(x5.c cVar) {
            com.google.common.base.p.s(cVar);
            this.f8795d = cVar;
            return this;
        }

        public b c(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
            com.google.common.base.p.s(onAudioFocusChangeListener);
            com.google.common.base.p.s(handler);
            this.f8793b = onAudioFocusChangeListener;
            this.f8794c = handler;
            return this;
        }

        public b d(boolean z6) {
            this.f8796e = z6;
            return this;
        }

        public b(int i6) {
            this.f8795d = x5.c.f22940i;
            this.f8792a = i6;
        }

        private b(h hVar) {
            this.f8792a = hVar.e();
            this.f8793b = hVar.f();
            this.f8794c = hVar.d();
            this.f8795d = hVar.b();
            this.f8796e = hVar.g();
        }
    }

    h(int i6, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, x5.c cVar, boolean z6) {
        this.f8786a = i6;
        this.f8788c = handler;
        this.f8789d = cVar;
        this.f8790e = z6;
        this.f8787b = onAudioFocusChangeListener;
        this.f8791f = new AudioFocusRequest.Builder(i6).setAudioAttributes(cVar.a()).setWillPauseWhenDucked(z6).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).build();
    }

    public b a() {
        return new b();
    }

    public x5.c b() {
        return this.f8789d;
    }

    AudioFocusRequest c() {
        return (AudioFocusRequest) com.google.common.base.p.s(this.f8791f);
    }

    public Handler d() {
        return this.f8788c;
    }

    public int e() {
        return this.f8786a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f8786a == hVar.f8786a && this.f8790e == hVar.f8790e && Objects.equals(this.f8787b, hVar.f8787b) && Objects.equals(this.f8788c, hVar.f8788c) && Objects.equals(this.f8789d, hVar.f8789d);
    }

    public AudioManager.OnAudioFocusChangeListener f() {
        return this.f8787b;
    }

    public boolean g() {
        return this.f8790e;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f8786a), this.f8787b, this.f8788c, this.f8789d, Boolean.valueOf(this.f8790e));
    }
}
