package androidx.media3.exoplayer.mediacodec;

import M0.C1466a;
import M0.G;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: AsynchronousMediaCodecCallback.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class e extends MediaCodec.Callback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HandlerThread f20267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f20268c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private MediaFormat f20273h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MediaFormat f20274i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MediaCodec.CodecException f20275j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MediaCodec.CryptoException f20276k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f20277l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f20278m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private IllegalStateException f20279n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private h.c f20280o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f20266a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final S.e f20269d = new S.e();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final S.e f20270e = new S.e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayDeque<MediaCodec.BufferInfo> f20271f = new ArrayDeque<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayDeque<MediaFormat> f20272g = new ArrayDeque<>();

    e(HandlerThread handlerThread) {
        this.f20267b = handlerThread;
    }

    private void b(MediaFormat mediaFormat) {
        this.f20270e.a(-2);
        this.f20272g.add(mediaFormat);
    }

    private void f() {
        if (!this.f20272g.isEmpty()) {
            this.f20274i = this.f20272g.getLast();
        }
        this.f20269d.b();
        this.f20270e.b();
        this.f20271f.clear();
        this.f20272g.clear();
    }

    private boolean i() {
        return this.f20277l > 0 || this.f20278m;
    }

    private void j() {
        k();
        m();
        l();
    }

    private void k() {
        IllegalStateException illegalStateException = this.f20279n;
        if (illegalStateException == null) {
            return;
        }
        this.f20279n = null;
        throw illegalStateException;
    }

    private void l() {
        MediaCodec.CryptoException cryptoException = this.f20276k;
        if (cryptoException == null) {
            return;
        }
        this.f20276k = null;
        throw cryptoException;
    }

    private void m() {
        MediaCodec.CodecException codecException = this.f20275j;
        if (codecException == null) {
            return;
        }
        this.f20275j = null;
        throw codecException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        synchronized (this.f20266a) {
            try {
                if (this.f20278m) {
                    return;
                }
                long j10 = this.f20277l - 1;
                this.f20277l = j10;
                if (j10 > 0) {
                    return;
                }
                if (j10 < 0) {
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
        synchronized (this.f20266a) {
            this.f20279n = illegalStateException;
        }
    }

    public int c() {
        synchronized (this.f20266a) {
            try {
                j();
                int iE = -1;
                if (i()) {
                    return -1;
                }
                if (!this.f20269d.d()) {
                    iE = this.f20269d.e();
                }
                return iE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int d(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f20266a) {
            try {
                j();
                if (i()) {
                    return -1;
                }
                if (this.f20270e.d()) {
                    return -1;
                }
                int iE = this.f20270e.e();
                if (iE >= 0) {
                    C1466a.i(this.f20273h);
                    MediaCodec.BufferInfo bufferInfoRemove = this.f20271f.remove();
                    bufferInfo.set(bufferInfoRemove.offset, bufferInfoRemove.size, bufferInfoRemove.presentationTimeUs, bufferInfoRemove.flags);
                } else if (iE == -2) {
                    this.f20273h = this.f20272g.remove();
                }
                return iE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e() {
        synchronized (this.f20266a) {
            this.f20277l++;
            ((Handler) G.h(this.f20268c)).post(new Runnable() { // from class: androidx.media3.exoplayer.mediacodec.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f20265a.n();
                }
            });
        }
    }

    public MediaFormat g() {
        MediaFormat mediaFormat;
        synchronized (this.f20266a) {
            try {
                mediaFormat = this.f20273h;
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
        C1466a.g(this.f20268c == null);
        this.f20267b.start();
        Handler handler = new Handler(this.f20267b.getLooper());
        mediaCodec.setCallback(this, handler);
        this.f20268c = handler;
    }

    @Override // android.media.MediaCodec.Callback
    public void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.f20266a) {
            this.f20276k = cryptoException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f20266a) {
            this.f20275j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i10) {
        synchronized (this.f20266a) {
            try {
                this.f20269d.a(i10);
                h.c cVar = this.f20280o;
                if (cVar != null) {
                    cVar.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f20266a) {
            try {
                MediaFormat mediaFormat = this.f20274i;
                if (mediaFormat != null) {
                    b(mediaFormat);
                    this.f20274i = null;
                }
                this.f20270e.a(i10);
                this.f20271f.add(bufferInfo);
                h.c cVar = this.f20280o;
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
        synchronized (this.f20266a) {
            b(mediaFormat);
            this.f20274i = null;
        }
    }

    public void p(h.c cVar) {
        synchronized (this.f20266a) {
            this.f20280o = cVar;
        }
    }

    public void q() {
        synchronized (this.f20266a) {
            this.f20278m = true;
            this.f20267b.quit();
            f();
        }
    }
}
