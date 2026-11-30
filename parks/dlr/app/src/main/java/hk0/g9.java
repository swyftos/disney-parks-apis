package hk0;

import android.os.SystemClock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g9 {
    public final wk a;
    public final com.google.common.base.z b;
    public final q6 c;
    public final s9 d;
    public final boolean e;
    public final Lazy f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public final k5 k;
    public final k5 l;
    public final Lazy m;
    public final Lazy n;
    public final Lazy o;

    public g9(yi left, com.google.common.base.z muxerProvider, q6 trackType, s9 taskScheduler, boolean z) {
        Intrinsics.checkNotNullParameter(left, "left");
        Intrinsics.checkNotNullParameter(muxerProvider, "muxerProvider");
        Intrinsics.checkNotNullParameter(trackType, "trackType");
        Intrinsics.checkNotNullParameter(taskScheduler, "taskScheduler");
        this.a = left;
        this.b = muxerProvider;
        this.c = trackType;
        this.d = taskScheduler;
        this.e = z;
        this.f = LazyKt.lazy(new m1(this));
        this.k = new k5(5);
        this.l = new k5(5);
        this.m = LazyKt.lazy(new n0(this));
        this.n = LazyKt.lazy(new g8(this));
        this.o = LazyKt.lazy(new j(this));
    }

    public static final void b(g9 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getClass();
    }

    public static final void c(ag agVar, g9 g9Var) {
        g9Var.getClass();
        if (agVar instanceof yd) {
            long j = ((el) ((yd) agVar).a).c.presentationTimeUs;
            if (g9Var.e) {
                ((df) g9Var.m.getValue()).a(j / ((long) 1000));
                ((df) g9Var.o.getValue()).a(SystemClock.elapsedRealtime());
            }
        }
        g9Var.i++;
        g9Var.k.e(agVar);
    }

    public static final void d(g9 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ((w3) ((k8) this$0.f.getValue())).j(this$0.c);
    }

    public final eo a() {
        q7 q7VarF = this.a.b().l(new p5() { // from class: hk0.e9
            @Override // hk0.p5
            public final void run() {
                g9.b(this.a);
            }
        }).f(new ee() { // from class: hk0.q4
            @Override // hk0.ee
            public final void accept(Object obj) {
                ag p0 = (ag) obj;
                Intrinsics.checkNotNullParameter(p0, "p0");
                g9.c(p0, this.a);
            }
        }, ec.c, ec.b);
        Intrinsics.checkNotNullExpressionValue(q7VarF, "left.onOutputReadyObserv…:onEncodedFrameAvailable)");
        o5 messageSupplier = new o5(this);
        Intrinsics.checkNotNullParameter(q7VarF, "<this>");
        Intrinsics.checkNotNullParameter(messageSupplier, "messageSupplier");
        eo eoVarM = q7VarF.j(this.d).b(new m6(this)).m(new p5() { // from class: hk0.f9
            @Override // hk0.p5
            public final void run() {
                g9.d(this.a);
            }
        });
        Intrinsics.checkNotNullExpressionValue(eoVarM, "override fun run(): Comp…nalEOS(trackType) }\n    }");
        return eoVarM;
    }
}
