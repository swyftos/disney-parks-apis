package com.disney.wdpro.opp.dine.di;

import android.app.Application;
import android.content.Context;
import androidx.core.app.NotificationManagerCompat;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.opp.dine.campaign.system.BluetoothManager;
import com.disney.wdpro.opp.dine.campaign.system.BluetoothManagerImpl;
import com.disney.wdpro.opp.dine.common.MyOrdersActivity;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.OppNavigationConfig;
import com.disney.wdpro.opp.dine.common.kaleidoscope.KaleidoscopeNetworkProvider;
import com.disney.wdpro.opp.dine.common.kaleidoscope.KaleidoscopeProvider;
import com.disney.wdpro.opp.dine.common.order.OrdersDataProcessingManager;
import com.disney.wdpro.opp.dine.common.order.OrdersDataProcessingManagerImpl;
import com.disney.wdpro.opp.dine.data.services.arrival.ArrivalWindowServiceApiClient;
import com.disney.wdpro.opp.dine.data.services.arrival.ArrivalWindowServiceApiClientImpl;
import com.disney.wdpro.opp.dine.data.services.order.OrderPlatformApiClient;
import com.disney.wdpro.opp.dine.data.services.order.VnApiClient;
import com.disney.wdpro.opp.dine.data.services.order.moo.MobileOrderApiClient;
import com.disney.wdpro.opp.dine.data.services.order.moo.MobileOrderApiClientImpl;
import com.disney.wdpro.opp.dine.data.services.util.OrderTotalApiRequestBodyBuilder;
import com.disney.wdpro.opp.dine.data.services.util.OrderTotalApiRequestBodyBuilderImpl;
import com.disney.wdpro.opp.dine.data.services.util.UrlBuilder;
import com.disney.wdpro.opp.dine.data.services.util.UrlBuilderImpl;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter.MyOrdersCardWithStatusAndBarDA;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.MyOrderRecyclerModel;
import com.disney.wdpro.opp.dine.restaurant.list.activity.ArrivalWindowErrorStateSession;
import com.disney.wdpro.opp.dine.service.manager.ArrivalWindowManager;
import com.disney.wdpro.opp.dine.service.manager.ArrivalWindowManagerImpl;
import com.disney.wdpro.opp.dine.service.manager.MobileOrderManager;
import com.disney.wdpro.opp.dine.service.manager.MobileOrderManagerImpl;
import com.disney.wdpro.opp.dine.service.manager.OppDataStorageManager;
import com.disney.wdpro.opp.dine.service.manager.OppDataStorageManagerImpl;
import com.disney.wdpro.opp.dine.service.manager.OppProfileManager;
import com.disney.wdpro.opp.dine.service.manager.OppProfileManagerImpl;
import com.disney.wdpro.opp.dine.service.manager.OrderPlatformInitializer;
import com.disney.wdpro.opp.dine.service.manager.OrderPlatformInitializerImpl;
import com.disney.wdpro.opp.dine.service.manager.VnManager;
import com.disney.wdpro.opp.dine.service.manager.VnManagerImpl;
import com.disney.wdpro.opp.dine.util.NotificationManagerWrapper;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import com.disney.wdpro.opp.dine.util.OppTimeFormatterImpl;
import com.disney.wdpro.service.business.DestinationCode;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class OppDineModule {
    public static final String DESTINATION_CODE_INJECT_NAME = "DESTINATION_CODE_INJECT_NAME";
    public static final String OPP_PIN_BUBBLE_CONFIGURATION = "OPP_PIN_BUBBLE_CONFIGURATION";

    @Singleton
    public Application provideApplication(Context context) {
        return (Application) context.getApplicationContext();
    }

    @Singleton
    public ArrivalWindowManager provideArrivalWindowManager(ProxyFactory proxyFactory, ArrivalWindowManagerImpl arrivalWindowManagerImpl) {
        return (ArrivalWindowManager) proxyFactory.createProxy(arrivalWindowManagerImpl);
    }

    @Singleton
    public ArrivalWindowServiceApiClient provideArrivalWindowServiceApiClient(ArrivalWindowServiceApiClientImpl arrivalWindowServiceApiClientImpl) {
        return arrivalWindowServiceApiClientImpl;
    }

    @Singleton
    public ArrivalWindowErrorStateSession provideArrivalWindowStateSession() {
        return new ArrivalWindowErrorStateSession();
    }

    @Singleton
    public BluetoothManager provideBluetoothManager() {
        return new BluetoothManagerImpl();
    }

    @Singleton
    @Named(DESTINATION_CODE_INJECT_NAME)
    public String provideDestinationCodeValue(DestinationCode destinationCode) {
        return destinationCode.getDestinationCode();
    }

    @Singleton
    public MobileOrderApiClient provideDinePlanApiClient(MobileOrderApiClientImpl mobileOrderApiClientImpl) {
        return mobileOrderApiClientImpl;
    }

    @Singleton
    public MobileOrderManager provideDinePlanManager(ProxyFactory proxyFactory, MobileOrderManagerImpl mobileOrderManagerImpl) {
        return (MobileOrderManager) proxyFactory.createProxy(mobileOrderManagerImpl);
    }

    @Singleton
    public KaleidoscopeProvider provideKaleidoscopeProvider(ProxyFactory proxyFactory, KaleidoscopeNetworkProvider kaleidoscopeNetworkProvider) {
        return (KaleidoscopeProvider) proxyFactory.createProxy(kaleidoscopeNetworkProvider);
    }

    @Singleton
    public NotificationManagerWrapper provideNotificationManagerWrapper(final Context context) {
        return new NotificationManagerWrapper() { // from class: com.disney.wdpro.opp.dine.di.OppDineModule.1
            public boolean areNotificationsEnabled() {
                return NotificationManagerCompat.from(context).areNotificationsEnabled();
            }
        };
    }

    @Singleton
    public OppDataStorageManager provideOppDataStorageManager(ProxyFactory proxyFactory, OppDataStorageManagerImpl oppDataStorageManagerImpl) {
        return (OppDataStorageManager) proxyFactory.createProxy(oppDataStorageManagerImpl);
    }

    @Singleton
    public OppNavigationConfig provideOppNavigationConfig(OppConfiguration oppConfiguration) {
        return oppConfiguration.getOppNavigationConfig();
    }

    @Singleton
    public OppProfileManager provideOppProfileManager(ProxyFactory proxyFactory, OppProfileManagerImpl oppProfileManagerImpl) {
        return (OppProfileManager) proxyFactory.createProxy(oppProfileManagerImpl);
    }

    @Singleton
    public OppTimeFormatter provideOppTimeUtilsWrapper(OppTimeFormatterImpl oppTimeFormatterImpl) {
        return oppTimeFormatterImpl;
    }

    @Singleton
    public MyOrdersCardWithStatusAndBarDA.OrderCardNavigationConfiguration provideOrderCardNavigationConfiguration(final Context context, final OppAnalyticsHelper oppAnalyticsHelper) {
        return new MyOrdersCardWithStatusAndBarDA.OrderCardNavigationConfiguration() { // from class: com.disney.wdpro.opp.dine.di.OppDineModule.2
            public NavigationEntry getCheckMyOrderNavigationEntry(MyOrderRecyclerModel myOrderRecyclerModel) {
                oppAnalyticsHelper.trackActionDashboardCardViewDetailsTapped(myOrderRecyclerModel);
                return MyOrdersActivity.createIntentNavigationToOrderDetail(context, myOrderRecyclerModel.getOrderId());
            }

            public NavigationEntry getPrepareOrderNavigationEntry(MyOrderRecyclerModel myOrderRecyclerModel) {
                oppAnalyticsHelper.trackActionDashboardCardImHereTapped(myOrderRecyclerModel);
                return MyOrdersActivity.createIntentNavigationToOrderDetailTransitionPrepareOrder(context, myOrderRecyclerModel.getOrderId());
            }
        };
    }

    public OrderPlatformInitializer provideOrderPlatformInitializer(ProxyFactory proxyFactory, OrderPlatformInitializerImpl orderPlatformInitializerImpl) {
        return (OrderPlatformInitializer) proxyFactory.createProxy(orderPlatformInitializerImpl);
    }

    @Singleton
    public OrderTotalApiRequestBodyBuilder provideOrderTotalApiRequestBodyBuilder(OrderTotalApiRequestBodyBuilderImpl orderTotalApiRequestBodyBuilderImpl) {
        return orderTotalApiRequestBodyBuilderImpl;
    }

    @Singleton
    public OrdersDataProcessingManager provideOrdersDataProcessingManager(ProxyFactory proxyFactory, OrdersDataProcessingManagerImpl ordersDataProcessingManagerImpl) {
        return (OrdersDataProcessingManager) proxyFactory.createProxy(ordersDataProcessingManagerImpl);
    }

    @Singleton
    public UrlBuilder provideUrlBuilder(UrlBuilderImpl urlBuilderImpl) {
        return urlBuilderImpl;
    }

    @Singleton
    public OrderPlatformApiClient provideVnApiClient(ProxyFactory proxyFactory, VnApiClient vnApiClient) {
        return (OrderPlatformApiClient) proxyFactory.createProxy(vnApiClient);
    }

    @Singleton
    public VnManager provideVnManager(ProxyFactory proxyFactory, VnManagerImpl vnManagerImpl) {
        return (VnManager) proxyFactory.createProxy(vnManagerImpl);
    }
}
