package hk0;

import android.os.Handler;
import java.util.HashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wc {
    public final yl a;
    public final g9 b;
    public final ck c;
    public final Handler d;
    public final m3 e;

    public wc(yl ylVar, g9 g9Var, n3 n3Var, Handler handler, jf jfVar) {
        this.a = ylVar;
        this.b = g9Var;
        this.c = n3Var;
        this.d = handler;
        this.e = new m3("AsyncRecordingVideoComponent", jfVar);
    }

    public static final void d(wc this$0, boolean z) throws in {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.a.a(z);
    }

    public static final void e(Function0 onStarted) {
        Intrinsics.checkNotNullParameter(onStarted, "$onStarted");
        onStarted.invoke();
    }

    public static final void g(Function0 tmp0) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke();
    }

    public static final void h(Function0 tmp0) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke();
    }

    public final HashMap a() {
        g9 g9Var = this.b;
        com.google.common.base.s.F(g9Var.e, "frame metrics not enabled", new Object[0]);
        HashMap map = new HashMap();
        map.put("presentation_time", (df) g9Var.m.getValue());
        map.put("encoder_write_to_muxer", (df) g9Var.n.getValue());
        map.put("encoder_frame_finished_encoding_time", (df) g9Var.o.getValue());
        return map;
    }

    public final void b(s9 scheduler, final om onStarted, final mn onFinally, final oo onSuccess) {
        Intrinsics.checkNotNullParameter(scheduler, "scheduler");
        Intrinsics.checkNotNullParameter(onStarted, "onStarted");
        Intrinsics.checkNotNullParameter(onFinally, "onFinally");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        m3 m3Var = this.e;
        w8 message = w8.l;
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        eo eoVarA = this.b.a();
        yl ylVar = this.a;
        ylVar.getClass();
        d8 d8Var = new d8(new dh(ylVar));
        j6 j6VarO = g.o(new p5() { // from class: hk0.sc
            @Override // hk0.p5
            public final void run() {
                wc.e(onStarted);
            }
        });
        Intrinsics.checkNotNullExpressionValue(j6VarO, "fromAction { onStarted() }");
        g.h(CollectionsKt.listOf((Object[]) new g[]{eoVarA, d8Var, j6VarO})).m(new p5() { // from class: hk0.tc
            @Override // hk0.p5
            public final void run() {
                wc.g(onSuccess);
            }
        }).c(new p5() { // from class: hk0.uc
            @Override // hk0.p5
            public final void run() {
                wc.h(onFinally);
            }
        }).a(scheduler).l(this.c);
    }

    public final void c(s9 scheduler, final boolean z) {
        Intrinsics.checkNotNullParameter(scheduler, "scheduler");
        m3 m3Var = this.e;
        tb message = tb.l;
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        g.o(new p5() { // from class: hk0.vc
            @Override // hk0.p5
            public final void run() throws in {
                wc.d(this.a, z);
            }
        }).a(scheduler).l(this.c);
    }

    public final void f() throws Exception {
        m3 m3Var = this.e;
        w7 message = w7.l;
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        this.a.h();
        l3 l3Var = this.a.y;
        if (l3Var != null) {
            l3Var.a();
        }
        g9 g9Var = this.b;
        g9Var.getClass();
        new d8(new i3(g9Var)).l(this.c);
        this.d.getLooper().quitSafely();
    }
}
