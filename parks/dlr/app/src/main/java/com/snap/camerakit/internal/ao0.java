package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensesComponent;
import java.io.Closeable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ao0 extends j9 implements LensesComponent.Processor {
    public final bd4 c;
    public final bd4 d;
    public final bd4 e;
    public final bd4 f;
    public final bd4 g;
    public final hx h;
    public final b56 i;
    public final bd4 j;
    public final op3 k;
    public final fr3 l;
    public final nj1 m;
    public final xy4 n;
    public final x85 o;
    public final z40 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao0(bd4 bd4Var, bd4 bd4Var2, bd4 bd4Var3, bd4 bd4Var4, bd4 bd4Var5, bd4 bd4Var6, hx hxVar, b56 b56Var, bd4 bd4Var7, op3 op3Var, fr3 fr3Var, nj1 nj1Var, xy4 xy4Var, x85 x85Var) {
        super(bd4Var, nj1Var);
        vc0.j(bd4Var, "imageProcessor");
        vc0.j(bd4Var2, "audioProcessor");
        vc0.j(bd4Var3, "userProcessor");
        vc0.j(bd4Var4, "locationProcessor");
        vc0.j(bd4Var5, "safeRenderAreaProcessor");
        vc0.j(bd4Var6, "mediaProcessor");
        vc0.j(hxVar, "groupLensRepositoryProvider");
        vc0.j(b56Var, "mainLensRepository");
        vc0.j(bd4Var7, "lensCore");
        vc0.j(op3Var, "cameraUseCase");
        vc0.j(fr3Var, "launchDataStore");
        this.c = bd4Var2;
        this.d = bd4Var3;
        this.e = bd4Var4;
        this.f = bd4Var5;
        this.g = bd4Var6;
        this.h = hxVar;
        this.i = b56Var;
        this.j = bd4Var7;
        this.k = op3Var;
        this.l = fr3Var;
        this.m = nj1Var;
        this.n = xy4Var;
        this.o = x85Var;
        z40 z40Var = new z40();
        nj1Var.a(z40Var);
        this.p = z40Var;
    }

    public static final void k() {
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Processor
    public final void apply(LensesComponent.Lens lens, Consumer consumer) {
        LensesComponent.Processor.DefaultImpls.apply(this, lens, consumer);
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Processor
    public final void clear(Consumer consumer) {
        vc0.j(consumer, "callback");
        if (this.m.b) {
            consumer.accept(Boolean.FALSE);
            return;
        }
        nj1 nj1Var = this.m;
        bd4 bd4VarE = this.k.e();
        bd4VarE.getClass();
        nj1Var.a(new rq0(bd4VarE).O(new gw2(this, consumer)).i(oi4.d, oi4.e, oi4.c));
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Processor
    public final Closeable connectInput(com.snap.camerakit.a.a aVar) {
        vc0.j(aVar, "input");
        jm2 jm2Var = (jm2) this.c.v0(new jg3(aVar)).i(oi4.d, oi4.e, oi4.c);
        Closeable closeable = ki1.a;
        jy0 jy0Var = new jy0(jm2Var, new z30("AudioProcessor#connectInput", "close", false));
        nj1 nj1Var = this.m;
        vc0.k(nj1Var, "compositeDisposable");
        nj1Var.a(jy0Var);
        return ki1.c(jy0Var);
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Processor
    public final Closeable observe(final Consumer consumer) {
        vc0.j(consumer, "onEvent");
        if (this.m.b) {
            return new Closeable() { // from class: com.snap.camerakit.internal.zn0
                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    ao0.k();
                }
            };
        }
        gc0 gc0VarI = bd4.E(bd4.j0(LensesComponent.Processor.Event.Idle.INSTANCE), this.j.v0(new q30(this))).f0().i(new mo2() { // from class: com.snap.camerakit.internal.od0
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj) {
                consumer.accept((LensesComponent.Processor.Event) obj);
            }
        }, oi4.e, oi4.c);
        nj1 nj1Var = this.m;
        vc0.k(nj1Var, "compositeDisposable");
        nj1Var.a(gc0VarI);
        return ki1.c(gc0VarI);
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Processor
    public final void apply(LensesComponent.Lens lens, LensesComponent.Lens.LaunchData launchData, Consumer consumer) {
        LensesComponent.Processor.DefaultImpls.apply(this, lens, launchData, consumer);
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Processor
    public final void apply(LensesComponent.Lens lens, LensesComponent.Lens.LaunchData launchData, boolean z, Consumer consumer) {
        kw0 tb0Var;
        vc0.j(lens, "lens");
        vc0.j(launchData, "launchData");
        vc0.j(consumer, "callback");
        if (this.m.b) {
            consumer.accept(Boolean.FALSE);
            return;
        }
        String id = lens.getId();
        if (id == null) {
            tb0Var = sl0.a;
        } else {
            String string = id.toString();
            if (rn.l(string)) {
                tb0Var = sl0.a;
            } else {
                tb0Var = new tb0(string);
            }
        }
        if (!(tb0Var instanceof tb0)) {
            consumer.accept(Boolean.FALSE);
            return;
        }
        b56 b56Var = (b56) this.h.a(lens.getGroupId());
        if (b56Var != null) {
            z40 z40Var = this.p;
            d04.b(z40Var.a, b56Var.a(new dl5((tb0) tb0Var)).t(wx0.a).g(1L).f(new w12(this, tb0Var, launchData, z)).z(Boolean.FALSE).h(new wb2(consumer), new zl2(lens, consumer), oi4.c));
            return;
        }
        consumer.accept(Boolean.FALSE);
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Processor
    public final Closeable connectInput(com.snap.camerakit.h.a aVar) {
        vc0.j(aVar, "input");
        bd4 bd4VarV0 = this.d.v0(new r14(aVar));
        nj1 nj1Var = this.m;
        vc0.j(nj1Var, "container");
        return ki1.c(bd4VarV0.j(oi4.d, nj1Var));
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Processor
    public final Closeable connectInput(com.snap.camerakit.d.a aVar) {
        vc0.j(aVar, "input");
        bd4 bd4VarV0 = this.e.v0(new eo4(aVar));
        nj1 nj1Var = this.m;
        vc0.j(nj1Var, "container");
        return ki1.c(bd4VarV0.j(oi4.d, nj1Var));
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Processor
    public final Closeable connectInput(com.snap.camerakit.f.a aVar) {
        vc0.j(aVar, "input");
        bd4 bd4VarV0 = this.f.v0(new c85(aVar));
        nj1 nj1Var = this.m;
        vc0.j(nj1Var, "container");
        return ki1.c(bd4VarV0.j(oi4.d, nj1Var));
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Processor
    public final Closeable connectInput(com.snap.camerakit.e.a aVar) {
        vc0.j(aVar, "input");
        bd4 bd4VarV0 = this.g.v0(new xr5(aVar));
        nj1 nj1Var = this.m;
        vc0.j(nj1Var, "container");
        return ki1.c(bd4VarV0.j(oi4.d, nj1Var));
    }
}
