package com.disney.wdpro.ma.orion.ui.booking.flex.di;

import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboardingImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexBookingActivityModule_ProvideOrionGenieOnboardingFactory implements e<OrionGenieOnboarding> {
    private final j<OrionGenieOnboardingImpl> genieOnboardingImplProvider;
    private final OrionFlexBookingActivityModule module;

    private OrionFlexBookingActivityModule_ProvideOrionGenieOnboardingFactory(OrionFlexBookingActivityModule orionFlexBookingActivityModule, j<OrionGenieOnboardingImpl> jVar) {
        this.module = orionFlexBookingActivityModule;
        this.genieOnboardingImplProvider = jVar;
    }

    public static OrionFlexBookingActivityModule_ProvideOrionGenieOnboardingFactory create(OrionFlexBookingActivityModule orionFlexBookingActivityModule, j<OrionGenieOnboardingImpl> jVar) {
        return new OrionFlexBookingActivityModule_ProvideOrionGenieOnboardingFactory(orionFlexBookingActivityModule, jVar);
    }

    public static OrionGenieOnboarding provideOrionGenieOnboarding(OrionFlexBookingActivityModule orionFlexBookingActivityModule, OrionGenieOnboardingImpl orionGenieOnboardingImpl) {
        return (OrionGenieOnboarding) i.e(orionFlexBookingActivityModule.provideOrionGenieOnboarding(orionGenieOnboardingImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGenieOnboarding m39get() {
        return provideOrionGenieOnboarding(this.module, (OrionGenieOnboardingImpl) this.genieOnboardingImplProvider.get());
    }
}
