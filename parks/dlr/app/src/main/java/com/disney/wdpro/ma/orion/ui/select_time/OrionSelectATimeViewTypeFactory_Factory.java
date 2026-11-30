package com.disney.wdpro.ma.orion.ui.select_time;

import com.disney.wdpro.ma.orion.ui.common.adapter.helper.OrionYourPartyViewTypeProvider;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.plans.OrionPlanMapper;
import com.disney.wdpro.ma.orion.ui.select_time.config.OrionSelectTimeScreenConfig;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectATimeViewTypeFactory_Factory implements tk0.e<OrionSelectATimeViewTypeFactory> {
    private final tk0.j<OrionPlanMapper> orionPlanMapperProvider;
    private final tk0.j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final tk0.j<OrionSelectTimeScreenConfig> screenConfigProvider;
    private final tk0.j<OrionYourPartyViewTypeProvider> yourPartyViewTypeProvider;

    private OrionSelectATimeViewTypeFactory_Factory(tk0.j<MAAssetTypeRendererFactory> jVar, tk0.j<OrionYourPartyViewTypeProvider> jVar2, tk0.j<OrionPlanMapper> jVar3, tk0.j<OrionSelectTimeScreenConfig> jVar4) {
        this.rendererFactoryProvider = jVar;
        this.yourPartyViewTypeProvider = jVar2;
        this.orionPlanMapperProvider = jVar3;
        this.screenConfigProvider = jVar4;
    }

    public static OrionSelectATimeViewTypeFactory_Factory create(tk0.j<MAAssetTypeRendererFactory> jVar, tk0.j<OrionYourPartyViewTypeProvider> jVar2, tk0.j<OrionPlanMapper> jVar3, tk0.j<OrionSelectTimeScreenConfig> jVar4) {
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
