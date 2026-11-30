package hk0;

import android.view.Surface;
import java.io.Closeable;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ml extends Lambda implements Function0 {
    public final /* synthetic */ o7 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ml(o7 o7Var) {
        super(0);
        this.l = o7Var;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0069  */
    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0090  */
    /* JADX WARN: Code duplicated, block: B:30:0x0096  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws in, IOException {
        nc ncVar;
        sj sjVar;
        wc wcVar;
        Surface inputSurface;
        yl ylVar;
        l3 l3Var;
        yl ylVar2;
        nc ncVar2 = this.l.n;
        ma maVar = null;
        if (ncVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            ncVar2 = null;
        }
        ncVar2.p.getClass();
        u4 u4Var = u4.NOT_EARLY_SETUP;
        u4 u4Var2 = this.l.o;
        if (u4Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("earlyInitRecorderMode");
            u4Var2 = null;
        }
        if (u4Var != u4Var2) {
            o7.f(this.l);
        }
        u4 u4Var3 = u4.EARLY_SETUP_CODEC;
        u4 u4Var4 = this.l.o;
        if (u4Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("earlyInitRecorderMode");
            u4Var4 = null;
        }
        if (u4Var3 == u4Var4) {
            ncVar = this.l.n;
            if (ncVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
                ncVar = null;
            }
            if (ncVar.h.a > 0) {
                wcVar = this.l.A;
                if (wcVar != null) {
                    yh.a.d("AsyncRecordingVideoComponent#setupSurfaceOnly");
                    m3 m3Var = wcVar.e;
                    ua message = ua.l;
                    m3Var.getClass();
                    Intrinsics.checkNotNullParameter(message, "message");
                    wcVar.a.k().l(wcVar.c);
                    Unit unit = Unit.INSTANCE;
                }
            } else {
                sjVar = this.l.C;
                if (sjVar != null) {
                    sjVar.l();
                }
            }
        } else {
            u4 u4Var5 = this.l.o;
            if (u4Var5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("earlyInitRecorderMode");
                u4Var5 = null;
            }
            if (u4Var == u4Var5 && Intrinsics.areEqual(Boolean.TRUE, (Boolean) this.l.i.getValue())) {
                ncVar = this.l.n;
                if (ncVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("config");
                    ncVar = null;
                }
                if (ncVar.h.a > 0) {
                    wcVar = this.l.A;
                    if (wcVar != null) {
                        yh.a.d("AsyncRecordingVideoComponent#setupSurfaceOnly");
                        m3 m3Var2 = wcVar.e;
                        ua message2 = ua.l;
                        m3Var2.getClass();
                        Intrinsics.checkNotNullParameter(message2, "message");
                        wcVar.a.k().l(wcVar.c);
                        Unit unit2 = Unit.INSTANCE;
                    }
                } else {
                    sjVar = this.l.C;
                    if (sjVar != null) {
                        sjVar.l();
                    }
                }
            }
        }
        d4 d4Var = this.l.L;
        if (d4Var != null) {
            yh.a.c("WarmUpRecorderApplicator#waitUntilWarmUpCompleted");
            try {
                synchronized (d4Var) {
                    m3 m3Var3 = d4Var.a;
                    b2 message3 = b2.l;
                    m3Var3.getClass();
                    Intrinsics.checkNotNullParameter(message3, "message");
                    d4Var.d.set(true);
                    CountDownLatch countDownLatch = d4Var.e;
                    if (countDownLatch != null) {
                        countDownLatch.await();
                        Unit unit3 = Unit.INSTANCE;
                    }
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                Unit unit4 = Unit.INSTANCE;
            }
        }
        o7 o7Var = this.l;
        sj sjVar2 = o7Var.C;
        if (sjVar2 == null || (inputSurface = sjVar2.u) == null) {
            wc wcVar2 = o7Var.A;
            inputSurface = (wcVar2 == null || (ylVar = wcVar2.a) == null || (l3Var = ylVar.y) == null) ? null : l3Var.b();
        }
        o7 o7Var2 = this.l;
        wc wcVar3 = o7Var2.A;
        boolean z = (wcVar3 == null || (ylVar2 = wcVar3.a) == null || ylVar2.x == null) ? false : true;
        m3 m3Var4 = o7Var2.e;
        ok message4 = new ok(z);
        m3Var4.getClass();
        Intrinsics.checkNotNullParameter(message4, "message");
        ma maVar2 = this.l.p;
        if (maVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordingCallback");
            maVar2 = null;
        }
        if (inputSurface == null) {
            throw new IllegalStateException("Required value was null.");
        }
        maVar2.getClass();
        Intrinsics.checkNotNullParameter(inputSurface, "inputSurface");
        Objects.toString(inputSurface);
        Object[] args = new Object[0];
        Intrinsics.checkNotNullParameter("MediaRecorderOutputConnector", "tag");
        Intrinsics.checkNotNullParameter(args, "args");
        kc kcVar = maVar2.a;
        if (((Closeable) kcVar.e.get()) == null) {
            Closeable closeableConnectOutput = kcVar.b.connectOutput(new ge(inputSurface, kcVar.c, IntCompanionObject.MIN_VALUE, new lb(kcVar)));
            while (!a0.d1.a(kcVar.e, (Object) null, closeableConnectOutput)) {
                Closeable closeable = (Closeable) kcVar.e.getAndSet(null);
                if (closeable != null) {
                    closeable.close();
                }
            }
        }
        o7 o7Var3 = this.l;
        dg dgVar = o7Var3.v;
        cj cjVar = dgVar != null ? dgVar.f : null;
        if (cjVar != null) {
            cjVar.a = TimeUnit.NANOSECONDS.toMillis(((ob) o7Var3.a).b());
        }
        this.l.getClass();
        this.l.getClass();
        u4 u4Var6 = u4.EARLY_SETUP_AND_START;
        u4 u4Var7 = this.l.o;
        if (u4Var7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("earlyInitRecorderMode");
            u4Var7 = null;
        }
        if (u4Var6 != u4Var7) {
            o7 o7Var4 = this.l;
            nc ncVar3 = o7Var4.n;
            if (ncVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
                ncVar3 = null;
            }
            if (ncVar3.h.a > 0) {
                wc wcVar4 = o7Var4.A;
                Intrinsics.checkNotNull(wcVar4);
                s9 s9Var = o7Var4.m;
                if (s9Var == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scheduler");
                    s9Var = null;
                }
                wcVar4.b(s9Var, new om(o7Var4), new mn(o7Var4), new oo(o7Var4));
            }
            o7 o7Var5 = this.l;
            j4 j4Var = o7Var5.B;
            if (j4Var != null) {
                s9 scheduler = o7Var5.m;
                if (scheduler == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scheduler");
                    scheduler = null;
                }
                Intrinsics.checkNotNullParameter(scheduler, "scheduler");
                yh.a.c("AsyncRecordingAudioComponent#startAudioEncoder");
                m3 m3Var5 = j4Var.i;
                d2 message5 = new d2(j4Var);
                m3Var5.getClass();
                Intrinsics.checkNotNullParameter(message5, "message");
                if (!j4Var.j) {
                    j4Var.j = true;
                    hj hjVar = j4Var.b;
                    hjVar.getClass();
                    j4Var.a(new d8(new dh(hjVar)), "Start#audioEncoder").a(scheduler).l(j4Var.e);
                }
                Unit unit5 = Unit.INSTANCE;
            }
        }
        o7 o7Var6 = this.l;
        Runnable runnable = o7Var6.s;
        s9 s9Var2 = o7Var6.m;
        if (s9Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scheduler");
            s9Var2 = null;
        }
        Pair pair = new Pair(runnable, s9Var2);
        o7 o7Var7 = this.l;
        Runnable runnable2 = o7Var7.t;
        s9 s9Var3 = o7Var7.m;
        if (s9Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scheduler");
            s9Var3 = null;
        }
        Pair pair2 = new Pair(runnable2, s9Var3);
        o7 o7Var8 = this.l;
        Runnable runnable3 = o7Var8.u;
        boolean z2 = o7Var8.l;
        s9 s9Var4 = o7Var8.m;
        if (s9Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scheduler");
            s9Var4 = null;
        }
        if (z2) {
            s9Var4 = o7Var8.k;
            Intrinsics.checkNotNull(s9Var4);
        }
        Pair pair3 = new Pair(runnable3, s9Var4);
        this.l.getClass();
        s9 s9Var5 = this.l.m;
        if (s9Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scheduler");
            s9Var5 = null;
        }
        Pair[] pairArr = {pair, pair2, pair3, new Pair(null, s9Var5)};
        o7Var6.getClass();
        for (int i = 0; i < 4; i++) {
            Pair pair4 = pairArr[i];
            Runnable runnable4 = (Runnable) pair4.getFirst();
            if (runnable4 != null) {
                s9 s9Var6 = (s9) pair4.getSecond();
                j2 j2Var = o7Var6.w;
                Intrinsics.checkNotNullParameter(s9Var6, "<this>");
                Intrinsics.checkNotNullParameter(runnable4, "runnable");
                tm tmVar = new tm();
                if (j2Var != null) {
                    j2Var.a(tmVar);
                }
                d9.a(tmVar.a, s9Var6.a(sp.b(runnable4, j2Var, tmVar)));
                sp.a(j2Var, tmVar);
            }
        }
        ma maVar3 = this.l.p;
        if (maVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordingCallback");
        } else {
            maVar = maVar3;
        }
        maVar.getClass();
        Object[] args2 = new Object[0];
        Intrinsics.checkNotNullParameter("MediaRecorderOutputConnector", "tag");
        Intrinsics.checkNotNullParameter(args2, "args");
        kc kcVar2 = maVar.a;
        kcVar2.g = ((Number) kcVar2.d.invoke(TimeUnit.NANOSECONDS)).longValue();
        o7 o7Var9 = (o7) maVar.a.a;
        o7Var9.getClass();
        yh.a.c("MediaRecorderImpl#signalFirstFrameAvailable");
        lm lmVar = lm.b;
        o7Var9.j(SetsKt.setOf(lmVar), lmVar, "signalFirstFrameAvailable", false, new nj(o7Var9));
        return Unit.INSTANCE;
    }
}
