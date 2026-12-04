package androidx.media3.exoplayer.mediacodec;

import N0.C0574a;
import N0.C0579f;
import N0.G;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class c implements i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ArrayDeque<b> f10898g = new ArrayDeque<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f10899h = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f10900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HandlerThread f10901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f10902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicReference<RuntimeException> f10903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C0579f f10904e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f10905f;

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
        public int f10907a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f10908b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f10909c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final MediaCodec.CryptoInfo f10910d = new MediaCodec.CryptoInfo();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f10911e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f10912f;

        b() {
        }

        public void a(int i5, int i6, int i7, long j5, int i8) {
            this.f10907a = i5;
            this.f10908b = i6;
            this.f10909c = i7;
            this.f10911e = j5;
            this.f10912f = i8;
        }
    }

    public c(MediaCodec mediaCodec, HandlerThread handlerThread) {
        this(mediaCodec, handlerThread, new C0579f());
    }

    private void f() throws InterruptedException {
        this.f10904e.c();
        ((Handler) C0574a.e(this.f10902c)).obtainMessage(3).sendToTarget();
        this.f10904e.a();
    }

    private static void g(Q0.c cVar, MediaCodec.CryptoInfo cryptoInfo) {
        cryptoInfo.numSubSamples = cVar.f3735f;
        cryptoInfo.numBytesOfClearData = i(cVar.f3733d, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = i(cVar.f3734e, cryptoInfo.numBytesOfEncryptedData);
        cryptoInfo.key = (byte[]) C0574a.e(h(cVar.f3731b, cryptoInfo.key));
        cryptoInfo.iv = (byte[]) C0574a.e(h(cVar.f3730a, cryptoInfo.iv));
        cryptoInfo.mode = cVar.f3732c;
        if (G.f3052a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(cVar.f3736g, cVar.f3737h));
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
        int i5 = message.what;
        if (i5 != 1) {
            if (i5 != 2) {
                bVar2 = null;
                if (i5 == 3) {
                    this.f10904e.e();
                } else if (i5 != 4) {
                    O.d.a(this.f10903d, null, new IllegalStateException(String.valueOf(message.what)));
                } else {
                    m((Bundle) message.obj);
                }
            } else {
                bVar = (b) message.obj;
                l(bVar.f10907a, bVar.f10908b, bVar.f10910d, bVar.f10911e, bVar.f10912f);
            }
            if (bVar2 != null) {
                p(bVar2);
            }
        }
        bVar = (b) message.obj;
        k(bVar.f10907a, bVar.f10908b, bVar.f10909c, bVar.f10911e, bVar.f10912f);
        bVar2 = bVar;
        if (bVar2 != null) {
            p(bVar2);
        }
    }

    private void k(int i5, int i6, int i7, long j5, int i8) {
        try {
            this.f10900a.queueInputBuffer(i5, i6, i7, j5, i8);
        } catch (RuntimeException e5) {
            O.d.a(this.f10903d, null, e5);
        }
    }

    private void l(int i5, int i6, MediaCodec.CryptoInfo cryptoInfo, long j5, int i7) {
        try {
            synchronized (f10899h) {
                this.f10900a.queueSecureInputBuffer(i5, i6, cryptoInfo, j5, i7);
            }
        } catch (RuntimeException e5) {
            O.d.a(this.f10903d, null, e5);
        }
    }

    private void m(Bundle bundle) {
        try {
            this.f10900a.setParameters(bundle);
        } catch (RuntimeException e5) {
            O.d.a(this.f10903d, null, e5);
        }
    }

    private void n() throws InterruptedException {
        ((Handler) C0574a.e(this.f10902c)).removeCallbacksAndMessages(null);
        f();
    }

    private static b o() {
        ArrayDeque<b> arrayDeque = f10898g;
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
        ArrayDeque<b> arrayDeque = f10898g;
        synchronized (arrayDeque) {
            arrayDeque.add(bVar);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void a() {
        RuntimeException andSet = this.f10903d.getAndSet(null);
        if (andSet != null) {
            throw andSet;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void b(int i5, int i6, int i7, long j5, int i8) {
        a();
        b bVarO = o();
        bVarO.a(i5, i6, i7, j5, i8);
        ((Handler) G.h(this.f10902c)).obtainMessage(1, bVarO).sendToTarget();
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void c(Bundle bundle) {
        a();
        ((Handler) G.h(this.f10902c)).obtainMessage(4, bundle).sendToTarget();
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void d(int i5, int i6, Q0.c cVar, long j5, int i7) {
        a();
        b bVarO = o();
        bVarO.a(i5, i6, 0, j5, i7);
        g(cVar, bVarO.f10910d);
        ((Handler) G.h(this.f10902c)).obtainMessage(2, bVarO).sendToTarget();
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void flush() {
        if (this.f10905f) {
            try {
                n();
            } catch (InterruptedException e5) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e5);
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void shutdown() {
        if (this.f10905f) {
            flush();
            this.f10901b.quit();
        }
        this.f10905f = false;
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void start() {
        if (this.f10905f) {
            return;
        }
        this.f10901b.start();
        this.f10902c = new a(this.f10901b.getLooper());
        this.f10905f = true;
    }

    c(MediaCodec mediaCodec, HandlerThread handlerThread, C0579f c0579f) {
        this.f10900a = mediaCodec;
        this.f10901b = handlerThread;
        this.f10904e = c0579f;
        this.f10903d = new AtomicReference<>();
    }
}
