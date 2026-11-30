package f6;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import com.google.common.base.s;
import java.util.Objects;

/* JADX INFO: loaded from: classes13.dex */
public final class h {
    private final int a;
    private final AudioManager.OnAudioFocusChangeListener b;
    private final Handler c;
    private final e6.c d;
    private final boolean e;
    private final Object f;

    public static final class b {
        private int a;
        private AudioManager.OnAudioFocusChangeListener b;
        private Handler c;
        private e6.c d;
        private boolean e;

        public h a() {
            AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.b;
            if (onAudioFocusChangeListener != null) {
                return new h(this.a, onAudioFocusChangeListener, (Handler) s.s(this.c), this.d, this.e);
            }
            throw new IllegalStateException("Can't build an AudioFocusRequestCompat instance without a listener");
        }

        public b b(e6.c cVar) {
            s.s(cVar);
            this.d = cVar;
            return this;
        }

        public b c(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
            s.s(onAudioFocusChangeListener);
            s.s(handler);
            this.b = onAudioFocusChangeListener;
            this.c = handler;
            return this;
        }

        public b d(boolean z) {
            this.e = z;
            return this;
        }

        public b(int i) {
            this.d = e6.c.i;
            this.a = i;
        }

        private b(h hVar) {
            this.a = hVar.e();
            this.b = hVar.f();
            this.c = hVar.d();
            this.d = hVar.b();
            this.e = hVar.g();
        }
    }

    h(int i, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, e6.c cVar, boolean z) {
        this.a = i;
        this.c = handler;
        this.d = cVar;
        this.e = z;
        this.b = onAudioFocusChangeListener;
        this.f = new AudioFocusRequest.Builder(i).setAudioAttributes(cVar.a()).setWillPauseWhenDucked(z).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).build();
    }

    public b a() {
        return new b();
    }

    public e6.c b() {
        return this.d;
    }

    AudioFocusRequest c() {
        return (AudioFocusRequest) s.s(this.f);
    }

    public Handler d() {
        return this.c;
    }

    public int e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.a == hVar.a && this.e == hVar.e && Objects.equals(this.b, hVar.b) && Objects.equals(this.c, hVar.c) && Objects.equals(this.d, hVar.d);
    }

    public AudioManager.OnAudioFocusChangeListener f() {
        return this.b;
    }

    public boolean g() {
        return this.e;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), this.b, this.c, this.d, Boolean.valueOf(this.e));
    }
}
