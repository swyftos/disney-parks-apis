package vs;

import android.content.Context;
import bp.l;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facilityui.fragments.y0;
import qs.u;
import qs.v;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class g implements dl0.e<f> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<y0> facilityConfigProvider;
    private final dl0.j<jt.d> facilityDetailNavigationProvider;
    private final dl0.j<u> facilityLocationRuleProvider;
    private final dl0.j<v> facilityStatusRuleProvider;
    private final dl0.j<l> glueTextUtilProvider;
    private final dl0.j<LiveConfigurations> liveConfigurationsProvider;

    private g(dl0.j<v> jVar, dl0.j<u> jVar2, dl0.j<Context> jVar3, dl0.j<jt.d> jVar4, dl0.j<l> jVar5, dl0.j<LiveConfigurations> jVar6, dl0.j<y0> jVar7) {
        this.facilityStatusRuleProvider = jVar;
        this.facilityLocationRuleProvider = jVar2;
        this.contextProvider = jVar3;
        this.facilityDetailNavigationProvider = jVar4;
        this.glueTextUtilProvider = jVar5;
        this.liveConfigurationsProvider = jVar6;
        this.facilityConfigProvider = jVar7;
    }

    public static g a(dl0.j<v> jVar, dl0.j<u> jVar2, dl0.j<Context> jVar3, dl0.j<jt.d> jVar4, dl0.j<l> jVar5, dl0.j<LiveConfigurations> jVar6, dl0.j<y0> jVar7) {
        return new g(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static f c(v vVar, u uVar, Context context, jt.d dVar, l lVar, LiveConfigurations liveConfigurations, y0 y0Var) {
        return new f(vVar, uVar, context, dVar, lVar, liveConfigurations, y0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((v) this.facilityStatusRuleProvider.get(), (u) this.facilityLocationRuleProvider.get(), (Context) this.contextProvider.get(), (jt.d) this.facilityDetailNavigationProvider.get(), (l) this.glueTextUtilProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (y0) this.facilityConfigProvider.get());
    }
}
