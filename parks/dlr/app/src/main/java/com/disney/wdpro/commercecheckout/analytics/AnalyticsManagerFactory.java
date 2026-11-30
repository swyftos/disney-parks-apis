package com.disney.wdpro.commercecheckout.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.commercecheckout.analytics.managers.FastPassReviewAndPurchaseAnalyticsManager;
import com.disney.wdpro.commercecheckout.analytics.managers.PhotoPassAnalyticsManagerImpl;
import com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsHelper;
import com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager;
import com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManagerImpl;
import com.disney.wdpro.commercecheckout.ui.fragments.AnalyticsConfiguration;
import com.disney.wdpro.commons.monitor.l;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class AnalyticsManagerFactory {
    @Inject
    public AnalyticsManagerFactory() {
    }

    public ReviewAndPurchaseAnalyticsManager getManagerAnalyticsManager(k kVar, AnalyticsConfiguration analyticsConfiguration, String str, CheckoutBody checkoutBody, o oVar, l lVar) {
        String linkCategory = analyticsConfiguration.getLinkCategory();
        linkCategory.getClass();
        switch (linkCategory) {
            case "PhotoPassARplus":
            case "PhotoPass":
                return new PhotoPassAnalyticsManagerImpl(kVar, analyticsConfiguration, str, new ReviewAndPurchaseAnalyticsHelper(kVar, analyticsConfiguration, checkoutBody, oVar, analyticsConfiguration), oVar, lVar);
            case "FastPassMod":
            case "FastPass+":
                return new FastPassReviewAndPurchaseAnalyticsManager(kVar, analyticsConfiguration, str, checkoutBody, oVar, new ReviewAndPurchaseAnalyticsHelper(kVar, analyticsConfiguration, checkoutBody, oVar, analyticsConfiguration), lVar);
            default:
                return new ReviewAndPurchaseAnalyticsManagerImpl(kVar, analyticsConfiguration, str, new ReviewAndPurchaseAnalyticsHelper(kVar, analyticsConfiguration, checkoutBody, oVar, analyticsConfiguration), oVar, lVar);
        }
    }
}
