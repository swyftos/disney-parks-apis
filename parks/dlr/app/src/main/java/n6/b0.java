package n6;

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import java.nio.ByteBuffer;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import m6.k2;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class b0 implements n6.e {
    private static final Object q = new Object();
    private static ScheduledExecutorService r;
    private static int s;
    private final AudioTrack a;
    private final n6.f.g b;
    private final b c;
    private d d;
    private final m0 e;
    private final boolean f;
    private final int g;
    private final f h;
    private final h6.s<n6.e.a> i;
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
                dVar.c.post(new Runnable() { // from class: n6.e0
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
            h6.a.a().execute(new Runnable() { // from class: n6.d0
                @Override // java.lang.Runnable
                public final void run() {
                    b0.d.b(this.a, audioRouting);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f() {
            this.a.removeOnRoutingChangedListener((AudioRouting.OnRoutingChangedListener) com.google.common.base.s.s(this.d));
            this.d = null;
        }

        private d(AudioTrack audioTrack, b bVar) {
            this.a = audioTrack;
            this.b = bVar;
            Handler handlerZ = h6.q0.z();
            this.c = handlerZ;
            AudioRouting.OnRoutingChangedListener onRoutingChangedListener = new AudioRouting.OnRoutingChangedListener() { // from class: n6.c0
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

        @Override // n6.m0.a
        public void onInvalidLatency(long j) {
            h6.t.h("AudioTrackAudioOutput", "Ignoring impossibly large audio latency: " + j);
        }

        @Override // n6.m0.a
        public void onPositionAdvancing(final long j) {
            b0.this.i.k(new h6.s.a() { // from class: n6.f0
                @Override // h6.s.a
                public final void invoke(Object obj) {
                    ((e.a) obj).onPositionAdvancing(j);
                }
            });
        }

        @Override // n6.m0.a
        public void onPositionFramesMismatch(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + b0.this.s();
            if (l0.l) {
                throw new c(str);
            }
            h6.t.h("AudioTrackAudioOutput", str);
        }

        @Override // n6.m0.a
        public void onSystemTimeUsMismatch(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + b0.this.s();
            if (l0.l) {
                throw new c(str);
            }
            h6.t.h("AudioTrackAudioOutput", str);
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
                b0.this.i.k(new h6.s.a() { // from class: n6.i0
                    @Override // h6.s.a
                    public final void invoke(Object obj) {
                        ((e.a) obj).c();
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
            Handler handlerZ = h6.q0.z();
            this.a = handlerZ;
            a aVar = new a(b0.this);
            this.b = aVar;
            AudioTrack audioTrack = b0.this.a;
            Objects.requireNonNull(handlerZ);
            audioTrack.registerStreamEventCallback(new g0(handlerZ), aVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b0(AudioTrack audioTrack, n6.f.g gVar, b bVar, h6.g gVar2) {
        this.a = audioTrack;
        this.b = gVar;
        this.c = bVar;
        h6.s<n6.e.a> sVar = new h6.s<>(Thread.currentThread());
        this.i = sVar;
        sVar.l(false);
        boolean zJ0 = h6.q0.J0(gVar.a);
        this.f = zJ0;
        if (zJ0) {
            this.g = h6.q0.n0(gVar.a, Integer.bitCount(gVar.c));
        } else {
            this.g = -1;
        }
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        this.e = new m0(new e(), gVar2, audioTrack, gVar.a, this.g, gVar.f);
        if (bVar != null) {
            this.d = new d(audioTrack, bVar);
        }
        this.h = l() ? new f() : null;
    }

    public static /* synthetic */ void a(AudioTrack audioTrack, Handler handler, final h6.s sVar) {
        try {
            audioTrack.flush();
            audioTrack.release();
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: n6.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        sVar.k(new h6.s.a() { // from class: n6.a0
                            @Override // h6.s.a
                            public final void invoke(Object obj) {
                                ((e.a) obj).onReleased();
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
                        ((ScheduledExecutorService) com.google.common.base.s.s(r)).shutdown();
                        r = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: n6.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        sVar.k(new h6.s.a() { // from class: n6.a0
                            @Override // h6.s.a
                            public final void invoke(Object obj) {
                                ((e.a) obj).onReleased();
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
                        ((ScheduledExecutorService) com.google.common.base.s.s(r)).shutdown();
                        r = null;
                    }
                    throw th3;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    private int r(long j) {
        return this.a.getUnderrunCount();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long s() {
        return this.f ? h6.q0.l(this.k, this.g) : this.l;
    }

    private boolean t(long j) {
        int iR = r(j);
        boolean z = iR > this.p;
        this.p = iR;
        return z;
    }

    private static boolean u(int i) {
        return i == -6 || i == -32;
    }

    private void v() {
        if (t(s())) {
            this.i.k(new h6.s.a() { // from class: n6.x
                @Override // h6.s.a
                public final void invoke(Object obj) {
                    ((e.a) obj).a();
                }
            });
        }
    }

    private static void w(final AudioTrack audioTrack, final h6.s<n6.e.a> sVar) {
        final Handler handlerZ = h6.q0.z();
        synchronized (q) {
            try {
                if (r == null) {
                    r = h6.q0.W0("ExoPlayer:AudioTrackReleaseThread");
                }
                s++;
                r.schedule(new Runnable() { // from class: n6.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        b0.a(audioTrack, handlerZ, sVar);
                    }
                }, 20L, TimeUnit.MILLISECONDS);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private int x(AudioTrack audioTrack, ByteBuffer byteBuffer, long j) {
        return audioTrack.write(byteBuffer, byteBuffer.remaining(), 1, j * 1000);
    }

    @Override // n6.e
    public void b(e6.y yVar) {
        try {
            this.a.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(yVar.a).setPitch(yVar.b).setAudioFallbackMode(2));
        } catch (IllegalArgumentException e2) {
            h6.t.i("AudioTrackAudioOutput", "Failed to set playback params", e2);
        }
        this.e.o(this.a.getPlaybackParams().getSpeed());
    }

    @Override // n6.e
    public void c(k2 k2Var) {
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        LogSessionId logSessionIdA = k2Var.a();
        if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            return;
        }
        this.a.setLogSessionId(logSessionIdA);
    }

    @Override // n6.e
    public int d() {
        return this.a.getSampleRate();
    }

    @Override // n6.e
    public void e(int i, int i2) {
        this.a.setOffloadDelayPadding(i, i2);
    }

    @Override // n6.e
    public boolean f() {
        return this.e.i(s());
    }

    @Override // n6.e
    public void g(int i) {
        this.a.attachAuxEffect(i);
    }

    @Override // n6.e
    public int getAudioSessionId() {
        return this.a.getAudioSessionId();
    }

    @Override // n6.e
    public e6.y getPlaybackParameters() {
        PlaybackParams playbackParams = this.a.getPlaybackParams();
        return new e6.y(playbackParams.getSpeed(), playbackParams.getPitch());
    }

    @Override // n6.e
    public long getPositionUs() {
        return this.e.b();
    }

    @Override // n6.e
    public void h() {
        if (this.a.getPlayState() != 3) {
            return;
        }
        this.a.setOffloadEndOfStream();
        this.e.a();
    }

    @Override // n6.e
    public boolean i(ByteBuffer byteBuffer, int i, long j) throws n6.e.b {
        int iWrite;
        b bVar;
        if (!this.f && this.o == 0) {
            this.o = r0.L(this.b.a, byteBuffer);
        }
        v();
        int iRemaining = byteBuffer.remaining();
        if (this.b.d) {
            if (j == Long.MIN_VALUE) {
                j = this.m;
            } else {
                this.m = j;
            }
            iWrite = x(this.a, byteBuffer, j);
        } else {
            iWrite = this.a.write(byteBuffer, byteBuffer.remaining(), 1);
        }
        if (iWrite < 0) {
            boolean zU = u(iWrite);
            if (zU && (bVar = this.c) != null) {
                bVar.a();
            }
            throw new n6.e.b(iWrite, zU);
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

    @Override // n6.e
    public void j(n6.e.a aVar) {
        this.i.c(aVar);
    }

    @Override // n6.e
    public void k(float f2) {
        this.a.setAuxEffectSendLevel(f2);
    }

    @Override // n6.e
    public boolean l() {
        return this.a.isOffloadedPlayback();
    }

    @Override // n6.e
    public long m() {
        return this.a.getBufferSizeInFrames();
    }

    @Override // n6.e
    public void pause() {
        this.e.m();
        if (!this.j || l()) {
            this.a.pause();
        }
    }

    @Override // n6.e
    public void play() {
        this.e.p();
        if (!this.j || l()) {
            this.a.play();
        }
    }

    @Override // n6.e
    public void release() {
        if (this.e.h()) {
            this.a.pause();
        }
        if (l()) {
            ((f) com.google.common.base.s.s(this.h)).b();
        }
        d dVar = this.d;
        if (dVar != null) {
            dVar.f();
            this.d = null;
        }
        w(this.a, this.i);
    }

    @Override // n6.e
    public void setPreferredDevice(AudioDeviceInfo audioDeviceInfo) {
        this.a.setPreferredDevice(audioDeviceInfo);
    }

    @Override // n6.e
    public void setVolume(float f2) {
        this.a.setVolume(f2);
    }

    @Override // n6.e
    public void stop() {
        if (this.j) {
            return;
        }
        this.j = true;
        this.e.g(s());
        this.a.stop();
        this.n = 0;
    }
}
