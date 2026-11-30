package am0;

import android.media.audiofx.NoiseSuppressor;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes31.dex */
public final class o7 implements s0 {
    public wc A;
    public j4 B;
    public sj C;
    public x8 D;
    public bm E;
    public NoiseSuppressor F;
    public volatile boolean G;
    public final an H;
    public final j2 I;
    public final CountDownLatch J;
    public final ti K;
    public d4 L;
    public boolean M;
    public final an N;
    public final Lazy O;
    public final ArrayList P;
    public final le Q;
    public final i6 a;
    public final k2 b;
    public final e6 c;
    public final wl d;
    public final m3 e;
    public final vn f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public s9 j;
    public s9 k;
    public boolean l;
    public s9 m;
    public nc n;
    public u4 o;
    public ma p;
    public Handler q;
    public AtomicInteger r;
    public Runnable s;
    public Runnable t;
    public Runnable u;
    public dg v;
    public final j2 w;
    public w3 x;
    public final Lazy y;
    public final Lazy z;

    public /* synthetic */ o7(z5 z5Var, z5 z5Var2) {
        final z5 z5Var3 = new z5() { // from class: am0.u6
            @Override // am0.z5
            public final Object get() {
                return o7.a();
            }
        };
        this(z5Var, z5Var2, z5Var3, new z5() { // from class: am0.f7
            @Override // am0.z5
            public final Object get() {
                return o7.d(z5Var3);
            }
        }, null, a9.a());
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0093  */
    public static final void A(o7 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        m3 m3Var = this$0.e;
        ll message = ll.l;
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        wc wcVarR = this$0.r();
        u4 u4Var = u4.EARLY_SETUP_CODEC;
        u4 u4Var2 = this$0.o;
        s9 s9Var = null;
        if (u4Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("earlyInitRecorderMode");
            u4Var2 = null;
        }
        if (u4Var != u4Var2) {
            u4 u4Var3 = u4.NOT_EARLY_SETUP;
            u4 u4Var4 = this$0.o;
            if (u4Var4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("earlyInitRecorderMode");
                u4Var4 = null;
            }
            if (u4Var3 == u4Var4 && Intrinsics.areEqual(Boolean.TRUE, (Boolean) this$0.i.getValue())) {
                yh.a.d("AsyncRecordingVideoComponent#setupCodecOnly");
                m3 m3Var2 = wcVarR.e;
                w9 message2 = w9.l;
                m3Var2.getClass();
                Intrinsics.checkNotNullParameter(message2, "message");
                yl ylVar = wcVarR.a;
                ylVar.getClass();
                d8 d8Var = new d8(new ai(ylVar));
                wcVarR.b.getClass();
                l5 l5Var = l5.a;
                Intrinsics.checkNotNullExpressionValue(l5Var, "complete()");
                d8Var.b(l5Var).l(wcVarR.c);
                Unit unit = Unit.INSTANCE;
            } else {
                ah ahVar = yh.a;
                ahVar.d("AsyncRecordingVideoComponent#setupCodecOnly");
                m3 m3Var3 = wcVarR.e;
                w9 message3 = w9.l;
                m3Var3.getClass();
                Intrinsics.checkNotNullParameter(message3, "message");
                yl ylVar2 = wcVarR.a;
                ylVar2.getClass();
                d8 d8Var2 = new d8(new ai(ylVar2));
                wcVarR.b.getClass();
                l5 l5Var2 = l5.a;
                Intrinsics.checkNotNullExpressionValue(l5Var2, "complete()");
                d8Var2.b(l5Var2).l(wcVarR.c);
                Unit unit2 = Unit.INSTANCE;
                ahVar.d("AsyncRecordingVideoComponent#setupSurfaceOnly");
                m3 m3Var4 = wcVarR.e;
                ua message4 = ua.l;
                m3Var4.getClass();
                Intrinsics.checkNotNullParameter(message4, "message");
                wcVarR.a.k().l(wcVarR.c);
            }
        } else {
            yh.a.d("AsyncRecordingVideoComponent#setupCodecOnly");
            m3 m3Var5 = wcVarR.e;
            w9 message5 = w9.l;
            m3Var5.getClass();
            Intrinsics.checkNotNullParameter(message5, "message");
            yl ylVar3 = wcVarR.a;
            ylVar3.getClass();
            d8 d8Var3 = new d8(new ai(ylVar3));
            wcVarR.b.getClass();
            l5 l5Var3 = l5.a;
            Intrinsics.checkNotNullExpressionValue(l5Var3, "complete()");
            d8Var3.b(l5Var3).l(wcVarR.c);
            Unit unit3 = Unit.INSTANCE;
        }
        this$0.A = wcVarR;
        u4 u4Var5 = u4.EARLY_SETUP_AND_START;
        u4 u4Var6 = this$0.o;
        if (u4Var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("earlyInitRecorderMode");
            u4Var6 = null;
        }
        if (u4Var5 == u4Var6) {
            nc ncVar = this$0.n;
            if (ncVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
                ncVar = null;
            }
            if (ncVar.h.a > 0) {
                wc wcVar = this$0.A;
                Intrinsics.checkNotNull(wcVar);
                s9 s9Var2 = this$0.m;
                if (s9Var2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scheduler");
                } else {
                    s9Var = s9Var2;
                }
                wcVar.b(s9Var, new om(this$0), new mn(this$0), new oo(this$0));
            }
        }
    }

    public static final void C(o7 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        m3 m3Var = this$0.e;
        no message = no.l;
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        yh.a.d("MediaRecorderImpl#createAudioEncoder");
        nc ncVar = this$0.n;
        if (ncVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            ncVar = null;
        }
        go goVar = ncVar.b;
        this$0.D = goVar != null ? new x8(this$0.e.b, goVar) : null;
    }

    public static final void E(o7 this$0) {
        x8 x8Var;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        m3 m3Var = this$0.e;
        lp message = lp.l;
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        x8 x8Var2 = this$0.D;
        if (x8Var2 != null) {
            x8Var2.k();
        }
        u4 u4Var = u4.EARLY_SETUP_AND_START;
        u4 u4Var2 = this$0.o;
        if (u4Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("earlyInitRecorderMode");
            u4Var2 = null;
        }
        if (u4Var != u4Var2 || (x8Var = this$0.D) == null) {
            return;
        }
        x8Var.l();
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00de  */
    public static final void G(o7 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        m3 m3Var = this$0.e;
        t1 message = t1.l;
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        nc ncVar = this$0.n;
        nc ncVar2 = null;
        if (ncVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            ncVar = null;
        }
        ym audioRecorderConfig = ncVar.c;
        Intrinsics.checkNotNull(audioRecorderConfig, "null cannot be cast to non-null type com.snapchat.mediaengine.config.AudioRecorderConfiguration");
        ((ob) this$0.a).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Intrinsics.checkNotNullParameter(audioRecorderConfig, "audioRecorderConfig");
        yh.a.d("MediaRecorderImpl#createAudioRecorder");
        dg dgVar = new dg(this$0.e.b, this$0.a);
        this$0.v = dgVar;
        jf jfVar = this$0.e.b;
        nc ncVar3 = this$0.n;
        if (ncVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            ncVar3 = null;
        }
        va vaVar = ncVar3.d;
        i6 i6Var = this$0.a;
        nc ncVar4 = this$0.n;
        if (ncVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            ncVar4 = null;
        }
        bm bmVar = new bm(jfVar, audioRecorderConfig, vaVar, i6Var, dgVar, ncVar4.p, (e) this$0.h.getValue());
        this$0.E = bmVar;
        nc ncVar5 = this$0.n;
        if (ncVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            ncVar5 = null;
        }
        if (ncVar5.g) {
            nc ncVar6 = this$0.n;
            if (ncVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
            } else {
                ncVar2 = ncVar6;
            }
            if (ncVar2.t && NoiseSuppressor.isAvailable()) {
                NoiseSuppressor noiseSuppressorCreate = NoiseSuppressor.create(bmVar.i.g());
                if (noiseSuppressorCreate != null) {
                    this$0.F = noiseSuppressorCreate;
                    try {
                        ti tiVar = this$0.K;
                        boolean z = true;
                        if (!noiseSuppressorCreate.getEnabled() && noiseSuppressorCreate.setEnabled(true) != 0) {
                            z = false;
                        }
                        tiVar.e = z;
                        m3 m3Var2 = this$0.e;
                        x4 message2 = new x4(this$0);
                        m3Var2.getClass();
                        Intrinsics.checkNotNullParameter(message2, "message");
                    } catch (IllegalStateException throwable) {
                        m3 m3Var3 = this$0.e;
                        v5 message3 = v5.l;
                        m3Var3.getClass();
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        Intrinsics.checkNotNullParameter(message3, "message");
                    }
                } else {
                    m3 m3Var4 = this$0.e;
                    t6 message4 = t6.l;
                    m3Var4.getClass();
                    Intrinsics.checkNotNullParameter(message4, "message");
                }
            } else {
                m3 m3Var5 = this$0.e;
                p3 message5 = new p3(this$0);
                m3Var5.getClass();
                Intrinsics.checkNotNullParameter(message5, "message");
            }
        } else {
            m3 m3Var6 = this$0.e;
            p3 message6 = new p3(this$0);
            m3Var6.getClass();
            Intrinsics.checkNotNullParameter(message6, "message");
        }
        ti tiVar2 = this$0.K;
        ((ob) this$0.a).getClass();
        tiVar2.d = SystemClock.elapsedRealtime() - jElapsedRealtime;
    }

    public static final void I(o7 this$0) {
        ie mediaMuxer;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        yh.a.d("MediaRecorderImpl#setupMuxer");
        ((ob) this$0.a).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        w3 w3VarT = this$0.t();
        this$0.x = w3VarT;
        nc ncVar = null;
        if (w3VarT.c.isEmpty()) {
            mediaMuxer = null;
        } else {
            ArrayList arrayList = w3VarT.c;
            mediaMuxer = ((u2) arrayList.get(arrayList.size() - 1)).a;
        }
        if (mediaMuxer != null) {
            Intrinsics.checkNotNullExpressionValue(mediaMuxer, "it");
            Intrinsics.checkNotNullParameter(mediaMuxer, "mediaMuxer");
            nc ncVar2 = this$0.n;
            if (ncVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
            } else {
                ncVar = ncVar2;
            }
            ncVar.getClass();
        }
        ti tiVar = this$0.K;
        ((ob) this$0.a).getClass();
        tiVar.a = SystemClock.elapsedRealtime() - jElapsedRealtime;
        Unit unit = Unit.INSTANCE;
    }

    public static final void K(o7 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        m3 m3Var = this$0.e;
        ug message = ug.l;
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        yh.a.d("MediaRecorderImpl#createVideoEncoder");
        jf jfVar = this$0.e.b;
        nc ncVar = this$0.n;
        if (ncVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            ncVar = null;
        }
        this$0.C = new sj(jfVar, ncVar.a);
    }

    public static final void M(o7 this$0) throws in {
        sj sjVar;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        m3 m3Var = this$0.e;
        sh message = sh.l;
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        nc ncVar = this$0.n;
        u4 u4Var = null;
        if (ncVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            ncVar = null;
        }
        ncVar.a.getClass();
        u4 u4Var2 = this$0.o;
        if (u4Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("earlyInitRecorderMode");
        } else {
            u4Var = u4Var2;
        }
        int i = t5.a[u4Var.ordinal()];
        if (i == 1) {
            sj sjVar2 = this$0.C;
            if (sjVar2 != null) {
                sjVar2.j();
            }
            sj sjVar3 = this$0.C;
            if (sjVar3 != null) {
                sjVar3.d.getClass();
                m3.b("start encoder", new Object[0]);
                sjVar3.f.u();
                return;
            }
            return;
        }
        if (i == 2) {
            sjVar = this$0.C;
            if (sjVar == null) {
                return;
            }
        } else {
            if (i != 3) {
                return;
            }
            boolean zAreEqual = Intrinsics.areEqual(Boolean.TRUE, (Boolean) this$0.i.getValue());
            sjVar = this$0.C;
            if (!zAreEqual) {
                if (sjVar != null) {
                    sjVar.j();
                    return;
                }
                return;
            } else if (sjVar == null) {
                return;
            }
        }
        sjVar.k();
    }

    public static final void O(o7 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        bm bmVar = this$0.E;
        if (bmVar != null) {
            bmVar.l();
        }
    }

    public static final e a() {
        return zo.a;
    }

    public static final wn d(z5 audioRecordingReporterProvider) {
        Intrinsics.checkNotNullParameter(audioRecordingReporterProvider, "$audioRecordingReporterProvider");
        Object obj = audioRecordingReporterProvider.get();
        Intrinsics.checkNotNullExpressionValue(obj, "audioRecordingReporterProvider.get()");
        return new wn((e) obj);
    }

    public static final void f(o7 o7Var) {
        o7Var.getClass();
        yh.a.c("MediaRecorderImpl#setupThreads");
        sj sjVar = o7Var.C;
        if (sjVar != null) {
            o7Var.s = o7Var.e("VideoEncoderRunnable", new n8(o7Var, sjVar), new n9(sjVar), null);
        }
        x8 x8Var = o7Var.D;
        if (x8Var != null) {
            u4 u4Var = u4.EARLY_SETUP_AND_START;
            u4 u4Var2 = o7Var.o;
            if (u4Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("earlyInitRecorderMode");
                u4Var2 = null;
            }
            o7Var.t = o7Var.e("AudioEncoderRunnable", u4Var == u4Var2 ? null : new la(x8Var), new kb(x8Var), null);
        }
        bm bmVar = o7Var.E;
        if (bmVar != null) {
            o7Var.u = o7Var.e("AudioRecorderRunnable", null, new jc(bmVar), new md(bmVar));
        }
    }

    public static final void g(o7 this$0, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ti tiVar = this$0.K;
        ((ob) this$0.a).getClass();
        tiVar.c = SystemClock.elapsedRealtime() - j;
    }

    public static final void i(String name, Function0 function0, o7 this$0, Function0 doOnProcess, Function0 function1) {
        ni message;
        Intrinsics.checkNotNullParameter(name, "$name");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(doOnProcess, "$doOnProcess");
        try {
            Thread.currentThread().setName(name);
            if (function0 != null) {
                function0.invoke();
            }
            while (!this$0.G) {
                doOnProcess.invoke();
            }
            m3 m3Var = this$0.e;
            sg message2 = new sg(name);
            m3Var.getClass();
            Intrinsics.checkNotNullParameter(message2, "message");
            if (function1 != null) {
                try {
                } catch (Exception e) {
                    throwable = e;
                    m3 m3Var2 = this$0.e;
                    message = new ni(name);
                    m3Var2.getClass();
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    Intrinsics.checkNotNullParameter(message, "message");
                }
            }
        } catch (Exception throwable) {
            m3 m3Var3 = this$0.e;
            qh message3 = new qh(name);
            m3Var3.getClass();
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            Intrinsics.checkNotNullParameter(message3, "message");
            this$0.h(new mf(name + ':' + Log.getStackTraceString(throwable), throwable));
            if (function1 != null) {
                try {
                } catch (Exception e2) {
                    throwable = e2;
                    m3 m3Var4 = this$0.e;
                    message = new ni(name);
                    m3Var4.getClass();
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    Intrinsics.checkNotNullParameter(message, "message");
                }
            }
        } finally {
            if (function1 != null) {
                try {
                } catch (Exception throwable2) {
                    m3 m3Var5 = this$0.e;
                    ni message4 = new ni(name);
                    m3Var5.getClass();
                    Intrinsics.checkNotNullParameter(throwable2, "throwable");
                    Intrinsics.checkNotNullParameter(message4, "message");
                }
            }
            this$0.k();
        }
    }

    public static final void m(o7 this$0, long j) {
        Surface surfaceB;
        yl ylVar;
        l3 l3Var;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        nc ncVar = this$0.n;
        nc ncVar2 = null;
        if (ncVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            ncVar = null;
        }
        if (ncVar.s != 0) {
            sj sjVar = this$0.C;
            if (sjVar == null || (surfaceB = sjVar.u) == null) {
                wc wcVar = this$0.A;
                surfaceB = (wcVar == null || (ylVar = wcVar.a) == null || (l3Var = ylVar.y) == null) ? null : l3Var.b();
            }
            if (surfaceB != null) {
                jf jfVar = this$0.e.b;
                nc ncVar3 = this$0.n;
                if (ncVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("config");
                    ncVar3 = null;
                }
                d4 d4Var = new d4(jfVar, ncVar3.o.a);
                nc ncVar4 = this$0.n;
                if (ncVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("config");
                } else {
                    ncVar2 = ncVar4;
                }
                d4Var.c(surfaceB, ncVar2.s);
                this$0.L = d4Var;
            }
        }
        ti tiVar = this$0.K;
        ((ob) this$0.a).getClass();
        tiVar.b = SystemClock.elapsedRealtime() - j;
    }

    public static final k8 o(o7 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        w3 w3Var = this$0.x;
        if (w3Var != null) {
            return w3Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("muxer");
        return null;
    }

    public static final void p(o7 this$0, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ti tiVar = this$0.K;
        ((ob) this$0.a).getClass();
        tiVar.c = SystemClock.elapsedRealtime() - j;
    }

    public static final k8 q(o7 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        w3 w3Var = this$0.x;
        if (w3Var != null) {
            return w3Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("muxer");
        return null;
    }

    public static final void s(o7 this$0, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ti tiVar = this$0.K;
        ((ob) this$0.a).getClass();
        tiVar.b = SystemClock.elapsedRealtime() - j;
    }

    public static final void u(o7 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        m3 m3Var = this$0.e;
        ff message = ff.l;
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        lm lmVar = lm.b;
        this$0.j(SetsKt.setOf(lmVar), jp.b, "stop", true, new t2(this$0, true));
    }

    public static final void w(o7 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ma maVar = this$0.p;
        if (maVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordingCallback");
            maVar = null;
        }
        maVar.getClass();
        Object[] args = new Object[0];
        Intrinsics.checkNotNullParameter("MediaRecorderOutputConnector", "tag");
        Intrinsics.checkNotNullParameter(args, "args");
    }

    public static final void y(o7 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        m3 m3Var = this$0.e;
        mj message = mj.l;
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        j4 j4VarN = this$0.n();
        s9 s9Var = this$0.m;
        u4 u4Var = null;
        if (s9Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scheduler");
            s9Var = null;
        }
        j4VarN.d(s9Var);
        u4 u4Var2 = this$0.o;
        if (u4Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("earlyInitRecorderMode");
        } else {
            u4Var = u4Var2;
        }
        if (u4Var == u4.EARLY_SETUP_AND_START) {
            o2 scheduler = o2.a;
            Intrinsics.checkNotNullExpressionValue(scheduler, "INSTANCE");
            Intrinsics.checkNotNullParameter(scheduler, "scheduler");
            yh.a.c("AsyncRecordingAudioComponent#startAudioEncoder");
            m3 m3Var2 = j4VarN.i;
            d2 message2 = new d2(j4VarN);
            m3Var2.getClass();
            Intrinsics.checkNotNullParameter(message2, "message");
            if (!j4VarN.j) {
                j4VarN.j = true;
                hj hjVar = j4VarN.b;
                hjVar.getClass();
                j4VarN.a(new d8(new dh(hjVar)), "Start#audioEncoder").a(scheduler).l(j4VarN.e);
            }
            Unit unit = Unit.INSTANCE;
        }
        this$0.B = j4VarN;
    }

    public final fm B() {
        m3 m3Var = this.e;
        nk message = nk.l;
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        ((ob) this.a).getClass();
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        fm fmVarJ = g.o(new p5() { // from class: am0.a7
            @Override // am0.p5
            public final void run() {
                o7.A(this.a);
            }
        }).m(new p5() { // from class: am0.b7
            @Override // am0.p5
            public final void run() {
                o7.m(this.a, jElapsedRealtime);
            }
        }).j(new o8(this.Q));
        Intrinsics.checkNotNullExpressionValue(fmVarJ, "fromAction {\n           …(setupVertexErrorHandler)");
        return fmVarJ;
    }

    public final g D() {
        m3 m3Var = this.e;
        nm message = nm.l;
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        nc ncVar = this.n;
        if (ncVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            ncVar = null;
        }
        if (ncVar.t) {
            ((ob) this.a).getClass();
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            fm fmVarJ = g.o(new p5() { // from class: am0.l7
                @Override // am0.p5
                public final void run() {
                    o7.C(this.a);
                }
            }).b(g.o(new p5() { // from class: am0.m7
                @Override // am0.p5
                public final void run() {
                    o7.E(this.a);
                }
            })).m(new p5() { // from class: am0.n7
                @Override // am0.p5
                public final void run() {
                    o7.p(this.a, jElapsedRealtime);
                }
            }).j(new o8(this.Q));
            Intrinsics.checkNotNullExpressionValue(fmVarJ, "{\n            val startT…exErrorHandler)\n        }");
            return fmVarJ;
        }
        m3 m3Var2 = this.e;
        ln message2 = ln.l;
        m3Var2.getClass();
        Intrinsics.checkNotNullParameter(message2, "message");
        l5 l5Var = l5.a;
        Intrinsics.checkNotNullExpressionValue(l5Var, "{\n            mediaLogge…able.complete()\n        }");
        return l5Var;
    }

    public final g F() {
        g gVarJ;
        String str;
        m3 m3Var = this.e;
        r message = r.l;
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        nc ncVar = this.n;
        if (ncVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            ncVar = null;
        }
        if (ncVar.t) {
            gVarJ = g.o(new p5() { // from class: am0.g7
                @Override // am0.p5
                public final void run() {
                    o7.G(this.a);
                }
            }).j(new o8(this.Q));
            str = "{\n            Completabl…exErrorHandler)\n        }";
        } else {
            m3 m3Var2 = this.e;
            u0 message2 = u0.l;
            m3Var2.getClass();
            Intrinsics.checkNotNullParameter(message2, "message");
            gVarJ = l5.a;
            str = "{\n            mediaLogge…able.complete()\n        }";
        }
        Intrinsics.checkNotNullExpressionValue(gVarJ, str);
        return gVarJ;
    }

    public final fm H() {
        m3 m3Var = this.e;
        s2 message = s2.l;
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        fm fmVarJ = g.o(new p5() { // from class: am0.v6
            @Override // am0.p5
            public final void run() {
                o7.I(this.a);
            }
        }).j(new o8(this.Q));
        Intrinsics.checkNotNullExpressionValue(fmVarJ, "fromAction {\n           …(setupVertexErrorHandler)");
        return fmVarJ;
    }

    public final fm J() {
        m3 m3Var = this.e;
        hf message = hf.l;
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        ((ob) this.a).getClass();
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        fm fmVarJ = g.o(new p5() { // from class: am0.x6
            @Override // am0.p5
            public final void run() {
                o7.K(this.a);
            }
        }).b(g.o(new p5() { // from class: am0.y6
            @Override // am0.p5
            public final void run() throws in {
                o7.M(this.a);
            }
        })).m(new p5() { // from class: am0.z6
            @Override // am0.p5
            public final void run() {
                o7.s(this.a, jElapsedRealtime);
            }
        }).j(new o8(this.Q));
        Intrinsics.checkNotNullExpressionValue(fmVarJ, "fromAction {\n           …(setupVertexErrorHandler)");
        return fmVarJ;
    }

    public final void L() {
        yh.a.c("MediaRecorderImpl#start");
        lk lkVar = lk.b;
        j(SetsKt.setOf(lkVar), lm.b, "start", false, new ml(this));
        Unit unit = Unit.INSTANCE;
    }

    public final void N() {
        if (this.l) {
            j6 j6Var = new j6(new p5() { // from class: am0.w6
                @Override // am0.p5
                public final void run() {
                    o7.O(this.a);
                }
            });
            s9 s9Var = this.k;
            Intrinsics.checkNotNull(s9Var);
            j6Var.a(s9Var).l(new n3(this, "audioRecording"));
        } else {
            try {
                bm bmVar = this.E;
                if (bmVar != null) {
                    bmVar.l();
                }
            } catch (ip e) {
                h(new mf("Failed to start audio recording: " + Log.getStackTraceString(e), e));
            }
        }
        j4 j4Var = this.B;
        if (j4Var != null) {
            s9 s9Var2 = this.m;
            if (s9Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scheduler");
                s9Var2 = null;
            }
            j4Var.e(s9Var2, new mp(this));
        }
    }

    /* JADX WARN: Code duplicated, block: B:81:0x01dd  */
    public final void P() {
        lc lcVar;
        lc p9Var;
        ma maVar = this.p;
        nc ncVar = null;
        if (maVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordingCallback");
            maVar = null;
        }
        maVar.getClass();
        Object[] args = new Object[0];
        Intrinsics.checkNotNullParameter("MediaRecorderOutputConnector", "tag");
        Intrinsics.checkNotNullParameter(args, "args");
        w3 w3Var = this.x;
        if (w3Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("muxer");
            w3Var = null;
        }
        synchronized (w3Var) {
            try {
                lcVar = mb.b;
                if (w3Var.g == s5.STARTED) {
                    for (int i = 0; i < w3Var.c.size(); i++) {
                        if (!w3Var.l.contains(Integer.valueOf(i))) {
                            lc lcVar2 = mb.b;
                            u2 u2Var = (u2) w3Var.c.get(i);
                            try {
                                try {
                                    try {
                                        w3Var.D.a(u2Var.a);
                                        ((h9) u2Var.a).H();
                                        m3 m3Var = w3Var.a;
                                        Object[] objArr = {Integer.valueOf(i)};
                                        m3Var.getClass();
                                        m3.b("muxer %d stopped", objArr);
                                    } catch (IOException | RuntimeException throwable) {
                                        w3Var.a.getClass();
                                        m3.b(throwable.toString(), new Object[0]);
                                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                                        String strE = com.google.common.base.c0.e(throwable);
                                        Intrinsics.checkNotNullExpressionValue(strE, "getStackTraceAsString(throwable)");
                                        p9Var = new na(strE);
                                        m3 m3Var2 = w3Var.a;
                                        Object[] objArr2 = {Integer.valueOf(i)};
                                        m3Var2.getClass();
                                        m3.b("muxer %d stopped", objArr2);
                                        lcVar2 = p9Var;
                                    }
                                } catch (Throwable th) {
                                    m3 m3Var3 = w3Var.a;
                                    Object[] objArr3 = {Integer.valueOf(i)};
                                    m3Var3.getClass();
                                    m3.b("muxer %d stopped", objArr3);
                                    throw th;
                                }
                            } catch (IllegalStateException throwable2) {
                                w3Var.a.getClass();
                                m3.b(throwable2.toString(), new Object[0]);
                                Intrinsics.checkNotNullParameter(throwable2, "throwable");
                                String strE2 = com.google.common.base.c0.e(throwable2);
                                Intrinsics.checkNotNullExpressionValue(strE2, "getStackTraceAsString(throwable)");
                                p9Var = new p9(strE2);
                                m3 m3Var4 = w3Var.a;
                                Object[] objArr4 = {Integer.valueOf(i)};
                                m3Var4.getClass();
                                m3.b("muxer %d stopped", objArr4);
                                lcVar2 = p9Var;
                            }
                            m3 m3Var5 = w3Var.a;
                            Object[] objArr5 = {Integer.valueOf(i), lcVar2};
                            m3Var5.getClass();
                            m3.b("stopMuxer index:%d result: %s", objArr5);
                            u2Var.a.getClass();
                            if (!(lcVar2 instanceof mb)) {
                                lcVar = lcVar2;
                            }
                        }
                    }
                }
                m3 m3Var6 = w3Var.a;
                String strName = w3Var.g.name();
                s5 s5Var = s5.STOPPED;
                m3Var6.getClass();
                m3.b("state changed from %s to %s", strName, s5Var);
                w3Var.g = s5Var;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Intrinsics.checkNotNullExpressionValue(lcVar, "muxer.stop()");
        w3 w3Var2 = this.x;
        if (w3Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("muxer");
            w3Var2 = null;
        }
        w3Var2.t();
        long j = w3Var2.r;
        w3 w3Var3 = this.x;
        if (w3Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("muxer");
            w3Var3 = null;
        }
        w3Var3.t();
        long j2 = w3Var3.s;
        if (lcVar instanceof mb) {
            ma maVar2 = this.p;
            if (maVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recordingCallback");
                maVar2 = null;
            }
            TimeUnit.MICROSECONDS.toMillis(j);
            nc ncVar2 = this.n;
            if (ncVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
                ncVar2 = null;
            }
            String videoMimeType = ncVar2.a.a.a();
            nc ncVar3 = this.n;
            if (ncVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
            } else {
                ncVar = ncVar3;
            }
            go goVar = ncVar.b;
            if (goVar != null) {
                goVar.a.getClass();
            }
            maVar2.getClass();
            Intrinsics.checkNotNullParameter(videoMimeType, "videoMimeType");
            Object[] args2 = new Object[0];
            Intrinsics.checkNotNullParameter("MediaRecorderOutputConnector", "tag");
            Intrinsics.checkNotNullParameter(args2, "args");
        } else if (lcVar instanceof p9) {
            boolean z = j <= 0;
            boolean z2 = j2 <= 0;
            if (z) {
                h(new pe(lcVar.a, new y3(lcVar.a, null, null, 6)));
            } else {
                nc ncVar4 = this.n;
                if (ncVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("config");
                    ncVar4 = null;
                }
                if (ncVar4.t && z2) {
                    h(new pe(lcVar.a, new y3(lcVar.a, null, null, 6)));
                } else {
                    h(new yg(lcVar.a, new y3(lcVar.a, null, null, 6)));
                }
            }
        } else if (lcVar instanceof na) {
            h(new pe(lcVar.a, new y3(lcVar.a, null, null, 6)));
        }
        k();
    }

    public final h3 b(sa threadConfig, int i, boolean z) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(threadConfig, "threadConfig");
        boolean z2 = threadConfig instanceof u8;
        if (z2 && (i3 = ((u8) threadConfig).b) != Integer.MIN_VALUE) {
            i = i3;
        }
        if (z2) {
            i2 = ((u8) threadConfig).a;
        } else {
            if (!(threadConfig instanceof u7)) {
                throw new IllegalStateException("Illegal thread config to create recorder scheduler");
            }
            i2 = z ? ((u7) threadConfig).b : ((u7) threadConfig).a;
        }
        Integer numValueOf = Integer.valueOf(i2);
        if (-19 > i2 || i2 >= 1) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : -2;
        jj mediaCase = jj.RECORD;
        Intrinsics.checkNotNullParameter(mediaCase, "mediaCase");
        jf mediaTransaction = new jf(mediaCase, vg.a.incrementAndGet(), null);
        mediaTransaction.toString();
        Object[] args = new Object[0];
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter("RecorderThreadProvider", "tag");
        Intrinsics.checkNotNullParameter(mediaTransaction, "mediaTransaction");
        String str = "[" + mediaTransaction.c() + "][" + mediaTransaction.d() + "][RecorderThreadProvider]";
        String strB = mediaTransaction.b();
        if (strB != null && strB.length() != 0) {
            str = str + '[' + mediaTransaction.b() + ']';
        }
        e2.a(n.c.a(str));
        vn callSite = this.f;
        Intrinsics.checkNotNullParameter(callSite, "callSite");
        td message = new td(i, iIntValue);
        Intrinsics.checkNotNullParameter(message, "message");
        return new h3(new c0(new ch(i, new hd("RecorderThreadProvider", iIntValue), "RecorderThreadProvider"), callSite, so.DEFAULT));
    }

    public final yl c(Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        yh.a.d("MediaRecorderImpl#createAsyncVideoEncoder");
        m3 m3Var = this.e;
        kd message = new kd(this);
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        jf jfVar = this.e.b;
        nc ncVar = this.n;
        nc ncVar2 = null;
        if (ncVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            ncVar = null;
        }
        go goVar = ncVar.a;
        nc ncVar3 = this.n;
        if (ncVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        } else {
            ncVar2 = ncVar3;
        }
        return new yl(jfVar, goVar, handler, (ncVar2.h.a & 2) > 0, new je(this));
    }

    public final Runnable e(final String str, final Function0 function0, final Function0 function1, final Function0 function2) {
        return new Runnable() { // from class: am0.h7
            @Override // java.lang.Runnable
            public final void run() {
                o7.i(str, function0, this, function1, function2);
            }
        };
    }

    public final void h(wh whVar) {
        j(SetsKt.setOf((Object[]) new o[]{lm.b, jp.b}), new rg(whVar.a), "onRunningError", false, new q(this, whVar));
    }

    public final void j(Set set, o oVar, String str, boolean z, Function0 function0) {
        if (!CollectionsKt.contains(set, this.H.r()) && (!z || !(this.H.r() instanceof mi))) {
            m3 m3Var = this.e;
            mk message = new mk(str, this, set);
            m3Var.getClass();
            Intrinsics.checkNotNullParameter(message, "message");
            return;
        }
        m3 m3Var2 = this.e;
        lj message2 = new lj(str);
        m3Var2.getClass();
        Intrinsics.checkNotNullParameter(message2, "message");
        if (!Intrinsics.areEqual(this.H.r(), oVar)) {
            m3 m3Var3 = this.e;
            q3 message3 = new q3(this, oVar);
            m3Var3.getClass();
            Intrinsics.checkNotNullParameter(message3, "message");
            this.H.onNext(oVar);
        }
        function0.invoke();
    }

    public final void k() {
        AtomicInteger atomicInteger = this.r;
        if (atomicInteger == null) {
            Intrinsics.throwUninitializedPropertyAccessException("taskCount");
            atomicInteger = null;
        }
        if (atomicInteger.decrementAndGet() == 0) {
            jp jpVar = jp.b;
            j(SetsKt.setOf(jpVar), lo.b, "onStopped", true, new ib(this));
        }
    }

    public final j4 n() {
        e0 znVar;
        s9 s9Var;
        s9 s9Var2;
        ah ahVar = yh.a;
        ahVar.d("MediaRecorderImpl#createAsyncAudioComponent");
        nc ncVar = this.n;
        nc ncVar2 = null;
        if (ncVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            ncVar = null;
        }
        Intrinsics.checkNotNull(ncVar.c, "null cannot be cast to non-null type com.snapchat.mediaengine.config.AudioRecorderConfiguration");
        dg audioRecordingTracker = new dg(this.e.b, this.a);
        this.v = audioRecordingTracker;
        this.b.getClass();
        Intrinsics.checkNotNullParameter("AsyncRecordingAudioHandler", "name");
        ahVar.d("DefaultHandlerProvider#createHandler");
        Handler handler = new Handler(xf.b("AsyncRecordingAudioHandler", -2));
        m3 m3Var = this.e;
        hc message = new hc(this);
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        nc ncVar3 = this.n;
        if (ncVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            ncVar3 = null;
        }
        e0 e0Var = ncVar3.r;
        if (e0Var == null) {
            wn wnVar = (wn) this.z.getValue();
            jf mediaTransaction = this.e.b;
            s9 scheduler = this.m;
            if (scheduler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scheduler");
                scheduler = null;
            }
            i6 clock = this.a;
            nc ncVar4 = this.n;
            if (ncVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
                ncVar4 = null;
            }
            z9 audioRecordingStrategyProvider = ncVar4.p;
            wnVar.getClass();
            Intrinsics.checkNotNullParameter(mediaTransaction, "mediaTransaction");
            Intrinsics.checkNotNullParameter(scheduler, "scheduler");
            Intrinsics.checkNotNullParameter(audioRecordingTracker, "audioRecordingTracker");
            Intrinsics.checkNotNullParameter(clock, "clock");
            Intrinsics.checkNotNullParameter(audioRecordingStrategyProvider, "audioRecordingStrategyProvider");
            znVar = new zn(mediaTransaction, audioRecordingTracker, clock, audioRecordingStrategyProvider, wnVar.a);
        } else {
            znVar = e0Var;
        }
        jf jfVar = this.e.b;
        nc ncVar5 = this.n;
        if (ncVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            ncVar5 = null;
        }
        go goVar = ncVar5.b;
        Intrinsics.checkNotNull(goVar);
        nc ncVar6 = this.n;
        if (ncVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            ncVar6 = null;
        }
        hj hjVar = new hj(jfVar, goVar, handler, (ncVar6.h.b & 2) > 0);
        s9 s9Var3 = this.m;
        if (s9Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scheduler");
            s9Var = null;
        } else {
            s9Var = s9Var3;
        }
        nc ncVar7 = this.n;
        if (ncVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            ncVar7 = null;
        }
        va vaVar = ncVar7.d;
        nc ncVar8 = this.n;
        if (ncVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            ncVar8 = null;
        }
        ym ymVar = ncVar8.c;
        Intrinsics.checkNotNull(ymVar);
        a8 a8Var = new a8(znVar, hjVar, s9Var, vaVar, ymVar, this.e.b);
        com.google.common.base.z zVar = new com.google.common.base.z() { // from class: am0.d7
            public final Object get() {
                return o7.o(this.a);
            }
        };
        q6 q6Var = q6.AUDIO;
        s9 s9Var4 = this.m;
        if (s9Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scheduler");
            s9Var2 = null;
        } else {
            s9Var2 = s9Var4;
        }
        g9 g9Var = new g9(hjVar, zVar, q6Var, s9Var2, false);
        wl wlVar = this.d;
        n3 n3Var = new n3(this, "audio");
        nc ncVar9 = this.n;
        if (ncVar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            ncVar9 = null;
        }
        ym ymVar2 = ncVar9.c;
        Intrinsics.checkNotNull(ymVar2);
        nc ncVar10 = this.n;
        if (ncVar10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        } else {
            ncVar2 = ncVar10;
        }
        boolean z = ncVar2.g;
        jf jfVar2 = this.e.b;
        wlVar.getClass();
        return wl.a(znVar, hjVar, a8Var, g9Var, n3Var, handler, ymVar2, z, jfVar2);
    }

    public final wc r() {
        ah ahVar = yh.a;
        ahVar.d("MediaRecorderImpl#createAsyncVideoComponent");
        this.b.getClass();
        Intrinsics.checkNotNullParameter("AsyncRecordingVideoHandler", "name");
        ahVar.d("DefaultHandlerProvider#createHandler");
        Handler asyncVideoEncoderHandler = new Handler(xf.b("AsyncRecordingVideoHandler", -2));
        yl encoder = c(asyncVideoEncoderHandler);
        com.google.common.base.z zVar = new com.google.common.base.z() { // from class: am0.c7
            public final Object get() {
                return o7.q(this.a);
            }
        };
        q6 q6Var = q6.VIDEO;
        s9 s9Var = this.m;
        if (s9Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scheduler");
            s9Var = null;
        }
        g9 bridge = new g9(encoder, zVar, q6Var, s9Var, true);
        e6 e6Var = this.c;
        n3 onEventObserver = new n3(this, "video");
        jf mediaTransaction = this.e.b;
        e6Var.getClass();
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(onEventObserver, "onEventObserver");
        Intrinsics.checkNotNullParameter(asyncVideoEncoderHandler, "asyncVideoEncoderHandler");
        Intrinsics.checkNotNullParameter(mediaTransaction, "mediaTransaction");
        return new wc(encoder, bridge, onEventObserver, asyncVideoEncoderHandler, mediaTransaction);
    }

    public final w3 t() {
        v1 v1Var = new v1() { // from class: am0.e7
            @Override // am0.v1
            public final void a() {
                o7.u(this.a);
            }
        };
        jf jfVar = this.e.b;
        nc ncVar = this.n;
        if (ncVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            ncVar = null;
        }
        String path = ncVar.f.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "config.outputFile.path");
        p7 p7Var = new p7(path);
        nc ncVar2 = this.n;
        if (ncVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            ncVar2 = null;
        }
        boolean z = ncVar2.t;
        nc ncVar3 = this.n;
        if (ncVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            ncVar3 = null;
        }
        int i = ncVar3.e;
        gb gbVar = (gb) this.y.getValue();
        ia iaVar = ia.RECORDING;
        k9 k9Var = k9.DEFAULT;
        nc ncVar4 = this.n;
        if (ncVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            ncVar4 = null;
        }
        return new w3(jfVar, p7Var, z, i, gbVar, iaVar, k9Var, ncVar4.q, v1Var);
    }

    public final void v() {
        Handler handler = this.q;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callbackHandler");
            handler = null;
        }
        handler.post(new Runnable() { // from class: am0.k7
            @Override // java.lang.Runnable
            public final void run() {
                o7.w(this.a);
            }
        });
    }

    public final void x() {
        j(SetsKt.setOf((Object[]) new o[]{lk.b, lo.b}), jn.b, "release", true, new ke(this));
    }

    public final g z() {
        m3 m3Var = this.e;
        rh message = rh.l;
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        nc ncVar = this.n;
        if (ncVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            ncVar = null;
        }
        if (ncVar.t) {
            ((ob) this.a).getClass();
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            fm fmVarJ = g.o(new p5() { // from class: am0.i7
                @Override // am0.p5
                public final void run() {
                    o7.y(this.a);
                }
            }).m(new p5() { // from class: am0.j7
                @Override // am0.p5
                public final void run() {
                    o7.g(this.a, jElapsedRealtime);
                }
            }).j(new o8(this.Q));
            Intrinsics.checkNotNullExpressionValue(fmVarJ, "{\n            val startT…exErrorHandler)\n        }");
            return fmVarJ;
        }
        m3 m3Var2 = this.e;
        oi message2 = oi.l;
        m3Var2.getClass();
        Intrinsics.checkNotNullParameter(message2, "message");
        l5 l5Var = l5.a;
        Intrinsics.checkNotNullExpressionValue(l5Var, "{\n            mediaLogge…able.complete()\n        }");
        return l5Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o7(z5 leasingEngineProvider, z5 mediaMuxerFactoryProvider, z5 audioRecordingReporterProvider, z5 audioSourceFactoryProvider, z5 z5Var, i6 clock) {
        this(leasingEngineProvider, mediaMuxerFactoryProvider, audioRecordingReporterProvider, audioSourceFactoryProvider, z5Var, clock, new k2(), new e6(), new wl());
        Intrinsics.checkNotNullParameter(leasingEngineProvider, "leasingEngineProvider");
        Intrinsics.checkNotNullParameter(mediaMuxerFactoryProvider, "mediaMuxerFactoryProvider");
        Intrinsics.checkNotNullParameter(audioRecordingReporterProvider, "audioRecordingReporterProvider");
        Intrinsics.checkNotNullParameter(audioSourceFactoryProvider, "audioSourceFactoryProvider");
        Intrinsics.checkNotNullParameter(clock, "clock");
    }

    public o7(z5 leasingEngineProvider, z5 mediaMuxerFactoryProvider, z5 audioRecordingReporterProvider, z5 audioSourceFactoryProvider, z5 z5Var, i6 clock, k2 handlerProvider, e6 asyncRecordingVideoComponentFactory, wl asyncRecordingAudioComponentFactory) {
        Intrinsics.checkNotNullParameter(leasingEngineProvider, "leasingEngineProvider");
        Intrinsics.checkNotNullParameter(mediaMuxerFactoryProvider, "mediaMuxerFactoryProvider");
        Intrinsics.checkNotNullParameter(audioRecordingReporterProvider, "audioRecordingReporterProvider");
        Intrinsics.checkNotNullParameter(audioSourceFactoryProvider, "audioSourceFactoryProvider");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(handlerProvider, "handlerProvider");
        Intrinsics.checkNotNullParameter(asyncRecordingVideoComponentFactory, "asyncRecordingVideoComponentFactory");
        Intrinsics.checkNotNullParameter(asyncRecordingAudioComponentFactory, "asyncRecordingAudioComponentFactory");
        this.a = clock;
        this.b = handlerProvider;
        this.c = asyncRecordingVideoComponentFactory;
        this.d = asyncRecordingAudioComponentFactory;
        m3 m3Var = new m3("MediaRecorderImpl", new me(jj.RECORD).a());
        this.e = m3Var;
        this.f = n.c.a(m3Var.a());
        this.g = LazyKt.lazy(new mm(leasingEngineProvider));
        LazyKt.lazy(new ja(z5Var));
        this.h = LazyKt.lazy(new r6(audioRecordingReporterProvider));
        this.i = LazyKt.lazy(new kl(this));
        this.w = new j2();
        this.y = LazyKt.lazy(new kn(mediaMuxerFactoryProvider));
        this.z = LazyKt.lazy(new l8(audioSourceFactoryProvider));
        an anVarP = an.p(kj.b);
        Intrinsics.checkNotNullExpressionValue(anVarP, "createDefault(Idle)");
        this.H = anVarP;
        this.I = new j2();
        this.J = new CountDownLatch(1);
        this.K = new ti();
        getClass();
        this.M = true;
        an anVarP2 = an.p(Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(anVarP2, "createDefault(isReadyToStop)");
        this.N = anVarP2;
        this.O = LazyKt.lazy(new pi(this));
        this.P = new ArrayList();
        this.Q = new le(this);
    }
}
