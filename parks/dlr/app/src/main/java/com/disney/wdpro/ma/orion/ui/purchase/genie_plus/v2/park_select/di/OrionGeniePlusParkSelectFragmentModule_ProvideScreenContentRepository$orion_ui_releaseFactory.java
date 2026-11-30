package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.park_select.OrionGenieParkSelectV2ScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.park_select.OrionGeniePlusParkSelectV2ScreenContentRepository;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusParkSelectFragmentModule_ProvideScreenContentRepository$orion_ui_releaseFactory implements e<MAScreenContentSuspendRepository<OrionGenieParkSelectV2ScreenContent>> {
    private final OrionGeniePlusParkSelectFragmentModule module;
    private final j<OrionGeniePlusParkSelectV2ScreenContentRepository> screenContentRepositoryProvider;

    private OrionGeniePlusParkSelectFragmentModule_ProvideScreenContentRepository$orion_ui_releaseFactory(OrionGeniePlusParkSelectFragmentModule orionGeniePlusParkSelectFragmentModule, j<OrionGeniePlusParkSelectV2ScreenContentRepository> jVar) {
        this.module = orionGeniePlusParkSelectFragmentModule;
        this.screenContentRepositoryProvider = jVar;
    }

    public static OrionGeniePlusParkSelectFragmentModule_ProvideScreenContentRepository$orion_ui_releaseFactory create(OrionGeniePlusParkSelectFragmentModule orionGeniePlusParkSelectFragmentModule, j<OrionGeniePlusParkSelectV2ScreenContentRepository> jVar) {
        return new OrionGeniePlusParkSelectFragmentModule_ProvideScreenContentRepository$orion_ui_releaseFactory(orionGeniePlusParkSelectFragmentModule, jVar);
    }

    public static MAScreenContentSuspendRepository<OrionGenieParkSelectV2ScreenContent> provideScreenContentRepository$orion_ui_release(OrionGeniePlusParkSelectFragmentModule orionGeniePlusParkSelectFragmentModule, OrionGeniePlusParkSelectV2ScreenContentRepository orionGeniePlusParkSelectV2ScreenContentRepository) {
        return (MAScreenContentSuspendRepository) i.e(orionGeniePlusParkSelectFragmentModule.provideScreenContentRepository$orion_ui_release(orionGeniePlusParkSelectV2ScreenContentRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAScreenContentSuspendRepository<OrionGenieParkSelectV2ScreenContent> m765get() {
        return provideScreenContentRepository$orion_ui_release(this.module, (OrionGeniePlusParkSelectV2ScreenContentRepository) this.screenContentRepositoryProvider.get());
    }
}
