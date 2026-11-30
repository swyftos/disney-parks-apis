package com.disney.wdpro.ma.orion.ui.pricing_segments.di;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import com.disney.wdpro.ma.orion.ui.pricing_segments.MAPricingSegmentsScreenConfig;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MAPricingSegmentsFragmentModule_ProvideScreenConfiguration$orion_ui_releaseFactory implements e<MAPricingSegmentsScreenConfig> {
    private final j<o> crashHelperProvider;
    private final MAPricingSegmentsFragmentModule module;
    private final j<OrionDestination> orionDestinationProvider;

    private MAPricingSegmentsFragmentModule_ProvideScreenConfiguration$orion_ui_releaseFactory(MAPricingSegmentsFragmentModule mAPricingSegmentsFragmentModule, j<OrionDestination> jVar, j<o> jVar2) {
        this.module = mAPricingSegmentsFragmentModule;
        this.orionDestinationProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static MAPricingSegmentsFragmentModule_ProvideScreenConfiguration$orion_ui_releaseFactory create(MAPricingSegmentsFragmentModule mAPricingSegmentsFragmentModule, j<OrionDestination> jVar, j<o> jVar2) {
        return new MAPricingSegmentsFragmentModule_ProvideScreenConfiguration$orion_ui_releaseFactory(mAPricingSegmentsFragmentModule, jVar, jVar2);
    }

    public static MAPricingSegmentsScreenConfig provideScreenConfiguration$orion_ui_release(MAPricingSegmentsFragmentModule mAPricingSegmentsFragmentModule, OrionDestination orionDestination, o oVar) {
        return (MAPricingSegmentsScreenConfig) i.e(mAPricingSegmentsFragmentModule.provideScreenConfiguration$orion_ui_release(orionDestination, oVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAPricingSegmentsScreenConfig m733get() {
        return provideScreenConfiguration$orion_ui_release(this.module, (OrionDestination) this.orionDestinationProvider.get(), (o) this.crashHelperProvider.get());
    }
}
