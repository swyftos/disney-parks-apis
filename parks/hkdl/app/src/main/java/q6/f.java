package q6;

import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class f implements n {
    private static final ArrayDeque<b> g = new ArrayDeque<>();
    private static final Object h = new Object();
    private final MediaCodec a;
    private final HandlerThread b;
    private Handler c;
    private final AtomicReference<RuntimeException> d;
    private final z5.l e;
    private boolean f;

    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            f.this.j(message);
        }
    }

    private static class b {
        public int a;
        public int b;
        public int c;
        public final MediaCodec.CryptoInfo d = new MediaCodec.CryptoInfo();
        public long e;
        public int f;

        b() {
        }

        public void a(int i, int i2, int i3, long j, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.e = j;
            this.f = i4;
        }
    }

    public f(MediaCodec mediaCodec, HandlerThread handlerThread) {
        this(mediaCodec, handlerThread, new z5.l());
    }

    private void f() throws InterruptedException {
        this.e.e();
        ((Handler) com.google.common.base.p.s(this.c)).obtainMessage(3).sendToTarget();
        this.e.a();
    }

    private static void g(e6.c cVar, MediaCodec.CryptoInfo cryptoInfo) {
        cryptoInfo.numSubSamples = cVar.f;
        cryptoInfo.numBytesOfClearData = i(cVar.d, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = i(cVar.e, cryptoInfo.numBytesOfEncryptedData);
        cryptoInfo.key = (byte[]) com.google.common.base.p.s(h(cVar.b, cryptoInfo.key));
        cryptoInfo.iv = (byte[]) com.google.common.base.p.s(h(cVar.a, cryptoInfo.iv));
        cryptoInfo.mode = cVar.c;
        cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(cVar.g, cVar.h));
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
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                bVar2 = null;
                if (i == 3) {
                    this.e.g();
                } else if (i != 4) {
                    androidx.camera.view.i.a(this.d, (Object) null, new IllegalStateException(String.valueOf(message.what)));
                } else {
                    m((Bundle) message.obj);
                }
            } else {
                bVar = (b) message.obj;
                l(bVar.a, bVar.b, bVar.d, bVar.e, bVar.f);
            }
            if (bVar2 != null) {
                p(bVar2);
            }
        }
        bVar = (b) message.obj;
        k(bVar.a, bVar.b, bVar.c, bVar.e, bVar.f);
        bVar2 = bVar;
        if (bVar2 != null) {
            p(bVar2);
        }
    }

    private void k(int i, int i2, int i3, long j, int i4) {
        try {
            this.a.queueInputBuffer(i, i2, i3, j, i4);
        } catch (RuntimeException e) {
            androidx.camera.view.i.a(this.d, (Object) null, e);
        }
    }

    private void l(int i, int i2, MediaCodec.CryptoInfo cryptoInfo, long j, int i3) {
        try {
            synchronized (h) {
                this.a.queueSecureInputBuffer(i, i2, cryptoInfo, j, i3);
            }
        } catch (RuntimeException e) {
            androidx.camera.view.i.a(this.d, (Object) null, e);
        }
    }

    private void m(Bundle bundle) {
        try {
            this.a.setParameters(bundle);
        } catch (RuntimeException e) {
            androidx.camera.view.i.a(this.d, (Object) null, e);
        }
    }

    private void n() throws InterruptedException {
        ((Handler) com.google.common.base.p.s(this.c)).removeCallbacksAndMessages(null);
        f();
    }

    private static b o() {
        ArrayDeque<b> arrayDeque = g;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new b();
                }
                return arrayDeque.removeFirst();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static void p(b bVar) {
        ArrayDeque<b> arrayDeque = g;
        synchronized (arrayDeque) {
            arrayDeque.add(bVar);
        }
    }

    @Override // q6.n
    public void a(Bundle bundle) {
        d();
        ((Handler) t0.i(this.c)).obtainMessage(4, bundle).sendToTarget();
    }

    @Override // q6.n
    public void b(int i, int i2, e6.c cVar, long j, int i3) {
        d();
        b bVarO = o();
        bVarO.a(i, i2, 0, j, i3);
        g(cVar, bVarO.d);
        ((Handler) t0.i(this.c)).obtainMessage(2, bVarO).sendToTarget();
    }

    @Override // q6.n
    public void c(int i, int i2, int i3, long j, int i4) {
        d();
        b bVarO = o();
        bVarO.a(i, i2, i3, j, i4);
        ((Handler) t0.i(this.c)).obtainMessage(1, bVarO).sendToTarget();
    }

    @Override // q6.n
    public void d() {
        RuntimeException andSet = this.d.getAndSet(null);
        if (andSet != null) {
            throw andSet;
        }
    }

    @Override // q6.n
    public void flush() {
        if (this.f) {
            try {
                n();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    @Override // q6.n
    public void shutdown() {
        if (this.f) {
            flush();
            this.b.quit();
        }
        this.f = false;
    }

    @Override // q6.n
    public void start() {
        if (this.f) {
            return;
        }
        this.b.start();
        this.c = new a(this.b.getLooper());
        this.f = true;
    }

    f(MediaCodec mediaCodec, HandlerThread handlerThread, z5.l lVar) {
        this.a = mediaCodec;
        this.b = handlerThread;
        this.e = lVar;
        this.d = new AtomicReference<>();
    }
}
