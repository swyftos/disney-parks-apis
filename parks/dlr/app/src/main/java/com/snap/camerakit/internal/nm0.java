package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensesComponent;
import java.io.Closeable;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nm0 implements LensesComponent.Carousel {
    public final op3 a;
    public final b56 b;
    public final nj1 c;
    public final z40 d;

    public nm0(op3 op3Var, b56 b56Var, nj1 nj1Var) {
        this.a = op3Var;
        this.b = b56Var;
        this.c = nj1Var;
        z40 z40Var = new z40();
        nj1Var.a(z40Var);
        this.d = z40Var;
    }

    public static final void a() {
    }

    public static final void b(xb0 xb0Var, nm0 nm0Var) {
        vc0.j(xb0Var, "$action");
        vc0.j(nm0Var, "this$0");
        fu0.a.a("DefaultLensCarousel", "Submitting action: " + xb0Var, new Object[0]);
        nm0Var.a.b().accept(xb0Var);
    }

    public static final void c(wl0 wl0Var, nm0 nm0Var) {
        vc0.j(wl0Var, "$action");
        vc0.j(nm0Var, "this$0");
        fu0.a.a("DefaultLensCarousel", "Submitting action: " + wl0Var, new Object[0]);
        nm0Var.a.b().accept(wl0Var);
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Carousel
    public final void activate(LensesComponent.Lens lens, final Consumer consumer) {
        kw0 tb0Var;
        vc0.j(consumer, "callback");
        if (this.c.b) {
            consumer.accept(Boolean.FALSE);
            return;
        }
        String id = lens != null ? lens.getId() : null;
        if (id == null) {
            tb0Var = sl0.a;
        } else {
            String string = id.toString();
            tb0Var = rn.l(string) ? sl0.a : new tb0(string);
        }
        final xb0 v10Var = tb0Var instanceof tb0 ? new v10((tb0) tb0Var, false, "DefaultLensCarousel", 14) : new hr(0, 0, "DefaultLensCarousel", 11);
        z40 z40Var = this.d;
        b36 b36VarL = ep4.c(new jz4() { // from class: com.snap.camerakit.internal.lm0
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                nm0.b(v10Var, this);
            }
        }).l(new rq0(this.a.e().q0(new q06(v10Var))));
        Objects.toString(lens);
        d04.b(z40Var.a, b36VarL.i(new mo2() { // from class: com.snap.camerakit.internal.ga6
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj) {
                consumer.accept((Boolean) obj);
            }
        }, oi4.e, oi4.c));
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Carousel
    public final void deactivate(final Consumer consumer) {
        vc0.j(consumer, "callback");
        if (this.c.b) {
            consumer.accept(Boolean.FALSE);
            return;
        }
        final wl0 wl0Var = new wl0("DefaultLensCarousel");
        z40 z40Var = this.d;
        d04.b(z40Var.a, ep4.c(new jz4() { // from class: com.snap.camerakit.internal.km0
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                nm0.c(wl0Var, this);
            }
        }).l(new rq0(this.a.e().q0(c7.a))).i(new mo2() { // from class: com.snap.camerakit.internal.bh
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj) {
                consumer.accept((Boolean) obj);
            }
        }, oi4.e, oi4.c));
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Carousel
    public final Closeable observe(final Consumer consumer) {
        vc0.j(consumer, "onEvent");
        if (this.c.b) {
            return new Closeable() { // from class: com.snap.camerakit.internal.mm0
                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    nm0.a();
                }
            };
        }
        gc0 gc0VarI = this.a.e().v0(new qr(this)).f0().i(new mo2() { // from class: com.snap.camerakit.internal.d20
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj) {
                consumer.accept((LensesComponent.Carousel.Event) obj);
            }
        }, oi4.e, oi4.c);
        this.c.a(gc0VarI);
        return ki1.c(gc0VarI);
    }
}
