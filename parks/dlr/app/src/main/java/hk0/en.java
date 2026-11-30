package hk0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import com.snap.camerakit.internal.n36;
import java.nio.ByteBuffer;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class en extends uk {
    public final m3 d;
    public k8 e;
    public final kg f;
    public q6 g;
    public long h;
    public long i;
    public final boolean j;
    public final boolean k;
    public final go l;
    public final boolean m;
    public final df n;
    public final df o;
    public final df p;
    public final long q;
    public long r;
    public int s;

    public en(jf jfVar, kg kgVar, go goVar, boolean z, boolean z2) {
        df dfVar;
        df dfVar2;
        super(jfVar);
        this.g = q6.UNDEFINED;
        this.h = -1L;
        this.i = 0L;
        this.s = 0;
        this.d = new m3("Encoder", jfVar);
        m3.b("config=%s", goVar);
        this.e = null;
        this.f = kgVar;
        this.l = goVar;
        this.j = z;
        this.m = z2;
        this.q = 500000L;
        this.k = false;
        if (z2) {
            dfVar = new df(n36.CANVAS_API_DISCOVERABLE_API_QUERY_FIELD_NUMBER);
            this.n = dfVar;
            this.o = new df(n36.CANVAS_API_DISCOVERABLE_API_QUERY_FIELD_NUMBER);
            dfVar2 = new df(n36.CANVAS_API_DISCOVERABLE_API_QUERY_FIELD_NUMBER);
        } else {
            dfVar = new df();
            this.n = dfVar;
            this.o = new df();
            dfVar2 = new df();
        }
        this.p = dfVar2;
    }

    public static kg f(jf jfVar, go goVar) throws to {
        Exception exc;
        MediaCodec mediaCodecB;
        try {
            mediaCodecB = pl.a.b(goVar);
            try {
                kk kkVar = new kk(goVar.b);
                return new kg(jfVar, new h8(mediaCodecB), dd.ENCODER, kkVar, 0);
            } catch (Exception e) {
                exc = e;
                if (mediaCodecB != null) {
                    ih.b(mediaCodecB);
                }
                throw new to(exc);
            }
        } catch (Exception e2) {
            exc = e2;
            mediaCodecB = null;
        }
    }

    @Override // hk0.uk
    public void d() {
        boolean z;
        synchronized (this) {
            z = this.c;
        }
        if (!z) {
            try {
                this.f.w();
                this.f.t();
            } catch (Throwable th) {
                this.f.t();
                throw th;
            }
        }
        super.d();
    }

    public abstract q6 e(MediaFormat mediaFormat);

    public final uj g(long j) throws in, yf {
        boolean z;
        long jElapsedRealtime;
        int iRoundToInt;
        boolean z2;
        q6 q6Var = this.g;
        q6 q6Var2 = q6.UNDEFINED;
        if (q6Var != q6Var2) {
            w3 w3Var = (w3) this.e;
            synchronized (w3Var) {
                z2 = w3Var.g != s5.NOT_INIT;
            }
            if (!z2) {
                m3 m3Var = this.d;
                Object[] args = {this.g.name()};
                m3Var.getClass();
                Intrinsics.checkNotNullParameter("Muxer is not initialized, returning. output track %s ", "message");
                Intrinsics.checkNotNullParameter(args, "args");
                return uj.NO_OP;
            }
        }
        if (this.g != q6Var2) {
            this.e.getClass();
        }
        int iD = this.f.d(j);
        ByteBuffer byteBufferA = null;
        if (iD < 0) {
            kg kgVar = this.f;
            int iRoundToInt2 = -1;
            if (iD == -1) {
                Object[] args2 = new Object[0];
                kgVar.a.getClass();
                Intrinsics.checkNotNullParameter("no decoder output buffer", "message");
                Intrinsics.checkNotNullParameter(args2, "args");
            } else {
                m3 m3Var2 = kgVar.a;
                Object[] objArr = {Integer.valueOf(iD)};
                m3Var2.getClass();
                m3.b("handleDequeueError: %d", objArr);
                if (iD == -3) {
                    Object[] args3 = new Object[0];
                    kgVar.a.getClass();
                    Intrinsics.checkNotNullParameter("output buffers changed in handleDequeueError", "message");
                    Intrinsics.checkNotNullParameter(args3, "args");
                }
                if (iD == -2) {
                    m3 m3Var3 = kgVar.a;
                    Object[] objArr2 = {kgVar.c.f()};
                    m3Var3.getClass();
                    m3.b("output format changed: %s", objArr2);
                }
            }
            if (iD == -2) {
                kg kgVar2 = this.f;
                Object[] args4 = new Object[0];
                kgVar2.a.getClass();
                Intrinsics.checkNotNullParameter("touching codec at getOutputFormat", "message");
                Intrinsics.checkNotNullParameter(args4, "args");
                try {
                    MediaFormat mediaFormatF = kgVar2.c.f();
                    String[] strArr = q1.a;
                    Intrinsics.checkNotNullParameter(mediaFormatF, "<this>");
                    Intrinsics.checkNotNullParameter(mediaFormatF, "<this>");
                    String string = mediaFormatF.getString("mime");
                    if (string != null ? StringsKt.startsWith$default(string, "video/", false, 2, (Object) null) : false) {
                        Intrinsics.checkNotNullParameter(mediaFormatF, "<this>");
                        if (mediaFormatF.containsKey("frame-rate")) {
                            try {
                                iRoundToInt = mediaFormatF.getInteger("frame-rate");
                            } catch (ClassCastException unused) {
                                iRoundToInt = MathKt.roundToInt(mediaFormatF.getFloat("frame-rate"));
                            }
                        } else {
                            iRoundToInt = -1;
                        }
                        if (iRoundToInt <= 0) {
                            MediaFormat mediaFormat = this.l.b;
                            Intrinsics.checkNotNullParameter(mediaFormat, "<this>");
                            if (mediaFormat.containsKey("frame-rate")) {
                                try {
                                    iRoundToInt2 = mediaFormat.getInteger("frame-rate");
                                } catch (ClassCastException unused2) {
                                    iRoundToInt2 = MathKt.roundToInt(mediaFormat.getFloat("frame-rate"));
                                }
                            }
                            mediaFormatF.setInteger("frame-rate", iRoundToInt2);
                            m3 m3Var4 = this.d;
                            Object[] objArr3 = {Integer.valueOf(iRoundToInt2)};
                            m3Var4.getClass();
                            m3.b("copy video output frame-rate from encoder config: %d", objArr3);
                        }
                    }
                    this.g = e(mediaFormatF);
                } catch (Exception e) {
                    throw kgVar2.e(il.CODEC_OTHER_OPERATIONS, e.getMessage(), e);
                }
            } else if (iD == -1) {
                return uj.NO_OP;
            }
            return uj.FRAME_PROCESSED;
        }
        kg kgVar3 = this.f;
        if ((kgVar3.f.flags & 2) != 0) {
            kgVar3.a.getClass();
            m3.b("buffer is codec config buffer", new Object[0]);
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.d.getClass();
            m3.b("encoder: codec config buffer", new Object[0]);
        } else {
            kg kgVar4 = this.f;
            MediaCodec.BufferInfo info = kgVar4.f;
            try {
                int iC = kgVar4.c(iD);
                if (iC >= 0) {
                    byteBufferA = kgVar4.c.a(iC);
                }
                ByteBuffer buffer = byteBufferA.duplicate();
                buffer.position(info.offset);
                buffer.limit(info.offset + info.size);
                long j2 = info.presentationTimeUs;
                long j3 = this.i;
                if (j2 < j3) {
                    this.s++;
                }
                if (!this.j || j2 >= j3) {
                    if (this.k) {
                        if (this.h == -1) {
                            this.h = j2;
                            m3 m3Var5 = this.d;
                            Object[] objArr4 = {Long.valueOf(j2)};
                            m3Var5.getClass();
                            m3.b("encoder: firstFrameTimeUs=%d", objArr4);
                        }
                        long j4 = info.presentationTimeUs - this.h;
                        info.presentationTimeUs = j4;
                        info.presentationTimeUs = Math.max(j4, this.i + 1);
                    }
                    this.i = info.presentationTimeUs;
                } else {
                    m3 m3Var6 = this.d;
                    Object[] objArr5 = {Long.valueOf(j3), Long.valueOf(info.presentationTimeUs)};
                    m3Var6.getClass();
                    m3.b("Encoder out of sync last: %d cur: %d", objArr5);
                    MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                    bufferInfo.set(info.offset, info.size, this.i, info.flags);
                    info = bufferInfo;
                }
                if ((info.flags & 1) != 0) {
                    this.r = info.presentationTimeUs;
                } else {
                    long j5 = this.l.f;
                    if (j5 != -1) {
                        long j6 = info.presentationTimeUs;
                        long j7 = this.r;
                        if (j6 - j7 >= j5 * 1000) {
                            m3 m3Var7 = this.d;
                            Object[] objArr6 = {Long.valueOf(j7), Long.valueOf(info.presentationTimeUs)};
                            m3Var7.getClass();
                            m3.b("request I Frame, last I-Frame timestamp:%d, current frame timestamp:%d", objArr6);
                            Bundle bundle = new Bundle();
                            bundle.putInt("request-sync", 0);
                            this.f.j(bundle);
                        }
                    }
                }
                if (this.m) {
                    this.n.a(info.presentationTimeUs / 1000);
                    this.p.a(SystemClock.elapsedRealtime());
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                } else {
                    jElapsedRealtime = 0;
                }
                if (info.size != 0) {
                    k8 k8Var = this.e;
                    q6 track = this.g;
                    Intrinsics.checkNotNullParameter(track, "track");
                    Intrinsics.checkNotNullParameter(buffer, "buffer");
                    Intrinsics.checkNotNullParameter(info, "info");
                    w3 w3Var2 = (w3) k8Var;
                    w3Var2.getClass();
                    if (!w3Var2.m.block(10000L)) {
                        throw new yf("The write condition is not opened while trying to write sample data to track: " + track + ", details: " + w3Var2.s());
                    }
                    synchronized (w3Var2) {
                        try {
                            s5 s5Var = w3Var2.g;
                            if (s5Var != s5.STARTED) {
                                w3Var2.a.getClass();
                                m3.b("Muxer not in started state during writing %s", s5Var);
                            } else if ((2 & info.flags) != 0) {
                                w3Var2.l(track, buffer, info);
                            } else {
                                w3Var2.k(track, info);
                                w3Var2.o(track, buffer, info);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                if (this.m) {
                    this.o.a(SystemClock.elapsedRealtime() - jElapsedRealtime);
                }
                if ((this.f.f.flags & 4) != 0) {
                    this.d.getClass();
                    m3.b("EOS", new Object[0]);
                    ((w3) this.e).j(this.g);
                    c();
                }
            } catch (Exception e2) {
                throw kgVar4.e(il.CODEC_GET_OUTPUT_BUFFER, e2.getMessage(), e2);
            }
        }
        this.f.p(iD);
        return uj.FRAME_PROCESSED;
    }

    public final HashMap h() {
        boolean z;
        synchronized (this) {
            z = this.c;
        }
        com.google.common.base.s.z(z, "getEncoderFrameMetrics() should be called after released");
        com.google.common.base.s.z(this.m, "frame metrics not enabled");
        HashMap map = new HashMap();
        map.put("presentation_time", this.n);
        map.put("encoder_write_to_muxer", this.o);
        map.put("encoder_frame_finished_encoding_time", this.p);
        return map;
    }

    public en(jf jfVar, go goVar, boolean z, boolean z2) {
        this(jfVar, f(jfVar, goVar), goVar, z, z2);
    }
}
