package il;

import android.content.Context;
import com.disney.hkdlcore.data.datasource.PreferenceDateDataSource;
import com.disney.hkdlcore.domain.UiConfigUseCase;
import com.disney.hkdlprofile.data.repository.LoginTokenRepository;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class p implements dl0.e<o> {
    private final dl0.j<Context> a;
    private final dl0.j<fl.a> b;
    private final dl0.j<LoginTokenRepository> c;
    private final dl0.j<cl.n> d;
    private final dl0.j<PreferenceDateDataSource> e;
    private final dl0.j<a0> f;
    private final dl0.j<m> g;
    private final dl0.j<UiConfigUseCase> h;

    private p(dl0.j<Context> jVar, dl0.j<fl.a> jVar2, dl0.j<LoginTokenRepository> jVar3, dl0.j<cl.n> jVar4, dl0.j<PreferenceDateDataSource> jVar5, dl0.j<a0> jVar6, dl0.j<m> jVar7, dl0.j<UiConfigUseCase> jVar8) {
        this.a = jVar;
        this.b = jVar2;
        this.c = jVar3;
        this.d = jVar4;
        this.e = jVar5;
        this.f = jVar6;
        this.g = jVar7;
        this.h = jVar8;
    }

    public static p a(dl0.j<Context> jVar, dl0.j<fl.a> jVar2, dl0.j<LoginTokenRepository> jVar3, dl0.j<cl.n> jVar4, dl0.j<PreferenceDateDataSource> jVar5, dl0.j<a0> jVar6, dl0.j<m> jVar7, dl0.j<UiConfigUseCase> jVar8) {
        return new p(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static o c(Context context, fl.a aVar, LoginTokenRepository loginTokenRepository, cl.n nVar, PreferenceDateDataSource preferenceDateDataSource, a0 a0Var, m mVar, UiConfigUseCase uiConfigUseCase) {
        return new o(context, aVar, loginTokenRepository, nVar, preferenceDateDataSource, a0Var, mVar, uiConfigUseCase);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o get() {
        return c((Context) this.a.get(), (fl.a) this.b.get(), (LoginTokenRepository) this.c.get(), (cl.n) this.d.get(), (PreferenceDateDataSource) this.e.get(), (a0) this.f.get(), (m) this.g.get(), (UiConfigUseCase) this.h.get());
    }
}
