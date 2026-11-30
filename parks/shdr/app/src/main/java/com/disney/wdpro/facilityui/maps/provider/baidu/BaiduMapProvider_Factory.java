package com.disney.wdpro.facilityui.maps.provider.baidu;

import android.content.Context;
import com.disney.shdr.geo_location.GeoLocationUtil;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.maps.MapConfiguration;
import com.disney.wdpro.facilityui.maps.tiles.baidu.BaiduOnlineTileProvider;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import com.disney.wdpro.facilityui.viewmodels.FinderShareViewModel;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.model.LoginAccountManager;
import com.disney.wdpro.support.acp.ACPUtils;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class BaiduMapProvider_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<Context> contextProvider;
    private final Provider<FacilityStatusRule> facilityStatusRuleProvider;
    private final Provider<FinderShareViewModel> finderShareViewModelProvider;
    private final Provider<GeoLocationUtil> geoLocationUtilProvider;
    private final Provider<LoginAccountManager> loginAccountManagerProvider;
    private final Provider<MapConfiguration> mapConfigurationProvider;
    private final Provider<SchedulesAndWaitTimesWrapper> schedulesAndWaitTimesWrapperProvider;
    private final Provider<BaiduOnlineTileProvider> tileProvider;

    public BaiduMapProvider_Factory(Provider<MapConfiguration> provider, Provider<BaiduOnlineTileProvider> provider2, Provider<SchedulesAndWaitTimesWrapper> provider3, Provider<FacilityStatusRule> provider4, Provider<AnalyticsHelper> provider5, Provider<ACPUtils> provider6, Provider<LoginAccountManager> provider7, Provider<AuthenticationManager> provider8, Provider<GeoLocationUtil> provider9, Provider<FinderShareViewModel> provider10, Provider<Context> provider11) {
        this.mapConfigurationProvider = provider;
        this.tileProvider = provider2;
        this.schedulesAndWaitTimesWrapperProvider = provider3;
        this.facilityStatusRuleProvider = provider4;
        this.analyticsHelperProvider = provider5;
        this.acpUtilsProvider = provider6;
        this.loginAccountManagerProvider = provider7;
        this.authenticationManagerProvider = provider8;
        this.geoLocationUtilProvider = provider9;
        this.finderShareViewModelProvider = provider10;
        this.contextProvider = provider11;
    }

    public static BaiduMapProvider_Factory create(Provider<MapConfiguration> provider, Provider<BaiduOnlineTileProvider> provider2, Provider<SchedulesAndWaitTimesWrapper> provider3, Provider<FacilityStatusRule> provider4, Provider<AnalyticsHelper> provider5, Provider<ACPUtils> provider6, Provider<LoginAccountManager> provider7, Provider<AuthenticationManager> provider8, Provider<GeoLocationUtil> provider9, Provider<FinderShareViewModel> provider10, Provider<Context> provider11) {
        return new BaiduMapProvider_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11);
    }

    public static BaiduMapProvider newBaiduMapProvider(MapConfiguration mapConfiguration, BaiduOnlineTileProvider baiduOnlineTileProvider, SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper, FacilityStatusRule facilityStatusRule, AnalyticsHelper analyticsHelper, ACPUtils aCPUtils, LoginAccountManager loginAccountManager, AuthenticationManager authenticationManager, GeoLocationUtil geoLocationUtil, FinderShareViewModel finderShareViewModel, Context context) {
        return new BaiduMapProvider(mapConfiguration, baiduOnlineTileProvider, schedulesAndWaitTimesWrapper, facilityStatusRule, analyticsHelper, aCPUtils, loginAccountManager, authenticationManager, geoLocationUtil, finderShareViewModel, context);
    }

    public static BaiduMapProvider provideInstance(Provider<MapConfiguration> provider, Provider<BaiduOnlineTileProvider> provider2, Provider<SchedulesAndWaitTimesWrapper> provider3, Provider<FacilityStatusRule> provider4, Provider<AnalyticsHelper> provider5, Provider<ACPUtils> provider6, Provider<LoginAccountManager> provider7, Provider<AuthenticationManager> provider8, Provider<GeoLocationUtil> provider9, Provider<FinderShareViewModel> provider10, Provider<Context> provider11) {
        return new BaiduMapProvider(provider.get(), provider2.get(), provider3.get(), provider4.get(), provider5.get(), provider6.get(), provider7.get(), provider8.get(), provider9.get(), provider10.get(), provider11.get());
    }

    @Override // javax.inject.Provider
    public BaiduMapProvider get() {
        return provideInstance(this.mapConfigurationProvider, this.tileProvider, this.schedulesAndWaitTimesWrapperProvider, this.facilityStatusRuleProvider, this.analyticsHelperProvider, this.acpUtilsProvider, this.loginAccountManagerProvider, this.authenticationManagerProvider, this.geoLocationUtilProvider, this.finderShareViewModelProvider, this.contextProvider);
    }
}
