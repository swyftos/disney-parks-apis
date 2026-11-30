package hk0;

import android.os.Handler;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j4 {
    public final e0 a;
    public final hj b;
    public final a8 c;
    public final g9 d;
    public final ck e;
    public final Handler f;
    public final ym g;
    public final boolean h;
    public final m3 i;
    public boolean j;

    public j4(e0 e0Var, hj hjVar, a8 a8Var, g9 g9Var, n3 n3Var, Handler handler, ym ymVar, boolean z, jf jfVar) {
        this.a = e0Var;
        this.b = hjVar;
        this.c = a8Var;
        this.d = g9Var;
        this.e = n3Var;
        this.f = handler;
        this.g = ymVar;
        this.h = z;
        this.i = new m3("AsyncRecordingAudioComponent", jfVar);
    }

    public static final void c(j4 this$0, String name) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(name, "$name");
        m3 m3Var = this$0.i;
        wm message = new wm(name);
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public static final void f(CountDownLatch latch) {
        Intrinsics.checkNotNullParameter(latch, "$latch");
        latch.countDown();
    }

    public static final void g(Function0 tmp0) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke();
    }

    public static final void h(j4 this$0, String name) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(name, "$name");
        m3 m3Var = this$0.i;
        un message = new un(name);
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public final eo a(g gVar, final String str) {
        eo eoVarM = gVar.m(new p5() { // from class: hk0.g4
            @Override // hk0.p5
            public final void run() {
                j4.c(this.a, str);
            }
        });
        p5 p5Var = new p5() { // from class: hk0.h4
            @Override // hk0.p5
            public final void run() {
                j4.h(this.a, str);
            }
        };
        q5 q5Var = ec.c;
        s4 s4Var = ec.b;
        eo eoVarK = eoVarM.k(q5Var, s4Var, s4Var, p5Var);
        Intrinsics.checkNotNullExpressionValue(eoVarK, "doOnComplete { mediaLogg…{ \"$name is disposed\" } }");
        return eoVarK;
    }

    public final void b() {
        m3 m3Var = this.i;
        wo message = wo.l;
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        hj hjVar = this.b;
        hjVar.getClass();
        d8 d8Var = new d8(new te(hjVar));
        zn znVar = (zn) this.a;
        znVar.getClass();
        d8 d8Var2 = new d8(new xb(znVar));
        g9 g9Var = this.d;
        g9Var.getClass();
        d8 d8Var3 = new d8(new i3(g9Var));
        a8 a8Var = this.c;
        a8Var.getClass();
        g.g(d8Var, d8Var2, d8Var3, new d8(new e3(a8Var))).l(this.e);
        this.f.getLooper().quitSafely();
    }

    public final void d(s9 scheduler) {
        g acVar;
        Intrinsics.checkNotNullParameter(scheduler, "scheduler");
        yh.a.d("AsyncRecordingAudioComponent#setup");
        m3 m3Var = this.i;
        b0 message = b0.l;
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        hj hjVar = this.b;
        hjVar.getClass();
        h0 h0VarA = a(new d8(new ai(hjVar)), "Setup#audioEncoder").a(scheduler);
        e0 e0Var = this.a;
        ym audioConfig = this.g;
        zn znVar = (zn) e0Var;
        znVar.getClass();
        Intrinsics.checkNotNullParameter(audioConfig, "audioConfig");
        d8 d8Var = new d8(new we(znVar, audioConfig));
        if (this.h) {
            acVar = new ac(((zn) this.a).c());
        } else {
            m3 m3Var2 = this.i;
            e1 message2 = e1.l;
            m3Var2.getClass();
            Intrinsics.checkNotNullParameter(message2, "message");
            acVar = l5.a;
        }
        i2 i2VarB = d8Var.b(acVar);
        Intrinsics.checkNotNullExpressionValue(i2VarB, "audioRecordingSource.set…  }\n                    )");
        g.h(CollectionsKt.listOf((Object[]) new g[]{h0VarA, a(i2VarB, "Setup#audioSource").a(scheduler)})).c(new p5() { // from class: hk0.i4
            @Override // hk0.p5
            public final void run() {
                j4.f(countDownLatch);
            }
        }).l(this.e);
        countDownLatch.await();
        Unit unit = Unit.INSTANCE;
    }

    public final void e(s9 scheduler, final mp onFinally) {
        g gVarA;
        Intrinsics.checkNotNullParameter(scheduler, "scheduler");
        Intrinsics.checkNotNullParameter(onFinally, "onFinally");
        yh.a.d("AsyncRecordingAudioComponent#runAsync");
        m3 m3Var = this.i;
        b message = b.l;
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        fm fmVarI = a(((zn) this.a).e(), "Start#audioSource").a(scheduler).i();
        if (this.j) {
            gVarA = l5.a;
        } else {
            this.j = true;
            hj hjVar = this.b;
            hjVar.getClass();
            gVarA = a(new d8(new dh(hjVar)), "Start#audioEncoder");
        }
        g.h(CollectionsKt.listOf((Object[]) new g[]{fmVarI, gVarA, a(this.c.a(), "Start#sourceToEncoderBridge"), a(this.d.a(), "Start#encoderToMuxerBridge")})).c(new p5() { // from class: hk0.f4
            @Override // hk0.p5
            public final void run() {
                j4.g(onFinally);
            }
        }).a(scheduler).l(this.e);
        Unit unit = Unit.INSTANCE;
    }

    public final void i(s9 scheduler) {
        Intrinsics.checkNotNullParameter(scheduler, "scheduler");
        m3 m3Var = this.i;
        b3 message = b3.l;
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        zn znVar = (zn) this.a;
        znVar.getClass();
        new d8(new zm(znVar)).a(scheduler).l(this.e);
    }
}
