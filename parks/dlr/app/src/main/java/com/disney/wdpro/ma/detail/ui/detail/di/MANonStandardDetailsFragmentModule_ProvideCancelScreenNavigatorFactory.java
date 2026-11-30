package com.disney.wdpro.ma.detail.ui.detail.di;

import com.disney.wdpro.ma.detail.ui.detail.nonstandard.navigation.MAEntitlementCancelScreenNavigator;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.navigation.MAEntitlementCancelScreenNavigatorImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MANonStandardDetailsFragmentModule_ProvideCancelScreenNavigatorFactory implements e<MAEntitlementCancelScreenNavigator> {
    private final j<MAEntitlementCancelScreenNavigatorImpl> implProvider;
    private final MANonStandardDetailsFragmentModule module;

    private MANonStandardDetailsFragmentModule_ProvideCancelScreenNavigatorFactory(MANonStandardDetailsFragmentModule mANonStandardDetailsFragmentModule, j<MAEntitlementCancelScreenNavigatorImpl> jVar) {
        this.module = mANonStandardDetailsFragmentModule;
        this.implProvider = jVar;
    }

    public static MANonStandardDetailsFragmentModule_ProvideCancelScreenNavigatorFactory create(MANonStandardDetailsFragmentModule mANonStandardDetailsFragmentModule, j<MAEntitlementCancelScreenNavigatorImpl> jVar) {
        return new MANonStandardDetailsFragmentModule_ProvideCancelScreenNavigatorFactory(mANonStandardDetailsFragmentModule, jVar);
    }

    public static MAEntitlementCancelScreenNavigator provideCancelScreenNavigator(MANonStandardDetailsFragmentModule mANonStandardDetailsFragmentModule, MAEntitlementCancelScreenNavigatorImpl mAEntitlementCancelScreenNavigatorImpl) {
        return (MAEntitlementCancelScreenNavigator) i.e(mANonStandardDetailsFragmentModule.provideCancelScreenNavigator(mAEntitlementCancelScreenNavigatorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAEntitlementCancelScreenNavigator m87get() {
        return provideCancelScreenNavigator(this.module, (MAEntitlementCancelScreenNavigatorImpl) this.implProvider.get());
    }
}
