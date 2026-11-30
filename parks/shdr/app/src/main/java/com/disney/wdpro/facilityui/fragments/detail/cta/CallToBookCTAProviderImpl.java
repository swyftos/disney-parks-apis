package com.disney.wdpro.facilityui.fragments.detail.cta;

import android.content.Context;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.analytics.FacilityUIAnalyticsTracker;
import com.disney.wdpro.facilityui.fragments.detail.FinderDetailViewModel;
import com.disney.wdpro.facilityui.model.FacilityFinderItem;
import com.disney.wdpro.support.views.CallToAction;
import com.google.common.base.Strings;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class CallToBookCTAProviderImpl implements CTAProvider {
    private final AnalyticsHelper analyticsHelper;
    private final FacilityUIAnalyticsTracker analyticsTracker;
    private final Context context;

    @Inject
    public CallToBookCTAProviderImpl(Context context, FacilityUIAnalyticsTracker facilityUIAnalyticsTracker, AnalyticsHelper analyticsHelper) {
        this.context = context;
        this.analyticsTracker = facilityUIAnalyticsTracker;
        this.analyticsHelper = analyticsHelper;
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.cta.CTAProvider
    public List<CallToAction> getCTAs(FinderDetailViewModel finderDetailViewModel) {
        ArrayList arrayList = new ArrayList();
        String phoneNumber = finderDetailViewModel.getFinderItem() instanceof FacilityFinderItem ? ((FacilityFinderItem) finderDetailViewModel.getFinderItem()).getPhoneNumber() : null;
        if (!Strings.isNullOrEmpty(phoneNumber)) {
            arrayList.add(new CallToBookCTA(this.context, this.analyticsTracker, this.analyticsHelper, finderDetailViewModel, phoneNumber, R.string.make_call_disclaimer));
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.cta.CTAProvider
    public List<CallToAction> getCTAs(FinderDetailViewModel finderDetailViewModel, Boolean bool) {
        return getCTAs(finderDetailViewModel);
    }
}
