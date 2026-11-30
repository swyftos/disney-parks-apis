package com.disney.wdpro.opp.dine.review.di;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.review.ReviewAndPurchaseFragment;
import com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public interface ReviewAndPurchaseSubComponent {
    k getAnalyticsHelper();

    MobileOrderLiveConfigurations getMobileOrderLiveConfigurations();

    ReviewAndPurchasePresenter getReviewAndPurchasePresenter();

    void inject(ReviewAndPurchaseFragment reviewAndPurchaseFragment);
}
