package h6;

import android.os.Handler;
import android.os.Message;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class g0 {
    private final e6.z a;
    private final e6.z.d b;
    private final b c;
    private final g d;
    private final e6.d0.b e = new e6.d0.b();
    private final p f;
    private final c g;
    private final d h;
    private final e i;
    private final f j;

    class a implements e6.z.d {
        a() {
        }

        @Override // e6.z.d
        public void onEvents(e6.z zVar, e6.z.c cVar) {
            g0.this.i();
        }
    }

    public interface b {
        void m(h0 h0Var);
    }

    private final class c {
        private final int a;
        private Object b;
        private int c;
        private int d;
        private long e;
        private long f;
        private boolean g;
        private long h;

        public c(int i) {
            this.a = i;
        }

        public void a() {
            if (g0.this.a.getPlaybackState() != 2 || !g0.this.a.getPlayWhenReady() || g0.this.a.getPlaybackSuppressionReason() != 0) {
                if (this.g) {
                    g0.this.f.removeMessages(1);
                }
                this.g = false;
                return;
            }
            e6.d0 currentTimeline = g0.this.a.getCurrentTimeline();
            Object objM = currentTimeline.q() ? null : currentTimeline.m(g0.this.a.getCurrentPeriodIndex());
            int currentAdGroupIndex = g0.this.a.getCurrentAdGroupIndex();
            int currentAdIndexInAdGroup = g0.this.a.getCurrentAdIndexInAdGroup();
            long bufferedPosition = g0.this.a.getBufferedPosition();
            long jMax = Math.max(0L, g0.this.a.getTotalBufferedDuration() - Math.max(0L, bufferedPosition - g0.this.a.getCurrentPosition()));
            if (objM != null && currentAdGroupIndex == -1) {
                bufferedPosition -= currentTimeline.h(objM, g0.this.e).n();
            }
            long jElapsedRealtime = g0.this.d.elapsedRealtime();
            if (this.g && Objects.equals(objM, this.b) && currentAdGroupIndex == this.c && currentAdIndexInAdGroup == this.d && bufferedPosition == this.e && jMax == this.f) {
                if (jElapsedRealtime - this.h >= this.a) {
                    g0.this.c.m(new h0(1, this.a));
                    return;
                }
                return;
            }
            this.g = true;
            this.h = jElapsedRealtime;
            this.b = objM;
            this.c = currentAdGroupIndex;
            this.d = currentAdIndexInAdGroup;
            this.e = bufferedPosition;
            this.f = jMax;
            g0.this.f.removeMessages(1);
            g0.this.f.sendEmptyMessageDelayed(1, this.a);
        }
    }

    private final class d {
        private final int a;
        private Object b;
        private int c;
        private int d;
        private long e;
        private boolean f;
        private long g;

        public d(int i) {
            this.a = i;
        }

        public void a() {
            if (!g0.this.a.isPlaying()) {
                if (this.f) {
                    g0.this.f.removeMessages(2);
                }
                this.f = false;
                return;
            }
            e6.d0 currentTimeline = g0.this.a.getCurrentTimeline();
            Object objM = currentTimeline.q() ? null : currentTimeline.m(g0.this.a.getCurrentPeriodIndex());
            int currentAdGroupIndex = g0.this.a.getCurrentAdGroupIndex();
            int currentAdIndexInAdGroup = g0.this.a.getCurrentAdIndexInAdGroup();
            long currentPosition = g0.this.a.getCurrentPosition();
            if (objM != null && currentAdGroupIndex == -1) {
                currentPosition -= currentTimeline.h(objM, g0.this.e).n();
            }
            long jElapsedRealtime = g0.this.d.elapsedRealtime();
            if (this.f && Objects.equals(objM, this.b) && currentAdGroupIndex == this.c && currentAdIndexInAdGroup == this.d && currentPosition == this.e) {
                if (jElapsedRealtime - this.g >= this.a) {
                    g0.this.c.m(new h0(2, this.a));
                    return;
                }
                return;
            }
            this.f = true;
            this.g = jElapsedRealtime;
            this.b = objM;
            this.c = currentAdGroupIndex;
            this.d = currentAdIndexInAdGroup;
            this.e = currentPosition;
            g0.this.f.removeMessages(2);
            g0.this.f.sendEmptyMessageDelayed(2, this.a);
        }
    }

    private final class e {
        private final int a;
        private Object b;
        private int c;
        private int d;
        private boolean e;
        private long f;

        public e(int i) {
            this.a = i;
        }

        public void a() {
            long duration;
            e6.d0 currentTimeline = g0.this.a.getCurrentTimeline();
            Object objM = currentTimeline.q() ? null : currentTimeline.m(g0.this.a.getCurrentPeriodIndex());
            int currentAdGroupIndex = g0.this.a.getCurrentAdGroupIndex();
            int currentAdIndexInAdGroup = g0.this.a.getCurrentAdIndexInAdGroup();
            long currentPosition = g0.this.a.getCurrentPosition();
            if (objM == null || currentAdGroupIndex != -1) {
                duration = currentAdGroupIndex != -1 ? g0.this.a.getDuration() : -9223372036854775807L;
            } else {
                currentTimeline.h(objM, g0.this.e);
                currentPosition -= g0.this.e.n();
                duration = g0.this.e.j();
            }
            boolean zIsPlaying = g0.this.a.isPlaying();
            if (!zIsPlaying || duration == -9223372036854775807L || currentPosition < duration) {
                g0.this.f.removeMessages(3);
                if (zIsPlaying && duration != -9223372036854775807L) {
                    g0.this.f.sendEmptyMessageDelayed(3, (int) Math.ceil((duration - currentPosition) / g0.this.a.getPlaybackParameters().a));
                }
                this.e = false;
                return;
            }
            long jElapsedRealtime = g0.this.d.elapsedRealtime();
            if (this.e && Objects.equals(objM, this.b) && currentAdGroupIndex == this.c && currentAdIndexInAdGroup == this.d) {
                if (jElapsedRealtime - this.f >= this.a) {
                    g0.this.c.m(new h0(3, this.a));
                    return;
                }
                return;
            }
            this.e = true;
            this.f = jElapsedRealtime;
            this.b = objM;
            this.c = currentAdGroupIndex;
            this.d = currentAdIndexInAdGroup;
            g0.this.f.removeMessages(3);
            g0.this.f.sendEmptyMessageDelayed(3, this.a);
        }
    }

    private final class f {
        private final int a;
        private int b;
        private boolean c;
        private long d;

        public f(int i) {
            this.a = i;
        }

        public void a() {
            int playbackSuppressionReason = g0.this.a.getPlaybackSuppressionReason();
            if (!g0.this.a.getPlayWhenReady() || g0.this.a.getPlaybackState() == 1 || g0.this.a.getPlaybackState() == 4 || playbackSuppressionReason == 0 || playbackSuppressionReason == 1) {
                if (this.c) {
                    g0.this.f.removeMessages(4);
                }
                this.c = false;
                return;
            }
            long jElapsedRealtime = g0.this.d.elapsedRealtime();
            if (this.c && this.b == playbackSuppressionReason) {
                if (jElapsedRealtime - this.d >= this.a) {
                    g0.this.c.m(new h0(4, this.a));
                }
            } else {
                this.c = true;
                this.d = jElapsedRealtime;
                this.b = playbackSuppressionReason;
                g0.this.f.removeMessages(4);
                g0.this.f.sendEmptyMessageDelayed(4, this.a);
            }
        }
    }

    public g0(e6.z zVar, b bVar, g gVar, int i, int i2, int i3, int i4) {
        this.a = zVar;
        this.c = bVar;
        this.d = gVar;
        this.f = gVar.createHandler(zVar.getApplicationLooper(), new Handler.Callback() { // from class: h6.f0
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.a.h(message);
            }
        });
        this.g = new c(i);
        this.h = new d(i2);
        this.i = new e(i3);
        this.j = new f(i4);
        a aVar = new a();
        this.b = aVar;
        zVar.i(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h(Message message) {
        int i = message.what;
        if (i == 1) {
            this.g.a();
            return true;
        }
        if (i == 2) {
            this.h.a();
            return true;
        }
        if (i == 3) {
            this.i.a();
            return true;
        }
        if (i != 4) {
            return false;
        }
        this.j.a();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        this.g.a();
        this.h.a();
        this.i.a();
        this.j.a();
    }

    public void j() {
        this.f.removeCallbacksAndMessages(null);
        this.a.f(this.b);
    }
}
