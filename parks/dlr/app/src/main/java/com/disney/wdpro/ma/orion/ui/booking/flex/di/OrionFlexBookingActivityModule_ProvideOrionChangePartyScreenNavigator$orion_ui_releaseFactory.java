package com.disney.wdpro.ma.orion.ui.booking.flex.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.party.change.navigation.OrionChangePartyScreenNavigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexBookingActivityModule_ProvideOrionChangePartyScreenNavigator$orion_ui_releaseFactory implements e<OrionChangePartyScreenNavigator> {
    private final j<ScreenNavigationHelper> helperProvider;
    private final OrionFlexBookingActivityModule module;

    private OrionFlexBookingActivityModule_ProvideOrionChangePartyScreenNavigator$orion_ui_releaseFactory(OrionFlexBookingActivityModule orionFlexBookingActivityModule, j<ScreenNavigationHelper> jVar) {
        this.module = orionFlexBookingActivityModule;
        this.helperProvider = jVar;
    }

    public static OrionFlexBookingActivityModule_ProvideOrionChangePartyScreenNavigator$orion_ui_releaseFactory create(OrionFlexBookingActivityModule orionFlexBookingActivityModule, j<ScreenNavigationHelper> jVar) {
        return new OrionFlexBookingActivityModule_ProvideOrionChangePartyScreenNavigator$orion_ui_releaseFactory(orionFlexBookingActivityModule, jVar);
    }

    public static OrionChangePartyScreenNavigator provideOrionChangePartyScreenNavigator$orion_ui_release(OrionFlexBookingActivityModule orionFlexBookingActivityModule, ScreenNavigationHelper screenNavigationHelper) {
        return (OrionChangePartyScreenNavigator) i.e(orionFlexBookingActivityModule.provideOrionChangePartyScreenNavigator$orion_ui_release(screenNavigationHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionChangePartyScreenNavigator m38get() {
        return provideOrionChangePartyScreenNavigator$orion_ui_release(this.module, (ScreenNavigationHelper) this.helperProvider.get());
    }
}
