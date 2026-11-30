package hk0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.ConditionVariable;
import android.os.SystemClock;
import android.util.SparseBooleanArray;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class w3 implements k8 {
    public final m3 a;
    public final p8 b;
    public final ArrayList c;
    public final boolean d;
    public final boolean e;
    public final x f;
    public final int k;
    public final gb n;
    public final ia o;
    public final k9 p;
    public final long t;
    public final v1 z;
    public s5 g = s5.NOT_INIT;
    public long h = 0;
    public MediaFormat i = null;
    public MediaFormat j = null;
    public final ArrayList l = new ArrayList();
    public final ConditionVariable m = new ConditionVariable(true);
    public long r = -1;
    public long s = -1;
    public boolean u = false;
    public long v = 0;
    public long w = 0;
    public boolean x = false;
    public boolean y = false;
    public final SparseBooleanArray A = new SparseBooleanArray(2);
    public int B = 0;
    public int C = 0;
    public final x5 D = new x5();
    public final List q = null;

    public w3(jf jfVar, p7 p7Var, boolean z, int i, gb gbVar, ia iaVar, k9 k9Var, long j, v1 v1Var) throws to {
        this.a = new m3("Muxer", jfVar);
        this.n = (gb) com.google.common.base.s.s(gbVar);
        this.o = iaVar;
        this.p = k9Var;
        this.b = p7Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.z = v1Var;
        this.t = -1L;
        if (p7Var.a().size() > 1 && j != -1) {
            throw new to("Does not support defining maximum track duration for multi muxer");
        }
        try {
            arrayList.add(new u2(g((String) p7Var.a().get(0)), -1, -1, j));
            this.d = true;
            this.e = z;
            this.f = new x();
            if (i == 0 || i == 90 || i == 180 || i == 270) {
                this.k = i;
                m3.b("Configure media muxer done", new Object[0]);
            } else {
                m3.b("Rotation must be 0, 90, 180, or 270!", new Object[0]);
                throw new to("Muxer video rotation degree(" + i + ") error!");
            }
        } catch (IOException | RuntimeException e) {
            this.a.getClass();
            m3.b("[ERROR] MediaMuxer was not created. %s", e);
            throw new to(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean h(MediaCodec.BufferInfo bufferInfo) {
        return Boolean.valueOf(!this.u && this.g == s5.STARTED && bufferInfo.presentationTimeUs > this.w + this.t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean m(MediaCodec.BufferInfo bufferInfo) {
        return Boolean.valueOf(!this.u && this.g == s5.STARTED && bufferInfo.presentationTimeUs > this.v + this.t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String n(q6 q6Var, MediaCodec.BufferInfo bufferInfo) {
        return String.format(Locale.ENGLISH, "track=%s, timeUs=%d, videoGlobalTimeUs=%d, audioGlobalTimeUs=%d", q6Var, Long.valueOf(bufferInfo.presentationTimeUs), Long.valueOf(this.v), Long.valueOf(this.w));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String q(MediaCodec.BufferInfo bufferInfo) {
        return "Cannot balance tracks, info=" + ih.a(bufferInfo) + ", videoGlobalTimeUs=" + this.v + ", audioGlobalTimeUs=" + this.w + ", videoEOSReceived=" + this.x + ", audioEOSReceived=" + this.y + ", details=" + s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String r(q6 q6Var, MediaCodec.BufferInfo bufferInfo) {
        return String.format(Locale.ENGLISH, "track=%s, timeUs=%d, videoGlobalTimeUs=%d, audioGlobalTimeUs=%d", q6Var, Long.valueOf(bufferInfo.presentationTimeUs), Long.valueOf(this.v), Long.valueOf(this.w));
    }

    public final synchronized q6 f(MediaFormat mediaFormat) {
        q6 q6Var;
        try {
            this.a.getClass();
            m3.b("addTrackAndStartFirstSegment", new Object[0]);
            x xVar = this.f;
            if (xVar.a) {
                xVar.b = SystemClock.uptimeMillis();
            }
            if (this.c.size() < 1) {
                m3 m3Var = this.a;
                Object[] objArr = {Integer.valueOf(this.c.size())};
                m3Var.getClass();
                m3.b("[ERROR] no muxer. muxers size:%d", objArr);
                throw new y3("no muxer, muxers size: " + this.c.size());
            }
            u2 u2Var = (u2) this.c.get(0);
            if (mediaFormat.containsKey("channel-count")) {
                boolean zV = v();
                if (zV || !this.e) {
                    this.a.getClass();
                    m3.b("[ERROR] Audio track has already been added", new Object[0]);
                    throw new y3("Audio track has already been added! hasAudioTrack: " + zV + ", shouldCopyAudio: " + this.e);
                }
                this.i = mediaFormat;
                ie ieVar = u2Var.a;
                MediaFormat mediaFormat2 = this.j;
                this.a.getClass();
                m3.b("addTrackToMediaMuxer, mediaFormat: %s, preMediaFormat: %s", mediaFormat, mediaFormat2);
                try {
                    u2Var.d = ((h9) ieVar).a(mediaFormat);
                    q6Var = q6.AUDIO;
                } catch (RuntimeException e) {
                    throw new z4(mediaFormat, mediaFormat2 != null ? mediaFormat2.getString("mime") : null, e);
                }
            } else {
                if (!mediaFormat.containsKey("width")) {
                    throw new y3("Attempted to a track that was neither audio or video");
                }
                boolean zW = w();
                if (zW || !this.d) {
                    this.a.getClass();
                    m3.b("[ERROR] unable to addTrackAndStartFirstSegment. shouldn't be not copy video", new Object[0]);
                    throw new y3("Video track has already been added! hasVideoTrack: " + zW + ", shouldCopyVideo: " + this.d);
                }
                this.j = mediaFormat;
                ie ieVar2 = u2Var.a;
                MediaFormat mediaFormat3 = this.i;
                this.a.getClass();
                m3.b("addTrackToMediaMuxer, mediaFormat: %s, preMediaFormat: %s", mediaFormat, mediaFormat3);
                try {
                    u2Var.b = ((h9) ieVar2).a(mediaFormat);
                    q6Var = q6.VIDEO;
                } catch (RuntimeException e2) {
                    throw new z4(mediaFormat, mediaFormat3 != null ? mediaFormat3.getString("mime") : null, e2);
                }
            }
            if ((w() || !this.d) && (v() || !this.e)) {
                m3 m3Var2 = this.a;
                Object[] objArr2 = {Integer.valueOf(this.k)};
                m3Var2.getClass();
                m3.b("Muxer set orientation hint to %d", objArr2);
                ((h9) u2Var.a).q(this.k);
                try {
                    ((h9) u2Var.a).w();
                    m3 m3Var3 = this.a;
                    String strName = this.g.name();
                    s5 s5Var = s5.STARTED;
                    m3Var3.getClass();
                    m3.b("state changed from %s to %s", strName, s5Var);
                    this.g = s5Var;
                    this.a.getClass();
                    m3.b("started", new Object[0]);
                    this.m.open();
                } catch (IOException | IllegalStateException e3) {
                    throw new y3("Failed to start muxer", e3, null, 4);
                }
            }
            this.A.append(q6Var.ordinal(), false);
            this.f.a();
        } catch (Throwable th) {
            throw th;
        }
        return q6Var;
    }

    public final h9 g(String path) {
        gb gbVar = this.n;
        ia useCase = this.o;
        k9 preference = this.p;
        ((fa) gbVar).getClass();
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(preference, "preference");
        return new h9(path, useCase, new pk());
    }

    public final void i(com.google.common.base.z zVar, com.google.common.base.z zVar2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = 1000 + jCurrentTimeMillis;
        while (((Boolean) zVar.get()).booleanValue() && jCurrentTimeMillis < j) {
            this.a.getClass();
            m3.b("Thread waiting, " + ((String) zVar2.get()), new Object[0]);
            try {
                wait(j - jCurrentTimeMillis);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            jCurrentTimeMillis = System.currentTimeMillis();
            this.a.getClass();
            m3.b("Thread waiting done", new Object[0]);
        }
    }

    public final synchronized void j(q6 q6Var) {
        try {
            if (q6Var == q6.VIDEO) {
                this.x = true;
            } else {
                this.y = true;
            }
            if (this.t > 0) {
                notifyAll();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    public final synchronized void k(final q6 q6Var, final MediaCodec.BufferInfo bufferInfo) {
        boolean zBooleanValue;
        try {
            if (this.t <= 0) {
                return;
            }
            if (q6Var == q6.VIDEO) {
                if (!this.e || this.y) {
                    zBooleanValue = false;
                } else {
                    com.google.common.base.z zVar = new com.google.common.base.z() { // from class: hk0.r3
                        public final Object get() {
                            return this.a.h(bufferInfo);
                        }
                    };
                    i(zVar, new com.google.common.base.z() { // from class: hk0.s3
                        public final Object get() {
                            return this.a.n(q6Var, bufferInfo);
                        }
                    });
                    zBooleanValue = ((Boolean) zVar.get()).booleanValue();
                }
            } else if (!this.d || this.x) {
                zBooleanValue = false;
            } else {
                com.google.common.base.z zVar2 = new com.google.common.base.z() { // from class: hk0.t3
                    public final Object get() {
                        return this.a.m(bufferInfo);
                    }
                };
                i(zVar2, new com.google.common.base.z() { // from class: hk0.u3
                    public final Object get() {
                        return this.a.r(q6Var, bufferInfo);
                    }
                });
                if (((Boolean) zVar2.get()).booleanValue()) {
                    zBooleanValue = true;
                } else {
                    zBooleanValue = false;
                }
            }
            if (zBooleanValue) {
                m3 m3Var = this.a;
                Function0 message = new Function0() { // from class: hk0.v3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return this.a.q(bufferInfo);
                    }
                };
                m3Var.getClass();
                Intrinsics.checkNotNullParameter(message, "message");
                this.u = true;
                notifyAll();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void l(q6 q6Var, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) throws y3 {
        int i;
        if (!(this.b instanceof p7)) {
            throw new y3("Invalid media muxer output mode in writeConfigData: " + this.b);
        }
        u2 u2Var = (u2) this.c.get(0);
        if (u2Var == null) {
            return;
        }
        int i2 = w0.a[q6Var.ordinal()];
        if (i2 != 1) {
            i = i2 != 2 ? -1 : u2Var.d;
        } else {
            i = u2Var.b;
        }
        if (i != -1) {
            ((h9) u2Var.a).u(i, byteBuffer, bufferInfo);
        } else {
            throw new y3("invalid trackId in writeConfigData, track type:" + q6Var);
        }
    }

    public final void o(q6 q6Var, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) throws y3 {
        int i;
        ByteBuffer byteBuffer2;
        long j = bufferInfo.presentationTimeUs;
        if (!(this.b instanceof p7)) {
            throw new y3("Invalid media muxer output mode: " + this.b);
        }
        u2 u2Var = (u2) this.c.get(0);
        if (u2Var == null) {
            return;
        }
        long jMax = Math.max(0L, j - u2Var.f);
        l action = l.SUCCESS;
        Intrinsics.checkNotNullParameter(action, "action");
        p0 p0Var = new p0(action, false, false, 4);
        int[] iArr = w0.a;
        int i2 = iArr[q6Var.ordinal()];
        if (i2 == 1) {
            p0Var = u2Var.c.a(jMax, (bufferInfo.flags & 1) != 0);
        } else if (i2 == 2) {
            p0Var = u2Var.e.a(jMax, false);
        }
        if (w0.b[p0Var.a.ordinal()] == 2) {
            boolean z = true;
            m3 m3Var = this.a;
            Object[] objArr = {q6Var.name(), Long.valueOf(jMax), Boolean.valueOf(p0Var.b), Boolean.valueOf(p0Var.c)};
            m3Var.getClass();
            m3.b("Drop frame, track %s, timestamp: %dus, is out of order: %b, is out of maximum duration: %b", objArr);
            if (p0Var.c) {
                this.A.put(q6Var.ordinal(), true);
                SparseBooleanArray sparseBooleanArray = this.A;
                q6 q6Var2 = q6.VIDEO;
                boolean z2 = sparseBooleanArray.indexOfKey(q6Var2.ordinal()) < 0 || this.A.get(q6Var2.ordinal());
                SparseBooleanArray sparseBooleanArray2 = this.A;
                q6 q6Var3 = q6.AUDIO;
                if (sparseBooleanArray2.indexOfKey(q6Var3.ordinal()) >= 0 && !this.A.get(q6Var3.ordinal())) {
                    z = false;
                }
                if (z2 && z) {
                    this.a.getClass();
                    m3.b("Both video and audio tracks are out of maximum duration", new Object[0]);
                    v1 v1Var = this.z;
                    if (v1Var != null) {
                        v1Var.a();
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
        bufferInfo2.set(bufferInfo.offset, bufferInfo.size, jMax, bufferInfo.flags);
        int i3 = iArr[q6Var.ordinal()];
        if (i3 == 1) {
            i = u2Var.b;
            this.r = jMax;
            this.v = j;
        } else if (i3 != 2) {
            i = -1;
        } else {
            i = u2Var.d;
            this.s = jMax;
            this.w = j;
        }
        if (i == -1) {
            throw new y3("invalid trackId, track type:" + q6Var);
        }
        x xVar = this.f;
        if (xVar.a) {
            xVar.b = SystemClock.uptimeMillis();
        }
        try {
            try {
                byteBuffer2 = byteBuffer;
                try {
                    ((h9) u2Var.a).u(i, byteBuffer2, bufferInfo2);
                    if (j > this.h) {
                        this.h = j;
                    }
                    if (this.t > 0) {
                        notifyAll();
                    }
                    this.f.a();
                } catch (Exception e) {
                    e = e;
                    throw new rd(p0Var.b, q6Var == q6.VIDEO ? this.j : this.i, bufferInfo, bufferInfo2, j, byteBuffer2, e);
                }
            } catch (Throwable th) {
                if (this.t > 0) {
                    notifyAll();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            byteBuffer2 = byteBuffer;
        }
    }

    public final synchronized MediaFormat p() {
        v();
        return this.i;
    }

    public final String s() {
        return String.format(Locale.ENGLISH, "Current state: %s, mimeTypes: %s, shouldCopyVideo: %b, shouldCopyAudio: %b, latestPresentationTime: %d, partial video EOS count: %d, partial audio EOS count: %d, audio track is added: %b, video track is added: %b", this.g, this.q, Boolean.valueOf(this.d), Boolean.valueOf(this.e), Long.valueOf(this.h), Integer.valueOf(this.B), Integer.valueOf(this.C), Boolean.valueOf(v()), Boolean.valueOf(w()));
    }

    public final void t() {
        if (this.c.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.c;
        ((u2) arrayList.get(arrayList.size() - 1)).a.getClass();
    }

    public final synchronized MediaFormat u() {
        w();
        return this.j;
    }

    public final synchronized boolean v() {
        return ((u2) this.c.get(0)).d != -1;
    }

    public final synchronized boolean w() {
        return ((u2) this.c.get(0)).b != -1;
    }

    @Override // hk0.zi
    public final String a() {
        return "Muxer";
    }

    @Override // hk0.wk
    public final qo b() {
        return qo.g(new wj("The component is not supposed to provide any output buffer"));
    }
}
