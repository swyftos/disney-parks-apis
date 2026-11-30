package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionExternalDeepLinkFactory;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDeepLinkFactoryModule_ProvideOrionDeepLinkFactory$orion_ui_releaseFactory implements tk0.e<OrionExternalDeepLinkFactory> {
    private final tk0.j<MagicAccessDynamicData<OrionCMSDocument>> cmsDynamicDataProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final OrionDeepLinkFactoryModule module;

    private OrionDeepLinkFactoryModule_ProvideOrionDeepLinkFactory$orion_ui_releaseFactory(OrionDeepLinkFactoryModule orionDeepLinkFactoryModule, tk0.j<com.disney.wdpro.analytics.o> jVar, tk0.j<MagicAccessDynamicData<OrionCMSDocument>> jVar2) {
        this.module = orionDeepLinkFactoryModule;
        this.crashHelperProvider = jVar;
        this.cmsDynamicDataProvider = jVar2;
    }

    public static OrionDeepLinkFactoryModule_ProvideOrionDeepLinkFactory$orion_ui_releaseFactory create(OrionDeepLinkFactoryModule orionDeepLinkFactoryModule, tk0.j<com.disney.wdpro.analytics.o> jVar, tk0.j<MagicAccessDynamicData<OrionCMSDocument>> jVar2) {
        return new OrionDeepLinkFactoryModule_ProvideOrionDeepLinkFactory$orion_ui_releaseFactory(orionDeepLinkFactoryModule, jVar, jVar2);
    }

    public static OrionExternalDeepLinkFactory provideOrionDeepLinkFactory$orion_ui_release(OrionDeepLinkFactoryModule orionDeepLinkFactoryModule, com.disney.wdpro.analytics.o oVar, MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData) {
        return (OrionExternalDeepLinkFactory) tk0.i.e(orionDeepLinkFactoryModule.provideOrionDeepLinkFactory$orion_ui_release(oVar, magicAccessDynamicData));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionExternalDeepLinkFactory m196get() {
        return provideOrionDeepLinkFactory$orion_ui_release(this.module, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (MagicAccessDynamicData) this.cmsDynamicDataProvider.get());
    }
}
