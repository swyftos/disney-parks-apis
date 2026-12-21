package androidx.media3.exoplayer.mediacodec;

import M0.C1466a;
import M0.C1471f;
import M0.G;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: AsynchronousMediaCodecBufferEnqueuer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class c implements i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ArrayDeque<b> f20250g = new ArrayDeque<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f20251h = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f20252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HandlerThread f20253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f20254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicReference<RuntimeException> f20255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C1471f f20256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f20257f;

    /* JADX INFO: compiled from: AsynchronousMediaCodecBufferEnqueuer.java */
    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            c.this.j(message);
        }
    }

    /* JADX INFO: compiled from: AsynchronousMediaCodecBufferEnqueuer.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f20259a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f20260b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f20261c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final MediaCodec.CryptoInfo f20262d = new MediaCodec.CryptoInfo();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f20263e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f20264f;

        b() {
        }

        public void a(int i10, int i11, int i12, long j10, int i13) {
            this.f20259a = i10;
            this.f20260b = i11;
            this.f20261c = i12;
            this.f20263e = j10;
            this.f20264f = i13;
        }
    }

    public c(MediaCodec mediaCodec, HandlerThread handlerThread) {
        this(mediaCodec, handlerThread, new C1471f());
    }

    private void f() throws InterruptedException {
        this.f20256e.c();
        ((Handler) C1466a.e(this.f20254c)).obtainMessage(3).sendToTarget();
        this.f20256e.a();
    }

    private static void g(P0.c cVar, MediaCodec.CryptoInfo cryptoInfo) {
        cryptoInfo.numSubSamples = cVar.f9674f;
        cryptoInfo.numBytesOfClearData = i(cVar.f9672d, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = i(cVar.f9673e, cryptoInfo.numBytesOfEncryptedData);
        cryptoInfo.key = (byte[]) C1466a.e(h(cVar.f9670b, cryptoInfo.key));
        cryptoInfo.iv = (byte[]) C1466a.e(h(cVar.f9669a, cryptoInfo.iv));
        cryptoInfo.mode = cVar.f9671c;
        if (G.f7399a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(cVar.f9675g, cVar.f9676h));
        }
    }

    private static byte[] h(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < bArr.length) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    private static int[] i(int[] iArr, int[] iArr2) {
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < iArr.length) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0059  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public void j(Message message) {
        b bVar;
        b bVar2;
        int i10 = message.what;
        if (i10 != 1) {
            if (i10 != 2) {
                bVar2 = null;
                if (i10 == 3) {
                    this.f20256e.e();
                } else if (i10 != 4) {
                    O.d.a(this.f20255d, null, new IllegalStateException(String.valueOf(message.what)));
                } else {
                    m((Bundle) message.obj);
                }
            } else {
                bVar = (b) message.obj;
                l(bVar.f20259a, bVar.f20260b, bVar.f20262d, bVar.f20263e, bVar.f20264f);
            }
            if (bVar2 != null) {
                p(bVar2);
            }
        }
        bVar = (b) message.obj;
        k(bVar.f20259a, bVar.f20260b, bVar.f20261c, bVar.f20263e, bVar.f20264f);
        bVar2 = bVar;
        if (bVar2 != null) {
            p(bVar2);
        }
    }

    private void k(int i10, int i11, int i12, long j10, int i13) {
        try {
            this.f20252a.queueInputBuffer(i10, i11, i12, j10, i13);
        } catch (RuntimeException e10) {
            O.d.a(this.f20255d, null, e10);
        }
    }

    private void l(int i10, int i11, MediaCodec.CryptoInfo cryptoInfo, long j10, int i12) {
        try {
            synchronized (f20251h) {
                this.f20252a.queueSecureInputBuffer(i10, i11, cryptoInfo, j10, i12);
            }
        } catch (RuntimeException e10) {
            O.d.a(this.f20255d, null, e10);
        }
    }

    private void m(Bundle bundle) {
        try {
            this.f20252a.setParameters(bundle);
        } catch (RuntimeException e10) {
            O.d.a(this.f20255d, null, e10);
        }
    }

    private void n() throws InterruptedException {
        ((Handler) C1466a.e(this.f20254c)).removeCallbacksAndMessages(null);
        f();
    }

    private static b o() {
        ArrayDeque<b> arrayDeque = f20250g;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new b();
                }
                return arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void p(b bVar) {
        ArrayDeque<b> arrayDeque = f20250g;
        synchronized (arrayDeque) {
            arrayDeque.add(bVar);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void a() {
        RuntimeException andSet = this.f20255d.getAndSet(null);
        if (andSet != null) {
            throw andSet;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void b(int i10, int i11, int i12, long j10, int i13) {
        a();
        b bVarO = o();
        bVarO.a(i10, i11, i12, j10, i13);
        ((Handler) G.h(this.f20254c)).obtainMessage(1, bVarO).sendToTarget();
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void c(Bundle bundle) {
        a();
        ((Handler) G.h(this.f20254c)).obtainMessage(4, bundle).sendToTarget();
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void d(int i10, int i11, P0.c cVar, long j10, int i12) {
        a();
        b bVarO = o();
        bVarO.a(i10, i11, 0, j10, i12);
        g(cVar, bVarO.f20262d);
        ((Handler) G.h(this.f20254c)).obtainMessage(2, bVarO).sendToTarget();
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void flush() {
        if (this.f20257f) {
            try {
                n();
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e10);
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void shutdown() {
        if (this.f20257f) {
            flush();
            this.f20253b.quit();
        }
        this.f20257f = false;
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void start() {
        if (this.f20257f) {
            return;
        }
        this.f20253b.start();
        this.f20254c = new a(this.f20253b.getLooper());
        this.f20257f = true;
    }

    c(MediaCodec mediaCodec, HandlerThread handlerThread, C1471f c1471f) {
        this.f20252a = mediaCodec;
        this.f20253b = handlerThread;
        this.f20256e = c1471f;
        this.f20255d = new AtomicReference<>();
    }
}
