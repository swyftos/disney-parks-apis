package com.snap.camerakit.internal;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q60 extends MediaCodec.Callback {
    public final HandlerThread b;
    public Handler c;
    public MediaFormat h;
    public MediaFormat i;
    public MediaCodec.CodecException j;
    public long k;
    public boolean l;
    public IllegalStateException m;
    public final Object a = new Object();
    public final pg1 d = new pg1();
    public final pg1 e = new pg1();
    public final ArrayDeque f = new ArrayDeque();
    public final ArrayDeque g = new ArrayDeque();

    public q60(HandlerThread handlerThread) {
        this.b = handlerThread;
    }

    public final int a(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.a) {
            try {
                if (this.k <= 0 && !this.l) {
                    IllegalStateException illegalStateException = this.m;
                    if (illegalStateException != null) {
                        this.m = null;
                        throw illegalStateException;
                    }
                    MediaCodec.CodecException codecException = this.j;
                    if (codecException != null) {
                        this.j = null;
                        throw codecException;
                    }
                    pg1 pg1Var = this.e;
                    int i = pg1Var.c;
                    if (i == 0) {
                        return -1;
                    }
                    if (i == 0) {
                        throw new NoSuchElementException();
                    }
                    int[] iArr = pg1Var.d;
                    int i2 = pg1Var.a;
                    int i3 = iArr[i2];
                    pg1Var.a = (i2 + 1) & pg1Var.e;
                    pg1Var.c = i - 1;
                    if (i3 >= 0) {
                        if (this.h == null) {
                            throw new IllegalStateException();
                        }
                        MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) this.f.remove();
                        bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                    } else if (i3 == -2) {
                        this.h = (MediaFormat) this.g.remove();
                    }
                    return i3;
                }
                return -1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(final MediaCodec mediaCodec) {
        synchronized (this.a) {
            this.k++;
            Handler handler = this.c;
            int i = up3.a;
            handler.post(new Runnable() { // from class: com.snap.camerakit.internal.j60
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.e(mediaCodec);
                }
            });
        }
    }

    public final void c(IllegalStateException illegalStateException) {
        synchronized (this.a) {
            this.m = illegalStateException;
        }
    }

    public final void d(MediaCodec mediaCodec) {
        if (this.c != null) {
            throw new IllegalStateException();
        }
        this.b.start();
        Handler handler = new Handler(this.b.getLooper());
        mediaCodec.setCallback(this, handler);
        this.c = handler;
    }

    public final void e(MediaCodec mediaCodec) {
        synchronized (this.a) {
            try {
                if (this.l) {
                    return;
                }
                long j = this.k - 1;
                this.k = j;
                if (j > 0) {
                    return;
                }
                if (j < 0) {
                    c(new IllegalStateException());
                    return;
                }
                if (!this.g.isEmpty()) {
                    this.i = (MediaFormat) this.g.getLast();
                }
                pg1 pg1Var = this.d;
                pg1Var.a = 0;
                pg1Var.b = -1;
                pg1Var.c = 0;
                pg1 pg1Var2 = this.e;
                pg1Var2.a = 0;
                pg1Var2.b = -1;
                pg1Var2.c = 0;
                this.f.clear();
                this.g.clear();
                this.j = null;
                if (mediaCodec != null) {
                    try {
                        mediaCodec.start();
                    } catch (IllegalStateException e) {
                        c(e);
                    } catch (Exception e2) {
                        c(new IllegalStateException(e2));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.a) {
            this.j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
        synchronized (this.a) {
            this.d.a(i);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.a) {
            try {
                MediaFormat mediaFormat = this.i;
                if (mediaFormat != null) {
                    this.e.a(-2);
                    this.g.add(mediaFormat);
                    this.i = null;
                }
                this.e.a(i);
                this.f.add(bufferInfo);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.a) {
            this.e.a(-2);
            this.g.add(mediaFormat);
            this.i = null;
        }
    }
}
