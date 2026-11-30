package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyScreenConfig;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityNotEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.config.OrionGuestViewTypeConfigProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MADisplayMessageViewTypeFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MAStickyHeaderViewTypeFactory;
import com.disney.wdpro.ma.view_commons.dimension.MAPaddingFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsChangePartyViewTypeFactoryProvider_Factory implements e<OrionFlexModsChangePartyViewTypeFactoryProvider> {
    private final j<MAAccessibilityManager> accessibilityManagerProvider;
    private final j<OrionGuestViewTypeConfigProvider> configProvider;
    private final j<o> crashHelperProvider;
    private final j<MADisplayMessageViewTypeFactory> displayMessageFactoryProvider;
    private final j<OrionPartyAccessibilityEligibleGuestHelper> eligibleAccessibilityHelperProvider;
    private final j<OrionPartyAccessibilityNotEligibleGuestHelper> notEligibleAccessibilityHelperProvider;
    private final j<MAPaddingFactory> paddingFactoryProvider;
    private final j<OrionPartyScreenConfig> screenConfigProvider;
    private final j<MAStickyHeaderViewTypeFactory> stickyHeaderFactoryProvider;
    private final j<OrionFlexModsPartyCommonTextReplacementHelper> textReplacementHelperProvider;

    private OrionFlexModsChangePartyViewTypeFactoryProvider_Factory(j<MAStickyHeaderViewTypeFactory> jVar, j<MAPaddingFactory> jVar2, j<MADisplayMessageViewTypeFactory> jVar3, j<OrionFlexModsPartyCommonTextReplacementHelper> jVar4, j<MAAccessibilityManager> jVar5, j<OrionPartyAccessibilityEligibleGuestHelper> jVar6, j<OrionPartyAccessibilityNotEligibleGuestHelper> jVar7, j<OrionGuestViewTypeConfigProvider> jVar8, j<OrionPartyScreenConfig> jVar9, j<o> jVar10) {
        this.stickyHeaderFactoryProvider = jVar;
        this.paddingFactoryProvider = jVar2;
        this.displayMessageFactoryProvider = jVar3;
        this.textReplacementHelperProvider = jVar4;
        this.accessibilityManagerProvider = jVar5;
        this.eligibleAccessibilityHelperProvider = jVar6;
        this.notEligibleAccessibilityHelperProvider = jVar7;
        this.configProvider = jVar8;
        this.screenConfigProvider = jVar9;
        this.crashHelperProvider = jVar10;
    }

    public static OrionFlexModsChangePartyViewTypeFactoryProvider_Factory create(j<MAStickyHeaderViewTypeFactory> jVar, j<MAPaddingFactory> jVar2, j<MADisplayMessageViewTypeFactory> jVar3, j<OrionFlexModsPartyCommonTextReplacementHelper> jVar4, j<MAAccessibilityManager> jVar5, j<OrionPartyAccessibilityEligibleGuestHelper> jVar6, j<OrionPartyAccessibilityNotEligibleGuestHelper> jVar7, j<OrionGuestViewTypeConfigProvider> jVar8, j<OrionPartyScreenConfig> jVar9, j<o> jVar10) {
        return new OrionFlexModsChangePartyViewTypeFactoryProvider_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static OrionFlexModsChangePartyViewTypeFactoryProvider newInstance(MAStickyHeaderViewTypeFactory mAStickyHeaderViewTypeFactory, MAPaddingFactory mAPaddingFactory, MADisplayMessageViewTypeFactory mADisplayMessageViewTypeFactory, OrionFlexModsPartyCommonTextReplacementHelper orionFlexModsPartyCommonTextReplacementHelper, MAAccessibilityManager mAAccessibilityManager, OrionPartyAccessibilityEligibleGuestHelper orionPartyAccessibilityEligibleGuestHelper, OrionPartyAccessibilityNotEligibleGuestHelper orionPartyAccessibilityNotEligibleGuestHelper, OrionGuestViewTypeConfigProvider orionGuestViewTypeConfigProvider, OrionPartyScreenConfig orionPartyScreenConfig, o oVar) {
        return new OrionFlexModsChangePartyViewTypeFactoryProvider(mAStickyHeaderViewTypeFactory, mAPaddingFactory, mADisplayMessageViewTypeFactory, orionFlexModsPartyCommonTextReplacementHelper, mAAccessibilityManager, orionPartyAccessibilityEligibleGuestHelper, orionPartyAccessibilityNotEligibleGuestHelper, orionGuestViewTypeConfigProvider, orionPartyScreenConfig, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsChangePartyViewTypeFactoryProvider m331get() {
        return newInstance((MAStickyHeaderViewTypeFactory) this.stickyHeaderFactoryProvider.get(), (MAPaddingFactory) this.paddingFactoryProvider.get(), (MADisplayMessageViewTypeFactory) this.displayMessageFactoryProvider.get(), (OrionFlexModsPartyCommonTextReplacementHelper) this.textReplacementHelperProvider.get(), (MAAccessibilityManager) this.accessibilityManagerProvider.get(), (OrionPartyAccessibilityEligibleGuestHelper) this.eligibleAccessibilityHelperProvider.get(), (OrionPartyAccessibilityNotEligibleGuestHelper) this.notEligibleAccessibilityHelperProvider.get(), (OrionGuestViewTypeConfigProvider) this.configProvider.get(), (OrionPartyScreenConfig) this.screenConfigProvider.get(), (o) this.crashHelperProvider.get());
    }
}
