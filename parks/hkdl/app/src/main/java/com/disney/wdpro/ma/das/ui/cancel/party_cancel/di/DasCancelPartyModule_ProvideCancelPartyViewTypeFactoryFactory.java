package com.disney.wdpro.ma.das.ui.cancel.party_cancel.di;

import android.content.Context;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.accessibility.DasCancelPartyAccessibilityMessageHelper;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.factory.DasCancelPartyViewTypeFactory;
import com.disney.wdpro.ma.das.ui.common.config.DasFlowConfiguration;
import com.disney.wdpro.ma.das.ui.common.config.DasUIComponentConfigProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MADisplayMessageViewTypeFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MAStickySectionTitleViewTypeFactory;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfigFactory;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasCancelPartyModule_ProvideCancelPartyViewTypeFactoryFactory implements e<DasCancelPartyViewTypeFactory> {
    private final j<DasCancelPartyAccessibilityMessageHelper> accessibilityMessageHelperProvider;
    private final j<MAContainerConfigFactory> containerConfigFactoryProvider;
    private final j<Context> contextProvider;
    private final j<DasFlowConfiguration> dasFlowConfigurationProvider;
    private final j<MADisplayMessageViewTypeFactory> displayMessageFactoryProvider;
    private final DasCancelPartyModule module;
    private final j<MAStickySectionTitleViewTypeFactory> stickyTitleFactoryProvider;
    private final j<DasUIComponentConfigProvider> uiComponentConfigProvider;

    private DasCancelPartyModule_ProvideCancelPartyViewTypeFactoryFactory(DasCancelPartyModule dasCancelPartyModule, j<Context> jVar, j<DasFlowConfiguration> jVar2, j<MAStickySectionTitleViewTypeFactory> jVar3, j<MADisplayMessageViewTypeFactory> jVar4, j<MAContainerConfigFactory> jVar5, j<DasCancelPartyAccessibilityMessageHelper> jVar6, j<DasUIComponentConfigProvider> jVar7) {
        this.module = dasCancelPartyModule;
        this.contextProvider = jVar;
        this.dasFlowConfigurationProvider = jVar2;
        this.stickyTitleFactoryProvider = jVar3;
        this.displayMessageFactoryProvider = jVar4;
        this.containerConfigFactoryProvider = jVar5;
        this.accessibilityMessageHelperProvider = jVar6;
        this.uiComponentConfigProvider = jVar7;
    }

    public static DasCancelPartyModule_ProvideCancelPartyViewTypeFactoryFactory create(DasCancelPartyModule dasCancelPartyModule, j<Context> jVar, j<DasFlowConfiguration> jVar2, j<MAStickySectionTitleViewTypeFactory> jVar3, j<MADisplayMessageViewTypeFactory> jVar4, j<MAContainerConfigFactory> jVar5, j<DasCancelPartyAccessibilityMessageHelper> jVar6, j<DasUIComponentConfigProvider> jVar7) {
        return new DasCancelPartyModule_ProvideCancelPartyViewTypeFactoryFactory(dasCancelPartyModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static DasCancelPartyViewTypeFactory provideCancelPartyViewTypeFactory(DasCancelPartyModule dasCancelPartyModule, Context context, DasFlowConfiguration dasFlowConfiguration, MAStickySectionTitleViewTypeFactory mAStickySectionTitleViewTypeFactory, MADisplayMessageViewTypeFactory mADisplayMessageViewTypeFactory, MAContainerConfigFactory mAContainerConfigFactory, DasCancelPartyAccessibilityMessageHelper dasCancelPartyAccessibilityMessageHelper, DasUIComponentConfigProvider dasUIComponentConfigProvider) {
        return (DasCancelPartyViewTypeFactory) i.e(dasCancelPartyModule.provideCancelPartyViewTypeFactory(context, dasFlowConfiguration, mAStickySectionTitleViewTypeFactory, mADisplayMessageViewTypeFactory, mAContainerConfigFactory, dasCancelPartyAccessibilityMessageHelper, dasUIComponentConfigProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasCancelPartyViewTypeFactory m142get() {
        return provideCancelPartyViewTypeFactory(this.module, (Context) this.contextProvider.get(), (DasFlowConfiguration) this.dasFlowConfigurationProvider.get(), (MAStickySectionTitleViewTypeFactory) this.stickyTitleFactoryProvider.get(), (MADisplayMessageViewTypeFactory) this.displayMessageFactoryProvider.get(), (MAContainerConfigFactory) this.containerConfigFactoryProvider.get(), (DasCancelPartyAccessibilityMessageHelper) this.accessibilityMessageHelperProvider.get(), (DasUIComponentConfigProvider) this.uiComponentConfigProvider.get());
    }
}
