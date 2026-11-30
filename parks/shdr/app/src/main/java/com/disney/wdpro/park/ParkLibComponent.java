package com.disney.wdpro.park;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.monitor.AnalyticsTimeTracker;
import com.disney.wdpro.commons.monitor.LocationMonitor;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.dao.ScheduleDAO;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.ParkHourEntry;
import com.disney.wdpro.park.activities.AboutActivity;
import com.disney.wdpro.park.activities.AboutAndRulesActivity;
import com.disney.wdpro.park.activities.AppGeneralSettingActivity;
import com.disney.wdpro.park.activities.FinderActivity;
import com.disney.wdpro.park.activities.InteractionMiniProgramActivity;
import com.disney.wdpro.park.activities.LanguageSwitchActivity;
import com.disney.wdpro.park.activities.MyFavoriteActivity;
import com.disney.wdpro.park.activities.PrivacyAndLegalActivity;
import com.disney.wdpro.park.activities.SettingsActivity;
import com.disney.wdpro.park.activities.SplashActivity;
import com.disney.wdpro.park.finder.FinderTabFragment;
import com.disney.wdpro.park.fragments.AboutFragment;
import com.disney.wdpro.park.fragments.MyCenterFragment;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.park.fragments.ParkEarlyAdmissionFragment;
import com.disney.wdpro.park.fragments.PrivacyAndLegalViewFragment;
import com.disney.wdpro.park.fragments.SettingsFragment;
import com.disney.wdpro.park.httpclient.authentication.ParkAuthenticationService;
import com.disney.wdpro.park.tangram.CommonDynamicActivity;
import com.disney.wdpro.park.tangram.CommonDynamicFragment;
import com.disney.wdpro.park.tangram.widget.TabGroupCellWrapper;
import com.disney.wdpro.park.tangram.widget.TrisectionCellWrapper;
import com.disney.wdpro.park.tangram.widget.mycenter.MyCenterHeaderCell;
import com.disney.wdpro.park.tangram.widget.park_hour.ParkHourCellWrapper;
import com.disney.wdpro.support.AppConfiguration;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface ParkLibComponent {
    ParkActivityLifecycleCallbacks getActivityLifecycleCallbacks();

    AnalyticsHelper getAnalyticsHelper();

    AnalyticsTimeTracker getAnalyticsTimeTracker();

    AppConfiguration getAppConfig();

    FacilityDAO getFacilityDao();

    Set<FacilityType> getListViewFacilities();

    LocationMonitor getLocationMonitor();

    List<ParkHourEntry> getParkHourEntryList();

    ScheduleDAO getScheduleDAO();

    Time getTime();

    void inject(AboutActivity aboutActivity);

    void inject(AboutAndRulesActivity aboutAndRulesActivity);

    void inject(AppGeneralSettingActivity appGeneralSettingActivity);

    void inject(FinderActivity finderActivity);

    void inject(InteractionMiniProgramActivity interactionMiniProgramActivity);

    void inject(LanguageSwitchActivity languageSwitchActivity);

    void inject(MyFavoriteActivity myFavoriteActivity);

    void inject(PrivacyAndLegalActivity privacyAndLegalActivity);

    void inject(SettingsActivity settingsActivity);

    void inject(SplashActivity splashActivity);

    void inject(FinderTabFragment finderTabFragment);

    void inject(AboutFragment aboutFragment);

    void inject(MyCenterFragment myCenterFragment);

    void inject(MyFavoriteFragment myFavoriteFragment);

    void inject(ParkEarlyAdmissionFragment parkEarlyAdmissionFragment);

    void inject(PrivacyAndLegalViewFragment privacyAndLegalViewFragment);

    void inject(SettingsFragment settingsFragment);

    void inject(ParkAuthenticationService parkAuthenticationService);

    void inject(CommonDynamicActivity commonDynamicActivity);

    void inject(CommonDynamicFragment commonDynamicFragment);

    void inject(TabGroupCellWrapper tabGroupCellWrapper);

    void inject(TrisectionCellWrapper trisectionCellWrapper);

    void inject(MyCenterHeaderCell myCenterHeaderCell);

    void inject(ParkHourCellWrapper parkHourCellWrapper);
}
