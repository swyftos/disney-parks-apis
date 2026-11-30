package vs;

import android.content.Context;
import bp.l;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facilityui.fragments.y0;
import qs.u;
import qs.v;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class j implements dl0.e<i> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<y0> facilityConfigProvider;
    private final dl0.j<jt.d> facilityDetailNavigationProvider;
    private final dl0.j<u> facilityLocationRuleProvider;
    private final dl0.j<v> facilityStatusRuleProvider;
    private final dl0.j<l> glueTextUtilProvider;
    private final dl0.j<LiveConfigurations> liveConfigurationsProvider;

    private j(dl0.j<Context> jVar, dl0.j<u> jVar2, dl0.j<y0> jVar3, dl0.j<v> jVar4, dl0.j<LiveConfigurations> jVar5, dl0.j<l> jVar6, dl0.j<jt.d> jVar7) {
        this.contextProvider = jVar;
        this.facilityLocationRuleProvider = jVar2;
        this.facilityConfigProvider = jVar3;
        this.facilityStatusRuleProvider = jVar4;
        this.liveConfigurationsProvider = jVar5;
        this.glueTextUtilProvider = jVar6;
        this.facilityDetailNavigationProvider = jVar7;
    }

    public static j a(dl0.j<Context> jVar, dl0.j<u> jVar2, dl0.j<y0> jVar3, dl0.j<v> jVar4, dl0.j<LiveConfigurations> jVar5, dl0.j<l> jVar6, dl0.j<jt.d> jVar7) {
        return new j(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static i c(Context context, u uVar, y0 y0Var, v vVar, LiveConfigurations liveConfigurations, l lVar, jt.d dVar) {
        return new i(context, uVar, y0Var, vVar, liveConfigurations, lVar, dVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((Context) this.contextProvider.get(), (u) this.facilityLocationRuleProvider.get(), (y0) this.facilityConfigProvider.get(), (v) this.facilityStatusRuleProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (l) this.glueTextUtilProvider.get(), (jt.d) this.facilityDetailNavigationProvider.get());
    }
}
