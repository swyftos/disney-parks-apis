package com.disney.wdpro.ma.orion.ui.pricing_segments.adapter;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MADisplayMessageViewTypeFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MAPricingSegmentsViewTypesFactory_Factory implements e<MAPricingSegmentsViewTypesFactory> {
    private final j<o> crashHelperProvider;
    private final j<MADisplayMessageViewTypeFactory> displayMessageViewTypeFactoryProvider;

    private MAPricingSegmentsViewTypesFactory_Factory(j<MADisplayMessageViewTypeFactory> jVar, j<o> jVar2) {
        this.displayMessageViewTypeFactoryProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static MAPricingSegmentsViewTypesFactory_Factory create(j<MADisplayMessageViewTypeFactory> jVar, j<o> jVar2) {
        return new MAPricingSegmentsViewTypesFactory_Factory(jVar, jVar2);
    }

    public static MAPricingSegmentsViewTypesFactory newInstance(MADisplayMessageViewTypeFactory mADisplayMessageViewTypeFactory, o oVar) {
        return new MAPricingSegmentsViewTypesFactory(mADisplayMessageViewTypeFactory, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAPricingSegmentsViewTypesFactory m724get() {
        return newInstance((MADisplayMessageViewTypeFactory) this.displayMessageViewTypeFactoryProvider.get(), (o) this.crashHelperProvider.get());
    }
}
