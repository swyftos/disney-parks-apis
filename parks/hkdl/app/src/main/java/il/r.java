package il;

import android.content.Context;
import com.disney.hkdlcore.domain.UiConfigUseCase;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class r implements dl0.e<q> {
    private final dl0.j<Context> a;
    private final dl0.j<UiConfigUseCase> b;
    private final dl0.j<a0> c;
    private final dl0.j<fl.g> d;
    private final dl0.j<fl.c> e;

    private r(dl0.j<Context> jVar, dl0.j<UiConfigUseCase> jVar2, dl0.j<a0> jVar3, dl0.j<fl.g> jVar4, dl0.j<fl.c> jVar5) {
        this.a = jVar;
        this.b = jVar2;
        this.c = jVar3;
        this.d = jVar4;
        this.e = jVar5;
    }

    public static r a(dl0.j<Context> jVar, dl0.j<UiConfigUseCase> jVar2, dl0.j<a0> jVar3, dl0.j<fl.g> jVar4, dl0.j<fl.c> jVar5) {
        return new r(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static q c(Context context, UiConfigUseCase uiConfigUseCase, a0 a0Var, fl.g gVar, fl.c cVar) {
        return new q(context, uiConfigUseCase, a0Var, gVar, cVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public q get() {
        return c((Context) this.a.get(), (UiConfigUseCase) this.b.get(), (a0) this.c.get(), (fl.g) this.d.get(), (fl.c) this.e.get());
    }
}
