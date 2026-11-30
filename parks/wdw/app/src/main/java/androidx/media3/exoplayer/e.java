package androidx.media3.exoplayer;

import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;

/* JADX INFO: loaded from: classes13.dex */
final class e implements l6.a0 {
    private final l6.g0 a;
    private final a b;
    private h2 c;
    private l6.a0 d;
    private boolean e = true;
    private boolean f;

    public interface a {
        void onPlaybackParametersChanged(e6.y yVar);
    }

    public e(a aVar, h6.g gVar) {
        this.b = aVar;
        this.a = new l6.g0(gVar);
    }

    private boolean f(boolean z) {
        h2 h2Var = this.c;
        if (h2Var == null || h2Var.isEnded()) {
            return true;
        }
        if (z && this.c.getState() != 2) {
            return true;
        }
        if (this.c.isReady()) {
            return false;
        }
        return z || this.c.hasReadStreamToEnd();
    }

    private void j(boolean z) {
        if (f(z)) {
            this.e = true;
            if (this.f) {
                this.a.c();
                return;
            }
            return;
        }
        l6.a0 a0Var = (l6.a0) com.google.common.base.s.s(this.d);
        long positionUs = a0Var.getPositionUs();
        if (this.e) {
            if (positionUs < this.a.getPositionUs()) {
                this.a.e();
                return;
            } else {
                this.e = false;
                if (this.f) {
                    this.a.c();
                }
            }
        }
        this.a.a(positionUs);
        e6.y playbackParameters = a0Var.getPlaybackParameters();
        if (playbackParameters.equals(this.a.getPlaybackParameters())) {
            return;
        }
        this.a.b(playbackParameters);
        this.b.onPlaybackParametersChanged(playbackParameters);
    }

    public void a(h2 h2Var) {
        if (h2Var == this.c) {
            this.d = null;
            this.c = null;
            this.e = true;
        }
    }

    @Override // l6.a0
    public void b(e6.y yVar) {
        l6.a0 a0Var = this.d;
        if (a0Var != null) {
            a0Var.b(yVar);
            yVar = this.d.getPlaybackParameters();
        }
        this.a.b(yVar);
    }

    public void c(h2 h2Var) throws m {
        l6.a0 a0Var;
        l6.a0 mediaClock = h2Var.getMediaClock();
        if (mediaClock == null || mediaClock == (a0Var = this.d)) {
            return;
        }
        if (a0Var != null) {
            throw m.d(new IllegalStateException("Multiple renderer media clocks enabled."), ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT);
        }
        this.d = mediaClock;
        this.c = h2Var;
        mediaClock.b(this.a.getPlaybackParameters());
    }

    @Override // l6.a0
    public boolean d() {
        return this.e ? this.a.d() : ((l6.a0) com.google.common.base.s.s(this.d)).d();
    }

    public void e(long j) {
        this.a.a(j);
    }

    public void g() {
        this.f = true;
        this.a.c();
    }

    @Override // l6.a0
    public e6.y getPlaybackParameters() {
        l6.a0 a0Var = this.d;
        return a0Var != null ? a0Var.getPlaybackParameters() : this.a.getPlaybackParameters();
    }

    @Override // l6.a0
    public long getPositionUs() {
        return this.e ? this.a.getPositionUs() : ((l6.a0) com.google.common.base.s.s(this.d)).getPositionUs();
    }

    public void h() {
        this.f = false;
        this.a.e();
    }

    public long i(boolean z) {
        j(z);
        return getPositionUs();
    }
}
