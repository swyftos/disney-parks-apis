package com.snap.camerakit.internal;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.squareup.otto.Bus;
import com.venuenext.vncoredata.data.storage.StorageUtil;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.ErrorType;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.UByte;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public abstract class a94 extends k80 {
    public static final byte[] C0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    public dg3 A;
    public long A0;
    public dg3 B;
    public int B0;
    public MediaCrypto C;
    public boolean D;
    public final long E;
    public float F;
    public float G;
    public wi2 H;
    public th4 I;
    public MediaFormat J;
    public boolean K;
    public float L;
    public ArrayDeque M;
    public iy3 N;
    public do3 O;
    public int P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public cl4 a0;
    public long b0;
    public int c0;
    public int d0;
    public ByteBuffer e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public final sj3 l;
    public int l0;
    public final gl4 m;
    public int m0;
    public final float n;
    public int n0;
    public final fs0 o;
    public boolean o0;
    public final fs0 p;
    public boolean p0;
    public final fs0 q;
    public boolean q0;
    public final bm3 r;
    public long r0;
    public final zd1 s;
    public long s0;
    public final ArrayList t;
    public boolean t0;
    public final MediaCodec.BufferInfo u;
    public boolean u0;
    public final long[] v;
    public boolean v0;
    public final long[] w;
    public boolean w0;
    public final long[] x;
    public mi1 x0;
    public th4 y;
    public xm y0;
    public th4 z;
    public long z0;

    public a94(int i, sj3 sj3Var, gl4 gl4Var, float f) {
        super(i);
        this.l = sj3Var;
        gl4Var.getClass();
        this.m = gl4Var;
        this.n = f;
        this.o = new fs0(0);
        this.p = new fs0(0);
        this.q = new fs0(2);
        bm3 bm3Var = new bm3();
        this.r = bm3Var;
        this.s = new zd1();
        this.t = new ArrayList();
        this.u = new MediaCodec.BufferInfo();
        this.F = 1.0f;
        this.G = 1.0f;
        this.E = -9223372036854775807L;
        this.v = new long[10];
        this.w = new long[10];
        this.x = new long[10];
        this.z0 = -9223372036854775807L;
        this.A0 = -9223372036854775807L;
        bm3Var.c(0);
        bm3Var.c.order(ByteOrder.nativeOrder());
        this.L = -1.0f;
        this.P = 0;
        this.l0 = 0;
        this.c0 = -1;
        this.d0 = -1;
        this.b0 = -9223372036854775807L;
        this.r0 = -9223372036854775807L;
        this.s0 = -9223372036854775807L;
        this.m0 = 0;
        this.n0 = 0;
    }

    public abstract List A(gl4 gl4Var, th4 th4Var, boolean z);

    public void B(long j) {
        while (true) {
            int i = this.B0;
            if (i == 0 || j < this.x[0]) {
                return;
            }
            long[] jArr = this.v;
            this.z0 = jArr[0];
            this.A0 = this.w[0];
            int i2 = i - 1;
            this.B0 = i2;
            System.arraycopy(jArr, 1, jArr, 0, i2);
            long[] jArr2 = this.w;
            System.arraycopy(jArr2, 1, jArr2, 0, this.B0);
            long[] jArr3 = this.x;
            System.arraycopy(jArr3, 1, jArr3, 0, this.B0);
            Z();
        }
    }

    public final void C(MediaCrypto mediaCrypto, boolean z) throws iy3 {
        if (this.M == null) {
            try {
                List listN = N(z);
                this.M = new ArrayDeque();
                if (!listN.isEmpty()) {
                    this.M.add((do3) listN.get(0));
                }
                this.N = null;
            } catch (xo5 e) {
                throw new iy3(this.y, e, z, -49998);
            }
        }
        if (this.M.isEmpty()) {
            throw new iy3(this.y, (xo5) null, z, -49999);
        }
        while (this.H == null) {
            do3 do3Var = (do3) this.M.peekFirst();
            if (!L(do3Var)) {
                return;
            }
            try {
                E(do3Var, mediaCrypto);
            } catch (Exception e2) {
                LogInstrumentation.w("MediaCodecRenderer", bn5.a("Failed to initialize decoder: " + do3Var, e2));
                this.M.removeFirst();
                iy3 iy3Var = new iy3(this.y, e2, z, do3Var);
                G(iy3Var);
                if (this.N == null) {
                    this.N = iy3Var;
                } else {
                    iy3 iy3Var2 = this.N;
                    this.N = new iy3(iy3Var2.getMessage(), iy3Var2.getCause(), iy3Var2.a, iy3Var2.b, iy3Var2.c, iy3Var2.d);
                }
                if (this.M.isEmpty()) {
                    throw this.N;
                }
            }
        }
        this.M = null;
    }

    public void D(fs0 fs0Var) {
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:128:0x0209  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:56:0x0118  */
    public final void E(do3 do3Var, MediaCrypto mediaCrypto) {
        float fT;
        wi2 wi2VarA;
        int i;
        boolean z;
        boolean z2;
        String strA;
        String str = do3Var.a;
        int i2 = up3.a;
        if (i2 < 23) {
            fT = -1.0f;
        } else {
            float f = this.G;
            th4[] th4VarArr = this.g;
            th4VarArr.getClass();
            fT = t(f, th4VarArr);
        }
        float f2 = fT > this.n ? fT : -1.0f;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        to1.b("createCodec:" + str);
        yo1 yo1VarX = x(do3Var, this.y, mediaCrypto, f2);
        this.l.getClass();
        if (i2 >= 31) {
            int iD = el2.d(yo1VarX.c.l);
            StringBuilder sb = new StringBuilder("Creating an asynchronous MediaCodec adapter for track type ");
            switch (iD) {
                case Constants.ERROR_HOST_LOOKUP /* -2 */:
                    strA = "none";
                    break;
                case -1:
                default:
                    strA = iD < 10000 ? "?" : ax3.a("custom (", iD, ")");
                    break;
                case 0:
                    strA = Bus.DEFAULT_IDENTIFIER;
                    break;
                case 1:
                    strA = "audio";
                    break;
                case 2:
                    strA = "video";
                    break;
                case 3:
                    strA = "text";
                    break;
                case 4:
                    strA = StorageUtil.StorageKeyNames.IMAGE;
                    break;
                case 5:
                    strA = "metadata";
                    break;
                case 6:
                    strA = "camera motion";
                    break;
            }
            sb.append(strA);
            LogInstrumentation.i("DefaultMediaCodecAdapterFactory", sb.toString());
            wi2VarA = new x46(iD).b(yo1VarX);
        } else {
            wi2VarA = new h35().a(yo1VarX);
        }
        this.H = wi2VarA;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        this.O = do3Var;
        this.L = f2;
        this.I = this.y;
        if (i2 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
            String str2 = up3.d;
            if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                i = 2;
            } else if (i2 < 24) {
                i = 0;
            } else {
                i = 0;
            }
        } else if (i2 < 24 || !("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str))) {
            i = 0;
        } else {
            String str3 = up3.b;
            if ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) {
                i = 1;
            } else {
                i = 0;
            }
        }
        this.P = i;
        this.Q = i2 < 21 && this.I.n.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
        this.R = i2 < 18 || (i2 == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (i2 == 19 && up3.d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
        this.S = i2 == 29 && "c2.android.aac.decoder".equals(str);
        if (i2 > 23 || !"OMX.google.vorbis.decoder".equals(str)) {
            if (i2 <= 19) {
                String str4 = up3.b;
                z = ("hb2000".equals(str4) || "stvm8".equals(str4)) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str));
            }
        }
        this.T = z;
        this.U = i2 == 21 && "OMX.google.aac.decoder".equals(str);
        if (i2 < 21 && "OMX.SEC.mp3.dec".equals(str) && "samsung".equals(up3.c)) {
            String str5 = up3.b;
            if (str5.startsWith("baffin") || str5.startsWith("grand") || str5.startsWith("fortuna") || str5.startsWith("gprimelte") || str5.startsWith("j2y18lte") || str5.startsWith("ms01")) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        this.V = z2;
        this.W = i2 <= 18 && this.I.y == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
        String str6 = do3Var.a;
        this.Z = (i2 <= 25 && "OMX.rk.video_decoder.avc".equals(str6)) || (i2 <= 17 && "OMX.allwinner.video.decoder.avc".equals(str6)) || ((i2 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str6) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str6))) || (("Amazon".equals(up3.c) && "AFTS".equals(up3.d) && do3Var.f) || X()));
        this.H.getClass();
        if ("c2.android.mp3.decoder".equals(do3Var.a)) {
            this.a0 = new cl4();
        }
        if (this.e == 2) {
            this.b0 = SystemClock.elapsedRealtime() + 1000;
        }
        this.y0.getClass();
        I(str, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
    }

    public abstract void F(th4 th4Var, MediaFormat mediaFormat);

    public abstract void G(Exception exc);

    public abstract void H(String str);

    public abstract void I(String str, long j, long j2);

    public final boolean J(int i) throws mi1 {
        sr4 sr4Var = this.b;
        sr4Var.a = null;
        sr4Var.b = null;
        this.o.b();
        int iB = b(sr4Var, this.o, i | 4);
        if (iB == -5) {
            w(sr4Var);
            return true;
        }
        if (iB != -4 || !this.o.a(4)) {
            return false;
        }
        this.t0 = true;
        a0();
        return false;
    }

    public abstract boolean K(long j, long j2, wi2 wi2Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, th4 th4Var);

    public boolean L(do3 do3Var) {
        return true;
    }

    public boolean M(th4 th4Var) {
        return false;
    }

    public final List N(boolean z) {
        List listA = A(this.m, this.y, z);
        if (!listA.isEmpty() || !z) {
            return listA;
        }
        List listA2 = A(this.m, this.y, false);
        if (!listA2.isEmpty()) {
            LogInstrumentation.w("MediaCodecRenderer", "Drm session requires secure decoder for " + this.y.l + ", but no secure decoder available. Trying to proceed with " + listA2 + ".");
        }
        return listA2;
    }

    public final void O(long j) {
        Object obj;
        zd1 zd1Var = this.s;
        synchronized (zd1Var) {
            obj = null;
            while (true) {
                try {
                    int i = zd1Var.d;
                    if (i <= 0) {
                        break;
                    }
                    long[] jArr = zd1Var.a;
                    int i2 = zd1Var.c;
                    if (j - jArr[i2] < 0) {
                        break;
                    }
                    if (i <= 0) {
                        throw new IllegalStateException();
                    }
                    Object[] objArr = zd1Var.b;
                    Object obj2 = objArr[i2];
                    objArr[i2] = null;
                    zd1Var.c = (i2 + 1) % objArr.length;
                    zd1Var.d = i - 1;
                    obj = obj2;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        th4 th4Var = (th4) obj;
        if (th4Var == null && this.K) {
            th4Var = (th4) this.s.b();
        }
        if (th4Var != null) {
            this.z = th4Var;
        } else if (!this.K || this.z == null) {
            return;
        }
        F(this.z, this.J);
        this.K = false;
    }

    public abstract void P(fs0 fs0Var);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    public final boolean Q(long j, long j2) throws mi1 {
        ?? r15;
        if (this.u0) {
            throw new IllegalStateException();
        }
        bm3 bm3Var = this.r;
        int i = bm3Var.i;
        if (i > 0) {
            r15 = 0;
            if (!K(j, j2, null, bm3Var.c, this.d0, 0, i, bm3Var.e, bm3Var.a(IntCompanionObject.MIN_VALUE), this.r.a(4), this.z)) {
                return false;
            }
            B(this.r.h);
            this.r.b();
        } else {
            r15 = 0;
        }
        if (this.t0) {
            this.u0 = true;
            return r15;
        }
        if (this.i0) {
            if (!this.r.d(this.q)) {
                throw new IllegalStateException();
            }
            this.i0 = r15;
        }
        if (this.j0) {
            bm3 bm3Var2 = this.r;
            if (bm3Var2.i > 0) {
                return true;
            }
            this.j0 = r15;
            bm3Var2.b();
            this.q.b();
            this.i0 = r15;
            this.h0 = r15;
            this.j0 = r15;
            Y();
            if (!this.h0) {
                return r15;
            }
        }
        if (this.t0) {
            throw new IllegalStateException();
        }
        sr4 sr4Var = this.b;
        sr4Var.a = null;
        sr4Var.b = null;
        this.q.b();
        while (true) {
            this.q.b();
            int iB = b(sr4Var, this.q, r15);
            if (iB == -5) {
                w(sr4Var);
                break;
            }
            if (iB != -4) {
                if (iB == -3) {
                    break;
                }
                throw new IllegalStateException();
            }
            if (this.q.a(4)) {
                this.t0 = true;
                break;
            }
            if (this.v0) {
                th4 th4Var = this.y;
                th4Var.getClass();
                this.z = th4Var;
                F(th4Var, null);
                this.v0 = r15;
            }
            fs0 fs0Var = this.q;
            ByteBuffer byteBuffer = fs0Var.c;
            if (byteBuffer != null) {
                byteBuffer.flip();
            }
            ByteBuffer byteBuffer2 = fs0Var.f;
            if (byteBuffer2 != null) {
                byteBuffer2.flip();
            }
            if (!this.r.d(this.q)) {
                this.i0 = true;
                break;
            }
        }
        bm3 bm3Var3 = this.r;
        if (bm3Var3.i > 0) {
            ByteBuffer byteBuffer3 = bm3Var3.c;
            if (byteBuffer3 != null) {
                byteBuffer3.flip();
            }
            ByteBuffer byteBuffer4 = bm3Var3.f;
            if (byteBuffer4 != null) {
                byteBuffer4.flip();
            }
        }
        if (this.r.i > 0 || this.t0 || this.j0) {
            return true;
        }
        return r15;
    }

    public final boolean R(th4 th4Var) throws mi1 {
        if (up3.a >= 23 && this.H != null && this.n0 != 3 && this.e != 0) {
            float f = this.G;
            th4[] th4VarArr = this.g;
            th4VarArr.getClass();
            float fT = t(f, th4VarArr);
            float f2 = this.L;
            if (f2 == fT) {
                return true;
            }
            if (fT == -1.0f) {
                if (this.o0) {
                    this.m0 = 1;
                    this.n0 = 3;
                    return false;
                }
                b0();
                Y();
                return false;
            }
            if (f2 == -1.0f && fT <= this.n) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fT);
            this.H.a(bundle);
            this.L = fT;
        }
        return true;
    }

    public final boolean S(long j, long j2) throws mi1 {
        boolean z;
        boolean zK;
        int iG;
        boolean z2;
        if (this.d0 < 0) {
            if (this.U && this.p0) {
                try {
                    iG = this.H.g(this.u);
                } catch (IllegalStateException unused) {
                    a0();
                    if (this.u0) {
                        b0();
                    }
                    return false;
                }
            } else {
                iG = this.H.g(this.u);
            }
            if (iG < 0) {
                if (iG != -2) {
                    if (this.Z && (this.t0 || this.m0 == 2)) {
                        a0();
                    }
                    return false;
                }
                this.q0 = true;
                MediaFormat outputFormat = this.H.getOutputFormat();
                if (this.P != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
                    this.Y = true;
                } else {
                    if (this.W) {
                        outputFormat.setInteger("channel-count", 1);
                    }
                    this.J = outputFormat;
                    this.K = true;
                }
                return true;
            }
            if (this.Y) {
                this.Y = false;
                this.H.e(iG, false);
                return true;
            }
            MediaCodec.BufferInfo bufferInfo = this.u;
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                a0();
                return false;
            }
            this.d0 = iG;
            ByteBuffer byteBufferC = this.H.c(iG);
            this.e0 = byteBufferC;
            if (byteBufferC != null) {
                byteBufferC.position(this.u.offset);
                ByteBuffer byteBuffer = this.e0;
                MediaCodec.BufferInfo bufferInfo2 = this.u;
                byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            if (this.V) {
                MediaCodec.BufferInfo bufferInfo3 = this.u;
                if (bufferInfo3.presentationTimeUs == 0 && (bufferInfo3.flags & 4) != 0) {
                    long j3 = this.r0;
                    if (j3 != -9223372036854775807L) {
                        bufferInfo3.presentationTimeUs = j3;
                    }
                }
            }
            long j4 = this.u.presentationTimeUs;
            int size = this.t.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z2 = false;
                    break;
                }
                if (((Long) this.t.get(i)).longValue() == j4) {
                    this.t.remove(i);
                    z2 = true;
                    break;
                }
                i++;
            }
            this.f0 = z2;
            long j5 = this.s0;
            long j6 = this.u.presentationTimeUs;
            this.g0 = j5 == j6;
            O(j6);
        }
        if (this.U && this.p0) {
            try {
                wi2 wi2Var = this.H;
                ByteBuffer byteBuffer2 = this.e0;
                int i2 = this.d0;
                MediaCodec.BufferInfo bufferInfo4 = this.u;
                z = false;
                try {
                    zK = K(j, j2, wi2Var, byteBuffer2, i2, bufferInfo4.flags, 1, bufferInfo4.presentationTimeUs, this.f0, this.g0, this.z);
                } catch (IllegalStateException unused2) {
                    a0();
                    if (this.u0) {
                        b0();
                    }
                    return z;
                }
            } catch (IllegalStateException unused3) {
                z = false;
            }
        } else {
            z = false;
            wi2 wi2Var2 = this.H;
            ByteBuffer byteBuffer3 = this.e0;
            int i3 = this.d0;
            MediaCodec.BufferInfo bufferInfo5 = this.u;
            zK = K(j, j2, wi2Var2, byteBuffer3, i3, bufferInfo5.flags, 1, bufferInfo5.presentationTimeUs, this.f0, this.g0, this.z);
        }
        if (zK) {
            B(this.u.presentationTimeUs);
            boolean z3 = (this.u.flags & 4) != 0 ? true : z;
            this.d0 = -1;
            this.e0 = null;
            if (!z3) {
                return true;
            }
            a0();
        }
        return z;
    }

    public final boolean T() throws mi1 {
        if (this.o0) {
            this.m0 = 1;
            if (this.R || this.T) {
                this.n0 = 3;
                return false;
            }
            this.n0 = 2;
        } else {
            f0();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:195:0x0374  */
    /* JADX WARN: Code duplicated, block: B:196:0x0377  */
    /* JADX WARN: Code duplicated, block: B:197:0x037a  */
    /* JADX WARN: Code duplicated, block: B:74:0x012f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0132  */
    /* JADX WARN: Code duplicated, block: B:76:0x0135  */
    public final boolean U() throws mi1 {
        long j;
        int i;
        int i2;
        wi2 wi2Var = this.H;
        if (wi2Var == null || this.m0 == 2 || this.t0) {
            return false;
        }
        if (this.c0 < 0) {
            int iA = wi2Var.a();
            this.c0 = iA;
            if (iA < 0) {
                return false;
            }
            this.p.c = this.H.a(iA);
            this.p.b();
        }
        boolean z = true;
        if (this.m0 == 1) {
            if (!this.Z) {
                this.p0 = true;
                this.H.i(0L, this.c0, 0, 4);
                this.c0 = -1;
                this.p.c = null;
            }
            this.m0 = 2;
            return false;
        }
        if (this.X) {
            this.X = false;
            this.p.c.put(C0);
            this.H.i(0L, this.c0, 38, 0);
            this.c0 = -1;
            this.p.c = null;
            this.o0 = true;
            return true;
        }
        if (this.l0 == 1) {
            for (int i3 = 0; i3 < this.I.n.size(); i3++) {
                this.p.c.put((byte[]) this.I.n.get(i3));
            }
            this.l0 = 2;
        }
        int iPosition = this.p.c.position();
        sr4 sr4Var = this.b;
        sr4Var.a = null;
        sr4Var.b = null;
        try {
            int iB = b(sr4Var, this.p, 0);
            if (l()) {
                this.s0 = this.r0;
            }
            if (iB == -3) {
                return false;
            }
            if (iB == -5) {
                if (this.l0 == 2) {
                    this.p.b();
                    this.l0 = 1;
                }
                w(sr4Var);
                return true;
            }
            if (this.p.a(4)) {
                if (this.l0 == 2) {
                    this.p.b();
                    this.l0 = 1;
                }
                this.t0 = true;
                if (!this.o0) {
                    a0();
                    return false;
                }
                try {
                    if (!this.Z) {
                        this.p0 = true;
                        this.H.i(0L, this.c0, 0, 4);
                        this.c0 = -1;
                        this.p.c = null;
                    }
                    return false;
                } catch (MediaCodec.CryptoException e) {
                    th4 th4Var = this.y;
                    int errorCode = e.getErrorCode();
                    int i4 = up3.a;
                    if (errorCode == 2 || errorCode == 4) {
                        i2 = 6005;
                    } else if (errorCode == 10) {
                        i2 = 6004;
                    } else if (errorCode == 7) {
                        i2 = 6005;
                    } else if (errorCode != 8) {
                        switch (errorCode) {
                            case 15:
                                i2 = 6003;
                                break;
                            case 16:
                            case 18:
                                i2 = 6005;
                                break;
                            case 17:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                                i2 = 6004;
                                break;
                            default:
                                switch (errorCode) {
                                    case 24:
                                    case 25:
                                    case 26:
                                    case 27:
                                    case 28:
                                        i2 = 6002;
                                        break;
                                    default:
                                        i2 = 6006;
                                        break;
                                }
                                break;
                        }
                    } else {
                        i2 = 6003;
                    }
                    throw d(e, th4Var, false, i2);
                }
            }
            if (!this.o0 && !this.p.a(1)) {
                this.p.b();
                if (this.l0 == 2) {
                    this.l0 = 1;
                }
                return true;
            }
            boolean zA = this.p.a(1073741824);
            if (zA) {
                b54 b54Var = this.p.b;
                if (iPosition == 0) {
                    b54Var.getClass();
                } else {
                    if (b54Var.d == null) {
                        int[] iArr = new int[1];
                        b54Var.d = iArr;
                        b54Var.g.numBytesOfClearData = iArr;
                    }
                    int[] iArr2 = b54Var.d;
                    iArr2[0] = iArr2[0] + iPosition;
                }
            }
            if (this.Q && !zA) {
                ByteBuffer byteBuffer = this.p.c;
                int iPosition2 = byteBuffer.position();
                int i5 = 0;
                int i6 = 0;
                while (true) {
                    int i7 = i5 + 1;
                    if (i7 >= iPosition2) {
                        byteBuffer.clear();
                        break;
                    }
                    int i8 = byteBuffer.get(i5) & UByte.MAX_VALUE;
                    if (i6 == 3) {
                        if (i8 == 1 && (byteBuffer.get(i7) & 31) == 7) {
                            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                            byteBufferDuplicate.position(i5 - 3);
                            byteBufferDuplicate.limit(iPosition2);
                            byteBuffer.position(0);
                            byteBuffer.put(byteBufferDuplicate);
                            break;
                        }
                    } else if (i8 == 0) {
                        i6++;
                    }
                    if (i8 != 0) {
                        i6 = 0;
                    }
                    i5 = i7;
                }
                if (this.p.c.position() == 0) {
                    return true;
                }
                this.Q = false;
            }
            fs0 fs0Var = this.p;
            long j2 = fs0Var.e;
            cl4 cl4Var = this.a0;
            if (cl4Var != null) {
                th4 th4Var2 = this.y;
                if (cl4Var.b == 0) {
                    cl4Var.a = j2;
                }
                if (!cl4Var.c) {
                    ByteBuffer byteBuffer2 = fs0Var.c;
                    byteBuffer2.getClass();
                    int i9 = 0;
                    for (int i10 = 0; i10 < 4; i10++) {
                        i9 = (i9 << 8) | (byteBuffer2.get(i10) & UByte.MAX_VALUE);
                    }
                    int iB2 = uv2.b(i9);
                    if (iB2 == -1) {
                        cl4Var.c = true;
                        cl4Var.b = 0L;
                        cl4Var.a = fs0Var.e;
                        LogInstrumentation.w("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
                        j2 = fs0Var.e;
                    } else {
                        long jMax = Math.max(0L, ((cl4Var.b - 529) * 1000000) / th4Var2.z) + cl4Var.a;
                        cl4Var.b += (long) iB2;
                        j2 = jMax;
                    }
                }
                long j3 = this.r0;
                cl4 cl4Var2 = this.a0;
                th4 th4Var3 = this.y;
                cl4Var2.getClass();
                this.r0 = Math.max(j3, Math.max(0L, ((cl4Var2.b - 529) * 1000000) / th4Var3.z) + cl4Var2.a);
                j = j2;
            } else {
                z = true;
                zA = zA;
                j = j2;
            }
            if (this.p.a(IntCompanionObject.MIN_VALUE)) {
                this.t.add(Long.valueOf(j));
            }
            if (this.v0) {
                zd1 zd1Var = this.s;
                th4 th4Var4 = this.y;
                synchronized (zd1Var) {
                    try {
                        int i11 = zd1Var.d;
                        if (i11 > 0) {
                            if (j <= zd1Var.a[((zd1Var.c + i11) - 1) % zd1Var.b.length]) {
                                zd1Var.a();
                            }
                        }
                        int length = zd1Var.b.length;
                        if (zd1Var.d >= length) {
                            int i12 = length * 2;
                            long[] jArr = new long[i12];
                            Object[] objArr = new Object[i12];
                            int i13 = zd1Var.c;
                            int i14 = length - i13;
                            System.arraycopy(zd1Var.a, i13, jArr, 0, i14);
                            System.arraycopy(zd1Var.b, zd1Var.c, objArr, 0, i14);
                            int i15 = zd1Var.c;
                            if (i15 > 0) {
                                System.arraycopy(zd1Var.a, 0, jArr, i14, i15);
                                System.arraycopy(zd1Var.b, 0, objArr, i14, zd1Var.c);
                            }
                            zd1Var.a = jArr;
                            zd1Var.b = objArr;
                            zd1Var.c = 0;
                        }
                        int i16 = zd1Var.c;
                        int i17 = zd1Var.d;
                        Object[] objArr2 = zd1Var.b;
                        int length2 = (i16 + i17) % objArr2.length;
                        zd1Var.a[length2] = j;
                        objArr2[length2] = th4Var4;
                        zd1Var.d = i17 + 1;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.v0 = false;
            }
            this.r0 = Math.max(this.r0, j);
            fs0 fs0Var2 = this.p;
            ByteBuffer byteBuffer3 = fs0Var2.c;
            if (byteBuffer3 != null) {
                byteBuffer3.flip();
            }
            ByteBuffer byteBuffer4 = fs0Var2.f;
            if (byteBuffer4 != null) {
                byteBuffer4.flip();
            }
            if (this.p.a(268435456)) {
                D(this.p);
            }
            P(this.p);
            try {
                if (zA) {
                    this.H.j(this.c0, this.p.b, j);
                } else {
                    this.H.i(j, this.c0, this.p.c.limit(), 0);
                }
                this.c0 = -1;
                this.p.c = null;
                boolean z2 = z;
                this.o0 = z2;
                this.l0 = 0;
                this.y0.getClass();
                return z2;
            } catch (MediaCodec.CryptoException e2) {
                th4 th4Var5 = this.y;
                int errorCode2 = e2.getErrorCode();
                int i18 = up3.a;
                if (errorCode2 == 2 || errorCode2 == 4) {
                    i = 6005;
                } else if (errorCode2 == 10) {
                    i = 6004;
                } else if (errorCode2 == 7) {
                    i = 6005;
                } else if (errorCode2 != 8) {
                    switch (errorCode2) {
                        case 15:
                            i = 6003;
                            break;
                        case 16:
                        case 18:
                            i = 6005;
                            break;
                        case 17:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            i = 6004;
                            break;
                        default:
                            switch (errorCode2) {
                                case 24:
                                case 25:
                                case 26:
                                case 27:
                                case 28:
                                    i = 6002;
                                    break;
                                default:
                                    i = 6006;
                                    break;
                            }
                            break;
                    }
                } else {
                    i = 6003;
                }
                throw d(e2, th4Var5, false, i);
            }
        } catch (vh0 e3) {
            G(e3);
            J(0);
            V();
            return true;
        }
    }

    public final void V() {
        try {
            this.H.flush();
        } finally {
            d0();
        }
    }

    public final boolean W() {
        if (this.H == null) {
            return false;
        }
        if (this.n0 == 3 || this.R || ((this.S && !this.q0) || (this.T && this.p0))) {
            b0();
            return true;
        }
        V();
        return false;
    }

    public boolean X() {
        return false;
    }

    public final void Y() throws mi1 {
        th4 th4Var;
        if (this.H != null || this.h0 || (th4Var = this.y) == null) {
            return;
        }
        if (this.B == null && M(th4Var)) {
            th4 th4Var2 = this.y;
            this.j0 = false;
            this.r.b();
            this.q.b();
            this.i0 = false;
            this.h0 = false;
            String str = th4Var2.l;
            if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                this.r.j = 32;
            } else {
                this.r.j = 1;
            }
            this.h0 = true;
            return;
        }
        dg3 dg3Var = this.B;
        dg3.b(this.A, dg3Var);
        this.A = dg3Var;
        String str2 = this.y.l;
        if (dg3Var != null) {
            if (this.C == null) {
                z(dg3Var);
                if (this.A.a() == null) {
                    return;
                }
            }
            if (dl3.a) {
                int iE = this.A.e();
                if (iE == 1) {
                    ln4 ln4VarA = this.A.a();
                    ln4VarA.getClass();
                    throw d(ln4VarA, this.y, false, ln4VarA.a);
                }
                if (iE != 4) {
                    return;
                }
            }
        }
        try {
            C(this.C, this.D);
        } catch (iy3 e) {
            throw d(e, this.y, false, ErrorType.SYSTEM);
        }
    }

    public abstract void Z();

    public final void a0() throws mi1 {
        int i = this.n0;
        if (i == 1) {
            V();
            return;
        }
        if (i == 2) {
            V();
            f0();
        } else if (i != 3) {
            this.u0 = true;
            c0();
        } else {
            b0();
            Y();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b0() {
        try {
            wi2 wi2Var = this.H;
            if (wi2Var != null) {
                wi2Var.release();
                this.y0.getClass();
                H(this.O.a);
            }
            this.H = null;
            try {
                MediaCrypto mediaCrypto = this.C;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.C = null;
                dg3.b(this.A, null);
                this.A = null;
                e0();
            }
        } catch (Throwable th) {
            this.H = null;
            try {
                MediaCrypto mediaCrypto2 = this.C;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
                this.C = null;
                dg3.b(this.A, null);
                this.A = null;
                e0();
            }
        }
    }

    public void c0() {
    }

    public void d0() {
        this.c0 = -1;
        this.p.c = null;
        this.d0 = -1;
        this.e0 = null;
        this.b0 = -9223372036854775807L;
        this.p0 = false;
        this.o0 = false;
        this.X = false;
        this.Y = false;
        this.f0 = false;
        this.g0 = false;
        this.t.clear();
        this.r0 = -9223372036854775807L;
        this.s0 = -9223372036854775807L;
        cl4 cl4Var = this.a0;
        if (cl4Var != null) {
            cl4Var.a = 0L;
            cl4Var.b = 0L;
            cl4Var.c = false;
        }
        this.m0 = 0;
        this.n0 = 0;
        this.l0 = this.k0 ? 1 : 0;
    }

    @Override // com.snap.camerakit.internal.k80
    public void e(float f, float f2) throws mi1 {
        this.F = f;
        this.G = f2;
        R(this.I);
    }

    public final void e0() {
        d0();
        this.x0 = null;
        this.a0 = null;
        this.M = null;
        this.O = null;
        this.I = null;
        this.J = null;
        this.K = false;
        this.q0 = false;
        this.L = -1.0f;
        this.P = 0;
        this.Q = false;
        this.R = false;
        this.S = false;
        this.T = false;
        this.U = false;
        this.V = false;
        this.W = false;
        this.Z = false;
        this.k0 = false;
        this.l0 = 0;
        this.D = false;
    }

    @Override // com.snap.camerakit.internal.k80
    public final void f(long j, long j2) throws mi1 {
        boolean z = false;
        if (this.w0) {
            this.w0 = false;
            a0();
        }
        mi1 mi1Var = this.x0;
        if (mi1Var != null) {
            this.x0 = null;
            throw mi1Var;
        }
        try {
            if (this.u0) {
                c0();
                return;
            }
            if (this.y != null || J(2)) {
                Y();
                if (this.h0) {
                    to1.b("bypassRender");
                    while (Q(j, j2)) {
                    }
                    to1.a();
                } else if (this.H != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    to1.b("drainAndFeed");
                    while (S(j, j2) && (this.E == -9223372036854775807L || SystemClock.elapsedRealtime() - jElapsedRealtime < this.E)) {
                    }
                    while (U() && (this.E == -9223372036854775807L || SystemClock.elapsedRealtime() - jElapsedRealtime < this.E)) {
                    }
                    to1.a();
                } else {
                    this.y0.getClass();
                    tg3 tg3Var = this.f;
                    tg3Var.getClass();
                    tg3Var.a(j - this.h);
                    J(1);
                }
                synchronized (this.y0) {
                }
            }
        } catch (IllegalStateException e) {
            int i = up3.a;
            if (i < 21 || !(e instanceof MediaCodec.CodecException)) {
                StackTraceElement[] stackTrace = e.getStackTrace();
                if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                    throw e;
                }
            }
            G(e);
            if (i >= 21) {
                if (e instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e).isRecoverable() : false) {
                    z = true;
                }
            }
            if (z) {
                b0();
            }
            throw d(y(e, this.O), this.y, z, 4003);
        }
    }

    public final void f0() throws mi1 {
        try {
            z(this.B);
            throw null;
        } catch (MediaCryptoException e) {
            throw d(e, this.y, false, 6006);
        }
    }

    @Override // com.snap.camerakit.internal.k80
    public void g(long j, boolean z) throws mi1 {
        int i;
        this.t0 = false;
        this.u0 = false;
        this.w0 = false;
        if (this.h0) {
            this.r.b();
            this.q.b();
            this.i0 = false;
        } else if (W()) {
            Y();
        }
        zd1 zd1Var = this.s;
        synchronized (zd1Var) {
            i = zd1Var.d;
        }
        if (i > 0) {
            this.v0 = true;
        }
        this.s.a();
        int i2 = this.B0;
        if (i2 != 0) {
            int i3 = i2 - 1;
            this.A0 = this.w[i3];
            this.z0 = this.v[i3];
            this.B0 = 0;
        }
    }

    @Override // com.snap.camerakit.internal.k80
    public boolean n() {
        return this.u0;
    }

    @Override // com.snap.camerakit.internal.k80
    public boolean o() {
        boolean zIsReady;
        if (this.y != null) {
            if (l()) {
                zIsReady = this.j;
            } else {
                tg3 tg3Var = this.f;
                tg3Var.getClass();
                zIsReady = tg3Var.isReady();
            }
            if (!zIsReady) {
                if ((this.d0 >= 0) || (this.b0 != -9223372036854775807L && SystemClock.elapsedRealtime() < this.b0)) {
                }
            }
            return true;
        }
        return false;
    }

    public abstract float t(float f, th4[] th4VarArr);

    public abstract int u(gl4 gl4Var, th4 th4Var);

    public abstract cc1 v(do3 do3Var, th4 th4Var, th4 th4Var2);

    /* JADX WARN: Code duplicated, block: B:58:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c3  */
    public cc1 w(sr4 sr4Var) throws mi1 {
        boolean z = true;
        this.v0 = true;
        th4 th4Var = sr4Var.b;
        th4Var.getClass();
        int i = 0;
        if (th4Var.l == null) {
            throw d(new IllegalArgumentException(), th4Var, false, 4005);
        }
        dg3 dg3Var = sr4Var.a;
        dg3.b(this.B, dg3Var);
        this.B = dg3Var;
        this.y = th4Var;
        if (this.h0) {
            this.j0 = true;
            return null;
        }
        wi2 wi2Var = this.H;
        if (wi2Var == null) {
            this.M = null;
            Y();
            return null;
        }
        do3 do3Var = this.O;
        th4 th4Var2 = this.I;
        dg3 dg3Var2 = this.A;
        if (dg3Var2 != dg3Var) {
            if (dg3Var != null && dg3Var2 != null && up3.a >= 23) {
                UUID uuid = zu4.e;
                if (!uuid.equals(dg3Var2.c()) && !uuid.equals(dg3Var.c())) {
                    z(dg3Var);
                }
            }
            if (this.o0) {
                this.m0 = 1;
                this.n0 = 3;
            } else {
                b0();
                Y();
            }
            return new cc1(do3Var.a, th4Var2, th4Var, 0, n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
        }
        boolean z2 = dg3Var != dg3Var2;
        if (z2 && up3.a < 23) {
            throw new IllegalStateException();
        }
        cc1 cc1VarV = v(do3Var, th4Var2, th4Var);
        int i2 = cc1VarV.d;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException();
                    }
                    if (R(th4Var)) {
                        this.I = th4Var;
                        if (z2 && !T()) {
                            i = 2;
                        }
                    } else {
                        i = 16;
                    }
                } else if (R(th4Var)) {
                    this.k0 = true;
                    this.l0 = 1;
                    int i3 = this.P;
                    if (i3 != 2 && (i3 != 1 || th4Var.q != th4Var2.q || th4Var.r != th4Var2.r)) {
                        z = false;
                    }
                    this.X = z;
                    this.I = th4Var;
                    if (z2 && !T()) {
                        i = 2;
                    }
                } else {
                    i = 16;
                }
            } else if (R(th4Var)) {
                this.I = th4Var;
                if (z2) {
                    if (!T()) {
                        i = 2;
                    }
                } else if (this.o0) {
                    this.m0 = 1;
                    if (this.R || this.T) {
                        this.n0 = 3;
                        i = 2;
                    } else {
                        this.n0 = 1;
                    }
                }
            } else {
                i = 16;
            }
        } else if (this.o0) {
            this.m0 = 1;
            this.n0 = 3;
        } else {
            b0();
            Y();
        }
        if (cc1VarV.d == 0 || (this.H == wi2Var && this.n0 != 3)) {
            return cc1VarV;
        }
        return new cc1(do3Var.a, th4Var2, th4Var, 0, i);
    }

    public abstract yo1 x(do3 do3Var, th4 th4Var, MediaCrypto mediaCrypto, float f);

    public fd3 y(IllegalStateException illegalStateException, do3 do3Var) {
        return new fd3(illegalStateException, do3Var);
    }

    public final dl3 z(dg3 dg3Var) {
        dg3Var.getClass();
        return null;
    }
}
