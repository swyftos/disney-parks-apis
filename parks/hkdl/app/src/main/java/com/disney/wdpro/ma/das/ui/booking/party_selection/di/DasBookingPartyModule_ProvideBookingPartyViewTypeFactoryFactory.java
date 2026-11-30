package com.disney.wdpro.ma.das.ui.booking.party_selection.di;

import android.content.Context;
import com.disney.wdpro.ma.das.domain.common.DasGuestDisplayedTextFormatter;
import com.disney.wdpro.ma.das.ui.booking.party_selection.accessibility.DasBookingPartyAccessibilityMessageHelper;
import com.disney.wdpro.ma.das.ui.booking.party_selection.factory.DasBookingPartyViewTypeFactory;
import com.disney.wdpro.ma.das.ui.common.config.DasFlowConfiguration;
import com.disney.wdpro.ma.das.ui.common.config.DasUIComponentConfigProvider;
import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MADisplayMessageViewTypeFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MAStickySectionTitleViewTypeFactory;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfigFactory;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasBookingPartyModule_ProvideBookingPartyViewTypeFactoryFactory implements e<DasBookingPartyViewTypeFactory> {
    private final j<DasBookingPartyAccessibilityMessageHelper> accessibilityMessageHelperProvider;
    private final j<MAContainerConfigFactory> containerConfigFactoryProvider;
    private final j<Context> contextProvider;
    private final j<DasDestination> dasDestinationProvider;
    private final j<DasFlowConfiguration> dasFlowConfigurationProvider;
    private final j<MADisplayMessageViewTypeFactory> displayMessageFactoryProvider;
    private final j<DasGuestDisplayedTextFormatter> guestNameFormatterProvider;
    private final DasBookingPartyModule module;
    private final j<MAStickySectionTitleViewTypeFactory> stickyTitleFactoryProvider;
    private final j<DasUIComponentConfigProvider> uiComponentConfigProvider;

    private DasBookingPartyModule_ProvideBookingPartyViewTypeFactoryFactory(DasBookingPartyModule dasBookingPartyModule, j<Context> jVar, j<MAStickySectionTitleViewTypeFactory> jVar2, j<MADisplayMessageViewTypeFactory> jVar3, j<MAContainerConfigFactory> jVar4, j<DasBookingPartyAccessibilityMessageHelper> jVar5, j<DasGuestDisplayedTextFormatter> jVar6, j<DasFlowConfiguration> jVar7, j<DasUIComponentConfigProvider> jVar8, j<DasDestination> jVar9) {
        this.module = dasBookingPartyModule;
        this.contextProvider = jVar;
        this.stickyTitleFactoryProvider = jVar2;
        this.displayMessageFactoryProvider = jVar3;
        this.containerConfigFactoryProvider = jVar4;
        this.accessibilityMessageHelperProvider = jVar5;
        this.guestNameFormatterProvider = jVar6;
        this.dasFlowConfigurationProvider = jVar7;
        this.uiComponentConfigProvider = jVar8;
        this.dasDestinationProvider = jVar9;
    }

    public static DasBookingPartyModule_ProvideBookingPartyViewTypeFactoryFactory create(DasBookingPartyModule dasBookingPartyModule, j<Context> jVar, j<MAStickySectionTitleViewTypeFactory> jVar2, j<MADisplayMessageViewTypeFactory> jVar3, j<MAContainerConfigFactory> jVar4, j<DasBookingPartyAccessibilityMessageHelper> jVar5, j<DasGuestDisplayedTextFormatter> jVar6, j<DasFlowConfiguration> jVar7, j<DasUIComponentConfigProvider> jVar8, j<DasDestination> jVar9) {
        return new DasBookingPartyModule_ProvideBookingPartyViewTypeFactoryFactory(dasBookingPartyModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static DasBookingPartyViewTypeFactory provideBookingPartyViewTypeFactory(DasBookingPartyModule dasBookingPartyModule, Context context, MAStickySectionTitleViewTypeFactory mAStickySectionTitleViewTypeFactory, MADisplayMessageViewTypeFactory mADisplayMessageViewTypeFactory, MAContainerConfigFactory mAContainerConfigFactory, DasBookingPartyAccessibilityMessageHelper dasBookingPartyAccessibilityMessageHelper, DasGuestDisplayedTextFormatter dasGuestDisplayedTextFormatter, DasFlowConfiguration dasFlowConfiguration, DasUIComponentConfigProvider dasUIComponentConfigProvider, DasDestination dasDestination) {
        return (DasBookingPartyViewTypeFactory) i.e(dasBookingPartyModule.provideBookingPartyViewTypeFactory(context, mAStickySectionTitleViewTypeFactory, mADisplayMessageViewTypeFactory, mAContainerConfigFactory, dasBookingPartyAccessibilityMessageHelper, dasGuestDisplayedTextFormatter, dasFlowConfiguration, dasUIComponentConfigProvider, dasDestination));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasBookingPartyViewTypeFactory m91get() {
        return provideBookingPartyViewTypeFactory(this.module, (Context) this.contextProvider.get(), (MAStickySectionTitleViewTypeFactory) this.stickyTitleFactoryProvider.get(), (MADisplayMessageViewTypeFactory) this.displayMessageFactoryProvider.get(), (MAContainerConfigFactory) this.containerConfigFactoryProvider.get(), (DasBookingPartyAccessibilityMessageHelper) this.accessibilityMessageHelperProvider.get(), (DasGuestDisplayedTextFormatter) this.guestNameFormatterProvider.get(), (DasFlowConfiguration) this.dasFlowConfigurationProvider.get(), (DasUIComponentConfigProvider) this.uiComponentConfigProvider.get(), (DasDestination) this.dasDestinationProvider.get());
    }
}
