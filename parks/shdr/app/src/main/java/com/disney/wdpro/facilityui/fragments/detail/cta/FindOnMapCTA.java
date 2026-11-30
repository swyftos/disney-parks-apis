package com.disney.wdpro.facilityui.fragments.detail.cta;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.facilityui.activities.DetailMapType;
import com.disney.wdpro.facilityui.activities.FinderDetailMapActivity;
import com.disney.wdpro.facilityui.analytics.FacilityUIAnalyticsTracker;
import com.disney.wdpro.facilityui.fragments.detail.FinderDetailModel;
import com.disney.wdpro.facilityui.fragments.detail.FinderDetailViewModel;
import com.disney.wdpro.facilityui.util.FinderItemUtils;
import com.disney.wdpro.profile_ui.ui.anim.SlidingFromRightAnimation;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.views.CallToAction;
import com.squareup.otto.Bus;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FindOnMapCTA extends CallToAction {
    private final FacilityUIAnalyticsTracker actionLocationTracker;
    private final Bus bus;
    private final Context context;
    private final FinderDetailModel finderDetailModel;
    private final boolean isShowLocationPermissionPopup;

    public FindOnMapCTA(Context context, FinderDetailViewModel finderDetailViewModel, FacilityUIAnalyticsTracker facilityUIAnalyticsTracker, Bus bus) {
        this.context = context;
        this.actionLocationTracker = facilityUIAnalyticsTracker;
        this.finderDetailModel = finderDetailViewModel.getFinderDetailModel();
        this.bus = bus;
        this.isShowLocationPermissionPopup = false;
    }

    public FindOnMapCTA(Context context, FinderDetailViewModel finderDetailViewModel, FacilityUIAnalyticsTracker facilityUIAnalyticsTracker, Bus bus, Boolean bool) {
        this.context = context;
        this.actionLocationTracker = facilityUIAnalyticsTracker;
        this.finderDetailModel = finderDetailViewModel.getFinderDetailModel();
        this.bus = bus;
        this.isShowLocationPermissionPopup = bool.booleanValue();
    }

    @Override // com.disney.wdpro.support.views.CallToAction
    /* JADX INFO: renamed from: getNavigationEntry */
    public NavigationEntry getNavigation() {
        return ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(FinderDetailMapActivity.createIntent(this.context, this.finderDetailModel, FinderItemUtils.INSTANCE.isPOIType((this.finderDetailModel.getPoiFinderItem() == null ? this.finderDetailModel.getFinderItem() : this.finderDetailModel.getPoiFinderItem()).getType()) ? DetailMapType.POI : DetailMapType.DEFAULT, this.isShowLocationPermissionPopup)).withAnimations(new SlidingFromRightAnimation())).build();
    }

    @Override // com.disney.wdpro.support.views.CallToAction
    public int iconStringResource() {
        return R.string.icon_maps;
    }

    @Override // com.disney.wdpro.support.views.CallToAction
    /* JADX INFO: renamed from: textResource */
    public int getTxt() {
        return com.disney.wdpro.facilityui.R.string.finder_detail_find_on_map;
    }
}
