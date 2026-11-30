package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.shdr.geo_location.GeoLocationUtil;
import com.disney.wdpro.commons.monitor.LocationMonitor;
import com.disney.wdpro.facilityui.fragments.detail.FacilitySection;
import com.disney.wdpro.facilityui.fragments.detail.FinderDetailViewModel;
import com.disney.wdpro.facilityui.fragments.detail.config.data.FacilityDetailsProvider;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PopularDetailConfig extends BaseDetailConfig {
    private FacilityUIManager facilityUIManager;
    private GeoLocationUtil geoLocationUtil;
    private LocationMonitor locationMonitor;

    @Inject
    public PopularDetailConfig(FacilityDetailsProvider facilityDetailsProvider, FacilityUIManager facilityUIManager, LocationMonitor locationMonitor, GeoLocationUtil geoLocationUtil) {
        super(facilityDetailsProvider);
        this.facilityUIManager = facilityUIManager;
        this.locationMonitor = locationMonitor;
        this.geoLocationUtil = geoLocationUtil;
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.config.DetailScreenConfig
    public List<String> getSections(FinderDetailViewModel finderDetailViewModel) {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        arrayListNewArrayList.add(FacilitySection.TITLE_SECTION);
        if (finderDetailViewModel.isShowPopularSectionImportantInfo()) {
            arrayListNewArrayList.add(FacilitySection.IMPORTANT_INFO_SECTION);
        }
        if (finderDetailViewModel.isShowFindItHereSection(this.facilityUIManager, this.locationMonitor, this.geoLocationUtil)) {
            arrayListNewArrayList.add(FacilitySection.SHOW_FIND_IT_SECTION);
        }
        if (finderDetailViewModel.isShowCouponSection()) {
            arrayListNewArrayList.add(FacilitySection.COUPON_SECTION);
        }
        if (finderDetailViewModel.isShowPopularFoodSection(this.facilityUIManager)) {
            arrayListNewArrayList.add(FacilitySection.POPULAR_FOOD_SECTION);
        }
        return arrayListNewArrayList;
    }
}
