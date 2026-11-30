package com.disney.wdpro.ma.orion.ui.select_time;

import com.disney.wdpro.ma.orion.ui.common.adapter.helper.OrionYourPartyViewTypeProvider;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.plans.OrionPlanMapper;
import com.disney.wdpro.ma.orion.ui.select_time.config.OrionSelectTimeScreenConfig;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionSelectATimeViewTypeFactory_Factory implements jm0.e<OrionSelectATimeViewTypeFactory> {
    private final jm0.j<OrionPlanMapper> orionPlanMapperProvider;
    private final jm0.j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final jm0.j<OrionSelectTimeScreenConfig> screenConfigProvider;
    private final jm0.j<OrionYourPartyViewTypeProvider> yourPartyViewTypeProvider;

    private OrionSelectATimeViewTypeFactory_Factory(jm0.j<MAAssetTypeRendererFactory> jVar, jm0.j<OrionYourPartyViewTypeProvider> jVar2, jm0.j<OrionPlanMapper> jVar3, jm0.j<OrionSelectTimeScreenConfig> jVar4) {
        this.rendererFactoryProvider = jVar;
        this.yourPartyViewTypeProvider = jVar2;
        this.orionPlanMapperProvider = jVar3;
        this.screenConfigProvider = jVar4;
    }

    public static OrionSelectATimeViewTypeFactory_Factory create(jm0.j<MAAssetTypeRendererFactory> jVar, jm0.j<OrionYourPartyViewTypeProvider> jVar2, jm0.j<OrionPlanMapper> jVar3, jm0.j<OrionSelectTimeScreenConfig> jVar4) {
        return new OrionSelectATimeViewTypeFactory_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OrionSelectATimeViewTypeFactory newInstance(MAAssetTypeRendererFactory mAAssetTypeRendererFactory, OrionYourPartyViewTypeProvider orionYourPartyViewTypeProvider, OrionPlanMapper orionPlanMapper, OrionSelectTimeScreenConfig orionSelectTimeScreenConfig) {
        return new OrionSelectATimeViewTypeFactory(mAAssetTypeRendererFactory, orionYourPartyViewTypeProvider, orionPlanMapper, orionSelectTimeScreenConfig);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionSelectATimeViewTypeFactory m939get() {
        return newInstance((MAAssetTypeRendererFactory) this.rendererFactoryProvider.get(), (OrionYourPartyViewTypeProvider) this.yourPartyViewTypeProvider.get(), (OrionPlanMapper) this.orionPlanMapperProvider.get(), (OrionSelectTimeScreenConfig) this.screenConfigProvider.get());
    }
}
