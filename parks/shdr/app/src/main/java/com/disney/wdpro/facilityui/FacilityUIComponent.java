package com.disney.wdpro.facilityui;

import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.monitor.ReachabilityMonitor;
import com.disney.wdpro.facilityui.activities.FinderDetailMapActivity;
import com.disney.wdpro.facilityui.activities.FinderNavigationActivity;
import com.disney.wdpro.facilityui.activities.MenuListActivity;
import com.disney.wdpro.facilityui.fragments.BaymaxFilterFragment;
import com.disney.wdpro.facilityui.fragments.BaymaxFinderListFragment;
import com.disney.wdpro.facilityui.fragments.BaymaxMapFragment;
import com.disney.wdpro.facilityui.fragments.BlockoutCalendarFragment;
import com.disney.wdpro.facilityui.fragments.DetailMapFragment;
import com.disney.wdpro.facilityui.fragments.FacilityConfig;
import com.disney.wdpro.facilityui.fragments.FinderFragment;
import com.disney.wdpro.facilityui.fragments.FinderReminderFragment;
import com.disney.wdpro.facilityui.fragments.ParkHoursFragment;
import com.disney.wdpro.facilityui.fragments.ParkInfoTodayFragment;
import com.disney.wdpro.facilityui.fragments.detail.FinderDetailAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment;
import com.disney.wdpro.facilityui.fragments.finders.FinderFilterFragment;
import com.disney.wdpro.facilityui.fragments.finders.FinderListFragment;
import com.disney.wdpro.facilityui.fragments.hotPage.HotPageFragment;
import com.disney.wdpro.facilityui.fragments.hotPage.HotPageListFragment;
import com.disney.wdpro.facilityui.fragments.navigation.NavigationMapFragment;
import com.disney.wdpro.facilityui.fragments.navigation.NavigationSelectDialogFragment;
import com.disney.wdpro.facilityui.fragments.navigation.NavigationSelectFragment;
import com.disney.wdpro.facilityui.fragments.navigation.NavigationSelectListFragment;
import com.disney.wdpro.facilityui.manager.FacilityTypeContainer;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.maps.DisneyMapFragment;
import com.disney.wdpro.facilityui.maps.FinderInfoWindowDialogFragment;
import com.disney.wdpro.facilityui.maps.MapBottomDetailDialogFragment;
import com.disney.wdpro.facilityui.maps.MapConfiguration;
import com.disney.wdpro.facilityui.maps.provider.BaseMapProvider;
import com.disney.wdpro.facilityui.util.WaitTimeReversalSort;
import com.disney.wdpro.facilityui.util.WaitTimeSort;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.views.CTASection;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface FacilityUIComponent {
    ACPUtils getACPUtils();

    BaseMapProvider getDisneyMapProvider();

    FacilityConfig getFacilityConfig();

    FacilityTypeContainer getFacilityTypeContainer();

    FacilityUIManager getFacilityUIManager();

    MapConfiguration getMapConfiguration();

    ReachabilityMonitor getReachabilityMonitor();

    Time getTime();

    void inject(FinderDetailMapActivity finderDetailMapActivity);

    void inject(FinderNavigationActivity finderNavigationActivity);

    void inject(MenuListActivity menuListActivity);

    void inject(BaymaxFilterFragment baymaxFilterFragment);

    void inject(BaymaxFinderListFragment baymaxFinderListFragment);

    void inject(BaymaxMapFragment baymaxMapFragment);

    void inject(BlockoutCalendarFragment blockoutCalendarFragment);

    void inject(DetailMapFragment detailMapFragment);

    void inject(FinderFragment finderFragment);

    void inject(FinderReminderFragment finderReminderFragment);

    void inject(ParkHoursFragment parkHoursFragment);

    void inject(ParkInfoTodayFragment parkInfoTodayFragment);

    void inject(FinderDetailAdapter finderDetailAdapter);

    void inject(FinderDetailFragment finderDetailFragment);

    void inject(FinderFilterFragment finderFilterFragment);

    void inject(FinderListFragment finderListFragment);

    void inject(HotPageFragment hotPageFragment);

    void inject(HotPageListFragment hotPageListFragment);

    void inject(NavigationMapFragment navigationMapFragment);

    void inject(NavigationSelectDialogFragment navigationSelectDialogFragment);

    void inject(NavigationSelectFragment navigationSelectFragment);

    void inject(NavigationSelectListFragment navigationSelectListFragment);

    void inject(DisneyMapFragment disneyMapFragment);

    void inject(FinderInfoWindowDialogFragment finderInfoWindowDialogFragment);

    void inject(MapBottomDetailDialogFragment mapBottomDetailDialogFragment);

    void inject(WaitTimeReversalSort waitTimeReversalSort);

    void inject(WaitTimeSort waitTimeSort);

    void inject(CTASection cTASection);
}
