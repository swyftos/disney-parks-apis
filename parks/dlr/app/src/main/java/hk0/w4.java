package hk0;

import android.os.Handler;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class w4 extends Lambda implements Function0 {
    public final /* synthetic */ o7 l;
    public final /* synthetic */ nc p;
    public final /* synthetic */ ma q;
    public final /* synthetic */ Handler r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4(o7 o7Var, nc ncVar, ma maVar, Handler handler) {
        super(0);
        this.l = o7Var;
        this.p = ncVar;
        this.q = maVar;
        this.r = handler;
    }

    public static final void b(o7 this$0) {
        o7 o7Var;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.P.isEmpty()) {
            o7Var = this$0;
            jl jlVar = jl.b;
            o7Var.j(SetsKt.setOf(jlVar), lk.b, "onPrepared", false, new kp(o7Var));
        } else {
            jl jlVar2 = jl.b;
            o7Var = this$0;
            o7Var.j(SetsKt.setOf(jlVar2), new ph((Throwable) CollectionsKt.first((List) this$0.P)), "onPrepareError", false, new mo(this$0));
        }
        o7Var.J.countDown();
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0243  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1, types: [hk0.o7, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v12, types: [java.lang.Object, java.lang.Object[]] */
    public final void a() throws Throwable {
        u4 u4Var;
        int i;
        s9 defaultScheduler;
        ma maVar;
        m3 m3Var = this.l.e;
        t0 message = new t0(this.p);
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        o7 o7Var = this.l;
        nc ncVar = this.p;
        o7Var.n = ncVar;
        if (ncVar.j) {
            u4Var = ncVar.k ? u4.EARLY_SETUP_AND_START : u4.EARLY_SETUP_CODEC;
        } else {
            u4Var = u4.NOT_EARLY_SETUP;
        }
        o7Var.o = u4Var;
        o7Var.p = this.q;
        o7Var.q = this.r;
        boolean z = ncVar.t;
        int i2 = 2;
        if (z) {
            i = ncVar.h.b > 0 ? 5 : 4;
        } else {
            i = 2;
        }
        o7Var.r = (!z || ncVar.h.b <= 0) ? new AtomicInteger(i) : new AtomicInteger(i - 2);
        nc ncVar2 = this.p;
        if (!ncVar2.t || ncVar2.n.b == Integer.MIN_VALUE) {
            i2 = 0;
        } else {
            this.l.l = true;
        }
        o7 o7Var2 = this.l;
        o7Var2.m = o7Var2.b(ncVar2.n, i - i2, false);
        if (i2 > 0) {
            o7 o7Var3 = this.l;
            o7Var3.k = o7Var3.b(this.p.n, i2, true);
        }
        nc ncVar3 = this.p;
        ma maVar2 = null;
        if (ncVar3.m.a == ncVar3.n.a && i2 == 0) {
            defaultScheduler = this.l.m;
            if (defaultScheduler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scheduler");
                defaultScheduler = null;
            }
        } else {
            m3 m3Var2 = this.l.e;
            o3 message2 = o3.l;
            m3Var2.getClass();
            Intrinsics.checkNotNullParameter(message2, "message");
            defaultScheduler = this.l.b(this.p.m, i, false);
            this.l.j = defaultScheduler;
        }
        vn attributedCallsite = this.l.f;
        Intrinsics.checkNotNullParameter(attributedCallsite, "attributedCallsite");
        Intrinsics.checkNotNullParameter(defaultScheduler, "defaultScheduler");
        m0 m0Var = new m0(attributedCallsite, defaultScheduler);
        hi hiVar = new hi("setupMuxer", this.l.H(), null);
        hi hiVar2 = this.p.h.a > 0 ? new hi("setupAsyncVideoComponents", this.l.B(), null) : new hi("setupVideoComponents", this.l.J(), null);
        if (this.p.h.b > 0) {
            m3 m3Var3 = this.l.e;
            s1 message3 = s1.l;
            m3Var3.getClass();
            Intrinsics.checkNotNullParameter(message3, "message");
            m0Var.a(hiVar, new hi[0]).a(hiVar2, new hi[0]).a(new hi("setupAsyncAudioComponents", this.l.z(), null), new hi[0]);
        } else {
            m3 m3Var4 = this.l.e;
            r2 message4 = r2.l;
            m3Var4.getClass();
            Intrinsics.checkNotNullParameter(message4, "message");
            m0Var.a(hiVar, new hi[0]).a(hiVar2, new hi[0]).a(new hi("setupAudioEncoder", this.l.D(), null), new hi[0]).a(new hi("setupAudioRecorder", this.l.F(), null), new hi[0]);
        }
        q7 q7VarB = m0Var.b();
        final o7 o7Var4 = this.l;
        a5 a5VarD = q7VarB.d(new p5() { // from class: hk0.v4
            @Override // hk0.p5
            public final void run() {
                w4.b(o7Var4);
            }
        });
        Intrinsics.checkNotNullExpressionValue(a5VarD, "dagMachine\n             …tDown()\n                }");
        j2 container = this.l.I;
        Intrinsics.checkNotNullParameter(a5VarD, "<this>");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullExpressionValue(a5VarD.e(container), "subscribe(\n        Funct…,\n        container\n    )");
        o7 args = this.l;
        args.getClass();
        try {
            try {
                args.J.await();
                if (args.P.isEmpty()) {
                    maVar = args.p;
                    if (maVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("recordingCallback");
                    } else {
                        maVar2 = maVar;
                    }
                    maVar2.getClass();
                    args = new Object[0];
                    Intrinsics.checkNotNullParameter("MediaRecorderOutputConnector", "tag");
                    Intrinsics.checkNotNullParameter(args, "args");
                    return;
                }
                Throwable throwable = (Throwable) CollectionsKt.first((List) args.P);
                m3 m3Var5 = args.e;
                y4 message5 = y4.l;
                m3Var5.getClass();
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                Intrinsics.checkNotNullParameter(message5, "message");
                try {
                    args.x();
                } catch (ip throwable2) {
                    m3 m3Var6 = args.e;
                    w5 message6 = w5.l;
                    m3Var6.getClass();
                    Intrinsics.checkNotNullParameter(throwable2, "throwable");
                    Intrinsics.checkNotNullParameter(message6, "message");
                }
                if (!(throwable instanceof to)) {
                    throw new to(throwable);
                }
            } catch (Throwable th) {
                if (args.P.isEmpty()) {
                    ma maVar3 = args.p;
                    if (maVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("recordingCallback");
                    } else {
                        maVar2 = maVar3;
                    }
                    maVar2.getClass();
                    Intrinsics.checkNotNullParameter("MediaRecorderOutputConnector", "tag");
                    Intrinsics.checkNotNullParameter(new Object[0], "args");
                    throw th;
                }
                Throwable throwable3 = (Throwable) CollectionsKt.first((List) args.P);
                m3 m3Var7 = args.e;
                y4 message7 = y4.l;
                m3Var7.getClass();
                Intrinsics.checkNotNullParameter(throwable3, "throwable");
                Intrinsics.checkNotNullParameter(message7, "message");
                try {
                    args.x();
                } catch (ip throwable4) {
                    m3 m3Var8 = args.e;
                    w5 message8 = w5.l;
                    m3Var8.getClass();
                    Intrinsics.checkNotNullParameter(throwable4, "throwable");
                    Intrinsics.checkNotNullParameter(message8, "message");
                }
                if (!(throwable3 instanceof to)) {
                    throw new to(throwable3);
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            args.P.add(e);
            if (!args.P.isEmpty()) {
                Throwable throwable5 = (Throwable) CollectionsKt.first((List) args.P);
                m3 m3Var9 = args.e;
                y4 message9 = y4.l;
                m3Var9.getClass();
                Intrinsics.checkNotNullParameter(throwable5, "throwable");
                Intrinsics.checkNotNullParameter(message9, "message");
                try {
                    args.x();
                } catch (ip throwable6) {
                    m3 m3Var10 = args.e;
                    w5 message10 = w5.l;
                    m3Var10.getClass();
                    Intrinsics.checkNotNullParameter(throwable6, "throwable");
                    Intrinsics.checkNotNullParameter(message10, "message");
                }
                if (!(throwable5 instanceof to)) {
                    throw new to(throwable5);
                }
                throw throwable5;
            }
            maVar = args.p;
            if (maVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recordingCallback");
            }
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() throws Throwable {
        a();
        return Unit.INSTANCE;
    }
}
