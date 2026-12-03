package androidx.media3.exoplayer.mediacodec;

import N0.C0574a;
import N0.G;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: AsynchronousMediaCodecCallback.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class e extends MediaCodec.Callback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HandlerThread f10915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f10916c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private MediaFormat f10921h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MediaFormat f10922i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MediaCodec.CodecException f10923j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MediaCodec.CryptoException f10924k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f10925l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f10926m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private IllegalStateException f10927n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private h.c f10928o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f10914a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final S.e f10917d = new S.e();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final S.e f10918e = new S.e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayDeque<MediaCodec.BufferInfo> f10919f = new ArrayDeque<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayDeque<MediaFormat> f10920g = new ArrayDeque<>();

    e(HandlerThread handlerThread) {
        this.f10915b = handlerThread;
    }

    private void b(MediaFormat mediaFormat) {
        this.f10918e.a(-2);
        this.f10920g.add(mediaFormat);
    }

    private void f() {
        if (!this.f10920g.isEmpty()) {
            this.f10922i = this.f10920g.getLast();
        }
        this.f10917d.b();
        this.f10918e.b();
        this.f10919f.clear();
        this.f10920g.clear();
    }

    private boolean i() {
        return this.f10925l > 0 || this.f10926m;
    }

    private void j() {
        k();
        m();
        l();
    }

    private void k() {
        IllegalStateException illegalStateException = this.f10927n;
        if (illegalStateException == null) {
            return;
        }
        this.f10927n = null;
        throw illegalStateException;
    }

    private void l() {
        MediaCodec.CryptoException cryptoException = this.f10924k;
        if (cryptoException == null) {
            return;
        }
        this.f10924k = null;
        throw cryptoException;
    }

    private void m() {
        MediaCodec.CodecException codecException = this.f10923j;
        if (codecException == null) {
            return;
        }
        this.f10923j = null;
        throw codecException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        synchronized (this.f10914a) {
            try {
                if (this.f10926m) {
                    return;
                }
                long j5 = this.f10925l - 1;
                this.f10925l = j5;
                if (j5 > 0) {
                    return;
                }
                if (j5 < 0) {
                    o(new IllegalStateException());
                } else {
                    f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void o(IllegalStateException illegalStateException) {
        synchronized (this.f10914a) {
            this.f10927n = illegalStateException;
        }
    }

    public int c() {
        synchronized (this.f10914a) {
            try {
                j();
                int iE = -1;
                if (i()) {
                    return -1;
                }
                if (!this.f10917d.d()) {
                    iE = this.f10917d.e();
                }
                return iE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int d(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f10914a) {
            try {
                j();
                if (i()) {
                    return -1;
                }
                if (this.f10918e.d()) {
                    return -1;
                }
                int iE = this.f10918e.e();
                if (iE >= 0) {
                    C0574a.i(this.f10921h);
                    MediaCodec.BufferInfo bufferInfoRemove = this.f10919f.remove();
                    bufferInfo.set(bufferInfoRemove.offset, bufferInfoRemove.size, bufferInfoRemove.presentationTimeUs, bufferInfoRemove.flags);
                } else if (iE == -2) {
                    this.f10921h = this.f10920g.remove();
                }
                return iE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e() {
        synchronized (this.f10914a) {
            this.f10925l++;
            ((Handler) G.h(this.f10916c)).post(new Runnable() { // from class: androidx.media3.exoplayer.mediacodec.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f10913a.n();
                }
            });
        }
    }

    public MediaFormat g() {
        MediaFormat mediaFormat;
        synchronized (this.f10914a) {
            try {
                mediaFormat = this.f10921h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    public void h(MediaCodec mediaCodec) {
        C0574a.g(this.f10916c == null);
        this.f10915b.start();
        Handler handler = new Handler(this.f10915b.getLooper());
        mediaCodec.setCallback(this, handler);
        this.f10916c = handler;
    }

    @Override // android.media.MediaCodec.Callback
    public void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.f10914a) {
            this.f10924k = cryptoException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f10914a) {
            this.f10923j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i5) {
        synchronized (this.f10914a) {
            try {
                this.f10917d.a(i5);
                h.c cVar = this.f10928o;
                if (cVar != null) {
                    cVar.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i5, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f10914a) {
            try {
                MediaFormat mediaFormat = this.f10922i;
                if (mediaFormat != null) {
                    b(mediaFormat);
                    this.f10922i = null;
                }
                this.f10918e.a(i5);
                this.f10919f.add(bufferInfo);
                h.c cVar = this.f10928o;
                if (cVar != null) {
                    cVar.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f10914a) {
            b(mediaFormat);
            this.f10922i = null;
        }
    }

    public void p(h.c cVar) {
        synchronized (this.f10914a) {
            this.f10928o = cVar;
        }
    }

    public void q() {
        synchronized (this.f10914a) {
            this.f10926m = true;
            this.f10915b.quit();
            f();
        }
    }
}
