package com.snap.camerakit.internal;

import android.media.AudioTrack;
import android.os.ConditionVariable;
import android.os.SystemClock;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.UByte;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class l80 {
    public boolean A;
    public long B;
    public float C;
    public fw1[] D;
    public ByteBuffer[] E;
    public ByteBuffer F;
    public int G;
    public ByteBuffer H;
    public byte[] I;
    public int J;
    public int K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public int P;
    public zq2 Q;
    public boolean R;
    public long S;
    public boolean T;
    public boolean U;
    public final ww5 a;
    public final qn4 b;
    public final x86 c;
    public final fw1[] d;
    public final fw1[] e;
    public final ConditionVariable f;
    public final n25 g;
    public final ArrayDeque h;
    public ay i;
    public final h3 j;
    public final h3 k;
    public ht2 l;
    public rm5 m;
    public rm5 n;
    public AudioTrack o;
    public yv1 p;
    public q66 q;
    public q66 r;
    public ByteBuffer s;
    public int t;
    public long u;
    public long v;
    public long w;
    public long x;
    public int y;
    public boolean z;

    public l80(fw1[] fw1VarArr) {
        ww5 ww5Var = new ww5(fw1VarArr);
        this.a = ww5Var;
        int i = up3.a;
        this.f = new ConditionVariable(true);
        this.g = new n25(new gd(this));
        qn4 qn4Var = new qn4();
        this.b = qn4Var;
        x86 x86Var = new x86();
        this.c = x86Var;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new vw4(), qn4Var, x86Var);
        Collections.addAll(arrayList, ww5Var.a);
        this.d = (fw1[]) arrayList.toArray(new fw1[0]);
        this.e = new fw1[]{new l42()};
        this.C = 1.0f;
        this.p = yv1.f;
        this.P = 0;
        this.Q = new zq2();
        this.r = new q66(hb3.d, false, 0L, 0L);
        this.K = -1;
        this.D = new fw1[0];
        this.E = new ByteBuffer[0];
        this.h = new ArrayDeque();
        this.j = new h3();
        this.k = new h3();
    }

    public static boolean g(AudioTrack audioTrack) {
        return up3.a >= 29 && audioTrack.isOffloadedPlayback();
    }

    public final int a(th4 th4Var) {
        if (!"audio/raw".equals(th4Var.l)) {
            if (!this.T) {
                int i = up3.a;
            }
            return 0;
        }
        if (up3.v(th4Var.A)) {
            return th4Var.A != 2 ? 1 : 2;
        }
        LogInstrumentation.w("DefaultAudioSink", "Invalid PCM encoding: " + th4Var.A);
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f2  */
    public final long b(boolean z) {
        long j;
        long jB;
        long j2;
        long jF;
        boolean zB;
        long j3;
        Method method;
        if (!n() || this.A) {
            return Long.MIN_VALUE;
        }
        n25 n25Var = this.g;
        AudioTrack audioTrack = n25Var.c;
        audioTrack.getClass();
        if (audioTrack.getPlayState() == 3) {
            long jB2 = n25Var.b(n25Var.a());
            if (jB2 == 0) {
                j = 1000;
            } else {
                long jNanoTime = System.nanoTime() / 1000;
                j = 1000;
                if (jNanoTime - n25Var.m >= 30000) {
                    long[] jArr = n25Var.b;
                    int i = n25Var.v;
                    jArr[i] = jB2 - jNanoTime;
                    n25Var.v = (i + 1) % 10;
                    int i2 = n25Var.w;
                    if (i2 < 10) {
                        n25Var.w = i2 + 1;
                    }
                    n25Var.m = jNanoTime;
                    n25Var.l = 0L;
                    int i3 = 0;
                    while (true) {
                        int i4 = n25Var.w;
                        if (i3 >= i4) {
                            break;
                        }
                        n25Var.l = (n25Var.b[i3] / ((long) i4)) + n25Var.l;
                        i3++;
                    }
                }
                if (!n25Var.h) {
                    ks4 ks4Var = n25Var.f;
                    ks4Var.getClass();
                    ki4 ki4Var = ks4Var.a;
                    if (ki4Var == null || jNanoTime - ks4Var.e < ks4Var.d) {
                        zB = false;
                    } else {
                        ks4Var.e = jNanoTime;
                        zB = ki4Var.b();
                        int i5 = ks4Var.b;
                        if (i5 != 0) {
                            if (i5 != 1) {
                                if (i5 != 2) {
                                    if (i5 != 3) {
                                        if (i5 != 4) {
                                            throw new IllegalStateException();
                                        }
                                    } else if (zB) {
                                        ks4Var.a();
                                    }
                                } else if (!zB) {
                                    ks4Var.a();
                                }
                            } else if (!zB) {
                                ks4Var.a();
                            } else if (ks4Var.a.e > ks4Var.f) {
                                ks4Var.b(2);
                            }
                        } else if (zB) {
                            if (ks4Var.a.a() >= ks4Var.c) {
                                ks4Var.f = ks4Var.a.e;
                                ks4Var.b(1);
                            } else {
                                zB = false;
                            }
                        } else if (jNanoTime - ks4Var.c > 500000) {
                            ks4Var.b(3);
                        }
                    }
                    if (zB) {
                        ki4 ki4Var2 = ks4Var.a;
                        long jA = ki4Var2 != null ? ki4Var2.a() : -9223372036854775807L;
                        j3 = 5000000;
                        ki4 ki4Var3 = ks4Var.a;
                        long j4 = ki4Var3 != null ? ki4Var3.e : -1L;
                        if (Math.abs(jA - jNanoTime) > 5000000) {
                            gd gdVar = n25Var.a;
                            StringBuilder sb = new StringBuilder("Spurious audio timestamp (system clock mismatch): ");
                            sb.append(j4);
                            sb.append(", ");
                            sb.append(jA);
                            sb.append(", ");
                            sb.append(jNanoTime);
                            sb.append(", ");
                            sb.append(jB2);
                            sb.append(", ");
                            l80 l80Var = gdVar.a;
                            rm5 rm5Var = l80Var.n;
                            sb.append(rm5Var.c == 0 ? l80Var.u / ((long) rm5Var.b) : l80Var.v);
                            sb.append(", ");
                            sb.append(gdVar.a.l());
                            LogInstrumentation.w("DefaultAudioSink", sb.toString());
                            ks4Var.b(4);
                        } else if (Math.abs(n25Var.b(j4) - jB2) > 5000000) {
                            gd gdVar2 = n25Var.a;
                            StringBuilder sb2 = new StringBuilder("Spurious audio timestamp (frame position mismatch): ");
                            sb2.append(j4);
                            sb2.append(", ");
                            sb2.append(jA);
                            sb2.append(", ");
                            sb2.append(jNanoTime);
                            sb2.append(", ");
                            sb2.append(jB2);
                            sb2.append(", ");
                            l80 l80Var2 = gdVar2.a;
                            rm5 rm5Var2 = l80Var2.n;
                            sb2.append(rm5Var2.c == 0 ? l80Var2.u / ((long) rm5Var2.b) : l80Var2.v);
                            sb2.append(", ");
                            sb2.append(gdVar2.a.l());
                            LogInstrumentation.w("DefaultAudioSink", sb2.toString());
                            ks4Var.b(4);
                        } else if (ks4Var.b == 4) {
                            ks4Var.a();
                        }
                    } else {
                        j3 = 5000000;
                    }
                    if (n25Var.q && (method = n25Var.n) != null && jNanoTime - n25Var.r >= 500000) {
                        try {
                            AudioTrack audioTrack2 = n25Var.c;
                            audioTrack2.getClass();
                            Integer num = (Integer) method.invoke(audioTrack2, null);
                            int i6 = up3.a;
                            long jIntValue = (((long) num.intValue()) * 1000) - n25Var.i;
                            n25Var.o = jIntValue;
                            long jMax = Math.max(jIntValue, 0L);
                            n25Var.o = jMax;
                            if (jMax > j3) {
                                LogInstrumentation.w("DefaultAudioSink", "Ignoring impossibly large audio latency: " + jMax);
                                n25Var.o = 0L;
                            }
                        } catch (Exception unused) {
                            n25Var.n = null;
                        }
                        n25Var.r = jNanoTime;
                    }
                }
            }
        } else {
            j = 1000;
        }
        long jNanoTime2 = System.nanoTime() / j;
        ks4 ks4Var2 = n25Var.f;
        ks4Var2.getClass();
        boolean z2 = ks4Var2.b == 2;
        if (z2) {
            ki4 ki4Var4 = ks4Var2.a;
            long jB3 = n25Var.b(ki4Var4 != null ? ki4Var4.e : -1L);
            ki4 ki4Var5 = ks4Var2.a;
            long jA2 = jNanoTime2 - (ki4Var5 != null ? ki4Var5.a() : -9223372036854775807L);
            float f = n25Var.j;
            int i7 = up3.a;
            if (f != 1.0f) {
                jA2 = Math.round(jA2 * ((double) f));
            }
            jB = jA2 + jB3;
        } else {
            jB = n25Var.w == 0 ? n25Var.b(n25Var.a()) : n25Var.l + jNanoTime2;
            if (!z) {
                jB = Math.max(0L, jB - n25Var.o);
            }
        }
        if (n25Var.D != z2) {
            n25Var.F = n25Var.C;
            n25Var.E = n25Var.B;
        }
        long j5 = jNanoTime2 - n25Var.F;
        long j6 = 1000000;
        if (j5 < 1000000) {
            long j7 = n25Var.E;
            float f2 = n25Var.j;
            int i8 = up3.a;
            long jRound = f2 == 1.0f ? j5 : Math.round(j5 * ((double) f2));
            long j8 = (j5 * j) / j6;
            jB = (((j - j8) * (jRound + j7)) + (jB * j8)) / j;
        } else {
            j6 = 1000000;
        }
        if (!n25Var.k) {
            long j9 = n25Var.B;
            if (jB > j9) {
                n25Var.k = true;
                long jT = up3.t(jB - j9);
                float f3 = n25Var.j;
                if (f3 != 1065353216) {
                    jT = Math.round(jT / ((double) f3));
                }
                long jCurrentTimeMillis = System.currentTimeMillis() - up3.t(jT);
                ht2 ht2Var = n25Var.a.a.l;
                if (ht2Var != null) {
                    ht2Var.a.E0.j(jCurrentTimeMillis);
                }
            }
        }
        n25Var.C = jNanoTime2;
        n25Var.B = jB;
        n25Var.D = z2;
        long jMin = Math.min(jB, (l() * j6) / ((long) this.n.e));
        while (!this.h.isEmpty() && jMin >= ((q66) this.h.getFirst()).d) {
            this.r = (q66) this.h.remove();
        }
        q66 q66Var = this.r;
        long j10 = jMin - q66Var.d;
        if (q66Var.a.equals(hb3.d)) {
            j2 = this.r.c + j10;
        } else if (this.h.isEmpty()) {
            cs4 cs4Var = this.a.c;
            if (cs4Var.o >= 1024) {
                long j11 = cs4Var.n;
                di4 di4Var = cs4Var.j;
                di4Var.getClass();
                long j12 = j11 - ((long) ((di4Var.k * di4Var.b) * 2));
                int i9 = cs4Var.h.a;
                int i10 = cs4Var.g.a;
                jF = i9 == i10 ? up3.f(j10, j12, cs4Var.o) : up3.f(j10, j12 * ((long) i9), cs4Var.o * ((long) i10));
            } else {
                jF = (long) (((double) cs4Var.c) * j10);
            }
            j2 = jF + this.r.c;
        } else {
            q66 q66Var2 = (q66) this.h.getFirst();
            long jRound2 = q66Var2.d - jMin;
            float f4 = this.r.a.a;
            int i11 = up3.a;
            if (f4 != r5) {
                jRound2 = Math.round(jRound2 * ((double) f4));
            }
            j2 = q66Var2.c - jRound2;
        }
        return ((this.a.b.t * j6) / ((long) this.n.e)) + j2;
    }

    public final void c(long j) {
        hb3 hb3Var;
        boolean z;
        if (this.R || !"audio/raw".equals(this.n.a.l)) {
            hb3Var = hb3.d;
        } else {
            int i = this.n.a.A;
            ww5 ww5Var = this.a;
            hb3Var = k().a;
            cs4 cs4Var = ww5Var.c;
            float f = hb3Var.a;
            if (cs4Var.c != f) {
                cs4Var.c = f;
                cs4Var.i = true;
            }
            float f2 = hb3Var.b;
            if (cs4Var.d != f2) {
                cs4Var.d = f2;
                cs4Var.i = true;
            }
        }
        hb3 hb3Var2 = hb3Var;
        int i2 = 0;
        if (this.R || !"audio/raw".equals(this.n.a.l)) {
            z = false;
        } else {
            int i3 = this.n.a.A;
            ww5 ww5Var2 = this.a;
            boolean z2 = k().b;
            ww5Var2.b.m = z2;
            z = z2;
        }
        this.h.add(new q66(hb3Var2, z, Math.max(0L, j), (l() * 1000000) / ((long) this.n.e)));
        fw1[] fw1VarArr = this.n.i;
        ArrayList arrayList = new ArrayList();
        for (fw1 fw1Var : fw1VarArr) {
            if (fw1Var.d()) {
                arrayList.add(fw1Var);
            } else {
                fw1Var.flush();
            }
        }
        int size = arrayList.size();
        this.D = (fw1[]) arrayList.toArray(new fw1[size]);
        this.E = new ByteBuffer[size];
        while (true) {
            fw1[] fw1VarArr2 = this.D;
            if (i2 >= fw1VarArr2.length) {
                break;
            }
            fw1 fw1Var2 = fw1VarArr2[i2];
            fw1Var2.flush();
            this.E[i2] = fw1Var2.a();
            i2++;
        }
        ht2 ht2Var = this.l;
        if (ht2Var != null) {
            ht2Var.a.E0.p(z);
        }
    }

    public final void d(th4 th4Var, int[] iArr) throws na3 {
        int i;
        int i2;
        if (!"audio/raw".equals(th4Var.l)) {
            int i3 = up3.a;
            throw new na3("Unable to configure passthrough for: " + th4Var, th4Var);
        }
        if (!up3.v(th4Var.A)) {
            throw new IllegalArgumentException();
        }
        int iB = up3.b(th4Var.A, th4Var.y);
        fw1[] fw1VarArr = this.d;
        x86 x86Var = this.c;
        int i4 = th4Var.B;
        int i5 = th4Var.C;
        x86Var.i = i4;
        x86Var.j = i5;
        if (up3.a < 21 && th4Var.y == 8 && iArr == null) {
            int[] iArr2 = new int[6];
            for (int i6 = 0; i6 < 6; i6++) {
                iArr2[i6] = i6;
            }
            iArr = iArr2;
        }
        this.b.i = iArr;
        es0 es0Var = new es0(th4Var.z, th4Var.y, th4Var.A);
        for (fw1 fw1Var : fw1VarArr) {
            try {
                es0 es0VarA = fw1Var.a(es0Var);
                if (fw1Var.d()) {
                    es0Var = es0VarA;
                }
            } catch (bc1 e) {
                throw new na3(e, th4Var);
            }
        }
        int i7 = es0Var.c;
        int i8 = es0Var.a;
        int i9 = es0Var.b;
        switch (i9) {
            case 1:
                i2 = 4;
                i = i2;
                break;
            case 2:
                i2 = 12;
                i = i2;
                break;
            case 3:
                i2 = 28;
                i = i2;
                break;
            case 4:
                i2 = n36.BITMOJI_APP_NAVIGATION_BUTTON_TAP_FIELD_NUMBER;
                i = i2;
                break;
            case 5:
                i2 = n36.BITMOJI_APP_STICKER_SEARCH_SEQUENCE_FIELD_NUMBER;
                i = i2;
                break;
            case 6:
                i2 = n36.LENSSTUDIO_SCRIPTNODE_FAVORITE_FIELD_NUMBER;
                i = i2;
                break;
            case 7:
                i2 = 1276;
                i = i2;
                break;
            case 8:
                int i10 = up3.a;
                if (i10 >= 23 || i10 >= 21) {
                    i2 = 6396;
                    i = i2;
                    break;
                }
            default:
                i = 0;
                break;
        }
        int iB2 = up3.b(i7, i9);
        if (i7 == 0) {
            throw new na3("Invalid output encoding (mode=0) for: " + th4Var, th4Var);
        }
        if (i == 0) {
            throw new na3("Invalid output channel config (mode=0) for: " + th4Var, th4Var);
        }
        this.T = false;
        rm5 rm5Var = new rm5(th4Var, iB, 0, iB2, i8, i, i7, false, fw1VarArr);
        if (n()) {
            this.m = rm5Var;
        } else {
            this.n = rm5Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00eb  */
    public final void e(ByteBuffer byteBuffer, long j) throws Exception {
        ByteBuffer byteBuffer2;
        int iWrite;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer3 = this.H;
            if (byteBuffer3 == null) {
                this.H = byteBuffer;
                if (up3.a < 21) {
                    int iRemaining = byteBuffer.remaining();
                    byte[] bArr = this.I;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.I = new byte[iRemaining];
                    }
                    int iPosition = byteBuffer.position();
                    byteBuffer.get(this.I, 0, iRemaining);
                    byteBuffer.position(iPosition);
                    this.J = 0;
                }
            } else if (byteBuffer3 != byteBuffer) {
                throw new IllegalArgumentException();
            }
            int iRemaining2 = byteBuffer.remaining();
            int i = up3.a;
            if (i < 21) {
                n25 n25Var = this.g;
                int iA = n25Var.e - ((int) (this.w - (n25Var.a() * ((long) n25Var.d))));
                if (iA > 0) {
                    iWrite = this.o.write(this.I, this.J, Math.min(iRemaining2, iA));
                    if (iWrite > 0) {
                        this.J += iWrite;
                        byteBuffer.position(byteBuffer.position() + iWrite);
                    }
                    byteBuffer2 = byteBuffer;
                } else {
                    byteBuffer2 = byteBuffer;
                    iWrite = 0;
                }
            } else if (!this.R) {
                byteBuffer2 = byteBuffer;
                iWrite = this.o.write(byteBuffer2, iRemaining2, 1);
            } else {
                if (j == -9223372036854775807L) {
                    throw new IllegalStateException();
                }
                AudioTrack audioTrack = this.o;
                if (i >= 26) {
                    byteBuffer2 = byteBuffer;
                    iWrite = audioTrack.write(byteBuffer2, iRemaining2, 1, j * 1000);
                } else {
                    byteBuffer2 = byteBuffer;
                    if (this.s == null) {
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
                        this.s = byteBufferAllocate;
                        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
                        this.s.putInt(1431633921);
                    }
                    if (this.t == 0) {
                        this.s.putInt(4, iRemaining2);
                        this.s.putLong(8, j * 1000);
                        this.s.position(0);
                        this.t = iRemaining2;
                    }
                    int iRemaining3 = this.s.remaining();
                    if (iRemaining3 <= 0) {
                        iWrite = audioTrack.write(byteBuffer2, iRemaining2, 1);
                        if (iWrite < 0) {
                            this.t = 0;
                        } else {
                            this.t -= iWrite;
                        }
                    } else {
                        iWrite = audioTrack.write(this.s, iRemaining3, 1);
                        if (iWrite < 0) {
                            this.t = 0;
                        } else if (iWrite < iRemaining3) {
                            iWrite = 0;
                        } else {
                            iWrite = audioTrack.write(byteBuffer2, iRemaining2, 1);
                            if (iWrite < 0) {
                                this.t = 0;
                            } else {
                                this.t -= iWrite;
                            }
                        }
                    }
                }
            }
            this.S = SystemClock.elapsedRealtime();
            if (iWrite < 0) {
                boolean z = (i >= 24 && iWrite == -6) || iWrite == -32;
                if (z && this.n.c == 1) {
                    this.T = true;
                }
                k64 k64Var = new k64(iWrite, this.n.a, z);
                ht2 ht2Var = this.l;
                if (ht2Var != null) {
                    LogInstrumentation.e("MediaCodecAudioRenderer", bn5.a("Audio sink error", k64Var));
                    ht2Var.a.E0.m(k64Var);
                }
                if (k64Var.a) {
                    throw k64Var;
                }
                h3 h3Var = this.k;
                h3Var.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (h3Var.a == null) {
                    h3Var.a = k64Var;
                    h3Var.b = 100 + jElapsedRealtime;
                }
                if (jElapsedRealtime >= h3Var.b) {
                    Exception exc = h3Var.a;
                    if (exc != k64Var) {
                        exc.addSuppressed(k64Var);
                    }
                    Exception exc2 = h3Var.a;
                    h3Var.a = null;
                    throw exc2;
                }
                return;
            }
            this.k.a = null;
            if (g(this.o)) {
                long j2 = this.x;
                if (j2 > 0) {
                    this.U = false;
                }
                if (this.N && this.l != null && iWrite < iRemaining2 && !this.U) {
                    n25 n25Var2 = this.g;
                    long jT = up3.t(n25Var2.b(j2 - n25Var2.a()));
                    g24 g24Var = this.l.a.N0;
                    if (g24Var != null && jT >= 2000) {
                        g24Var.a.G = true;
                    }
                }
            }
            int i2 = this.n.c;
            if (i2 == 0) {
                this.w += (long) iWrite;
            }
            if (iWrite == iRemaining2) {
                if (i2 != 0) {
                    if (byteBuffer2 != this.F) {
                        throw new IllegalStateException();
                    }
                    this.x += (long) (this.y * this.G);
                }
                this.H = null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0028 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x0029  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0029 -> B:5:0x0009). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final boolean f() {
        /*
            r9 = this;
            int r0 = r9.K
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 != r3) goto Lb
            r9.K = r2
        L9:
            r0 = r1
            goto Lc
        Lb:
            r0 = r2
        Lc:
            int r4 = r9.K
            com.snap.camerakit.internal.fw1[] r5 = r9.D
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L2f
            r4 = r5[r4]
            if (r0 == 0) goto L1f
            r4.b()
        L1f:
            r9.j(r7)
            boolean r0 = r4.c()
            if (r0 != 0) goto L29
            return r2
        L29:
            int r0 = r9.K
            int r0 = r0 + r1
            r9.K = r0
            goto L9
        L2f:
            java.nio.ByteBuffer r0 = r9.H
            if (r0 == 0) goto L3b
            r9.e(r0, r7)
            java.nio.ByteBuffer r0 = r9.H
            if (r0 == 0) goto L3b
            return r2
        L3b:
            r9.K = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snap.camerakit.internal.l80.f():boolean");
    }

    /* JADX WARN: Code duplicated, block: B:129:0x020e  */
    /* JADX WARN: Code duplicated, block: B:132:0x0213  */
    /* JADX WARN: Code duplicated, block: B:133:0x0216  */
    /* JADX WARN: Code duplicated, block: B:134:0x021a  */
    /* JADX WARN: Code duplicated, block: B:192:0x034f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x0138  */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00fd, code lost:
    
        if (r5.a() == 0) goto L64;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(ByteBuffer byteBuffer, long j, int i) throws Exception {
        boolean z;
        int iB;
        int i2;
        byte b;
        int i3;
        byte b2;
        int i4;
        ByteBuffer byteBuffer2 = this.F;
        if (byteBuffer2 != null && byteBuffer != byteBuffer2) {
            throw new IllegalArgumentException();
        }
        if (this.m != null) {
            if (!f()) {
                return false;
            }
            rm5 rm5Var = this.m;
            rm5 rm5Var2 = this.n;
            rm5Var.getClass();
            if (rm5Var2.c == rm5Var.c && rm5Var2.g == rm5Var.g && rm5Var2.e == rm5Var.e && rm5Var2.f == rm5Var.f && rm5Var2.d == rm5Var.d) {
                this.n = this.m;
                this.m = null;
                if (g(this.o)) {
                    this.o.setOffloadEndOfStream();
                    AudioTrack audioTrack = this.o;
                    th4 th4Var = this.n.a;
                    audioTrack.setOffloadDelayPadding(th4Var.B, th4Var.C);
                    this.U = true;
                }
            } else {
                q();
                if (n() && this.g.c(l())) {
                    return false;
                }
                i();
            }
            c(j);
        }
        if (!n()) {
            try {
                m();
            } catch (ol3 e) {
                if (e.a) {
                    throw e;
                }
                h3 h3Var = this.j;
                h3Var.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (h3Var.a == null) {
                    h3Var.a = e;
                    h3Var.b = 100 + jElapsedRealtime;
                }
                if (jElapsedRealtime < h3Var.b) {
                    return false;
                }
                Exception exc = h3Var.a;
                if (exc != e) {
                    exc.addSuppressed(e);
                }
                Exception exc2 = h3Var.a;
                h3Var.a = null;
                throw exc2;
            }
        }
        this.j.a = null;
        if (this.A) {
            this.B = Math.max(0L, j);
            this.z = false;
            this.A = false;
            c(j);
            if (this.N) {
                p();
            }
        }
        n25 n25Var = this.g;
        long jL = l();
        AudioTrack audioTrack2 = n25Var.c;
        audioTrack2.getClass();
        int playState = audioTrack2.getPlayState();
        if (n25Var.h) {
            if (playState == 2) {
                n25Var.p = false;
            } else if (playState == 1) {
            }
            return false;
        }
        boolean z2 = n25Var.p;
        boolean zC = n25Var.c(jL);
        n25Var.p = zC;
        if (z2 && !zC && playState != 1) {
            gd gdVar = n25Var.a;
            int i5 = n25Var.e;
            long jT = up3.t(n25Var.i);
            if (gdVar.a.l != null) {
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                l80 l80Var = gdVar.a;
                l80Var.l.a.E0.i(i5, jT, jElapsedRealtime2 - l80Var.S);
            }
        }
        if (this.F == null) {
            if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
                throw new IllegalArgumentException();
            }
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            rm5 rm5Var3 = this.n;
            if (rm5Var3.c != 0 && this.y == 0) {
                int i6 = rm5Var3.g;
                z = false;
                char c = 4;
                switch (i6) {
                    case 5:
                    case 6:
                    case 18:
                        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                            iB = px2.a[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER;
                        } else {
                            iB = 1536;
                        }
                        this.y = iB;
                        if (iB == 0) {
                            return true;
                        }
                        break;
                    case 7:
                    case 8:
                        int iPosition = byteBuffer.position();
                        byte b3 = byteBuffer.get(iPosition);
                        if (b3 != -2) {
                            if (b3 == -1) {
                                i2 = (byteBuffer.get(iPosition + 4) & 7) << 4;
                                b2 = byteBuffer.get(iPosition + 7);
                            } else if (b3 != 31) {
                                i2 = (byteBuffer.get(iPosition + 4) & 1) << 6;
                                b = byteBuffer.get(iPosition + 5);
                            } else {
                                i2 = (byteBuffer.get(iPosition + 5) & 7) << 4;
                                b2 = byteBuffer.get(iPosition + 6);
                            }
                            i3 = b2 & 60;
                            iB = (((i3 >> 2) | i2) + 1) * 32;
                            this.y = iB;
                            if (iB == 0) {
                                return true;
                            }
                        } else {
                            i2 = (byteBuffer.get(iPosition + 5) & 1) << 6;
                            b = byteBuffer.get(iPosition + 4);
                        }
                        i3 = b & 252;
                        iB = (((i3 >> 2) | i2) + 1) * 32;
                        this.y = iB;
                        if (iB == 0) {
                            return true;
                        }
                        break;
                    case 9:
                        int iPosition2 = byteBuffer.position();
                        int i7 = up3.a;
                        int iReverseBytes = byteBuffer.getInt(iPosition2);
                        if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                            iReverseBytes = Integer.reverseBytes(iReverseBytes);
                        }
                        iB = uv2.b(iReverseBytes);
                        if (iB == -1) {
                            throw new IllegalArgumentException();
                        }
                        this.y = iB;
                        if (iB == 0) {
                            return true;
                        }
                        break;
                    case 10:
                    case 16:
                        iB = 1024;
                        this.y = iB;
                        if (iB == 0) {
                            return true;
                        }
                        break;
                    case 11:
                    case 12:
                        iB = 2048;
                        this.y = iB;
                        if (iB == 0) {
                            return true;
                        }
                        break;
                    case 13:
                    default:
                        throw new IllegalStateException(ue5.a(i6, "Unexpected audio encoding: "));
                    case 14:
                        int iPosition3 = byteBuffer.position();
                        int iLimit = byteBuffer.limit() - 10;
                        int i8 = iPosition3;
                        while (true) {
                            if (i8 <= iLimit) {
                                int i9 = up3.a;
                                int iReverseBytes2 = byteBuffer.getInt(i8 + 4);
                                char c2 = c;
                                if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                    iReverseBytes2 = Integer.reverseBytes(iReverseBytes2);
                                }
                                if ((iReverseBytes2 & (-2)) == -126718022) {
                                    i4 = i8 - iPosition3;
                                } else {
                                    i8++;
                                    c = c2;
                                }
                            } else {
                                i4 = -1;
                            }
                        }
                        if (i4 == -1) {
                            iB = 0;
                        } else {
                            iB = (40 << ((byteBuffer.get((byteBuffer.position() + i4) + ((byteBuffer.get((byteBuffer.position() + i4) + 7) & UByte.MAX_VALUE) == 187 ? 9 : 8)) >> 4) & 7)) * 16;
                        }
                        this.y = iB;
                        if (iB == 0) {
                            return true;
                        }
                        break;
                    case 15:
                        iB = 512;
                        this.y = iB;
                        if (iB == 0) {
                            return true;
                        }
                        break;
                    case 17:
                        byte[] bArr = new byte[16];
                        int iPosition4 = byteBuffer.position();
                        byteBuffer.get(bArr);
                        byteBuffer.position(iPosition4);
                        um umVar = new um(bArr);
                        umVar.a(16);
                        if (umVar.a(16) == 65535) {
                            umVar.a(24);
                        }
                        if (umVar.a(2) == 3) {
                            do {
                                umVar.a(2);
                            } while (umVar.c());
                        }
                        int iA = umVar.a(10);
                        if (umVar.c() && umVar.a(3) > 0) {
                            int i10 = umVar.b;
                            umVar.b = i10;
                            int i11 = umVar.c;
                            int i12 = i11 + 2;
                            umVar.c = i12;
                            if (i12 > 7) {
                                umVar.b = i10 + 1;
                                umVar.c = i11 - 6;
                            }
                            umVar.b();
                        }
                        char c3 = umVar.c() ? (char) 48000 : (char) 44100;
                        int iA2 = umVar.a(4);
                        if (c3 == 44100 && iA2 == 13) {
                            iB = i73.a[iA2];
                        } else if (c3 == 48000) {
                            int[] iArr = i73.a;
                            if (iA2 < 14) {
                                int i13 = iArr[iA2];
                                int i14 = iA % 5;
                                if (i14 == 1) {
                                    if (iA2 != 3 || iA2 == 8) {
                                        iB = i13 + 1;
                                    } else {
                                        iB = i13;
                                    }
                                } else if (i14 != 2) {
                                    if (i14 == 3) {
                                        if (iA2 != 3) {
                                        }
                                        iB = i13 + 1;
                                    } else if (i14 == 4 && (iA2 == 3 || iA2 == 8 || iA2 == 11)) {
                                        iB = i13 + 1;
                                    } else {
                                        iB = i13;
                                    }
                                } else if (iA2 == 8 || iA2 == 11) {
                                    iB = i13 + 1;
                                } else {
                                    iB = i13;
                                }
                            } else {
                                iB = 0;
                            }
                        } else {
                            iB = 0;
                        }
                        this.y = iB;
                        if (iB == 0) {
                            return true;
                        }
                        break;
                }
            } else {
                z = false;
            }
            if (this.q != null) {
                if (!f()) {
                    return z;
                }
                c(j);
                this.q = null;
            }
            long j2 = this.B;
            rm5 rm5Var4 = this.n;
            long j3 = ((((rm5Var4.c == 0 ? this.u / ((long) rm5Var4.b) : this.v) - this.c.o) * 1000000) / ((long) rm5Var4.a.z)) + j2;
            if (!this.z && Math.abs(j3 - j) > 200000) {
                ht2 ht2Var = this.l;
                if (ht2Var != null) {
                    jv3 jv3Var = new jv3(j, j3);
                    LogInstrumentation.e("MediaCodecAudioRenderer", bn5.a("Audio sink error", jv3Var));
                    ht2Var.a.E0.m(jv3Var);
                }
                this.z = true;
            }
            if (this.z) {
                if (!f()) {
                    return z;
                }
                long j4 = j - j3;
                this.B += j4;
                this.z = z;
                c(j);
                ht2 ht2Var2 = this.l;
                if (ht2Var2 != null && j4 != 0) {
                    ht2Var2.a.L0 = true;
                }
            }
            if (this.n.c == 0) {
                this.u += (long) byteBuffer.remaining();
            } else {
                this.v += (long) (this.y * i);
            }
            this.F = byteBuffer;
            this.G = i;
        }
        j(j);
        if (!this.F.hasRemaining()) {
            this.F = null;
            this.G = 0;
            return true;
        }
        n25 n25Var2 = this.g;
        long jL2 = l();
        if (n25Var2.y == -9223372036854775807L || jL2 <= r9 || SystemClock.elapsedRealtime() - n25Var2.y < 200) {
            return false;
        }
        LogInstrumentation.w("DefaultAudioSink", "Resetting stalled audio track");
        i();
        return true;
    }

    public final void i() {
        if (n()) {
            this.u = 0L;
            this.v = 0L;
            this.w = 0L;
            this.x = 0L;
            this.U = false;
            this.y = 0;
            this.r = new q66(k().a, k().b, 0L, 0L);
            this.B = 0L;
            this.q = null;
            this.h.clear();
            this.F = null;
            this.G = 0;
            this.H = null;
            this.M = false;
            this.L = false;
            this.K = -1;
            this.s = null;
            this.t = 0;
            this.c.o = 0L;
            int i = 0;
            while (true) {
                fw1[] fw1VarArr = this.D;
                if (i >= fw1VarArr.length) {
                    break;
                }
                fw1 fw1Var = fw1VarArr[i];
                fw1Var.flush();
                this.E[i] = fw1Var.a();
                i++;
            }
            AudioTrack audioTrack = this.g.c;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 3) {
                this.o.pause();
            }
            if (g(this.o)) {
                ay ayVar = this.i;
                ayVar.getClass();
                ayVar.b(this.o);
            }
            AudioTrack audioTrack2 = this.o;
            this.o = null;
            if (up3.a < 21 && !this.O) {
                this.P = 0;
            }
            rm5 rm5Var = this.m;
            if (rm5Var != null) {
                this.n = rm5Var;
                this.m = null;
            }
            n25 n25Var = this.g;
            n25Var.l = 0L;
            n25Var.w = 0;
            n25Var.v = 0;
            n25Var.m = 0L;
            n25Var.C = 0L;
            n25Var.F = 0L;
            n25Var.k = false;
            n25Var.c = null;
            n25Var.f = null;
            this.f.close();
            new sc5(this, audioTrack2).start();
        }
        this.k.a = null;
        this.j.a = null;
    }

    public final void j(long j) throws Exception {
        ByteBuffer byteBuffer;
        int length = this.D.length;
        int i = length;
        while (i >= 0) {
            if (i > 0) {
                byteBuffer = this.E[i - 1];
            } else {
                byteBuffer = this.F;
                if (byteBuffer == null) {
                    byteBuffer = fw1.a;
                }
            }
            if (i == length) {
                e(byteBuffer, j);
            } else {
                fw1 fw1Var = this.D[i];
                if (i > this.K) {
                    fw1Var.b(byteBuffer);
                }
                ByteBuffer byteBufferA = fw1Var.a();
                this.E[i] = byteBufferA;
                if (byteBufferA.hasRemaining()) {
                    i++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            } else {
                i--;
            }
        }
    }

    public final q66 k() {
        q66 q66Var = this.q;
        if (q66Var != null) {
            return q66Var;
        }
        return !this.h.isEmpty() ? (q66) this.h.getLast() : this.r;
    }

    public final long l() {
        rm5 rm5Var = this.n;
        return rm5Var.c == 0 ? this.w / ((long) rm5Var.d) : this.x;
    }

    public final void m() throws ol3 {
        this.f.block();
        try {
            rm5 rm5Var = this.n;
            rm5Var.getClass();
            AudioTrack audioTrackB = rm5Var.b(this.R, this.p, this.P);
            this.o = audioTrackB;
            if (g(audioTrackB)) {
                AudioTrack audioTrack = this.o;
                if (this.i == null) {
                    this.i = new ay(this);
                }
                this.i.a(audioTrack);
                AudioTrack audioTrack2 = this.o;
                th4 th4Var = this.n.a;
                audioTrack2.setOffloadDelayPadding(th4Var.B, th4Var.C);
            }
            this.P = this.o.getAudioSessionId();
            n25 n25Var = this.g;
            AudioTrack audioTrack3 = this.o;
            rm5 rm5Var2 = this.n;
            boolean z = rm5Var2.c == 2;
            int i = rm5Var2.g;
            int i2 = rm5Var2.d;
            int i3 = rm5Var2.h;
            n25Var.c = audioTrack3;
            n25Var.d = i2;
            n25Var.e = i3;
            n25Var.f = new ks4(audioTrack3);
            n25Var.g = audioTrack3.getSampleRate();
            n25Var.h = z && up3.a < 23 && (i == 5 || i == 6);
            boolean zV = up3.v(i);
            n25Var.q = zV;
            n25Var.i = zV ? n25Var.b(i3 / i2) : -9223372036854775807L;
            n25Var.s = 0L;
            n25Var.t = 0L;
            n25Var.u = 0L;
            n25Var.p = false;
            n25Var.x = -9223372036854775807L;
            n25Var.y = -9223372036854775807L;
            n25Var.r = 0L;
            n25Var.o = 0L;
            n25Var.j = 1.0f;
            r();
            this.Q.getClass();
            this.A = true;
        } catch (ol3 e) {
            if (this.n.c == 1) {
                this.T = true;
            }
            ht2 ht2Var = this.l;
            if (ht2Var != null) {
                LogInstrumentation.e("MediaCodecAudioRenderer", bn5.a("Audio sink error", e));
                ht2Var.a.E0.m(e);
            }
            throw e;
        }
    }

    public final boolean n() {
        return this.o != null;
    }

    public final void o() {
        this.N = false;
        if (n()) {
            n25 n25Var = this.g;
            n25Var.l = 0L;
            n25Var.w = 0;
            n25Var.v = 0;
            n25Var.m = 0L;
            n25Var.C = 0L;
            n25Var.F = 0L;
            n25Var.k = false;
            if (n25Var.x == -9223372036854775807L) {
                ks4 ks4Var = n25Var.f;
                ks4Var.getClass();
                ks4Var.a();
                this.o.pause();
            }
        }
    }

    public final void p() {
        this.N = true;
        if (n()) {
            ks4 ks4Var = this.g.f;
            ks4Var.getClass();
            ks4Var.a();
            this.o.play();
        }
    }

    public final void q() {
        if (this.M) {
            return;
        }
        this.M = true;
        n25 n25Var = this.g;
        long jL = l();
        n25Var.z = n25Var.a();
        n25Var.x = SystemClock.elapsedRealtime() * 1000;
        n25Var.A = jL;
        this.o.stop();
        this.t = 0;
    }

    public final void r() {
        if (n()) {
            if (up3.a >= 21) {
                this.o.setVolume(this.C);
                return;
            }
            AudioTrack audioTrack = this.o;
            float f = this.C;
            audioTrack.setStereoVolume(f, f);
        }
    }
}
