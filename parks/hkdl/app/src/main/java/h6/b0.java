package h6;

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import g6.k2;
import java.nio.ByteBuffer;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b0 implements h6.e {
    private static final Object q = new Object();
    private static ScheduledExecutorService r;
    private static int s;
    private final AudioTrack a;
    private final h6.f.g b;
    private final b c;
    private d d;
    private final m0 e;
    private final boolean f;
    private final int g;
    private final f h;
    private final z5.u<h6.e.a> i;
    private boolean j;
    private long k;
    private long l;
    private long m;
    private int n;
    private int o;
    private int p;

    interface b {
        void a();

        void b(AudioDeviceInfo audioDeviceInfo);
    }

    public static final class c extends RuntimeException {
        private c(String str) {
            super(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class d {
        private final AudioTrack a;
        private final b b;
        private final Handler c;
        private AudioRouting.OnRoutingChangedListener d;

        public static /* synthetic */ void b(final d dVar, AudioRouting audioRouting) {
            dVar.getClass();
            final AudioDeviceInfo routedDevice = audioRouting.getRoutedDevice();
            if (routedDevice != null) {
                dVar.c.post(new Runnable() { // from class: h6.e0
                    @Override // java.lang.Runnable
                    public final void run() {
                        b0.d.c(this.a, routedDevice);
                    }
                });
            }
        }

        public static /* synthetic */ void c(d dVar, AudioDeviceInfo audioDeviceInfo) {
            if (dVar.d == null) {
                return;
            }
            dVar.b.b(audioDeviceInfo);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e(final AudioRouting audioRouting) {
            if (this.d == null) {
                return;
            }
            z5.c.a().execute(new Runnable() { // from class: h6.d0
                @Override // java.lang.Runnable
                public final void run() {
                    b0.d.b(this.a, audioRouting);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f() {
            this.a.removeOnRoutingChangedListener((AudioRouting.OnRoutingChangedListener) com.google.common.base.p.s(this.d));
            this.d = null;
        }

        private d(AudioTrack audioTrack, b bVar) {
            this.a = audioTrack;
            this.b = bVar;
            Handler handlerZ = z5.t0.z();
            this.c = handlerZ;
            AudioRouting.OnRoutingChangedListener onRoutingChangedListener = new AudioRouting.OnRoutingChangedListener() { // from class: h6.c0
                @Override // android.media.AudioRouting.OnRoutingChangedListener
                public final void onRoutingChanged(AudioRouting audioRouting) {
                    this.a.e(audioRouting);
                }
            };
            this.d = onRoutingChangedListener;
            audioTrack.addOnRoutingChangedListener(onRoutingChangedListener, handlerZ);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class e implements m0.a {
        private e() {
        }

        @Override // h6.m0.a
        public void a(final long j) {
            b0.this.i.k(new z5.u.a() { // from class: h6.f0
                public final void invoke(Object obj) {
                    ((e.a) obj).a(j);
                }
            });
        }

        @Override // h6.m0.a
        public void b(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + b0.this.v();
            if (l0.l) {
                throw new c(str);
            }
            z5.v.h("AudioTrackAudioOutput", str);
        }

        @Override // h6.m0.a
        public void c(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + b0.this.v();
            if (l0.l) {
                throw new c(str);
            }
            z5.v.h("AudioTrackAudioOutput", str);
        }

        @Override // h6.m0.a
        public void d(long j) {
            z5.v.h("AudioTrackAudioOutput", "Ignoring impossibly large audio latency: " + j);
        }
    }

    private final class f {
        private final Handler a;
        private final AudioTrack.StreamEventCallback b;

        class a extends AudioTrack.StreamEventCallback {
            final /* synthetic */ b0 a;

            a(b0 b0Var) {
                this.a = b0Var;
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public void onDataRequest(AudioTrack audioTrack, int i) {
                b0.this.i.k(new h0());
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public void onPresentationEnded(AudioTrack audioTrack) {
                b0.this.i.k(new z5.u.a() { // from class: h6.i0
                    public final void invoke(Object obj) {
                        ((e.a) obj).e();
                    }
                });
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public void onTearDown(AudioTrack audioTrack) {
                b0.this.i.k(new h0());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b() {
            b0.this.a.unregisterStreamEventCallback(this.b);
            this.a.removeCallbacksAndMessages(null);
        }

        private f() {
            Handler handlerZ = z5.t0.z();
            this.a = handlerZ;
            a aVar = new a(b0.this);
            this.b = aVar;
            AudioTrack audioTrack = b0.this.a;
            Objects.requireNonNull(handlerZ);
            audioTrack.registerStreamEventCallback(new g0(handlerZ), aVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b0(AudioTrack audioTrack, h6.f.g gVar, b bVar, z5.i iVar) {
        this.a = audioTrack;
        this.b = gVar;
        this.c = bVar;
        z5.u<h6.e.a> uVar = new z5.u<>(Thread.currentThread());
        this.i = uVar;
        uVar.l(false);
        boolean zJ0 = z5.t0.J0(gVar.a);
        this.f = zJ0;
        if (zJ0) {
            this.g = z5.t0.n0(gVar.a, Integer.bitCount(gVar.c));
        } else {
            this.g = -1;
        }
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        this.e = new m0(new e(), iVar, audioTrack, gVar.a, this.g, gVar.f);
        if (bVar != null) {
            this.d = new d(audioTrack, bVar);
        }
        this.h = p() ? new f() : null;
    }

    private int A(AudioTrack audioTrack, ByteBuffer byteBuffer, long j) {
        return audioTrack.write(byteBuffer, byteBuffer.remaining(), 1, j * 1000);
    }

    public static /* synthetic */ void a(AudioTrack audioTrack, Handler handler, final z5.u uVar) {
        try {
            audioTrack.flush();
            audioTrack.release();
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: h6.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        uVar.k(new z5.u.a() { // from class: h6.a0
                            public final void invoke(Object obj) {
                                ((e.a) obj).b();
                            }
                        });
                    }
                });
            }
            synchronized (q) {
                try {
                    int i = s - 1;
                    s = i;
                    if (i == 0) {
                        ((ScheduledExecutorService) com.google.common.base.p.s(r)).shutdown();
                        r = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: h6.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        uVar.k(new z5.u.a() { // from class: h6.a0
                            public final void invoke(Object obj) {
                                ((e.a) obj).b();
                            }
                        });
                    }
                });
            }
            synchronized (q) {
                try {
                    int i2 = s - 1;
                    s = i2;
                    if (i2 == 0) {
                        ((ScheduledExecutorService) com.google.common.base.p.s(r)).shutdown();
                        r = null;
                    }
                    throw th3;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    private int u(long j) {
        return this.a.getUnderrunCount();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long v() {
        return this.f ? z5.t0.l(this.k, this.g) : this.l;
    }

    private boolean w(long j) {
        int iU = u(j);
        boolean z = iU > this.p;
        this.p = iU;
        return z;
    }

    private static boolean x(int i) {
        return i == -6 || i == -32;
    }

    private void y() {
        if (w(v())) {
            this.i.k(new z5.u.a() { // from class: h6.x
                public final void invoke(Object obj) {
                    ((e.a) obj).c();
                }
            });
        }
    }

    private static void z(final AudioTrack audioTrack, final z5.u<h6.e.a> uVar) {
        final Handler handlerZ = z5.t0.z();
        synchronized (q) {
            try {
                if (r == null) {
                    r = z5.t0.W0("ExoPlayer:AudioTrackReleaseThread");
                }
                s++;
                r.schedule(new Runnable() { // from class: h6.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        b0.a(audioTrack, handlerZ, uVar);
                    }
                }, 20L, TimeUnit.MILLISECONDS);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // h6.e
    public void b(x5.y yVar) {
        try {
            this.a.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(yVar.a).setPitch(yVar.b).setAudioFallbackMode(2));
        } catch (IllegalArgumentException e2) {
            z5.v.i("AudioTrackAudioOutput", "Failed to set playback params", e2);
        }
        this.e.o(this.a.getPlaybackParams().getSpeed());
    }

    @Override // h6.e
    public x5.y c() {
        PlaybackParams playbackParams = this.a.getPlaybackParams();
        return new x5.y(playbackParams.getSpeed(), playbackParams.getPitch());
    }

    @Override // h6.e
    public void d(float f2) {
        this.a.setVolume(f2);
    }

    @Override // h6.e
    public void f(int i, int i2) {
        this.a.setOffloadDelayPadding(i, i2);
    }

    @Override // h6.e
    public void g(k2 k2Var) {
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        LogSessionId logSessionIdA = k2Var.a();
        if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            return;
        }
        this.a.setLogSessionId(logSessionIdA);
    }

    @Override // h6.e
    public int getAudioSessionId() {
        return this.a.getAudioSessionId();
    }

    @Override // h6.e
    public long h() {
        return this.e.b();
    }

    @Override // h6.e
    public boolean i() {
        return this.e.i(v());
    }

    @Override // h6.e
    public void j(int i) {
        this.a.attachAuxEffect(i);
    }

    @Override // h6.e
    public void k() {
        if (this.a.getPlayState() != 3) {
            return;
        }
        this.a.setOffloadEndOfStream();
        this.e.a();
    }

    @Override // h6.e
    public boolean l(ByteBuffer byteBuffer, int i, long j) throws h6.e.b {
        int iWrite;
        b bVar;
        if (!this.f && this.o == 0) {
            this.o = s0.W(this.b.a, byteBuffer);
        }
        y();
        int iRemaining = byteBuffer.remaining();
        if (this.b.d) {
            if (j == Long.MIN_VALUE) {
                j = this.m;
            } else {
                this.m = j;
            }
            iWrite = A(this.a, byteBuffer, j);
        } else {
            iWrite = this.a.write(byteBuffer, byteBuffer.remaining(), 1);
        }
        if (iWrite < 0) {
            boolean zX = x(iWrite);
            if (zX && (bVar = this.c) != null) {
                bVar.a();
            }
            throw new h6.e.b(iWrite, zX);
        }
        boolean z = iWrite == iRemaining;
        if (this.f) {
            this.k += (long) iWrite;
            return z;
        }
        if (z) {
            this.l += ((long) this.o) * ((long) i);
        }
        return z;
    }

    @Override // h6.e
    public void m(h6.e.a aVar) {
        this.i.c(aVar);
    }

    @Override // h6.e
    public int n() {
        return this.a.getSampleRate();
    }

    @Override // h6.e
    public void o(float f2) {
        this.a.setAuxEffectSendLevel(f2);
    }

    @Override // h6.e
    public boolean p() {
        return this.a.isOffloadedPlayback();
    }

    @Override // h6.e
    public void pause() {
        this.e.m();
        if (!this.j || p()) {
            this.a.pause();
        }
    }

    @Override // h6.e
    public void play() {
        this.e.p();
        if (!this.j || p()) {
            this.a.play();
        }
    }

    @Override // h6.e
    public long q() {
        return this.a.getBufferSizeInFrames();
    }

    @Override // h6.e
    public void release() {
        if (this.e.h()) {
            this.a.pause();
        }
        if (p()) {
            ((f) com.google.common.base.p.s(this.h)).b();
        }
        d dVar = this.d;
        if (dVar != null) {
            dVar.f();
            this.d = null;
        }
        z(this.a, this.i);
    }

    @Override // h6.e
    public void setPreferredDevice(AudioDeviceInfo audioDeviceInfo) {
        this.a.setPreferredDevice(audioDeviceInfo);
    }

    @Override // h6.e
    public void stop() {
        if (this.j) {
            return;
        }
        this.j = true;
        this.e.g(v());
        this.a.stop();
        this.n = 0;
    }
}
