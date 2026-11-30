package com.disney.wdpro.ma.orion.ui.party.common.di;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyAccessibilityGenieGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyCommonTextReplacementHelper;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyScreenConfig;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyViewTypeFactoryProvider;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityNotEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.common.OrionPartyProductFlowViewTypesProvider;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.config.OrionGuestViewTypeConfigProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MADisplayMessageViewTypeFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MAStickyHeaderViewTypeFactory;
import com.disney.wdpro.ma.view_commons.dimension.MAPaddingFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartyFragmentCommonsModule_ProvideViewTypeFactoryProvider$orion_ui_releaseFactory implements e<OrionPartyViewTypeFactoryProvider> {
    private final j<MAAccessibilityManager> accessibilityManagerProvider;
    private final j<OrionGuestViewTypeConfigProvider> configProvider;
    private final j<o> crashHelperProvider;
    private final j<MADisplayMessageViewTypeFactory> displayMessageFactoryProvider;
    private final j<OrionPartyAccessibilityEligibleGuestHelper> eligibleAccessibilityHelperProvider;
    private final j<OrionPartyAccessibilityGenieGuestHelper> genieAccessibilityHelperProvider;
    private final OrionPartyFragmentCommonsModule module;
    private final j<OrionPartyAccessibilityNotEligibleGuestHelper> notEligibleAccessibilityHelperProvider;
    private final j<MAPaddingFactory> paddingFactoryProvider;
    private final j<OrionPartyProductFlowViewTypesProvider> productFlowViewTypesProvider;
    private final j<OrionPartyScreenConfig> screenConfigProvider;
    private final j<MAStickyHeaderViewTypeFactory> stickyHeaderFactoryProvider;
    private final j<OrionPartyCommonTextReplacementHelper> textReplacementHelperProvider;

    private OrionPartyFragmentCommonsModule_ProvideViewTypeFactoryProvider$orion_ui_releaseFactory(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, j<MAStickyHeaderViewTypeFactory> jVar, j<MAPaddingFactory> jVar2, j<MADisplayMessageViewTypeFactory> jVar3, j<OrionPartyProductFlowViewTypesProvider> jVar4, j<OrionPartyCommonTextReplacementHelper> jVar5, j<MAAccessibilityManager> jVar6, j<OrionPartyAccessibilityEligibleGuestHelper> jVar7, j<OrionPartyAccessibilityGenieGuestHelper> jVar8, j<OrionPartyAccessibilityNotEligibleGuestHelper> jVar9, j<OrionGuestViewTypeConfigProvider> jVar10, j<OrionPartyScreenConfig> jVar11, j<o> jVar12) {
        this.module = orionPartyFragmentCommonsModule;
        this.stickyHeaderFactoryProvider = jVar;
        this.paddingFactoryProvider = jVar2;
        this.displayMessageFactoryProvider = jVar3;
        this.productFlowViewTypesProvider = jVar4;
        this.textReplacementHelperProvider = jVar5;
        this.accessibilityManagerProvider = jVar6;
        this.eligibleAccessibilityHelperProvider = jVar7;
        this.genieAccessibilityHelperProvider = jVar8;
        this.notEligibleAccessibilityHelperProvider = jVar9;
        this.configProvider = jVar10;
        this.screenConfigProvider = jVar11;
        this.crashHelperProvider = jVar12;
    }

    public static OrionPartyFragmentCommonsModule_ProvideViewTypeFactoryProvider$orion_ui_releaseFactory create(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, j<MAStickyHeaderViewTypeFactory> jVar, j<MAPaddingFactory> jVar2, j<MADisplayMessageViewTypeFactory> jVar3, j<OrionPartyProductFlowViewTypesProvider> jVar4, j<OrionPartyCommonTextReplacementHelper> jVar5, j<MAAccessibilityManager> jVar6, j<OrionPartyAccessibilityEligibleGuestHelper> jVar7, j<OrionPartyAccessibilityGenieGuestHelper> jVar8, j<OrionPartyAccessibilityNotEligibleGuestHelper> jVar9, j<OrionGuestViewTypeConfigProvider> jVar10, j<OrionPartyScreenConfig> jVar11, j<o> jVar12) {
        return new OrionPartyFragmentCommonsModule_ProvideViewTypeFactoryProvider$orion_ui_releaseFactory(orionPartyFragmentCommonsModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static OrionPartyViewTypeFactoryProvider provideViewTypeFactoryProvider$orion_ui_release(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, MAStickyHeaderViewTypeFactory mAStickyHeaderViewTypeFactory, MAPaddingFactory mAPaddingFactory, MADisplayMessageViewTypeFactory mADisplayMessageViewTypeFactory, OrionPartyProductFlowViewTypesProvider orionPartyProductFlowViewTypesProvider, OrionPartyCommonTextReplacementHelper orionPartyCommonTextReplacementHelper, MAAccessibilityManager mAAccessibilityManager, OrionPartyAccessibilityEligibleGuestHelper orionPartyAccessibilityEligibleGuestHelper, OrionPartyAccessibilityGenieGuestHelper orionPartyAccessibilityGenieGuestHelper, OrionPartyAccessibilityNotEligibleGuestHelper orionPartyAccessibilityNotEligibleGuestHelper, OrionGuestViewTypeConfigProvider orionGuestViewTypeConfigProvider, OrionPartyScreenConfig orionPartyScreenConfig, o oVar) {
        return (OrionPartyViewTypeFactoryProvider) i.e(orionPartyFragmentCommonsModule.provideViewTypeFactoryProvider$orion_ui_release(mAStickyHeaderViewTypeFactory, mAPaddingFactory, mADisplayMessageViewTypeFactory, orionPartyProductFlowViewTypesProvider, orionPartyCommonTextReplacementHelper, mAAccessibilityManager, orionPartyAccessibilityEligibleGuestHelper, orionPartyAccessibilityGenieGuestHelper, orionPartyAccessibilityNotEligibleGuestHelper, orionGuestViewTypeConfigProvider, orionPartyScreenConfig, oVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyViewTypeFactoryProvider m671get() {
        return provideViewTypeFactoryProvider$orion_ui_release(this.module, (MAStickyHeaderViewTypeFactory) this.stickyHeaderFactoryProvider.get(), (MAPaddingFactory) this.paddingFactoryProvider.get(), (MADisplayMessageViewTypeFactory) this.displayMessageFactoryProvider.get(), (OrionPartyProductFlowViewTypesProvider) this.productFlowViewTypesProvider.get(), (OrionPartyCommonTextReplacementHelper) this.textReplacementHelperProvider.get(), (MAAccessibilityManager) this.accessibilityManagerProvider.get(), (OrionPartyAccessibilityEligibleGuestHelper) this.eligibleAccessibilityHelperProvider.get(), (OrionPartyAccessibilityGenieGuestHelper) this.genieAccessibilityHelperProvider.get(), (OrionPartyAccessibilityNotEligibleGuestHelper) this.notEligibleAccessibilityHelperProvider.get(), (OrionGuestViewTypeConfigProvider) this.configProvider.get(), (OrionPartyScreenConfig) this.screenConfigProvider.get(), (o) this.crashHelperProvider.get());
    }
}
