package com.disney.wdpro.facilityui.fragments.detail.cta;

import android.content.Context;
import com.disney.wdpro.aligator.DialogFragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.analytics.FacilityUIAnalyticsTracker;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.analytics.FinderItemTrackable;
import com.disney.wdpro.facilityui.fragments.detail.FinderDetailViewModel;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.FacilityAnalyticsHelperUtilsKt;
import com.disney.wdpro.support.dialog.CallDialogFragment;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.views.CallToAction;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class CallToBookCTA extends CallToAction {
    private AnalyticsHelper analyticsHelper;
    private final int callToBookDisclaimerMessageResourceId;
    private final String callToBookPhoneNumber;
    private final Context context;
    private final FacilityUIAnalyticsTracker facilityUIAnalyticsTracker;
    private final FinderDetailViewModel finderDetailViewModel;
    private final int textResourceId;

    public CallToBookCTA(Context context, FacilityUIAnalyticsTracker facilityUIAnalyticsTracker, AnalyticsHelper analyticsHelper, FinderDetailViewModel finderDetailViewModel, String str, int i) {
        this.context = context;
        this.facilityUIAnalyticsTracker = facilityUIAnalyticsTracker;
        this.callToBookPhoneNumber = str;
        this.callToBookDisclaimerMessageResourceId = i;
        this.finderDetailViewModel = finderDetailViewModel;
        this.textResourceId = R.string.finder_detail_call_to_book;
        this.analyticsHelper = analyticsHelper;
    }

    public CallToBookCTA(Context context, FacilityUIAnalyticsTracker facilityUIAnalyticsTracker, FinderDetailViewModel finderDetailViewModel, String str, int i) {
        this.context = context;
        this.facilityUIAnalyticsTracker = facilityUIAnalyticsTracker;
        this.callToBookPhoneNumber = str;
        this.callToBookDisclaimerMessageResourceId = i;
        this.finderDetailViewModel = finderDetailViewModel;
        this.textResourceId = R.string.finder_detail_call_to_book;
    }

    public CallToBookCTA(Context context, FacilityUIAnalyticsTracker facilityUIAnalyticsTracker, FinderDetailViewModel finderDetailViewModel, String str, int i, int i2) {
        this.context = context;
        this.facilityUIAnalyticsTracker = facilityUIAnalyticsTracker;
        this.callToBookPhoneNumber = str;
        this.callToBookDisclaimerMessageResourceId = i;
        this.finderDetailViewModel = finderDetailViewModel;
        this.textResourceId = i2;
    }

    private static NavigationEntry getCallNavigationEntry(String str, Context context, int i, AnalyticsHelper analyticsHelper, FinderItem finderItem) {
        String str2;
        String string;
        if (!context.getPackageManager().hasSystemFeature("android.hardware.telephony")) {
            return new DialogFragmentNavigationEntry.Builder(MulanBanner.from(context.getString(com.disney.wdpro.commons.R.string.common_not_supported), "NO_TELEPHONY").cancelable().build()).withTag("NO_TELEPHONY").build();
        }
        if (i > 0) {
            string = context.getString(i);
            str2 = str;
        } else {
            str2 = null;
            string = str;
        }
        return finderItem != null ? new DialogFragmentNavigationEntry.Builder(new CallDialogFragment.Builder().withMessage(string).withPhoneNumber(str).withTitle(str2).withEntityType(analyticsHelper).withFacilityId(FacilityAnalyticsHelperUtilsKt.splitFacilityId(finderItem.getId())).withScreenType(FinderAnalyticsConstants.INSTANCE.buildFinderDetailScreenType(finderItem.getFacilityType().name())).withEntityType(finderItem.getType().getType()).build()).build() : new DialogFragmentNavigationEntry.Builder(new CallDialogFragment.Builder().withMessage(string).withPhoneNumber(str).withTitle(str2).build()).build();
    }

    @Override // com.disney.wdpro.support.views.CallToAction
    /* JADX INFO: renamed from: getNavigationEntry */
    public NavigationEntry getNavigation() {
        this.facilityUIAnalyticsTracker.trackAction(this.finderDetailViewModel.getFinderItem().getType() == Facility.FacilityDataType.DINING ? "BookATable" : "CallToBook", new FinderItemTrackable(this.finderDetailViewModel.getFinderItem()));
        return getCallNavigationEntry(this.callToBookPhoneNumber, this.context, this.callToBookDisclaimerMessageResourceId, this.analyticsHelper, this.finderDetailViewModel.getFinderItem());
    }

    @Override // com.disney.wdpro.support.views.CallToAction
    public int iconStringResource() {
        return com.disney.wdpro.support.R.string.icon_call;
    }

    @Override // com.disney.wdpro.support.views.CallToAction
    /* JADX INFO: renamed from: textResource */
    public int getTxt() {
        return this.textResourceId;
    }
}
