package com.disney.wdpro.opp.dine.review.di;

import com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class ReviewAndPurchaseModule_ProvideMobileOrderOrderVnEventRecorderFactory implements e<MobileOrderVnEventRecorder> {
    private final j<MobileOrderVnEventRecorderImpl> implProvider;
    private final ReviewAndPurchaseModule module;

    private ReviewAndPurchaseModule_ProvideMobileOrderOrderVnEventRecorderFactory(ReviewAndPurchaseModule reviewAndPurchaseModule, j<MobileOrderVnEventRecorderImpl> jVar) {
        this.module = reviewAndPurchaseModule;
        this.implProvider = jVar;
    }

    public static ReviewAndPurchaseModule_ProvideMobileOrderOrderVnEventRecorderFactory create(ReviewAndPurchaseModule reviewAndPurchaseModule, j<MobileOrderVnEventRecorderImpl> jVar) {
        return new ReviewAndPurchaseModule_ProvideMobileOrderOrderVnEventRecorderFactory(reviewAndPurchaseModule, jVar);
    }

    public static MobileOrderVnEventRecorder provideMobileOrderOrderVnEventRecorder(ReviewAndPurchaseModule reviewAndPurchaseModule, MobileOrderVnEventRecorderImpl mobileOrderVnEventRecorderImpl) {
        return (MobileOrderVnEventRecorder) i.e(reviewAndPurchaseModule.provideMobileOrderOrderVnEventRecorder(mobileOrderVnEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderVnEventRecorder m412get() {
        return provideMobileOrderOrderVnEventRecorder(this.module, (MobileOrderVnEventRecorderImpl) this.implProvider.get());
    }
}
