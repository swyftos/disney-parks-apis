package com.disney.wdpro.opp.dine.mvvm.home.data.map;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.facilityui.business.u;
import com.disney.wdpro.facilityui.business.v;
import com.disney.wdpro.facilityui.fragments.finder.d;
import com.disney.wdpro.facilityui.fragments.r3;
import com.disney.wdpro.facilityui.fragments.y0;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderPinMapper_Factory implements e<MobileOrderPinMapper> {
    private final j<Context> contextProvider;
    private final j<y0> facilityConfigProvider;
    private final j<d> facilityDetailNavigationProvider;
    private final j<u> facilityLocationRuleProvider;
    private final j<v> facilityStatusRuleProvider;
    private final j<l> glueTextUtilProvider;
    private final j<LiveConfigurations> liveConfigurationsProvider;
    private final j<r3> oppPinBubbleCtaProvider;

    private MobileOrderPinMapper_Factory(j<Context> jVar, j<u> jVar2, j<v> jVar3, j<r3> jVar4, j<LiveConfigurations> jVar5, j<l> jVar6, j<d> jVar7, j<y0> jVar8) {
        this.contextProvider = jVar;
        this.facilityLocationRuleProvider = jVar2;
        this.facilityStatusRuleProvider = jVar3;
        this.oppPinBubbleCtaProvider = jVar4;
        this.liveConfigurationsProvider = jVar5;
        this.glueTextUtilProvider = jVar6;
        this.facilityDetailNavigationProvider = jVar7;
        this.facilityConfigProvider = jVar8;
    }

    public static MobileOrderPinMapper_Factory create(j<Context> jVar, j<u> jVar2, j<v> jVar3, j<r3> jVar4, j<LiveConfigurations> jVar5, j<l> jVar6, j<d> jVar7, j<y0> jVar8) {
        return new MobileOrderPinMapper_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static MobileOrderPinMapper newInstance(Context context, u uVar, v vVar, r3 r3Var, LiveConfigurations liveConfigurations, l lVar, d dVar, y0 y0Var) {
        return new MobileOrderPinMapper(context, uVar, vVar, r3Var, liveConfigurations, lVar, dVar, y0Var);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderPinMapper m148get() {
        return newInstance((Context) this.contextProvider.get(), (u) this.facilityLocationRuleProvider.get(), (v) this.facilityStatusRuleProvider.get(), (r3) this.oppPinBubbleCtaProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (l) this.glueTextUtilProvider.get(), (d) this.facilityDetailNavigationProvider.get(), (y0) this.facilityConfigProvider.get());
    }
}
