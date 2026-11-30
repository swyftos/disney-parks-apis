package com.disney.wdpro.ma.das.ui.booking.party_selection.factory;

import android.content.Context;
import com.disney.wdpro.ma.das.domain.common.DasGuestDisplayedTextFormatter;
import com.disney.wdpro.ma.das.ui.booking.party_selection.accessibility.DasBookingPartyAccessibilityMessageHelper;
import com.disney.wdpro.ma.das.ui.booking.party_selection.config.DasBookingPartyScreenConfig;
import com.disney.wdpro.ma.das.ui.common.config.DasUIComponentConfigProvider;
import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MADisplayMessageViewTypeFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MAStickySectionTitleViewTypeFactory;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfigFactory;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasBookingPartyViewTypeFactory_Factory implements e<DasBookingPartyViewTypeFactory> {
    private final j<DasBookingPartyAccessibilityMessageHelper> accessibilityMessageHelperProvider;
    private final j<MAContainerConfigFactory> containerConfigFactoryProvider;
    private final j<Context> contextProvider;
    private final j<DasDestination> dasDestinationProvider;
    private final j<MADisplayMessageViewTypeFactory> displayMessageFactoryProvider;
    private final j<DasGuestDisplayedTextFormatter> guestNameFormatterProvider;
    private final j<DasBookingPartyScreenConfig> screenConfigProvider;
    private final j<MAStickySectionTitleViewTypeFactory> stickyTitleFactoryProvider;
    private final j<DasUIComponentConfigProvider> uiComponentConfigProvider;

    private DasBookingPartyViewTypeFactory_Factory(j<Context> jVar, j<MAStickySectionTitleViewTypeFactory> jVar2, j<MADisplayMessageViewTypeFactory> jVar3, j<MAContainerConfigFactory> jVar4, j<DasBookingPartyScreenConfig> jVar5, j<DasBookingPartyAccessibilityMessageHelper> jVar6, j<DasGuestDisplayedTextFormatter> jVar7, j<DasUIComponentConfigProvider> jVar8, j<DasDestination> jVar9) {
        this.contextProvider = jVar;
        this.stickyTitleFactoryProvider = jVar2;
        this.displayMessageFactoryProvider = jVar3;
        this.containerConfigFactoryProvider = jVar4;
        this.screenConfigProvider = jVar5;
        this.accessibilityMessageHelperProvider = jVar6;
        this.guestNameFormatterProvider = jVar7;
        this.uiComponentConfigProvider = jVar8;
        this.dasDestinationProvider = jVar9;
    }

    public static DasBookingPartyViewTypeFactory_Factory create(j<Context> jVar, j<MAStickySectionTitleViewTypeFactory> jVar2, j<MADisplayMessageViewTypeFactory> jVar3, j<MAContainerConfigFactory> jVar4, j<DasBookingPartyScreenConfig> jVar5, j<DasBookingPartyAccessibilityMessageHelper> jVar6, j<DasGuestDisplayedTextFormatter> jVar7, j<DasUIComponentConfigProvider> jVar8, j<DasDestination> jVar9) {
        return new DasBookingPartyViewTypeFactory_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static DasBookingPartyViewTypeFactory newInstance(Context context, MAStickySectionTitleViewTypeFactory mAStickySectionTitleViewTypeFactory, MADisplayMessageViewTypeFactory mADisplayMessageViewTypeFactory, MAContainerConfigFactory mAContainerConfigFactory, DasBookingPartyScreenConfig dasBookingPartyScreenConfig, DasBookingPartyAccessibilityMessageHelper dasBookingPartyAccessibilityMessageHelper, DasGuestDisplayedTextFormatter dasGuestDisplayedTextFormatter, DasUIComponentConfigProvider dasUIComponentConfigProvider, DasDestination dasDestination) {
        return new DasBookingPartyViewTypeFactory(context, mAStickySectionTitleViewTypeFactory, mADisplayMessageViewTypeFactory, mAContainerConfigFactory, dasBookingPartyScreenConfig, dasBookingPartyAccessibilityMessageHelper, dasGuestDisplayedTextFormatter, dasUIComponentConfigProvider, dasDestination);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasBookingPartyViewTypeFactory m101get() {
        return newInstance((Context) this.contextProvider.get(), (MAStickySectionTitleViewTypeFactory) this.stickyTitleFactoryProvider.get(), (MADisplayMessageViewTypeFactory) this.displayMessageFactoryProvider.get(), (MAContainerConfigFactory) this.containerConfigFactoryProvider.get(), (DasBookingPartyScreenConfig) this.screenConfigProvider.get(), (DasBookingPartyAccessibilityMessageHelper) this.accessibilityMessageHelperProvider.get(), (DasGuestDisplayedTextFormatter) this.guestNameFormatterProvider.get(), (DasUIComponentConfigProvider) this.uiComponentConfigProvider.get(), (DasDestination) this.dasDestinationProvider.get());
    }
}
