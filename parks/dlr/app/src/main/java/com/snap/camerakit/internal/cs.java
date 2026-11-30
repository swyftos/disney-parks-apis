package com.snap.camerakit.internal;

import com.snap.camerakit.ImageProcessor;
import com.snap.camerakit.common.Consumer;
import java.io.Closeable;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cs implements ek0.b.c {
    public final t34 a;
    public final bd4 b;
    public final cs1 c;
    public final a5 d;
    public final nj1 e;
    public final in3 f = new in3();

    public cs(t34 t34Var, bd4 bd4Var, cs1 cs1Var, a5 a5Var, nj1 nj1Var) {
        this.a = t34Var;
        this.b = bd4Var;
        this.c = cs1Var;
        this.d = a5Var;
        this.e = nj1Var;
    }

    public static final void a(Consumer consumer, cs csVar, ek0.b.a aVar, Boolean bool) {
        vc0.j(consumer, "$callback");
        vc0.j(csVar, "this$0");
        vc0.j(aVar, "$adjustment");
        consumer.accept(bool);
        vc0.i(bool, "success");
        if (bool.booleanValue()) {
            ku0.a(f0.a(csVar.b, aVar), csVar.e, new mh(csVar));
        }
    }

    public static final void b(Consumer consumer, ek0.b.a aVar, cs csVar, ek0.b.c.c cVar) {
        vc0.j(consumer, "$callback");
        vc0.j(aVar, "$adjustment");
        vc0.j(csVar, "this$0");
        if (cVar instanceof ek0.b.c.c.a) {
            consumer.accept(new ek0.b.c.c.a(aVar, new a16(aVar, ((ek0.b.c.c.a) cVar).b(), csVar.b, csVar.c, csVar.f.e(new qa6(cVar)).p(Object.class), csVar.d, csVar.e)));
            ku0.a(f0.a(csVar.b, aVar), csVar.e, new m7(csVar));
        } else if (cVar instanceof ek0.b.c.c.b) {
            consumer.accept(cVar);
        }
    }

    public final void c(final ek0.b.a aVar, final Consumer consumer) {
        vc0.j(aVar, "adjustment");
        vc0.j(consumer, "callback");
        this.f.a(aVar);
        this.a.c(aVar, new Consumer() { // from class: com.snap.camerakit.internal.bs
            public final void accept(Object obj) {
                cs.a(consumer, this, aVar, (Boolean) obj);
            }
        });
    }

    public final Closeable connectInput(ImageProcessor.Input input, Set set) {
        vc0.j(input, "input");
        vc0.j(set, "options");
        return this.a.connectInput(input, set);
    }

    public final Closeable connectOutput(ImageProcessor.c cVar, Set set) {
        vc0.j(cVar, "output");
        vc0.j(set, "options");
        return this.a.connectOutput(cVar, set);
    }

    public final void m(final ek0.b.a aVar, final Consumer consumer) {
        vc0.j(aVar, "adjustment");
        vc0.j(consumer, "callback");
        this.a.m(aVar, new Consumer() { // from class: com.snap.camerakit.internal.as
            public final void accept(Object obj) {
                cs.b(consumer, aVar, this, (ek0.b.c.c) obj);
            }
        });
    }

    public final Closeable observeRequiredCapabilities(Consumer consumer) {
        vc0.j(consumer, "onCapabilitiesRequested");
        return this.a.observeRequiredCapabilities(consumer);
    }

    public final Closeable connectInput(ImageProcessor.Input input) {
        vc0.j(input, "input");
        return this.a.connectInput(input, d30.a);
    }

    public final Closeable connectOutput(ImageProcessor.c cVar) {
        vc0.j(cVar, "output");
        return this.a.connectOutput(cVar, d30.a);
    }
}
