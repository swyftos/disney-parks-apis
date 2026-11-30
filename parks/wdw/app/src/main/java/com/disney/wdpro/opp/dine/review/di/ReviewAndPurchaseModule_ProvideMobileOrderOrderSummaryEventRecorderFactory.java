package com.disney.wdpro.opp.dine.review.di;

import com.disney.wdpro.opp.dine.monitoring.order_summary.MobileOrderOrderSummaryEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.order_summary.MobileOrderOrderSummaryEventRecorderImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class ReviewAndPurchaseModule_ProvideMobileOrderOrderSummaryEventRecorderFactory implements e<MobileOrderOrderSummaryEventRecorder> {
    private final j<MobileOrderOrderSummaryEventRecorderImpl> implProvider;
    private final ReviewAndPurchaseModule module;

    private ReviewAndPurchaseModule_ProvideMobileOrderOrderSummaryEventRecorderFactory(ReviewAndPurchaseModule reviewAndPurchaseModule, j<MobileOrderOrderSummaryEventRecorderImpl> jVar) {
        this.module = reviewAndPurchaseModule;
        this.implProvider = jVar;
    }

    public static ReviewAndPurchaseModule_ProvideMobileOrderOrderSummaryEventRecorderFactory create(ReviewAndPurchaseModule reviewAndPurchaseModule, j<MobileOrderOrderSummaryEventRecorderImpl> jVar) {
        return new ReviewAndPurchaseModule_ProvideMobileOrderOrderSummaryEventRecorderFactory(reviewAndPurchaseModule, jVar);
    }

    public static MobileOrderOrderSummaryEventRecorder provideMobileOrderOrderSummaryEventRecorder(ReviewAndPurchaseModule reviewAndPurchaseModule, MobileOrderOrderSummaryEventRecorderImpl mobileOrderOrderSummaryEventRecorderImpl) {
        return (MobileOrderOrderSummaryEventRecorder) i.e(reviewAndPurchaseModule.provideMobileOrderOrderSummaryEventRecorder(mobileOrderOrderSummaryEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderOrderSummaryEventRecorder m411get() {
        return provideMobileOrderOrderSummaryEventRecorder(this.module, (MobileOrderOrderSummaryEventRecorderImpl) this.implProvider.get());
    }
}
