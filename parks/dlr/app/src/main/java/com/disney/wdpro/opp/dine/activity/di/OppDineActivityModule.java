package com.disney.wdpro.opp.dine.activity.di;

import android.content.Context;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.opp.dine.activity.OppDineActivityPresenter;
import com.disney.wdpro.opp.dine.activity.OppDineActivityPresenterImpl;
import com.disney.wdpro.opp.dine.common.FeatureToggle;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherEventRecorders;
import com.disney.wdpro.opp.dine.launcher.handler.MobileOrderMenuHandler;
import com.disney.wdpro.opp.dine.launcher.handler.MobileOrderMenuHandlerImpl;
import com.disney.wdpro.opp.dine.monitoring.choose_arrival_window.MobileOrderChooseArrivalWindowEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.choose_arrival_window.MobileOrderChooseArrivalWindowEventRecorderImpl;
import com.disney.wdpro.opp.dine.monitoring.list.MobileOrderHomeListEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.locationDetails.MobileOrderLocationDetailsEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.menu.MobileOrderMenuEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.menu.MobileOrderMenuEventRecorderImpl;
import com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorderImpl;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.monitoring.MobileOrderInventoryCheckEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.monitoring.MobileOrderInventoryCheckEventRecorderImpl;
import com.disney.wdpro.opp.dine.mvvm.menu.monitoring.MenuEventRecorderWrapper;
import com.disney.wdpro.opp.dine.mvvm.menu.monitoring.MenuEventRecorderWrapperImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodAnalyticsUseCase;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodAnalyticsUseCaseImpl;
import com.disney.wdpro.opp.dine.review.util.OppOrderNotificationBuilder;
import com.disney.wdpro.opp.dine.review.util.OppOrderNotificationBuilderImpl;
import com.disney.wdpro.opp.dine.ui.util.FileStorage;
import ep.a;
import ep.b;
import javax.inject.Named;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class OppDineActivityModule {
    private static final String OPP_CART_FILE = "OppCartFile";
    public static final String OPP_DINE_ACTIVITY_VN_EVENT_RECORDER = "OPP_DINE_ACTIVITY_VN_EVENT_RECORDER";

    a provideBreadcrumbManager(b bVar) {
        return bVar;
    }

    MobileOrderChooseArrivalWindowEventRecorder provideChooseAWEventRecorder(MobileOrderChooseArrivalWindowEventRecorderImpl mobileOrderChooseArrivalWindowEventRecorderImpl) {
        return mobileOrderChooseArrivalWindowEventRecorderImpl;
    }

    BuyFlowLauncherEventRecorders provideEventRecorders(MobileOrderHomeListEventRecorder mobileOrderHomeListEventRecorder, MobileOrderLocationDetailsEventRecorder mobileOrderLocationDetailsEventRecorder, MobileOrderMenuEventRecorder mobileOrderMenuEventRecorder, MobileOrderChooseArrivalWindowEventRecorder mobileOrderChooseArrivalWindowEventRecorder, @Named(OPP_DINE_ACTIVITY_VN_EVENT_RECORDER) MobileOrderVnEventRecorder mobileOrderVnEventRecorder) {
        return new BuyFlowLauncherEventRecorders(mobileOrderHomeListEventRecorder, mobileOrderLocationDetailsEventRecorder, mobileOrderMenuEventRecorder, mobileOrderChooseArrivalWindowEventRecorder, mobileOrderVnEventRecorder);
    }

    public MobileOrderInventoryCheckEventRecorder provideInventoryCheckEventRecorder(MobileOrderInventoryCheckEventRecorderImpl mobileOrderInventoryCheckEventRecorderImpl) {
        return mobileOrderInventoryCheckEventRecorderImpl;
    }

    MobileOrderMenuEventRecorder provideMenuEventRecorder(MobileOrderMenuEventRecorderImpl mobileOrderMenuEventRecorderImpl) {
        return mobileOrderMenuEventRecorderImpl;
    }

    public MenuEventRecorderWrapper provideMenuEventRecorderWrapper(MenuEventRecorderWrapperImpl menuEventRecorderWrapperImpl) {
        return menuEventRecorderWrapperImpl;
    }

    public MobileOrderMenuHandler provideMenuResponseHandler(ProxyFactory proxyFactory, MobileOrderMenuHandlerImpl mobileOrderMenuHandlerImpl) {
        return (MobileOrderMenuHandler) proxyFactory.createProxy(mobileOrderMenuHandlerImpl);
    }

    @Named(OPP_DINE_ACTIVITY_VN_EVENT_RECORDER)
    public MobileOrderVnEventRecorder provideMobileOrderOrderVnEventRecorder(MobileOrderVnEventRecorderImpl mobileOrderVnEventRecorderImpl) {
        return mobileOrderVnEventRecorderImpl;
    }

    OppDineActivityPresenter provideOppDineActivityPresenter(OppDineActivityPresenterImpl oppDineActivityPresenterImpl) {
        return oppDineActivityPresenterImpl;
    }

    OppOrderNotificationBuilder provideOppOrderNotificationBuilder(OppOrderNotificationBuilderImpl oppOrderNotificationBuilderImpl) {
        return oppOrderNotificationBuilderImpl;
    }

    OppSession provideOppSession(MobileOrderLiveConfigurations mobileOrderLiveConfigurations, Context context) {
        return new OppSession(new FeatureToggle(mobileOrderLiveConfigurations.isMobileOrderDinePlanEnabled(), mobileOrderLiveConfigurations.isMobileOrderArrivalTimeWindowsEnabled(), mobileOrderLiveConfigurations.isMobileOrderDiscountsEnabled()), new FileStorage(context.getFilesDir().getPath(), OPP_CART_FILE));
    }

    public WasabiFoodPodAnalyticsUseCase provideWasabiFoodPodAnalyticsUseCase(WasabiFoodPodAnalyticsUseCaseImpl wasabiFoodPodAnalyticsUseCaseImpl) {
        return wasabiFoodPodAnalyticsUseCaseImpl;
    }
}
