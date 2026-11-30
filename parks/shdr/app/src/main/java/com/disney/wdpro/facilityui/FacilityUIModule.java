package com.disney.wdpro.facilityui;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.di.CommonsModule;
import com.disney.wdpro.commons.viewmodels.ViewModelKey;
import com.disney.wdpro.database.DisneyAndroidSqliteOpenHelper;
import com.disney.wdpro.database.DisneySqliteOpenHelper;
import com.disney.wdpro.database.DisneySqliteOpenHelperWrapper;
import com.disney.wdpro.facility.business.AssembleFacilityApiClientImpl;
import com.disney.wdpro.facility.business.MenuApiClient;
import com.disney.wdpro.facility.business.MenuApiClientImpl;
import com.disney.wdpro.facility.business.ParkCalendarApiClient;
import com.disney.wdpro.facility.business.ParkCalendarApiClientImpl;
import com.disney.wdpro.facility.business.ScheduleApiClient;
import com.disney.wdpro.facility.business.ScheduleApiStreamClientImpl;
import com.disney.wdpro.facility.business.ScheduleParserHandlerImpl;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.i18n.DisneyLocale;
import com.disney.wdpro.facilityui.activities.dcs.manager.DCSServiceManager;
import com.disney.wdpro.facilityui.activities.dcs.manager.DCSServiceManagerImpl;
import com.disney.wdpro.facilityui.business.CastCloseStrategy;
import com.disney.wdpro.facilityui.business.ClosedStatusStrategy;
import com.disney.wdpro.facilityui.business.ComingSoonStatusStrategy;
import com.disney.wdpro.facilityui.business.ConventionStatusStrategy;
import com.disney.wdpro.facilityui.business.DefaultFacetStrategy;
import com.disney.wdpro.facilityui.business.DownStatusStrategy;
import com.disney.wdpro.facilityui.business.EventCloseStrategy;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.business.FacilityStatusStrategy;
import com.disney.wdpro.facilityui.business.OperatingStatusStrategy;
import com.disney.wdpro.facilityui.business.OtherCloseStrategy;
import com.disney.wdpro.facilityui.business.RefurbishmentStrategy;
import com.disney.wdpro.facilityui.business.RenewStatusStrategy;
import com.disney.wdpro.facilityui.business.ScheduleCloseStrategy;
import com.disney.wdpro.facilityui.business.SeasonCloseStrategy;
import com.disney.wdpro.facilityui.business.TemporarilyCloseStrategy;
import com.disney.wdpro.facilityui.business.TimesGuideStatusStrategy;
import com.disney.wdpro.facilityui.business.WeatherCloseStrategy;
import com.disney.wdpro.facilityui.fragments.detail.config.DefaultFinderDetailConfiguration;
import com.disney.wdpro.facilityui.fragments.detail.config.FinderDetailConfiguration;
import com.disney.wdpro.facilityui.fragments.detail.config.data.FacilityDetailsProvider;
import com.disney.wdpro.facilityui.manager.AnnualPassBlockoutManager;
import com.disney.wdpro.facilityui.manager.AnnualPassBlockoutManagerImpl;
import com.disney.wdpro.facilityui.manager.AssembleUpsellManager;
import com.disney.wdpro.facilityui.manager.AssembleUpsellManagerImpl;
import com.disney.wdpro.facilityui.manager.FinderReminderCallManager;
import com.disney.wdpro.facilityui.manager.FinderReminderCallManagerImpl;
import com.disney.wdpro.facilityui.manager.MyPlanManager;
import com.disney.wdpro.facilityui.manager.MyPlanManagerImpl;
import com.disney.wdpro.facilityui.manager.ParkHoursManager;
import com.disney.wdpro.facilityui.manager.ParkHoursManagerImpl;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import com.disney.wdpro.facilityui.sync.SyncFacilityViewModel;
import com.disney.wdpro.facilityui.viewmodels.FinderDetailMapViewModel;
import com.disney.wdpro.facilityui.viewmodels.FinderShareViewModel;
import com.disney.wdpro.facilityui.viewmodels.FinderViewModel;
import com.disney.wdpro.facilityui.viewmodels.NavigationViewModel;
import com.disney.wdpro.facilityui.viewmodels.ParadeRouteViewModel;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.support.AppConfiguration;
import com.disney.wdpro.support.acp.ACPUtils;
import com.google.common.collect.Lists;
import java.util.List;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilityUIModule {
    @Singleton
    protected AnnualPassBlockoutManager provideAnnualPassBlockoutManager(ProxyFactory proxyFactory, AnnualPassBlockoutManagerImpl annualPassBlockoutManagerImpl) {
        return (AnnualPassBlockoutManager) proxyFactory.createProxy(annualPassBlockoutManagerImpl);
    }

    @Singleton
    protected AssembleUpsellManager provideAssembleUpsellClient(ProxyFactory proxyFactory, AssembleUpsellManagerImpl assembleUpsellManagerImpl) {
        return (AssembleUpsellManager) proxyFactory.createProxy(assembleUpsellManagerImpl);
    }

    @Singleton
    protected DCSServiceManager provideDCSServiceManager(ProxyFactory proxyFactory, DCSServiceManagerImpl dCSServiceManagerImpl) {
        return (DCSServiceManager) proxyFactory.createProxy(dCSServiceManagerImpl);
    }

    @Singleton
    protected FacilityDAO provideFacilityDAO(DisneySqliteOpenHelper disneySqliteOpenHelper, Time time) {
        return new FacilityDAO(disneySqliteOpenHelper, time);
    }

    @Singleton
    protected FacilityDetailsProvider provideFacilityDetailsProvider(FacilityDetailsProvider.DefaultFacilityDetailsProvider defaultFacilityDetailsProvider) {
        return defaultFacilityDetailsProvider;
    }

    @ViewModelKey(FinderDetailMapViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public ViewModel provideFinderDetailMapViewModel(FinderDetailMapViewModel finderDetailMapViewModel) {
        return finderDetailMapViewModel;
    }

    @Singleton
    FinderShareViewModel provideFinderDetailShareViewModel(Context context) {
        return new FinderShareViewModel((Application) context.getApplicationContext());
    }

    @Singleton
    protected FinderReminderCallManager provideFinderReminderCallManager(ProxyFactory proxyFactory, FinderReminderCallManagerImpl finderReminderCallManagerImpl) {
        return (FinderReminderCallManager) proxyFactory.createProxy(finderReminderCallManagerImpl);
    }

    @ViewModelKey(FinderViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public ViewModel provideFinderViewModel(FinderViewModel finderViewModel) {
        return finderViewModel;
    }

    @Singleton
    protected MenuApiClient provideMenuApiClient(ProxyFactory proxyFactory, MenuApiClientImpl menuApiClientImpl) {
        return (MenuApiClient) proxyFactory.createProxy(menuApiClientImpl);
    }

    @Singleton
    MyPlanManager provideMyPlanManager(ProxyFactory proxyFactory, MyPlanManagerImpl myPlanManagerImpl) {
        return (MyPlanManager) proxyFactory.createProxy(myPlanManagerImpl);
    }

    @ViewModelKey(NavigationViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public ViewModel provideNavigationViewModel(NavigationViewModel navigationViewModel) {
        return navigationViewModel;
    }

    @ViewModelKey(ParadeRouteViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public ViewModel provideParadeRouteViewModel(ParadeRouteViewModel paradeRouteViewModel) {
        return paradeRouteViewModel;
    }

    @Singleton
    protected ParkCalendarApiClient provideParkCalendarApiClient(ProxyFactory proxyFactory, ParkCalendarApiClientImpl parkCalendarApiClientImpl) {
        return (ParkCalendarApiClient) proxyFactory.createProxy(parkCalendarApiClientImpl);
    }

    @Singleton
    protected ParkHoursManager provideParkHoursManager(ProxyFactory proxyFactory, ParkHoursManagerImpl parkHoursManagerImpl) {
        return (ParkHoursManager) proxyFactory.createProxy(parkHoursManagerImpl);
    }

    @Singleton
    protected ScheduleApiClient provideScheduleApiClient(ProxyFactory proxyFactory, ScheduleApiStreamClientImpl scheduleApiStreamClientImpl) {
        return (ScheduleApiClient) proxyFactory.createProxy(scheduleApiStreamClientImpl);
    }

    protected ScheduleApiStreamClientImpl.ScheduleParserHandler provideScheduleParserHandler(ScheduleParserHandlerImpl scheduleParserHandlerImpl) {
        return scheduleParserHandlerImpl;
    }

    @Singleton
    protected DisneySqliteOpenHelper provideSqliteOpenHelper(Context context, DisneyLocale disneyLocale) {
        return DisneySqliteOpenHelper.getInstance(context, disneyLocale);
    }

    @Singleton
    protected DisneySqliteOpenHelperWrapper provideSqliteOpenHelperWrapper(DisneyAndroidSqliteOpenHelper disneyAndroidSqliteOpenHelper) {
        return disneyAndroidSqliteOpenHelper;
    }

    @Singleton
    protected List<FacilityStatusStrategy> provideStrategiesForStatus(OperatingStatusStrategy operatingStatusStrategy, RefurbishmentStrategy refurbishmentStrategy, WeatherCloseStrategy weatherCloseStrategy, TemporarilyCloseStrategy temporarilyCloseStrategy, CastCloseStrategy castCloseStrategy, EventCloseStrategy eventCloseStrategy, OtherCloseStrategy otherCloseStrategy, ScheduleCloseStrategy scheduleCloseStrategy, SeasonCloseStrategy seasonCloseStrategy, ClosedStatusStrategy closedStatusStrategy, DownStatusStrategy downStatusStrategy, ComingSoonStatusStrategy comingSoonStatusStrategy, RenewStatusStrategy renewStatusStrategy, TimesGuideStatusStrategy timesGuideStatusStrategy, ConventionStatusStrategy conventionStatusStrategy, DefaultFacetStrategy defaultFacetStrategy) {
        return Lists.newArrayList(weatherCloseStrategy, temporarilyCloseStrategy, castCloseStrategy, eventCloseStrategy, otherCloseStrategy, scheduleCloseStrategy, seasonCloseStrategy, refurbishmentStrategy, conventionStatusStrategy, closedStatusStrategy, downStatusStrategy, operatingStatusStrategy, comingSoonStatusStrategy, renewStatusStrategy, timesGuideStatusStrategy, defaultFacetStrategy);
    }

    @Singleton
    SyncFacilityViewModel provideSyncFacilityViewModel(Context context, ScheduleApiClient scheduleApiClient, AssembleFacilityApiClientImpl assembleFacilityApiClientImpl, FacilityDAO facilityDAO, AppConfiguration appConfiguration, ACPUtils aCPUtils) {
        return new SyncFacilityViewModel((Application) context.getApplicationContext(), scheduleApiClient, assembleFacilityApiClientImpl, facilityDAO, appConfiguration, aCPUtils);
    }

    @Singleton
    protected FinderDetailConfiguration providesFinderDetailConfiguration(DefaultFinderDetailConfiguration defaultFinderDetailConfiguration) {
        return defaultFinderDetailConfiguration;
    }

    @Singleton
    protected SchedulesAndWaitTimesWrapper providesSchedulesAndWaitTimesWrapper(FacilityStatusRule facilityStatusRule) {
        return new SchedulesAndWaitTimesWrapper(facilityStatusRule);
    }
}
