package com.disney.wdpro.ma.orion.ui.common.adapter.helper;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityNotEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.config.OrionGuestViewTypeConfigProvider;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionYourPartyViewTypeProvider_Factory implements e<OrionYourPartyViewTypeProvider> {
    private final j<MAAccessibilityManager> accessibilityManagerProvider;
    private final j<OrionGuestViewTypeConfigProvider> configProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionPartyAccessibilityNotEligibleGuestHelper> notEligibleAccessibilityHelperProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;

    private OrionYourPartyViewTypeProvider_Factory(j<MAAssetTypeRendererFactory> jVar, j<OrionGuestViewTypeConfigProvider> jVar2, j<OrionPartyAccessibilityNotEligibleGuestHelper> jVar3, j<MAAccessibilityManager> jVar4, j<o> jVar5) {
        this.rendererFactoryProvider = jVar;
        this.configProvider = jVar2;
        this.notEligibleAccessibilityHelperProvider = jVar3;
        this.accessibilityManagerProvider = jVar4;
        this.crashHelperProvider = jVar5;
    }

    public static OrionYourPartyViewTypeProvider_Factory create(j<MAAssetTypeRendererFactory> jVar, j<OrionGuestViewTypeConfigProvider> jVar2, j<OrionPartyAccessibilityNotEligibleGuestHelper> jVar3, j<MAAccessibilityManager> jVar4, j<o> jVar5) {
        return new OrionYourPartyViewTypeProvider_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static OrionYourPartyViewTypeProvider newInstance(MAAssetTypeRendererFactory mAAssetTypeRendererFactory, OrionGuestViewTypeConfigProvider orionGuestViewTypeConfigProvider, OrionPartyAccessibilityNotEligibleGuestHelper orionPartyAccessibilityNotEligibleGuestHelper, MAAccessibilityManager mAAccessibilityManager, o oVar) {
        return new OrionYourPartyViewTypeProvider(mAAssetTypeRendererFactory, orionGuestViewTypeConfigProvider, orionPartyAccessibilityNotEligibleGuestHelper, mAAccessibilityManager, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionYourPartyViewTypeProvider m45get() {
        return newInstance((MAAssetTypeRendererFactory) this.rendererFactoryProvider.get(), (OrionGuestViewTypeConfigProvider) this.configProvider.get(), (OrionPartyAccessibilityNotEligibleGuestHelper) this.notEligibleAccessibilityHelperProvider.get(), (MAAccessibilityManager) this.accessibilityManagerProvider.get(), (o) this.crashHelperProvider.get());
    }
}
