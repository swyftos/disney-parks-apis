package qt;

import android.content.Context;
import com.disney.wdpro.facilityui.fragments.y0;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class u0 implements dl0.e<t0> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<y0> facilityConfigProvider;
    private final dl0.j<js.m> facilityRepositoryProvider;
    private final dl0.j<js.n> facilityStatusRepositoryProvider;
    private final dl0.j<bp.l> glueTextUtilProvider;
    private final dl0.j<js.d0> schedulesRepositoryProvider;
    private final dl0.j<List<au.z>> themeParksProvider;
    private final dl0.j<com.disney.wdpro.commons.x> timeProvider;

    private u0(dl0.j<Context> jVar, dl0.j<js.m> jVar2, dl0.j<js.d0> jVar3, dl0.j<js.n> jVar4, dl0.j<com.disney.wdpro.commons.x> jVar5, dl0.j<List<au.z>> jVar6, dl0.j<y0> jVar7, dl0.j<bp.l> jVar8) {
        this.contextProvider = jVar;
        this.facilityRepositoryProvider = jVar2;
        this.schedulesRepositoryProvider = jVar3;
        this.facilityStatusRepositoryProvider = jVar4;
        this.timeProvider = jVar5;
        this.themeParksProvider = jVar6;
        this.facilityConfigProvider = jVar7;
        this.glueTextUtilProvider = jVar8;
    }

    public static u0 a(dl0.j<Context> jVar, dl0.j<js.m> jVar2, dl0.j<js.d0> jVar3, dl0.j<js.n> jVar4, dl0.j<com.disney.wdpro.commons.x> jVar5, dl0.j<List<au.z>> jVar6, dl0.j<y0> jVar7, dl0.j<bp.l> jVar8) {
        return new u0(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static t0 c(Context context, js.m mVar, js.d0 d0Var, js.n nVar, com.disney.wdpro.commons.x xVar, List<au.z> list, y0 y0Var, bp.l lVar) {
        return new t0(context, mVar, d0Var, nVar, xVar, list, y0Var, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t0 get() {
        return c((Context) this.contextProvider.get(), (js.m) this.facilityRepositoryProvider.get(), (js.d0) this.schedulesRepositoryProvider.get(), (js.n) this.facilityStatusRepositoryProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (List) this.themeParksProvider.get(), (y0) this.facilityConfigProvider.get(), (bp.l) this.glueTextUtilProvider.get());
    }
}
