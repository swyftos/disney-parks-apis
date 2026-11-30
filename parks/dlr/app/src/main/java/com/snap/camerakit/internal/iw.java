package com.snap.camerakit.internal;

import android.media.MediaCodec;
import android.os.HandlerThread;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class iw {
    public static final ArrayDeque g = new ArrayDeque();
    public static final Object h = new Object();
    public final MediaCodec a;
    public final HandlerThread b;
    public hb c;
    public final AtomicReference d;
    public final ff0 e;
    public boolean f;

    public iw(MediaCodec mediaCodec, HandlerThread handlerThread) {
        ff0 ff0Var = new ff0();
        this.a = mediaCodec;
        this.b = handlerThread;
        this.e = ff0Var;
        this.d = new AtomicReference();
    }

    public static void c(tl tlVar) {
        ArrayDeque arrayDeque = g;
        synchronized (arrayDeque) {
            arrayDeque.add(tlVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    public static void d(iw iwVar, Message message) {
        tl tlVar;
        iwVar.getClass();
        int i = message.what;
        tl tlVar2 = null;
        if (i != 0) {
            if (i == 1) {
                tlVar = (tl) message.obj;
                int i2 = tlVar.a;
                MediaCodec.CryptoInfo cryptoInfo = tlVar.c;
                long j = tlVar.d;
                int i3 = tlVar.e;
                try {
                    synchronized (h) {
                        iwVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                    }
                } catch (RuntimeException e) {
                    a0.d1.a(iwVar.d, (Object) null, e);
                }
            } else if (i != 2) {
                a0.d1.a(iwVar.d, (Object) null, new IllegalStateException(String.valueOf(message.what)));
            } else {
                iwVar.e.b();
            }
            if (tlVar2 != null) {
                c(tlVar2);
            }
        }
        tlVar = (tl) message.obj;
        try {
            iwVar.a.queueInputBuffer(tlVar.a, 0, tlVar.b, tlVar.d, tlVar.e);
        } catch (RuntimeException e2) {
            a0.d1.a(iwVar.d, (Object) null, e2);
        }
        tlVar2 = tlVar;
        if (tlVar2 != null) {
            c(tlVar2);
        }
    }

    public static tl e() {
        ArrayDeque arrayDeque = g;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new tl();
                }
                return (tl) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a() {
        if (this.f) {
            try {
                hb hbVar = this.c;
                hbVar.getClass();
                hbVar.removeCallbacksAndMessages(null);
                ff0 ff0Var = this.e;
                synchronized (ff0Var) {
                    ff0Var.a = false;
                }
                hb hbVar2 = this.c;
                hbVar2.getClass();
                hbVar2.obtainMessage(2).sendToTarget();
                this.e.a();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    public final void b(int i, b54 b54Var, long j) {
        RuntimeException runtimeException = (RuntimeException) this.d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
        tl tlVarE = e();
        tlVarE.a = i;
        tlVarE.b = 0;
        tlVarE.d = j;
        tlVarE.e = 0;
        MediaCodec.CryptoInfo cryptoInfo = tlVarE.c;
        cryptoInfo.numSubSamples = b54Var.f;
        int[] iArr = b54Var.d;
        int[] iArrCopyOf = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArrCopyOf == null || iArrCopyOf.length < iArr.length) {
                iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArrCopyOf, 0, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArrCopyOf;
        int[] iArr2 = b54Var.e;
        int[] iArrCopyOf2 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr2 != null) {
            if (iArrCopyOf2 == null || iArrCopyOf2.length < iArr2.length) {
                iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
            } else {
                System.arraycopy(iArr2, 0, iArrCopyOf2, 0, iArr2.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArrCopyOf2;
        byte[] bArr = b54Var.b;
        byte[] bArrCopyOf = cryptoInfo.key;
        if (bArr != null) {
            if (bArrCopyOf == null || bArrCopyOf.length < bArr.length) {
                bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            } else {
                System.arraycopy(bArr, 0, bArrCopyOf, 0, bArr.length);
            }
        }
        bArrCopyOf.getClass();
        cryptoInfo.key = bArrCopyOf;
        byte[] bArr2 = b54Var.a;
        byte[] bArrCopyOf2 = cryptoInfo.iv;
        if (bArr2 != null) {
            if (bArrCopyOf2 == null || bArrCopyOf2.length < bArr2.length) {
                bArrCopyOf2 = Arrays.copyOf(bArr2, bArr2.length);
            } else {
                System.arraycopy(bArr2, 0, bArrCopyOf2, 0, bArr2.length);
            }
        }
        bArrCopyOf2.getClass();
        cryptoInfo.iv = bArrCopyOf2;
        cryptoInfo.mode = b54Var.c;
        if (up3.a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(0, 0));
        }
        this.c.obtainMessage(1, tlVarE).sendToTarget();
    }
}
