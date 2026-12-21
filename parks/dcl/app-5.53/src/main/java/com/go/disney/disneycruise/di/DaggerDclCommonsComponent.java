package com.go.disney.disneycruise.di;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import android.security.keystore.KeyGenParameterSpec;
import androidx.core.app.NotificationManagerCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.work.WorkManager;
import com.braze.IBraze;
import com.disney.ix.asset.di.AssetModule;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AdobeAnalyticsHelper;
import com.disney.wdpro.analytics.AdobeAnalyticsHelper_Factory;
import com.disney.wdpro.analytics.AnalyticsEnvironment;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.analytics.products.ProductsConfiguration;
import com.disney.wdpro.analytics.products.ProductsCustomFormattingUtil;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper_Factory;
import com.disney.wdpro.commons.di.CommonsModule_ProvideBusFactory;
import com.disney.wdpro.commons.di.CommonsModule_ProvideDefaultCoroutineDispatcherFactory;
import com.disney.wdpro.commons.di.CommonsModule_ProvideStickyBusFactory;
import com.disney.wdpro.commons.di.CommonsModule_ProvideViewModelFactoryFactory;
import com.disney.wdpro.commons.screenreporter.ScreenReporterLifecycleObserver;
import com.disney.wdpro.commons.security.AESDecryptionHandler;
import com.disney.wdpro.commons.security.AESDecryptionHandler_Factory;
import com.disney.wdpro.commons.security.DecryptionHandler;
import com.disney.wdpro.commons.settings.SecretConfig;
import com.disney.wdpro.httpclient.AuthenticationAnalyticsHelper;
import com.disney.wdpro.httpclient.AuthenticationAnalyticsHelper_Factory;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.HttpUrlConnectionClientAdapter;
import com.disney.wdpro.httpclient.authentication.AuthConfig;
import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationApiClient_Factory;
import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.AuthenticatorListener;
import com.disney.wdpro.httpclient.authentication.DisneyAccountManager;
import com.disney.wdpro.midichlorian.InvocationCache;
import com.disney.wdpro.midichlorian.InvocationCallableFactory;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.payments.business.NodePaymentApiClient;
import com.disney.wdpro.payments.business.NodePaymentApiClient_Factory;
import com.disney.wdpro.payments.business.PaymentApiClient;
import com.disney.wdpro.payments.models.PaymentsEnvironment;
import com.disney.wdpro.paymentsui.activities.AddCreditCardActivity;
import com.disney.wdpro.paymentsui.activities.AddCreditCardActivity_MembersInjector;
import com.disney.wdpro.paymentsui.activities.DpayBarcodeScanner;
import com.disney.wdpro.paymentsui.activities.DpayOpenWalletActivity;
import com.disney.wdpro.paymentsui.activities.DpayOpenWalletActivity_MembersInjector;
import com.disney.wdpro.paymentsui.di.PaymentsComponent;
import com.disney.wdpro.paymentsui.di.PaymentsUIModule;
import com.disney.wdpro.paymentsui.di.PaymentsUIModule_ProvideClientApplicationVersionFactory;
import com.disney.wdpro.paymentsui.di.PaymentsUIModule_ProvideCreditCardEntryViewModelFactory;
import com.disney.wdpro.paymentsui.di.PaymentsUIModule_ProvideGiftCardsEntryViewModelFactory;
import com.disney.wdpro.paymentsui.di.PaymentsUIModule_ProvidePaymentApiClient;
import com.disney.wdpro.paymentsui.di.PaymentsUIModule_ProvidePaymentManager;
import com.disney.wdpro.paymentsui.di.PaymentsUIModule_ProvidePaymentsURLFactory;
import com.disney.wdpro.paymentsui.di.PaymentsUIModule_ProvidePaymentsViewModelFactoryFactory;
import com.disney.wdpro.paymentsui.di.PaymentsUIModule_ProvideRewardsCardEntryViewModelFactory;
import com.disney.wdpro.paymentsui.di.PaymentsUIModule_ProvideWalletURLFactory;
import com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment;
import com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment_MembersInjector;
import com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment;
import com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment_MembersInjector;
import com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment;
import com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment_MembersInjector;
import com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment;
import com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment;
import com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardFragment;
import com.disney.wdpro.paymentsui.fragments.AddEditSVCardCompactFragment;
import com.disney.wdpro.paymentsui.fragments.AddEditSVCardCompactFragment_MembersInjector;
import com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment;
import com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment_MembersInjector;
import com.disney.wdpro.paymentsui.fragments.AddressListCompactFragment;
import com.disney.wdpro.paymentsui.fragments.AddressListCompactFragment_MembersInjector;
import com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment;
import com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment_MembersInjector;
import com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment;
import com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment_MembersInjector;
import com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment;
import com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment_MembersInjector;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment_MembersInjector;
import com.disney.wdpro.paymentsui.fragments.PaymentOneClickFragment;
import com.disney.wdpro.paymentsui.fragments.PaymentOneClickFragment_MembersInjector;
import com.disney.wdpro.paymentsui.fragments.PaymentOptionsFragment;
import com.disney.wdpro.paymentsui.fragments.PaymentOptionsFragment_MembersInjector;
import com.disney.wdpro.paymentsui.fragments.SaveDvicFragment;
import com.disney.wdpro.paymentsui.fragments.SaveDvicFragment_MembersInjector;
import com.disney.wdpro.paymentsui.fragments.StoredValueFragment;
import com.disney.wdpro.paymentsui.fragments.StoredValueFragment_MembersInjector;
import com.disney.wdpro.paymentsui.fragments.WalletFragment;
import com.disney.wdpro.paymentsui.fragments.WalletFragment_MembersInjector;
import com.disney.wdpro.paymentsui.manager.PaymentsManager;
import com.disney.wdpro.paymentsui.manager.PaymentsManagerImpl;
import com.disney.wdpro.paymentsui.manager.PaymentsManagerImpl_Factory;
import com.disney.wdpro.paymentsui.viewmodel.CreditCardEntryViewModel;
import com.disney.wdpro.paymentsui.viewmodel.CreditCardEntryViewModel_Factory;
import com.disney.wdpro.paymentsui.viewmodel.GiftCardsEntryViewModel;
import com.disney.wdpro.paymentsui.viewmodel.GiftCardsEntryViewModel_Factory;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel_Factory;
import com.disney.wdpro.paymentsui.viewmodel.RewardsCardEntryViewModel;
import com.disney.wdpro.paymentsui.viewmodel.RewardsCardEntryViewModel_Factory;
import com.disney.wdpro.support.activities.StackActivity_MembersInjector;
import com.go.disney.disneycruise.analytics.AdobePushNotificationsAnalytics;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.analytics.LaunchTimeMeter;
import com.go.disney.disneycruise.analytics.NewRelicAnalyticsHelper;
import com.go.disney.disneycruise.analytics.NewRelicAnalyticsHelper_Factory;
import com.go.disney.disneycruise.analytics.NewRelicDeepLinkHandler;
import com.go.disney.disneycruise.analytics.NewRelicDeepLinkHandler_Factory;
import com.go.disney.disneycruise.analytics.PerformanceMetricsAnalytics;
import com.go.disney.disneycruise.analytics.PerformancePreferences;
import com.go.disney.disneycruise.analytics.RequestMetricsAnalytics;
import com.go.disney.disneycruise.analytics.RequestMetricsAnalytics_Factory;
import com.go.disney.disneycruise.analytics.ShipTimeAnalytics;
import com.go.disney.disneycruise.analytics.ShipTimeAnalytics_Factory;
import com.go.disney.disneycruise.app.DclBaseSplashActivity;
import com.go.disney.disneycruise.app.DclBaseSplashActivity_MembersInjector;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.app.about.AboutAppActivity;
import com.go.disney.disneycruise.app.about.AboutAppActivity_MembersInjector;
import com.go.disney.disneycruise.app.about.AboutAppFragment;
import com.go.disney.disneycruise.app.about.AboutAppFragment_MembersInjector;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity_MembersInjector;
import com.go.disney.disneycruise.app.navigation.viewmodels.DclFoundationBaseViewModel;
import com.go.disney.disneycruise.app.navigation.viewmodels.DclFoundationBaseViewModel_Factory;
import com.go.disney.disneycruise.app.navigation.viewmodels.ShipNetworkViewModel;
import com.go.disney.disneycruise.app.navigation.viewmodels.ShipNetworkViewModel_Factory;
import com.go.disney.disneycruise.authentication.AuthenticationListener;
import com.go.disney.disneycruise.braze.BrazeManager;
import com.go.disney.disneycruise.braze.BrazeManager_Factory;
import com.go.disney.disneycruise.braze.BrazeNewRelicAnalytics;
import com.go.disney.disneycruise.braze.BrazeNewRelicAnalytics_Factory;
import com.go.disney.disneycruise.braze.BrazeSettings;
import com.go.disney.disneycruise.braze.BrazeSettings_Factory;
import com.go.disney.disneycruise.cache.CacheControl;
import com.go.disney.disneycruise.cache.DclDataStorage;
import com.go.disney.disneycruise.cache.DclDataStorageImpl;
import com.go.disney.disneycruise.cache.DclDataStorageImpl_Factory;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.GuestData_Factory;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.cache.VoyageShipData_Factory;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.data.repository.ShipNetworkServiceRepository;
import com.go.disney.disneycruise.data.shipnetworkservice.ShipNetworkServiceApiClient;
import com.go.disney.disneycruise.di.components.DclNavigationComponent;
import com.go.disney.disneycruise.di.modules.AnalyticsModule;
import com.go.disney.disneycruise.di.modules.AnalyticsModule_ProvideAdobeAnalyticsHelperFactory;
import com.go.disney.disneycruise.di.modules.HalfStackModule;
import com.go.disney.disneycruise.di.modules.HalfStackModule_ProvideBlankSPaceDelegateAdapterFactory;
import com.go.disney.disneycruise.di.modules.HalfStackModule_ProvideButtonLayoutDelegateAdapterFactory;
import com.go.disney.disneycruise.di.modules.HalfStackModule_ProvideFooterDelegateAdapterFactory;
import com.go.disney.disneycruise.di.modules.HalfStackModule_ProvideGratuityHeaderAdapterFactory;
import com.go.disney.disneycruise.di.modules.HalfStackModule_ProvideHalfStackContentAdapterFactory;
import com.go.disney.disneycruise.di.modules.HalfStackModule_ProvideHalfStackFooterAdapterFactory;
import com.go.disney.disneycruise.di.modules.HalfStackModule_ProvideHalfStackHeaderAdapterFactory;
import com.go.disney.disneycruise.di.modules.HalfStackModule_ProvideHeaderDelegateAdapterFactory;
import com.go.disney.disneycruise.di.modules.HalfStackModule_ProvideIconDelegateAdapterFactory;
import com.go.disney.disneycruise.di.modules.HalfStackModule_ProvideLabelViewForHeaderFactory;
import com.go.disney.disneycruise.di.modules.HalfStackModule_ProvideListItemDividerDelegateAdapterFactory;
import com.go.disney.disneycruise.di.modules.HalfStackModule_ProvideMagicBandContentViewFactory;
import com.go.disney.disneycruise.di.modules.HalfStackModule_ProvidePartySelectDelegateAdapterFactory;
import com.go.disney.disneycruise.di.modules.HalfStackModule_ProvidePurchasePinViewDAFactory;
import com.go.disney.disneycruise.di.modules.HalfStackModule_ProvideTestAdapterContentFactory;
import com.go.disney.disneycruise.di.modules.HalfStackModule_ProvideTestAdapterFooterFactory;
import com.go.disney.disneycruise.di.modules.HalfStackModule_ProvideTestAdapterHeaderFactory;
import com.go.disney.disneycruise.di.modules.HalfStackModule_ProvideTipSelectAdapterFactory;
import com.go.disney.disneycruise.di.modules.HalfStackModule_ProvideTransactionTitlePriceViewFactory;
import com.go.disney.disneycruise.di.modules.NotificationModule;
import com.go.disney.disneycruise.di.modules.NotificationModule_ProvideIBrazeFactory;
import com.go.disney.disneycruise.di.modules.NotificationModule_ProvideNotificationAuthenticationListenerFactory;
import com.go.disney.disneycruise.embarking.AtHomeToOnboardDataSource;
import com.go.disney.disneycruise.embarking.AtHomeToOnboardDataSource_Factory;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.go.disney.disneycruise.fcm.FcmTokenMigrationEncrypt;
import com.go.disney.disneycruise.halfstack.HalfStackDialogFragment;
import com.go.disney.disneycruise.halfstack.HalfStackDialogFragment_MembersInjector;
import com.go.disney.disneycruise.location.GpsConnectionHelper;
import com.go.disney.disneycruise.more.adapter.DclBaseAdapter;
import com.go.disney.disneycruise.navigation.CommonDclRouter;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.network.NetworkConnectionHelper_Factory;
import com.go.disney.disneycruise.network.NetworkPreferences;
import com.go.disney.disneycruise.network.NetworkPreferences_Factory;
import com.go.disney.disneycruise.network.ProxyConfigurations;
import com.go.disney.disneycruise.network.ProxyConfigurations_Factory;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.network.RetrofitHelper_Factory;
import com.go.disney.disneycruise.network.UnauthorizedHelper;
import com.go.disney.disneycruise.network.interceptors.AddStateroomHeaderInterceptor;
import com.go.disney.disneycruise.network.interceptors.AddStateroomHeaderInterceptor_Factory;
import com.go.disney.disneycruise.network.interceptors.CacheControlInterceptor;
import com.go.disney.disneycruise.network.interceptors.RequestIdentifiersInterceptor;
import com.go.disney.disneycruise.network.interceptors.RequestIdentifiersInterceptor_Factory;
import com.go.disney.disneycruise.network.interceptors.ResponseErrorInterceptor;
import com.go.disney.disneycruise.network.interceptors.ResponseErrorInterceptor_Factory;
import com.go.disney.disneycruise.network.interceptors.ShipValidationInterceptor;
import com.go.disney.disneycruise.network.interceptors.ShipValidationInterceptor_Factory;
import com.go.disney.disneycruise.network.interceptors.UnauthorizedInterceptor;
import com.go.disney.disneycruise.network.interceptors.UnauthorizedInterceptor_Factory;
import com.go.disney.disneycruise.network.interceptors.VoyageNumberHeaderInterceptor;
import com.go.disney.disneycruise.network.interceptors.VoyageNumberHeaderInterceptor_Factory;
import com.go.disney.disneycruise.notification.AdobeNotificationHelper;
import com.go.disney.disneycruise.notification.AdobeNotificationHelper_Factory;
import com.go.disney.disneycruise.notification.NotificationUserHandler;
import com.go.disney.disneycruise.notification.UniversalNotificationWrapper;
import com.go.disney.disneycruise.notification.UniversalNotificationWrapper_Factory;
import com.go.disney.disneycruise.paymentmethod.DclCommonsEnvironment;
import com.go.disney.disneycruise.paymentmethod.DclCommonsEnvironment_Factory;
import com.go.disney.disneycruise.receivers.PowerSaveModeReceiver;
import com.go.disney.disneycruise.receivers.PowerSaveModeReceiver_Factory;
import com.go.disney.disneycruise.sdui.view.Template45PageFragment;
import com.go.disney.disneycruise.sdui.view.Template45PageFragment_MembersInjector;
import com.go.disney.disneycruise.sdui.viewmodel.Template45PageViewModel;
import com.go.disney.disneycruise.sdui.viewmodel.Template45PageViewModel_Factory;
import com.go.disney.disneycruise.settings.DclSettings;
import com.go.disney.disneycruise.settings.DclSettings_Factory;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.settings.RemoteGtmKeysRepeatingStore;
import com.go.disney.disneycruise.settings.RemoteGtmKeysRepeatingStore_Factory;
import com.go.disney.disneycruise.settings.ShipTimeCache;
import com.go.disney.disneycruise.util.AdobeNotificationsManager;
import com.go.disney.disneycruise.util.AdobeNotificationsManager_Factory;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.go.disney.disneycruise.util.ApiHeaderProvider_Factory;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.ConsentTokenStorage;
import com.go.disney.disneycruise.util.ConsentTokenStorage_Factory;
import com.go.disney.disneycruise.util.CoroutineDispatcherProvider;
import com.go.disney.disneycruise.util.DebugProxyInstaller;
import com.go.disney.disneycruise.util.EntryPointPreferences;
import com.go.disney.disneycruise.util.KeyStoreHelper;
import com.go.disney.disneycruise.util.KeyStoreHelper_Factory;
import com.go.disney.disneycruise.util.NetworkConnectivityLiveData;
import com.go.disney.disneycruise.util.NotificationsPermissionHelper;
import com.go.disney.disneycruise.util.NotificationsPermissionStatusLiveData;
import com.go.disney.disneycruise.util.OneTrustContextStorage;
import com.go.disney.disneycruise.util.OneTrustContextStorage_Factory;
import com.go.disney.disneycruise.util.OneTrustHelper;
import com.go.disney.disneycruise.util.OneTrustProfileSyncDelegateHolder;
import com.go.disney.disneycruise.util.PowerSaveModeManager;
import com.go.disney.disneycruise.util.PowerSaveModeManager_Factory;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ResourceProvider;
import com.go.disney.disneycruise.util.ResourceProviderImpl;
import com.go.disney.disneycruise.util.ResourceProviderImpl_Factory;
import com.go.disney.disneycruise.util.ResponseErrorHelper;
import com.go.disney.disneycruise.util.ResponseErrorHelper_Factory;
import com.go.disney.disneycruise.util.SequenceDetector;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.go.disney.disneycruise.util.badge.BadgeHelper;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtils;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtilsImpl_Factory;
import com.go.disney.disneycruise.widget.PositionInLineTicker;
import com.go.disney.disneycruise.widget.PositionInLineTicker_MembersInjector;
import com.google.android.gms.tagmanager.TagManager;
import com.google.common.collect.ImmutableMap;
import com.google.gson.GsonBuilder;
import com.squareup.otto.Bus;
import com.squareup.otto.StickyEventBus;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.DispatchingAndroidInjector_Factory;
import dagger.internal.DoubleCheck;
import dagger.internal.InstanceFactory;
import dagger.internal.MapProviderFactory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.SingleCheck;
import java.security.KeyStore;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineDispatcher;
import okhttp3.Cache;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DaggerDclCommonsComponent {
    private DaggerDclCommonsComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private AnalyticsModule analyticsModule;
        private ApplicationModule applicationModule;
        private DclCommonsModule dclCommonsModule;
        private DclNavigationComponent dclNavigationComponent;
        private DclNetworkModule dclNetworkModule;
        private DclPaymentsModule dclPaymentsModule;
        private NotificationModule notificationModule;
        private PaymentsUIModule paymentsUIModule;

        private Builder() {
        }

        public Builder dclCommonsModule(DclCommonsModule dclCommonsModule) {
            this.dclCommonsModule = (DclCommonsModule) Preconditions.checkNotNull(dclCommonsModule);
            return this;
        }

        public Builder applicationModule(ApplicationModule applicationModule) {
            this.applicationModule = (ApplicationModule) Preconditions.checkNotNull(applicationModule);
            return this;
        }

        public Builder analyticsModule(AnalyticsModule analyticsModule) {
            this.analyticsModule = (AnalyticsModule) Preconditions.checkNotNull(analyticsModule);
            return this;
        }

        @Deprecated
        public Builder assetModule(AssetModule assetModule) {
            Preconditions.checkNotNull(assetModule);
            return this;
        }

        public Builder dclNetworkModule(DclNetworkModule dclNetworkModule) {
            this.dclNetworkModule = (DclNetworkModule) Preconditions.checkNotNull(dclNetworkModule);
            return this;
        }

        public Builder dclNavigationComponent(DclNavigationComponent dclNavigationComponent) {
            this.dclNavigationComponent = (DclNavigationComponent) Preconditions.checkNotNull(dclNavigationComponent);
            return this;
        }

        public DclCommonsComponent build() {
            if (this.dclPaymentsModule == null) {
                this.dclPaymentsModule = new DclPaymentsModule();
            }
            if (this.dclCommonsModule == null) {
                this.dclCommonsModule = new DclCommonsModule();
            }
            Preconditions.checkBuilderRequirement(this.applicationModule, ApplicationModule.class);
            if (this.paymentsUIModule == null) {
                this.paymentsUIModule = new PaymentsUIModule();
            }
            if (this.notificationModule == null) {
                this.notificationModule = new NotificationModule();
            }
            Preconditions.checkBuilderRequirement(this.analyticsModule, AnalyticsModule.class);
            Preconditions.checkBuilderRequirement(this.dclNetworkModule, DclNetworkModule.class);
            Preconditions.checkBuilderRequirement(this.dclNavigationComponent, DclNavigationComponent.class);
            return new DclCommonsComponentImpl(this.dclPaymentsModule, this.dclCommonsModule, this.applicationModule, this.paymentsUIModule, this.notificationModule, this.analyticsModule, this.dclNetworkModule, this.dclNavigationComponent);
        }
    }

    private static final class PaymentsComponentImpl implements PaymentsComponent {
        private final DclCommonsComponentImpl dclCommonsComponentImpl;
        private final PaymentsComponentImpl paymentsComponentImpl = this;

        PaymentsComponentImpl(DclCommonsComponentImpl dclCommonsComponentImpl) {
            this.dclCommonsComponentImpl = dclCommonsComponentImpl;
        }

        ScreenReporterLifecycleObserver screenReporterLifecycleObserver() {
            return new ScreenReporterLifecycleObserver(Optional.empty());
        }

        DispatchingAndroidInjector<Object> dispatchingAndroidInjectorOfObject() {
            return DispatchingAndroidInjector_Factory.newInstance(ImmutableMap.of(), ImmutableMap.of());
        }

        public void inject(PaymentFragment paymentFragment) {
            injectPaymentFragment(paymentFragment);
        }

        public void inject(DpayOpenWalletActivity dpayOpenWalletActivity) {
            injectDpayOpenWalletActivity(dpayOpenWalletActivity);
        }

        public void inject(AddCreditCardActivity addCreditCardActivity) {
            injectAddCreditCardActivity(addCreditCardActivity);
        }

        public void inject(DpayBarcodeScanner dpayBarcodeScanner) {
            injectDpayBarcodeScanner(dpayBarcodeScanner);
        }

        public void inject(AddEditCreditCardFragment addEditCreditCardFragment) {
            injectAddEditCreditCardFragment(addEditCreditCardFragment);
        }

        public void inject(AddEditCreditCompactFragment addEditCreditCompactFragment) {
            injectAddEditCreditCompactFragment(addEditCreditCompactFragment);
        }

        public void inject(AddEditGiftCardFragment addEditGiftCardFragment) {
            injectAddEditGiftCardFragment(addEditGiftCardFragment);
        }

        public void inject(AddEditRewardsCardFragment addEditRewardsCardFragment) {
            injectAddEditRewardsCardFragment(addEditRewardsCardFragment);
        }

        public void inject(AddEditSVCardFragment addEditSVCardFragment) {
            injectAddEditSVCardFragment(addEditSVCardFragment);
        }

        public void inject(PaymentCheckoutFragment paymentCheckoutFragment) {
            injectPaymentCheckoutFragment(paymentCheckoutFragment);
        }

        public void inject(PaymentCompactFragment paymentCompactFragment) {
            injectPaymentCompactFragment(paymentCompactFragment);
        }

        public void inject(PaymentOneClickFragment paymentOneClickFragment) {
            injectPaymentOneClickFragment(paymentOneClickFragment);
        }

        public void inject(PaymentDetailsFragment paymentDetailsFragment) {
            injectPaymentDetailsFragment(paymentDetailsFragment);
        }

        public void inject(StoredValueFragment storedValueFragment) {
            injectStoredValueFragment(storedValueFragment);
        }

        public void inject(AddEditAddressCompactFragment addEditAddressCompactFragment) {
            injectAddEditAddressCompactFragment(addEditAddressCompactFragment);
        }

        public void inject(PaymentOptionsFragment paymentOptionsFragment) {
            injectPaymentOptionsFragment(paymentOptionsFragment);
        }

        public void inject(AddressListCompactFragment addressListCompactFragment) {
            injectAddressListCompactFragment(addressListCompactFragment);
        }

        public void inject(WalletFragment walletFragment) {
            injectWalletFragment(walletFragment);
        }

        public void inject(AddEditSVCardCompactFragment addEditSVCardCompactFragment) {
            injectAddEditSVCardCompactFragment(addEditSVCardCompactFragment);
        }

        public void inject(AddEditGiftCardCompactFragment addEditGiftCardCompactFragment) {
            injectAddEditGiftCardCompactFragment(addEditGiftCardCompactFragment);
        }

        public void inject(SaveDvicFragment saveDvicFragment) {
            injectSaveDvicFragment(saveDvicFragment);
        }

        private PaymentFragment injectPaymentFragment(PaymentFragment paymentFragment) {
            BaseFragment_MembersInjector.injectBus(paymentFragment, (StickyEventBus) this.dclCommonsComponentImpl.provideStickyBusProvider.get());
            BaseFragment_MembersInjector.injectAnalyticsHelper(paymentFragment, (AnalyticsHelper) this.dclCommonsComponentImpl.provideAnalyticsHelperProvider.get());
            BaseFragment_MembersInjector.injectAuthenticationManager(paymentFragment, (AuthenticationManager) this.dclCommonsComponentImpl.provideAuthenticationManagerProvider.get());
            BaseFragment_MembersInjector.injectCrashHelper(paymentFragment, (CrashHelper) this.dclCommonsComponentImpl.provideCrashHelperProvider.get());
            BaseFragment_MembersInjector.injectNavigationListener(paymentFragment, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclCommonsComponentImpl.dclNavigationComponent.provideNavigationListener()));
            BaseFragment_MembersInjector.injectScreenReporter(paymentFragment, Optional.empty());
            BaseFragment_MembersInjector.injectScreenReporterLifecycleObserver(paymentFragment, screenReporterLifecycleObserver());
            BaseFragment_MembersInjector.injectAndroidInjector(paymentFragment, dispatchingAndroidInjectorOfObject());
            PaymentFragment_MembersInjector.injectViewModelFactory(paymentFragment, (PaymentViewModelFactory) this.dclCommonsComponentImpl.providePaymentsViewModelFactoryProvider.get());
            return paymentFragment;
        }

        private DpayOpenWalletActivity injectDpayOpenWalletActivity(DpayOpenWalletActivity dpayOpenWalletActivity) {
            BaseActivity_MembersInjector.injectBus(dpayOpenWalletActivity, (StickyEventBus) this.dclCommonsComponentImpl.provideStickyBusProvider.get());
            BaseActivity_MembersInjector.injectAuthenticationManager(dpayOpenWalletActivity, (AuthenticationManager) this.dclCommonsComponentImpl.provideAuthenticationManagerProvider.get());
            BaseActivity_MembersInjector.injectNavigationListener(dpayOpenWalletActivity, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclCommonsComponentImpl.dclNavigationComponent.provideNavigationListener()));
            BaseActivity_MembersInjector.injectAnalyticsHelper(dpayOpenWalletActivity, (AnalyticsHelper) this.dclCommonsComponentImpl.provideAnalyticsHelperProvider.get());
            BaseActivity_MembersInjector.injectCrashHelper(dpayOpenWalletActivity, (CrashHelper) this.dclCommonsComponentImpl.provideCrashHelperProvider.get());
            BaseActivity_MembersInjector.injectAdobeNotificationTrackingHelper(dpayOpenWalletActivity, (AdobeNotificationTrackingHelper) this.dclCommonsComponentImpl.adobeNotificationTrackingHelperProvider.get());
            BaseActivity_MembersInjector.injectAndroidInjector(dpayOpenWalletActivity, dispatchingAndroidInjectorOfObject());
            BaseActivity_MembersInjector.injectScreenReporter(dpayOpenWalletActivity, Optional.empty());
            BaseActivity_MembersInjector.injectScreenReporterLifecycleObserver(dpayOpenWalletActivity, screenReporterLifecycleObserver());
            BaseActivity_MembersInjector.injectSecretConfig(dpayOpenWalletActivity, this.dclCommonsComponentImpl.secretConfig());
            StackActivity_MembersInjector.injectTime(dpayOpenWalletActivity, (Time) this.dclCommonsComponentImpl.providesTimeProvider.get());
            DpayOpenWalletActivity_MembersInjector.injectPayViewModelFactory(dpayOpenWalletActivity, (PaymentViewModelFactory) this.dclCommonsComponentImpl.providePaymentsViewModelFactoryProvider.get());
            DpayOpenWalletActivity_MembersInjector.injectViewModelFactory(dpayOpenWalletActivity, (ViewModelProvider.Factory) this.dclCommonsComponentImpl.provideViewModelFactoryProvider.get());
            return dpayOpenWalletActivity;
        }

        private AddCreditCardActivity injectAddCreditCardActivity(AddCreditCardActivity addCreditCardActivity) {
            BaseActivity_MembersInjector.injectBus(addCreditCardActivity, (StickyEventBus) this.dclCommonsComponentImpl.provideStickyBusProvider.get());
            BaseActivity_MembersInjector.injectAuthenticationManager(addCreditCardActivity, (AuthenticationManager) this.dclCommonsComponentImpl.provideAuthenticationManagerProvider.get());
            BaseActivity_MembersInjector.injectNavigationListener(addCreditCardActivity, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclCommonsComponentImpl.dclNavigationComponent.provideNavigationListener()));
            BaseActivity_MembersInjector.injectAnalyticsHelper(addCreditCardActivity, (AnalyticsHelper) this.dclCommonsComponentImpl.provideAnalyticsHelperProvider.get());
            BaseActivity_MembersInjector.injectCrashHelper(addCreditCardActivity, (CrashHelper) this.dclCommonsComponentImpl.provideCrashHelperProvider.get());
            BaseActivity_MembersInjector.injectAdobeNotificationTrackingHelper(addCreditCardActivity, (AdobeNotificationTrackingHelper) this.dclCommonsComponentImpl.adobeNotificationTrackingHelperProvider.get());
            BaseActivity_MembersInjector.injectAndroidInjector(addCreditCardActivity, dispatchingAndroidInjectorOfObject());
            BaseActivity_MembersInjector.injectScreenReporter(addCreditCardActivity, Optional.empty());
            BaseActivity_MembersInjector.injectScreenReporterLifecycleObserver(addCreditCardActivity, screenReporterLifecycleObserver());
            BaseActivity_MembersInjector.injectSecretConfig(addCreditCardActivity, this.dclCommonsComponentImpl.secretConfig());
            StackActivity_MembersInjector.injectTime(addCreditCardActivity, (Time) this.dclCommonsComponentImpl.providesTimeProvider.get());
            AddCreditCardActivity_MembersInjector.injectPayViewModelFactory(addCreditCardActivity, (PaymentViewModelFactory) this.dclCommonsComponentImpl.providePaymentsViewModelFactoryProvider.get());
            AddCreditCardActivity_MembersInjector.injectViewModelFactory(addCreditCardActivity, (ViewModelProvider.Factory) this.dclCommonsComponentImpl.provideViewModelFactoryProvider.get());
            return addCreditCardActivity;
        }

        private DpayBarcodeScanner injectDpayBarcodeScanner(DpayBarcodeScanner dpayBarcodeScanner) {
            BaseActivity_MembersInjector.injectBus(dpayBarcodeScanner, (StickyEventBus) this.dclCommonsComponentImpl.provideStickyBusProvider.get());
            BaseActivity_MembersInjector.injectAuthenticationManager(dpayBarcodeScanner, (AuthenticationManager) this.dclCommonsComponentImpl.provideAuthenticationManagerProvider.get());
            BaseActivity_MembersInjector.injectNavigationListener(dpayBarcodeScanner, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclCommonsComponentImpl.dclNavigationComponent.provideNavigationListener()));
            BaseActivity_MembersInjector.injectAnalyticsHelper(dpayBarcodeScanner, (AnalyticsHelper) this.dclCommonsComponentImpl.provideAnalyticsHelperProvider.get());
            BaseActivity_MembersInjector.injectCrashHelper(dpayBarcodeScanner, (CrashHelper) this.dclCommonsComponentImpl.provideCrashHelperProvider.get());
            BaseActivity_MembersInjector.injectAdobeNotificationTrackingHelper(dpayBarcodeScanner, (AdobeNotificationTrackingHelper) this.dclCommonsComponentImpl.adobeNotificationTrackingHelperProvider.get());
            BaseActivity_MembersInjector.injectAndroidInjector(dpayBarcodeScanner, dispatchingAndroidInjectorOfObject());
            BaseActivity_MembersInjector.injectScreenReporter(dpayBarcodeScanner, Optional.empty());
            BaseActivity_MembersInjector.injectScreenReporterLifecycleObserver(dpayBarcodeScanner, screenReporterLifecycleObserver());
            BaseActivity_MembersInjector.injectSecretConfig(dpayBarcodeScanner, this.dclCommonsComponentImpl.secretConfig());
            return dpayBarcodeScanner;
        }

        private AddEditCreditCardFragment injectAddEditCreditCardFragment(AddEditCreditCardFragment addEditCreditCardFragment) {
            BaseFragment_MembersInjector.injectBus(addEditCreditCardFragment, (StickyEventBus) this.dclCommonsComponentImpl.provideStickyBusProvider.get());
            BaseFragment_MembersInjector.injectAnalyticsHelper(addEditCreditCardFragment, (AnalyticsHelper) this.dclCommonsComponentImpl.provideAnalyticsHelperProvider.get());
            BaseFragment_MembersInjector.injectAuthenticationManager(addEditCreditCardFragment, (AuthenticationManager) this.dclCommonsComponentImpl.provideAuthenticationManagerProvider.get());
            BaseFragment_MembersInjector.injectCrashHelper(addEditCreditCardFragment, (CrashHelper) this.dclCommonsComponentImpl.provideCrashHelperProvider.get());
            BaseFragment_MembersInjector.injectNavigationListener(addEditCreditCardFragment, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclCommonsComponentImpl.dclNavigationComponent.provideNavigationListener()));
            BaseFragment_MembersInjector.injectScreenReporter(addEditCreditCardFragment, Optional.empty());
            BaseFragment_MembersInjector.injectScreenReporterLifecycleObserver(addEditCreditCardFragment, screenReporterLifecycleObserver());
            BaseFragment_MembersInjector.injectAndroidInjector(addEditCreditCardFragment, dispatchingAndroidInjectorOfObject());
            AddEditCreditCardFragment_MembersInjector.injectPayViewModelFactory(addEditCreditCardFragment, (PaymentViewModelFactory) this.dclCommonsComponentImpl.providePaymentsViewModelFactoryProvider.get());
            AddEditCreditCardFragment_MembersInjector.injectViewModelFactory(addEditCreditCardFragment, (ViewModelProvider.Factory) this.dclCommonsComponentImpl.provideViewModelFactoryProvider.get());
            return addEditCreditCardFragment;
        }

        private AddEditCreditCompactFragment injectAddEditCreditCompactFragment(AddEditCreditCompactFragment addEditCreditCompactFragment) {
            BaseFragment_MembersInjector.injectBus(addEditCreditCompactFragment, (StickyEventBus) this.dclCommonsComponentImpl.provideStickyBusProvider.get());
            BaseFragment_MembersInjector.injectAnalyticsHelper(addEditCreditCompactFragment, (AnalyticsHelper) this.dclCommonsComponentImpl.provideAnalyticsHelperProvider.get());
            BaseFragment_MembersInjector.injectAuthenticationManager(addEditCreditCompactFragment, (AuthenticationManager) this.dclCommonsComponentImpl.provideAuthenticationManagerProvider.get());
            BaseFragment_MembersInjector.injectCrashHelper(addEditCreditCompactFragment, (CrashHelper) this.dclCommonsComponentImpl.provideCrashHelperProvider.get());
            BaseFragment_MembersInjector.injectNavigationListener(addEditCreditCompactFragment, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclCommonsComponentImpl.dclNavigationComponent.provideNavigationListener()));
            BaseFragment_MembersInjector.injectScreenReporter(addEditCreditCompactFragment, Optional.empty());
            BaseFragment_MembersInjector.injectScreenReporterLifecycleObserver(addEditCreditCompactFragment, screenReporterLifecycleObserver());
            BaseFragment_MembersInjector.injectAndroidInjector(addEditCreditCompactFragment, dispatchingAndroidInjectorOfObject());
            AddEditCreditCompactFragment_MembersInjector.injectPayViewModelFactory(addEditCreditCompactFragment, (PaymentViewModelFactory) this.dclCommonsComponentImpl.providePaymentsViewModelFactoryProvider.get());
            AddEditCreditCompactFragment_MembersInjector.injectViewModelFactory(addEditCreditCompactFragment, (ViewModelProvider.Factory) this.dclCommonsComponentImpl.provideViewModelFactoryProvider.get());
            return addEditCreditCompactFragment;
        }

        private AddEditGiftCardFragment injectAddEditGiftCardFragment(AddEditGiftCardFragment addEditGiftCardFragment) {
            BaseFragment_MembersInjector.injectBus(addEditGiftCardFragment, (StickyEventBus) this.dclCommonsComponentImpl.provideStickyBusProvider.get());
            BaseFragment_MembersInjector.injectAnalyticsHelper(addEditGiftCardFragment, (AnalyticsHelper) this.dclCommonsComponentImpl.provideAnalyticsHelperProvider.get());
            BaseFragment_MembersInjector.injectAuthenticationManager(addEditGiftCardFragment, (AuthenticationManager) this.dclCommonsComponentImpl.provideAuthenticationManagerProvider.get());
            BaseFragment_MembersInjector.injectCrashHelper(addEditGiftCardFragment, (CrashHelper) this.dclCommonsComponentImpl.provideCrashHelperProvider.get());
            BaseFragment_MembersInjector.injectNavigationListener(addEditGiftCardFragment, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclCommonsComponentImpl.dclNavigationComponent.provideNavigationListener()));
            BaseFragment_MembersInjector.injectScreenReporter(addEditGiftCardFragment, Optional.empty());
            BaseFragment_MembersInjector.injectScreenReporterLifecycleObserver(addEditGiftCardFragment, screenReporterLifecycleObserver());
            BaseFragment_MembersInjector.injectAndroidInjector(addEditGiftCardFragment, dispatchingAndroidInjectorOfObject());
            AddEditSVCardFragment_MembersInjector.injectPayViewModelFactory(addEditGiftCardFragment, (PaymentViewModelFactory) this.dclCommonsComponentImpl.providePaymentsViewModelFactoryProvider.get());
            AddEditSVCardFragment_MembersInjector.injectViewModelFactory(addEditGiftCardFragment, (ViewModelProvider.Factory) this.dclCommonsComponentImpl.provideViewModelFactoryProvider.get());
            return addEditGiftCardFragment;
        }

        private AddEditRewardsCardFragment injectAddEditRewardsCardFragment(AddEditRewardsCardFragment addEditRewardsCardFragment) {
            BaseFragment_MembersInjector.injectBus(addEditRewardsCardFragment, (StickyEventBus) this.dclCommonsComponentImpl.provideStickyBusProvider.get());
            BaseFragment_MembersInjector.injectAnalyticsHelper(addEditRewardsCardFragment, (AnalyticsHelper) this.dclCommonsComponentImpl.provideAnalyticsHelperProvider.get());
            BaseFragment_MembersInjector.injectAuthenticationManager(addEditRewardsCardFragment, (AuthenticationManager) this.dclCommonsComponentImpl.provideAuthenticationManagerProvider.get());
            BaseFragment_MembersInjector.injectCrashHelper(addEditRewardsCardFragment, (CrashHelper) this.dclCommonsComponentImpl.provideCrashHelperProvider.get());
            BaseFragment_MembersInjector.injectNavigationListener(addEditRewardsCardFragment, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclCommonsComponentImpl.dclNavigationComponent.provideNavigationListener()));
            BaseFragment_MembersInjector.injectScreenReporter(addEditRewardsCardFragment, Optional.empty());
            BaseFragment_MembersInjector.injectScreenReporterLifecycleObserver(addEditRewardsCardFragment, screenReporterLifecycleObserver());
            BaseFragment_MembersInjector.injectAndroidInjector(addEditRewardsCardFragment, dispatchingAndroidInjectorOfObject());
            AddEditSVCardFragment_MembersInjector.injectPayViewModelFactory(addEditRewardsCardFragment, (PaymentViewModelFactory) this.dclCommonsComponentImpl.providePaymentsViewModelFactoryProvider.get());
            AddEditSVCardFragment_MembersInjector.injectViewModelFactory(addEditRewardsCardFragment, (ViewModelProvider.Factory) this.dclCommonsComponentImpl.provideViewModelFactoryProvider.get());
            return addEditRewardsCardFragment;
        }

        private AddEditSVCardFragment injectAddEditSVCardFragment(AddEditSVCardFragment addEditSVCardFragment) {
            BaseFragment_MembersInjector.injectBus(addEditSVCardFragment, (StickyEventBus) this.dclCommonsComponentImpl.provideStickyBusProvider.get());
            BaseFragment_MembersInjector.injectAnalyticsHelper(addEditSVCardFragment, (AnalyticsHelper) this.dclCommonsComponentImpl.provideAnalyticsHelperProvider.get());
            BaseFragment_MembersInjector.injectAuthenticationManager(addEditSVCardFragment, (AuthenticationManager) this.dclCommonsComponentImpl.provideAuthenticationManagerProvider.get());
            BaseFragment_MembersInjector.injectCrashHelper(addEditSVCardFragment, (CrashHelper) this.dclCommonsComponentImpl.provideCrashHelperProvider.get());
            BaseFragment_MembersInjector.injectNavigationListener(addEditSVCardFragment, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclCommonsComponentImpl.dclNavigationComponent.provideNavigationListener()));
            BaseFragment_MembersInjector.injectScreenReporter(addEditSVCardFragment, Optional.empty());
            BaseFragment_MembersInjector.injectScreenReporterLifecycleObserver(addEditSVCardFragment, screenReporterLifecycleObserver());
            BaseFragment_MembersInjector.injectAndroidInjector(addEditSVCardFragment, dispatchingAndroidInjectorOfObject());
            AddEditSVCardFragment_MembersInjector.injectPayViewModelFactory(addEditSVCardFragment, (PaymentViewModelFactory) this.dclCommonsComponentImpl.providePaymentsViewModelFactoryProvider.get());
            AddEditSVCardFragment_MembersInjector.injectViewModelFactory(addEditSVCardFragment, (ViewModelProvider.Factory) this.dclCommonsComponentImpl.provideViewModelFactoryProvider.get());
            return addEditSVCardFragment;
        }

        private PaymentCheckoutFragment injectPaymentCheckoutFragment(PaymentCheckoutFragment paymentCheckoutFragment) {
            BaseFragment_MembersInjector.injectBus(paymentCheckoutFragment, (StickyEventBus) this.dclCommonsComponentImpl.provideStickyBusProvider.get());
            BaseFragment_MembersInjector.injectAnalyticsHelper(paymentCheckoutFragment, (AnalyticsHelper) this.dclCommonsComponentImpl.provideAnalyticsHelperProvider.get());
            BaseFragment_MembersInjector.injectAuthenticationManager(paymentCheckoutFragment, (AuthenticationManager) this.dclCommonsComponentImpl.provideAuthenticationManagerProvider.get());
            BaseFragment_MembersInjector.injectCrashHelper(paymentCheckoutFragment, (CrashHelper) this.dclCommonsComponentImpl.provideCrashHelperProvider.get());
            BaseFragment_MembersInjector.injectNavigationListener(paymentCheckoutFragment, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclCommonsComponentImpl.dclNavigationComponent.provideNavigationListener()));
            BaseFragment_MembersInjector.injectScreenReporter(paymentCheckoutFragment, Optional.empty());
            BaseFragment_MembersInjector.injectScreenReporterLifecycleObserver(paymentCheckoutFragment, screenReporterLifecycleObserver());
            BaseFragment_MembersInjector.injectAndroidInjector(paymentCheckoutFragment, dispatchingAndroidInjectorOfObject());
            PaymentCheckoutFragment_MembersInjector.injectViewModelFactory(paymentCheckoutFragment, (PaymentViewModelFactory) this.dclCommonsComponentImpl.providePaymentsViewModelFactoryProvider.get());
            return paymentCheckoutFragment;
        }

        private PaymentCompactFragment injectPaymentCompactFragment(PaymentCompactFragment paymentCompactFragment) {
            BaseFragment_MembersInjector.injectBus(paymentCompactFragment, (StickyEventBus) this.dclCommonsComponentImpl.provideStickyBusProvider.get());
            BaseFragment_MembersInjector.injectAnalyticsHelper(paymentCompactFragment, (AnalyticsHelper) this.dclCommonsComponentImpl.provideAnalyticsHelperProvider.get());
            BaseFragment_MembersInjector.injectAuthenticationManager(paymentCompactFragment, (AuthenticationManager) this.dclCommonsComponentImpl.provideAuthenticationManagerProvider.get());
            BaseFragment_MembersInjector.injectCrashHelper(paymentCompactFragment, (CrashHelper) this.dclCommonsComponentImpl.provideCrashHelperProvider.get());
            BaseFragment_MembersInjector.injectNavigationListener(paymentCompactFragment, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclCommonsComponentImpl.dclNavigationComponent.provideNavigationListener()));
            BaseFragment_MembersInjector.injectScreenReporter(paymentCompactFragment, Optional.empty());
            BaseFragment_MembersInjector.injectScreenReporterLifecycleObserver(paymentCompactFragment, screenReporterLifecycleObserver());
            BaseFragment_MembersInjector.injectAndroidInjector(paymentCompactFragment, dispatchingAndroidInjectorOfObject());
            PaymentCompactFragment_MembersInjector.injectViewModelFactory(paymentCompactFragment, (PaymentViewModelFactory) this.dclCommonsComponentImpl.providePaymentsViewModelFactoryProvider.get());
            return paymentCompactFragment;
        }

        private PaymentOneClickFragment injectPaymentOneClickFragment(PaymentOneClickFragment paymentOneClickFragment) {
            BaseFragment_MembersInjector.injectBus(paymentOneClickFragment, (StickyEventBus) this.dclCommonsComponentImpl.provideStickyBusProvider.get());
            BaseFragment_MembersInjector.injectAnalyticsHelper(paymentOneClickFragment, (AnalyticsHelper) this.dclCommonsComponentImpl.provideAnalyticsHelperProvider.get());
            BaseFragment_MembersInjector.injectAuthenticationManager(paymentOneClickFragment, (AuthenticationManager) this.dclCommonsComponentImpl.provideAuthenticationManagerProvider.get());
            BaseFragment_MembersInjector.injectCrashHelper(paymentOneClickFragment, (CrashHelper) this.dclCommonsComponentImpl.provideCrashHelperProvider.get());
            BaseFragment_MembersInjector.injectNavigationListener(paymentOneClickFragment, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclCommonsComponentImpl.dclNavigationComponent.provideNavigationListener()));
            BaseFragment_MembersInjector.injectScreenReporter(paymentOneClickFragment, Optional.empty());
            BaseFragment_MembersInjector.injectScreenReporterLifecycleObserver(paymentOneClickFragment, screenReporterLifecycleObserver());
            BaseFragment_MembersInjector.injectAndroidInjector(paymentOneClickFragment, dispatchingAndroidInjectorOfObject());
            PaymentOneClickFragment_MembersInjector.injectViewModelFactory(paymentOneClickFragment, (PaymentViewModelFactory) this.dclCommonsComponentImpl.providePaymentsViewModelFactoryProvider.get());
            return paymentOneClickFragment;
        }

        private PaymentDetailsFragment injectPaymentDetailsFragment(PaymentDetailsFragment paymentDetailsFragment) {
            BaseFragment_MembersInjector.injectBus(paymentDetailsFragment, (StickyEventBus) this.dclCommonsComponentImpl.provideStickyBusProvider.get());
            BaseFragment_MembersInjector.injectAnalyticsHelper(paymentDetailsFragment, (AnalyticsHelper) this.dclCommonsComponentImpl.provideAnalyticsHelperProvider.get());
            BaseFragment_MembersInjector.injectAuthenticationManager(paymentDetailsFragment, (AuthenticationManager) this.dclCommonsComponentImpl.provideAuthenticationManagerProvider.get());
            BaseFragment_MembersInjector.injectCrashHelper(paymentDetailsFragment, (CrashHelper) this.dclCommonsComponentImpl.provideCrashHelperProvider.get());
            BaseFragment_MembersInjector.injectNavigationListener(paymentDetailsFragment, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclCommonsComponentImpl.dclNavigationComponent.provideNavigationListener()));
            BaseFragment_MembersInjector.injectScreenReporter(paymentDetailsFragment, Optional.empty());
            BaseFragment_MembersInjector.injectScreenReporterLifecycleObserver(paymentDetailsFragment, screenReporterLifecycleObserver());
            BaseFragment_MembersInjector.injectAndroidInjector(paymentDetailsFragment, dispatchingAndroidInjectorOfObject());
            PaymentDetailsFragment_MembersInjector.injectPayViewModelFactory(paymentDetailsFragment, (PaymentViewModelFactory) this.dclCommonsComponentImpl.providePaymentsViewModelFactoryProvider.get());
            return paymentDetailsFragment;
        }

        private StoredValueFragment injectStoredValueFragment(StoredValueFragment storedValueFragment) {
            BaseFragment_MembersInjector.injectBus(storedValueFragment, (StickyEventBus) this.dclCommonsComponentImpl.provideStickyBusProvider.get());
            BaseFragment_MembersInjector.injectAnalyticsHelper(storedValueFragment, (AnalyticsHelper) this.dclCommonsComponentImpl.provideAnalyticsHelperProvider.get());
            BaseFragment_MembersInjector.injectAuthenticationManager(storedValueFragment, (AuthenticationManager) this.dclCommonsComponentImpl.provideAuthenticationManagerProvider.get());
            BaseFragment_MembersInjector.injectCrashHelper(storedValueFragment, (CrashHelper) this.dclCommonsComponentImpl.provideCrashHelperProvider.get());
            BaseFragment_MembersInjector.injectNavigationListener(storedValueFragment, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclCommonsComponentImpl.dclNavigationComponent.provideNavigationListener()));
            BaseFragment_MembersInjector.injectScreenReporter(storedValueFragment, Optional.empty());
            BaseFragment_MembersInjector.injectScreenReporterLifecycleObserver(storedValueFragment, screenReporterLifecycleObserver());
            BaseFragment_MembersInjector.injectAndroidInjector(storedValueFragment, dispatchingAndroidInjectorOfObject());
            StoredValueFragment_MembersInjector.injectViewModelFactory(storedValueFragment, (PaymentViewModelFactory) this.dclCommonsComponentImpl.providePaymentsViewModelFactoryProvider.get());
            return storedValueFragment;
        }

        private AddEditAddressCompactFragment injectAddEditAddressCompactFragment(AddEditAddressCompactFragment addEditAddressCompactFragment) {
            BaseFragment_MembersInjector.injectBus(addEditAddressCompactFragment, (StickyEventBus) this.dclCommonsComponentImpl.provideStickyBusProvider.get());
            BaseFragment_MembersInjector.injectAnalyticsHelper(addEditAddressCompactFragment, (AnalyticsHelper) this.dclCommonsComponentImpl.provideAnalyticsHelperProvider.get());
            BaseFragment_MembersInjector.injectAuthenticationManager(addEditAddressCompactFragment, (AuthenticationManager) this.dclCommonsComponentImpl.provideAuthenticationManagerProvider.get());
            BaseFragment_MembersInjector.injectCrashHelper(addEditAddressCompactFragment, (CrashHelper) this.dclCommonsComponentImpl.provideCrashHelperProvider.get());
            BaseFragment_MembersInjector.injectNavigationListener(addEditAddressCompactFragment, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclCommonsComponentImpl.dclNavigationComponent.provideNavigationListener()));
            BaseFragment_MembersInjector.injectScreenReporter(addEditAddressCompactFragment, Optional.empty());
            BaseFragment_MembersInjector.injectScreenReporterLifecycleObserver(addEditAddressCompactFragment, screenReporterLifecycleObserver());
            BaseFragment_MembersInjector.injectAndroidInjector(addEditAddressCompactFragment, dispatchingAndroidInjectorOfObject());
            AddEditAddressCompactFragment_MembersInjector.injectPayViewModelFactory(addEditAddressCompactFragment, (PaymentViewModelFactory) this.dclCommonsComponentImpl.providePaymentsViewModelFactoryProvider.get());
            AddEditAddressCompactFragment_MembersInjector.injectViewModelFactory(addEditAddressCompactFragment, (ViewModelProvider.Factory) this.dclCommonsComponentImpl.provideViewModelFactoryProvider.get());
            return addEditAddressCompactFragment;
        }

        private PaymentOptionsFragment injectPaymentOptionsFragment(PaymentOptionsFragment paymentOptionsFragment) {
            BaseFragment_MembersInjector.injectBus(paymentOptionsFragment, (StickyEventBus) this.dclCommonsComponentImpl.provideStickyBusProvider.get());
            BaseFragment_MembersInjector.injectAnalyticsHelper(paymentOptionsFragment, (AnalyticsHelper) this.dclCommonsComponentImpl.provideAnalyticsHelperProvider.get());
            BaseFragment_MembersInjector.injectAuthenticationManager(paymentOptionsFragment, (AuthenticationManager) this.dclCommonsComponentImpl.provideAuthenticationManagerProvider.get());
            BaseFragment_MembersInjector.injectCrashHelper(paymentOptionsFragment, (CrashHelper) this.dclCommonsComponentImpl.provideCrashHelperProvider.get());
            BaseFragment_MembersInjector.injectNavigationListener(paymentOptionsFragment, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclCommonsComponentImpl.dclNavigationComponent.provideNavigationListener()));
            BaseFragment_MembersInjector.injectScreenReporter(paymentOptionsFragment, Optional.empty());
            BaseFragment_MembersInjector.injectScreenReporterLifecycleObserver(paymentOptionsFragment, screenReporterLifecycleObserver());
            BaseFragment_MembersInjector.injectAndroidInjector(paymentOptionsFragment, dispatchingAndroidInjectorOfObject());
            PaymentOptionsFragment_MembersInjector.injectViewModelFactory(paymentOptionsFragment, (PaymentViewModelFactory) this.dclCommonsComponentImpl.providePaymentsViewModelFactoryProvider.get());
            return paymentOptionsFragment;
        }

        private AddressListCompactFragment injectAddressListCompactFragment(AddressListCompactFragment addressListCompactFragment) {
            BaseFragment_MembersInjector.injectBus(addressListCompactFragment, (StickyEventBus) this.dclCommonsComponentImpl.provideStickyBusProvider.get());
            BaseFragment_MembersInjector.injectAnalyticsHelper(addressListCompactFragment, (AnalyticsHelper) this.dclCommonsComponentImpl.provideAnalyticsHelperProvider.get());
            BaseFragment_MembersInjector.injectAuthenticationManager(addressListCompactFragment, (AuthenticationManager) this.dclCommonsComponentImpl.provideAuthenticationManagerProvider.get());
            BaseFragment_MembersInjector.injectCrashHelper(addressListCompactFragment, (CrashHelper) this.dclCommonsComponentImpl.provideCrashHelperProvider.get());
            BaseFragment_MembersInjector.injectNavigationListener(addressListCompactFragment, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclCommonsComponentImpl.dclNavigationComponent.provideNavigationListener()));
            BaseFragment_MembersInjector.injectScreenReporter(addressListCompactFragment, Optional.empty());
            BaseFragment_MembersInjector.injectScreenReporterLifecycleObserver(addressListCompactFragment, screenReporterLifecycleObserver());
            BaseFragment_MembersInjector.injectAndroidInjector(addressListCompactFragment, dispatchingAndroidInjectorOfObject());
            AddressListCompactFragment_MembersInjector.injectPayViewModelFactory(addressListCompactFragment, (PaymentViewModelFactory) this.dclCommonsComponentImpl.providePaymentsViewModelFactoryProvider.get());
            AddressListCompactFragment_MembersInjector.injectViewModelFactory(addressListCompactFragment, (ViewModelProvider.Factory) this.dclCommonsComponentImpl.provideViewModelFactoryProvider.get());
            return addressListCompactFragment;
        }

        private WalletFragment injectWalletFragment(WalletFragment walletFragment) {
            BaseFragment_MembersInjector.injectBus(walletFragment, (StickyEventBus) this.dclCommonsComponentImpl.provideStickyBusProvider.get());
            BaseFragment_MembersInjector.injectAnalyticsHelper(walletFragment, (AnalyticsHelper) this.dclCommonsComponentImpl.provideAnalyticsHelperProvider.get());
            BaseFragment_MembersInjector.injectAuthenticationManager(walletFragment, (AuthenticationManager) this.dclCommonsComponentImpl.provideAuthenticationManagerProvider.get());
            BaseFragment_MembersInjector.injectCrashHelper(walletFragment, (CrashHelper) this.dclCommonsComponentImpl.provideCrashHelperProvider.get());
            BaseFragment_MembersInjector.injectNavigationListener(walletFragment, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclCommonsComponentImpl.dclNavigationComponent.provideNavigationListener()));
            BaseFragment_MembersInjector.injectScreenReporter(walletFragment, Optional.empty());
            BaseFragment_MembersInjector.injectScreenReporterLifecycleObserver(walletFragment, screenReporterLifecycleObserver());
            BaseFragment_MembersInjector.injectAndroidInjector(walletFragment, dispatchingAndroidInjectorOfObject());
            WalletFragment_MembersInjector.injectPayViewModelFactory(walletFragment, (PaymentViewModelFactory) this.dclCommonsComponentImpl.providePaymentsViewModelFactoryProvider.get());
            WalletFragment_MembersInjector.injectViewModelFactory(walletFragment, (ViewModelProvider.Factory) this.dclCommonsComponentImpl.provideViewModelFactoryProvider.get());
            return walletFragment;
        }

        private AddEditSVCardCompactFragment injectAddEditSVCardCompactFragment(AddEditSVCardCompactFragment addEditSVCardCompactFragment) {
            BaseFragment_MembersInjector.injectBus(addEditSVCardCompactFragment, (StickyEventBus) this.dclCommonsComponentImpl.provideStickyBusProvider.get());
            BaseFragment_MembersInjector.injectAnalyticsHelper(addEditSVCardCompactFragment, (AnalyticsHelper) this.dclCommonsComponentImpl.provideAnalyticsHelperProvider.get());
            BaseFragment_MembersInjector.injectAuthenticationManager(addEditSVCardCompactFragment, (AuthenticationManager) this.dclCommonsComponentImpl.provideAuthenticationManagerProvider.get());
            BaseFragment_MembersInjector.injectCrashHelper(addEditSVCardCompactFragment, (CrashHelper) this.dclCommonsComponentImpl.provideCrashHelperProvider.get());
            BaseFragment_MembersInjector.injectNavigationListener(addEditSVCardCompactFragment, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclCommonsComponentImpl.dclNavigationComponent.provideNavigationListener()));
            BaseFragment_MembersInjector.injectScreenReporter(addEditSVCardCompactFragment, Optional.empty());
            BaseFragment_MembersInjector.injectScreenReporterLifecycleObserver(addEditSVCardCompactFragment, screenReporterLifecycleObserver());
            BaseFragment_MembersInjector.injectAndroidInjector(addEditSVCardCompactFragment, dispatchingAndroidInjectorOfObject());
            AddEditSVCardCompactFragment_MembersInjector.injectPayViewModelFactory(addEditSVCardCompactFragment, (PaymentViewModelFactory) this.dclCommonsComponentImpl.providePaymentsViewModelFactoryProvider.get());
            AddEditSVCardCompactFragment_MembersInjector.injectViewModelFactory(addEditSVCardCompactFragment, (ViewModelProvider.Factory) this.dclCommonsComponentImpl.provideViewModelFactoryProvider.get());
            return addEditSVCardCompactFragment;
        }

        private AddEditGiftCardCompactFragment injectAddEditGiftCardCompactFragment(AddEditGiftCardCompactFragment addEditGiftCardCompactFragment) {
            BaseFragment_MembersInjector.injectBus(addEditGiftCardCompactFragment, (StickyEventBus) this.dclCommonsComponentImpl.provideStickyBusProvider.get());
            BaseFragment_MembersInjector.injectAnalyticsHelper(addEditGiftCardCompactFragment, (AnalyticsHelper) this.dclCommonsComponentImpl.provideAnalyticsHelperProvider.get());
            BaseFragment_MembersInjector.injectAuthenticationManager(addEditGiftCardCompactFragment, (AuthenticationManager) this.dclCommonsComponentImpl.provideAuthenticationManagerProvider.get());
            BaseFragment_MembersInjector.injectCrashHelper(addEditGiftCardCompactFragment, (CrashHelper) this.dclCommonsComponentImpl.provideCrashHelperProvider.get());
            BaseFragment_MembersInjector.injectNavigationListener(addEditGiftCardCompactFragment, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclCommonsComponentImpl.dclNavigationComponent.provideNavigationListener()));
            BaseFragment_MembersInjector.injectScreenReporter(addEditGiftCardCompactFragment, Optional.empty());
            BaseFragment_MembersInjector.injectScreenReporterLifecycleObserver(addEditGiftCardCompactFragment, screenReporterLifecycleObserver());
            BaseFragment_MembersInjector.injectAndroidInjector(addEditGiftCardCompactFragment, dispatchingAndroidInjectorOfObject());
            AddEditSVCardCompactFragment_MembersInjector.injectPayViewModelFactory(addEditGiftCardCompactFragment, (PaymentViewModelFactory) this.dclCommonsComponentImpl.providePaymentsViewModelFactoryProvider.get());
            AddEditSVCardCompactFragment_MembersInjector.injectViewModelFactory(addEditGiftCardCompactFragment, (ViewModelProvider.Factory) this.dclCommonsComponentImpl.provideViewModelFactoryProvider.get());
            return addEditGiftCardCompactFragment;
        }

        private SaveDvicFragment injectSaveDvicFragment(SaveDvicFragment saveDvicFragment) {
            BaseFragment_MembersInjector.injectBus(saveDvicFragment, (StickyEventBus) this.dclCommonsComponentImpl.provideStickyBusProvider.get());
            BaseFragment_MembersInjector.injectAnalyticsHelper(saveDvicFragment, (AnalyticsHelper) this.dclCommonsComponentImpl.provideAnalyticsHelperProvider.get());
            BaseFragment_MembersInjector.injectAuthenticationManager(saveDvicFragment, (AuthenticationManager) this.dclCommonsComponentImpl.provideAuthenticationManagerProvider.get());
            BaseFragment_MembersInjector.injectCrashHelper(saveDvicFragment, (CrashHelper) this.dclCommonsComponentImpl.provideCrashHelperProvider.get());
            BaseFragment_MembersInjector.injectNavigationListener(saveDvicFragment, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclCommonsComponentImpl.dclNavigationComponent.provideNavigationListener()));
            BaseFragment_MembersInjector.injectScreenReporter(saveDvicFragment, Optional.empty());
            BaseFragment_MembersInjector.injectScreenReporterLifecycleObserver(saveDvicFragment, screenReporterLifecycleObserver());
            BaseFragment_MembersInjector.injectAndroidInjector(saveDvicFragment, dispatchingAndroidInjectorOfObject());
            SaveDvicFragment_MembersInjector.injectViewModelFactory(saveDvicFragment, (PaymentViewModelFactory) this.dclCommonsComponentImpl.providePaymentsViewModelFactoryProvider.get());
            return saveDvicFragment;
        }
    }

    private static final class DclCommonsActivitySubComponentImpl implements DclCommonsActivitySubComponent {
        private final DclCommonsActivitySubComponentImpl dclCommonsActivitySubComponentImpl = this;
        private final DclCommonsComponentImpl dclCommonsComponentImpl;

        DclCommonsActivitySubComponentImpl(DclCommonsComponentImpl dclCommonsComponentImpl, DclCommonsActivityModule dclCommonsActivityModule) {
            this.dclCommonsComponentImpl = dclCommonsComponentImpl;
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsActivitySubComponent
        public void inject(DclBaseActivity dclBaseActivity) {
            injectDclBaseActivity(dclBaseActivity);
        }

        private DclBaseActivity injectDclBaseActivity(DclBaseActivity dclBaseActivity) {
            DclBaseActivity_MembersInjector.injectBannerHelper(dclBaseActivity, this.dclCommonsComponentImpl.provideBannerHelper());
            return dclBaseActivity;
        }
    }

    private static final class HalfStackSubComponentImpl implements HalfStackSubComponent {
        private final DclCommonsComponentImpl dclCommonsComponentImpl;
        private final HalfStackModule halfStackModule;
        private final HalfStackSubComponentImpl halfStackSubComponentImpl = this;

        HalfStackSubComponentImpl(DclCommonsComponentImpl dclCommonsComponentImpl, HalfStackModule halfStackModule) {
            this.dclCommonsComponentImpl = dclCommonsComponentImpl;
            this.halfStackModule = halfStackModule;
        }

        Map<Integer, DelegateAdapter<?, ?>> namedMapOfIntegerAndDelegateAdapterOfAnd() {
            return ImmutableMap.builderWithExpectedSize(8).put(0, HalfStackModule_ProvideTestAdapterContentFactory.provideTestAdapterContent(this.halfStackModule)).put(1, HalfStackModule_ProvideIconDelegateAdapterFactory.provideIconDelegateAdapter(this.halfStackModule)).put(128, HalfStackModule_ProvidePartySelectDelegateAdapterFactory.providePartySelectDelegateAdapter(this.halfStackModule)).put(103, HalfStackModule_ProvideListItemDividerDelegateAdapterFactory.provideListItemDividerDelegateAdapter(this.halfStackModule)).put(145, HalfStackModule_ProvideTipSelectAdapterFactory.provideTipSelectAdapter(this.halfStackModule)).put(137, HalfStackModule_ProvideTransactionTitlePriceViewFactory.provideTransactionTitlePriceView(this.halfStackModule)).put(185, HalfStackModule_ProvideMagicBandContentViewFactory.provideMagicBandContentView(this.halfStackModule)).put(151, HalfStackModule_ProvidePurchasePinViewDAFactory.providePurchasePinViewDA(this.halfStackModule)).build();
        }

        DclBaseAdapter namedDclBaseAdapter() {
            return HalfStackModule_ProvideHalfStackContentAdapterFactory.provideHalfStackContentAdapter(this.halfStackModule, namedMapOfIntegerAndDelegateAdapterOfAnd(), ApplicationModule_ProvideApplicationContextFactory.provideApplicationContext(this.dclCommonsComponentImpl.applicationModule));
        }

        Map<Integer, DelegateAdapter<?, ?>> namedMapOfIntegerAndDelegateAdapterOfAnd2() {
            return ImmutableMap.of(0, HalfStackModule_ProvideTestAdapterHeaderFactory.provideTestAdapterHeader(this.halfStackModule), 2, HalfStackModule_ProvideHeaderDelegateAdapterFactory.provideHeaderDelegateAdapter(this.halfStackModule), 148, HalfStackModule_ProvideGratuityHeaderAdapterFactory.provideGratuityHeaderAdapter(this.halfStackModule), 137, HalfStackModule_ProvideLabelViewForHeaderFactory.provideLabelViewForHeader(this.halfStackModule));
        }

        DclBaseAdapter namedDclBaseAdapter2() {
            return HalfStackModule_ProvideHalfStackHeaderAdapterFactory.provideHalfStackHeaderAdapter(this.halfStackModule, namedMapOfIntegerAndDelegateAdapterOfAnd2(), ApplicationModule_ProvideApplicationContextFactory.provideApplicationContext(this.dclCommonsComponentImpl.applicationModule));
        }

        Map<Integer, DelegateAdapter<?, ?>> namedMapOfIntegerAndDelegateAdapterOfAnd3() {
            return ImmutableMap.of(0, HalfStackModule_ProvideTestAdapterFooterFactory.provideTestAdapterFooter(this.halfStackModule), 2, HalfStackModule_ProvideFooterDelegateAdapterFactory.provideFooterDelegateAdapter(this.halfStackModule), 127, HalfStackModule_ProvideButtonLayoutDelegateAdapterFactory.provideButtonLayoutDelegateAdapter(this.halfStackModule), 118, HalfStackModule_ProvideBlankSPaceDelegateAdapterFactory.provideBlankSPaceDelegateAdapter(this.halfStackModule));
        }

        DclBaseAdapter namedDclBaseAdapter3() {
            return HalfStackModule_ProvideHalfStackFooterAdapterFactory.provideHalfStackFooterAdapter(this.halfStackModule, namedMapOfIntegerAndDelegateAdapterOfAnd3(), ApplicationModule_ProvideApplicationContextFactory.provideApplicationContext(this.dclCommonsComponentImpl.applicationModule));
        }

        @Override // com.go.disney.disneycruise.di.HalfStackSubComponent
        public void inject(HalfStackDialogFragment halfStackDialogFragment) {
            injectHalfStackDialogFragment(halfStackDialogFragment);
        }

        private HalfStackDialogFragment injectHalfStackDialogFragment(HalfStackDialogFragment halfStackDialogFragment) {
            HalfStackDialogFragment_MembersInjector.injectBannerHelper(halfStackDialogFragment, this.dclCommonsComponentImpl.provideBannerHelper());
            HalfStackDialogFragment_MembersInjector.injectShipConnectivityLiveData(halfStackDialogFragment, this.dclCommonsComponentImpl.provideShipConnectivityLiveData());
            HalfStackDialogFragment_MembersInjector.injectAdapterContent(halfStackDialogFragment, namedDclBaseAdapter());
            HalfStackDialogFragment_MembersInjector.injectAdapterHeader(halfStackDialogFragment, namedDclBaseAdapter2());
            HalfStackDialogFragment_MembersInjector.injectAdapterFooter(halfStackDialogFragment, namedDclBaseAdapter3());
            return halfStackDialogFragment;
        }
    }

    private static final class DclCommonsComponentImpl implements DclCommonsComponent {
        Provider<AESDecryptionHandler> aESDecryptionHandlerProvider;
        Provider<AddStateroomHeaderInterceptor> addStateroomHeaderInterceptorProvider;
        Provider<AdobeAnalyticsHelper> adobeAnalyticsHelperProvider;
        Provider<AdobeNotificationHelper> adobeNotificationHelperProvider;
        Provider<AdobeNotificationTrackingHelper> adobeNotificationTrackingHelperProvider;
        Provider<AdobeNotificationsManager> adobeNotificationsManagerProvider;
        private final AnalyticsModule analyticsModule;
        Provider<ApiHeaderProvider> apiHeaderProvider;
        private final ApplicationModule applicationModule;
        Provider<AtHomeToOnboardDataSource> atHomeToOnboardDataSourceProvider;
        Provider<AuthenticationAnalyticsHelper> authenticationAnalyticsHelperProvider;
        Provider<AuthenticationApiClient> authenticationApiClientProvider;
        Provider<BrazeManager> brazeManagerProvider;
        Provider<BrazeNewRelicAnalytics> brazeNewRelicAnalyticsProvider;
        Provider<BrazeSettings> brazeSettingsProvider;
        Provider<ConsentTokenStorage> consentTokenStorageProvider;
        Provider<CreditCardEntryViewModel> creditCardEntryViewModelProvider;
        private final DclCommonsComponentImpl dclCommonsComponentImpl = this;
        Provider<DclCommonsComponent> dclCommonsComponentProvider;
        Provider<DclCommonsEnvironment> dclCommonsEnvironmentProvider;
        private final DclCommonsModule dclCommonsModule;
        Provider<DclDataStorageImpl> dclDataStorageImplProvider;
        Provider<DclFoundationBaseViewModel> dclFoundationBaseViewModelProvider;
        private final DclNavigationComponent dclNavigationComponent;
        private final DclNetworkModule dclNetworkModule;
        Provider<DclSettings> dclSettingsProvider;
        Provider<GiftCardsEntryViewModel> giftCardsEntryViewModelProvider;
        Provider<GuestData> guestDataProvider;
        Provider<KeyStoreHelper> keyStoreHelperProvider;
        Provider namedMapOfClassOfAndProviderOfViewModelProvider;
        Provider<NetworkConnectionHelper> networkConnectionHelperProvider;
        Provider<NetworkPreferences> networkPreferencesProvider;
        Provider<NewRelicAnalyticsHelper> newRelicAnalyticsHelperProvider;
        Provider<NewRelicDeepLinkHandler> newRelicDeepLinkHandlerProvider;
        Provider<NodePaymentApiClient> nodePaymentApiClientProvider;
        Provider<OneTrustContextStorage> oneTrustContextStorageProvider;
        Provider<PaymentViewModel> paymentViewModelProvider;
        Provider<PaymentsManagerImpl> paymentsManagerImplProvider;
        Provider<PowerSaveModeManager> powerSaveModeManagerProvider;
        Provider<PowerSaveModeReceiver> powerSaveModeReceiverProvider;
        Provider<AnalyticsEnvironment> provideAnalyticsEnvironmentProvider;
        Provider<AnalyticsHelper> provideAnalyticsHelperProvider;
        Provider<SharedPreferences> provideApiHeaderProviderPreferencesProvider;
        Provider<AppMetricsHelper> provideAppMetricsHelperProvider;
        Provider<ParkAppConfiguration> provideApplicationConfigurationProvider;
        Provider<Context> provideApplicationContextProvider;
        Provider<Application> provideApplicationProvider;
        Provider<SharedPreferences> provideAtHomeToOnboardPreferencesProvider;
        Provider<AuthConfig> provideAuthConfigProvider;
        Provider<AuthEnvironment> provideAuthEnvironmentProvider;
        Provider<AuthenticationDataProvider> provideAuthenticationDataProvider;
        Provider<AuthenticationManager> provideAuthenticationManagerProvider;
        Provider<AuthenticatorListener> provideAuthenticatorHandlerProvider;
        Provider<BadgeHelper> provideBadgeHelperProvider;
        Provider<Bus> provideBusProvider;
        Provider<String> provideClientApplicationVersionProvider;
        Provider<CommonDclRouter> provideCommonDclRouterProvider;
        Provider<ConnectivityManager> provideConnectivityManagerProvider;
        Provider<SharedPreferences> provideConsentTokenStoragePreferencesProvider;
        Provider<CoroutineDispatcherProvider> provideCoroutineDispatcherProvider;
        Provider<CrashHelper> provideCrashHelperProvider;
        Provider<ViewModel> provideCreditCardEntryViewModelProvider;
        Provider<CryptoSecurityUtils> provideCryptoSecurityUtilsProvider;
        Provider<SharedPreferences> provideDclDataStoragePreferencesProvider;
        Provider<SharedPreferences> provideDclSettingsPreferencesProvider;
        Provider<DebugProxyInstaller> provideDebugProxyInstallerProvider;
        Provider<DecryptionHandler> provideDecryptionHandlerProvider;
        Provider<CoroutineDispatcher> provideDefaultCoroutineDispatcherProvider;
        Provider<DisneyAccountManager> provideDisneyAccountManagerProvider;
        Provider<ViewModel> provideGiftCardsEntryViewModelProvider;
        Provider<GsonBuilder> provideGsonBuilderProvider;
        Provider<Decoder.GsonDecoder> provideGsonDecoderProvider;
        Provider<GtmConfig> provideGtmConfigProvider;
        Provider<SharedPreferences> provideGtmConfigSharedPreferencesProvider;
        Provider<SharedPreferences> provideGuestDataPreferencesProvider;
        Provider<HttpApiClient> provideHttpApiClientProvider;
        Provider<IBraze> provideIBrazeProvider;
        Provider<InvocationCache> provideInvocationCacheProvider;
        Provider<InvocationCallableFactory> provideInvocationCallableFactoryProvider;
        Provider<KeyGenParameterSpec> provideKeyGenParameterSpecProvider;
        Provider<KeyStore> provideKeyStoreProvider;
        Provider<SharedPreferences> provideNetworkPreferencesProvider;
        Provider<ShipNetworkServiceApiClient> provideNetworkVoyageServiceApiClientProvider;
        Provider<AuthenticationListener> provideNotificationAuthenticationListenerProvider;
        Provider<Cache> provideOkHttpCacheProvider;
        Provider<SharedPreferences> provideOneTrustContextStoragePreferencesProvider;
        Provider<OneTrustHelper> provideOneTrustHelperProvider;
        Provider<OneTrustProfileSyncDelegateHolder> provideOneTrustProfileSyncDelegateHolderProvider;
        Provider<PaymentApiClient> providePaymentApiClient$dpay_ui_releaseProvider;
        Provider<PaymentsManager> providePaymentManager$dpay_ui_releaseProvider;
        Provider<PaymentsEnvironment> providePaymentsEnvironmentProvider;
        Provider<String> providePaymentsURLProvider;
        Provider<PaymentViewModelFactory> providePaymentsViewModelFactoryProvider;
        Provider<ProductsConfiguration> provideProductsConfigurationProvider;
        Provider<ProductsCustomFormattingUtil> provideProductsCustomFormattingUtilProvider;
        Provider<SharedPreferences> provideProxyConfigurationsPreferencesProvider;
        Provider<ProxyFactory> provideProxyFactoryProvider;
        Provider<List<Interceptor>> provideRequestInterceptorsProvider;
        Provider<ResourceProvider> provideResourceProvider;
        Provider<ViewModel> provideRewardsCardEntryViewModelProvider;
        Provider<SharedPreferences> provideSharedPreferencesProvider;
        Provider<ShipNetworkServiceRepository> provideShipNetworkServiceRepositoryProvider;
        Provider<StickyEventBus> provideStickyBusProvider;
        Provider<TagManager> provideTagManagerProvider;
        Provider<UnauthorizedHelper> provideUnauthorizedHelperProvider;
        Provider<ViewModelProvider.Factory> provideViewModelFactoryProvider;
        Provider<SharedPreferences> provideVoyageShipDataPreferencesProvider;
        Provider<String> provideWalletURLProvider;
        Provider<WifiManager> provideWifiManagerProvider;
        Provider<HttpUrlConnectionClientAdapter> providesHttpUrlConnectionClientAdapterProvider;
        Provider<Time> providesTimeProvider;
        Provider<ProxyConfigurations> proxyConfigurationsProvider;
        Provider<RemoteGtmKeysRepeatingStore> remoteGtmKeysRepeatingStoreProvider;
        Provider<RequestIdentifiersInterceptor> requestIdentifiersInterceptorProvider;
        Provider<RequestMetricsAnalytics> requestMetricsAnalyticsProvider;
        Provider<ResourceProviderImpl> resourceProviderImplProvider;
        Provider<ResponseErrorHelper> responseErrorHelperProvider;
        Provider<ResponseErrorInterceptor> responseErrorInterceptorProvider;
        Provider<RetrofitHelper> retrofitHelperProvider;
        Provider<RewardsCardEntryViewModel> rewardsCardEntryViewModelProvider;
        Provider<ShipNetworkViewModel> shipNetworkViewModelProvider;
        Provider<ShipTimeAnalytics> shipTimeAnalyticsProvider;
        Provider<ShipValidationInterceptor> shipValidationInterceptorProvider;
        Provider<Template45PageViewModel> template45PageViewModelProvider;
        Provider<UnauthorizedInterceptor> unauthorizedInterceptorProvider;
        Provider<UniversalNotificationWrapper> universalNotificationWrapperProvider;
        Provider<VoyageNumberHeaderInterceptor> voyageNumberHeaderInterceptorProvider;
        Provider<VoyageShipData> voyageShipDataProvider;

        DclCommonsComponentImpl(DclPaymentsModule dclPaymentsModule, DclCommonsModule dclCommonsModule, ApplicationModule applicationModule, PaymentsUIModule paymentsUIModule, NotificationModule notificationModule, AnalyticsModule analyticsModule, DclNetworkModule dclNetworkModule, DclNavigationComponent dclNavigationComponent) {
            this.applicationModule = applicationModule;
            this.dclCommonsModule = dclCommonsModule;
            this.analyticsModule = analyticsModule;
            this.dclNavigationComponent = dclNavigationComponent;
            this.dclNetworkModule = dclNetworkModule;
            initialize(dclPaymentsModule, dclCommonsModule, applicationModule, paymentsUIModule, notificationModule, analyticsModule, dclNetworkModule, dclNavigationComponent);
            initialize2(dclPaymentsModule, dclCommonsModule, applicationModule, paymentsUIModule, notificationModule, analyticsModule, dclNetworkModule, dclNavigationComponent);
            initialize3(dclPaymentsModule, dclCommonsModule, applicationModule, paymentsUIModule, notificationModule, analyticsModule, dclNetworkModule, dclNavigationComponent);
            initialize4(dclPaymentsModule, dclCommonsModule, applicationModule, paymentsUIModule, notificationModule, analyticsModule, dclNetworkModule, dclNavigationComponent);
            initialize5(dclPaymentsModule, dclCommonsModule, applicationModule, paymentsUIModule, notificationModule, analyticsModule, dclNetworkModule, dclNavigationComponent);
        }

        SharedPreferences namedSharedPreferences() {
            return DclCommonsModule_ProvidePerformancePreferencesFactory.providePerformancePreferences(this.dclCommonsModule, ApplicationModule_ProvideApplicationFactory.provideApplication(this.applicationModule));
        }

        SharedPreferences namedSharedPreferences2() {
            return DclCommonsModule_ProvideNetworkPreferencesFactory.provideNetworkPreferences(this.dclCommonsModule, ApplicationModule_ProvideApplicationFactory.provideApplication(this.applicationModule));
        }

        SharedPreferences namedSharedPreferences3() {
            return DclCommonsModule_ProvideEntryPointPreferencesFactory.provideEntryPointPreferences(this.dclCommonsModule, ApplicationModule_ProvideApplicationFactory.provideApplication(this.applicationModule));
        }

        NewRelicAnalyticsHelper newRelicAnalyticsHelper() {
            return new NewRelicAnalyticsHelper(ApplicationModule_ProvideApplicationConfigurationFactory.provideApplicationConfiguration(this.applicationModule));
        }

        LocationManager locationManager() {
            return DclCommonsModule_ProvideLocationManagerFactory.provideLocationManager(this.dclCommonsModule, ApplicationModule_ProvideApplicationFactory.provideApplication(this.applicationModule));
        }

        NotificationManagerCompat notificationManagerCompat() {
            return DclCommonsModule_ProvideNotificationManagerCompatFactory.provideNotificationManagerCompat(this.dclCommonsModule, ApplicationModule_ProvideApplicationFactory.provideApplication(this.applicationModule));
        }

        SharedPreferences namedSharedPreferences4() {
            return DclCommonsModule_ProvideNotificationPermissionPreferencesFactory.provideNotificationPermissionPreferences(this.dclCommonsModule, ApplicationModule_ProvideApplicationFactory.provideApplication(this.applicationModule));
        }

        SharedPreferences namedSharedPreferences5() {
            return DclCommonsModule_ProvideProxyConfigurationsPreferencesFactory.provideProxyConfigurationsPreferences(this.dclCommonsModule, ApplicationModule_ProvideApplicationFactory.provideApplication(this.applicationModule));
        }

        SharedPreferences namedSharedPreferences6() {
            return DclCommonsModule_ProvideGcmTokenPreferencesFactory.provideGcmTokenPreferences(this.dclCommonsModule, ApplicationModule_ProvideApplicationContextFactory.provideApplicationContext(this.applicationModule), (CryptoSecurityUtils) this.provideCryptoSecurityUtilsProvider.get());
        }

        SharedPreferences namedSharedPreferences7() {
            return DclCommonsModule_ProvideSharedPreferencesFactory.provideSharedPreferences(this.dclCommonsModule, ApplicationModule_ProvideApplicationContextFactory.provideApplicationContext(this.applicationModule));
        }

        SharedPreferences namedSharedPreferences8() {
            return DclCommonsModule_ProvideApiHeaderProviderPreferencesFactory.provideApiHeaderProviderPreferences(this.dclCommonsModule, ApplicationModule_ProvideApplicationFactory.provideApplication(this.applicationModule));
        }

        ResourceProviderImpl resourceProviderImpl() {
            return new ResourceProviderImpl(ApplicationModule_ProvideApplicationContextFactory.provideApplicationContext(this.applicationModule));
        }

        WorkManager workManager() {
            return DclCommonsModule_ProvideWorkManagerFactory.provideWorkManager(this.dclCommonsModule, ApplicationModule_ProvideApplicationFactory.provideApplication(this.applicationModule));
        }

        LaunchTimeMeter launchTimeMeter() {
            return new LaunchTimeMeter(providePerformanceMetricsAnalytics());
        }

        DclViewModelFactory<Template45PageViewModel> dclViewModelFactoryOfTemplate45PageViewModel() {
            return new DclViewModelFactory<>(DoubleCheck.lazy(this.template45PageViewModelProvider));
        }

        AESDecryptionHandler aESDecryptionHandler() {
            return new AESDecryptionHandler(ApplicationModule_ProvideApplicationContextFactory.provideApplicationContext(this.applicationModule));
        }

        Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>> mapOfClassOfAndProviderOfViewModel() {
            return ImmutableMap.of(DclFoundationBaseViewModel.class, this.dclFoundationBaseViewModelProvider, ShipNetworkViewModel.class, this.shipNetworkViewModelProvider);
        }

        DclCommonViewModelFactory dclCommonViewModelFactory() {
            return new DclCommonViewModelFactory(mapOfClassOfAndProviderOfViewModel());
        }

        SharedPreferences namedSharedPreferences9() {
            return DclCommonsModule_ProvideShipTimeCacheFactory.provideShipTimeCache(this.dclCommonsModule, ApplicationModule_ProvideApplicationContextFactory.provideApplicationContext(this.applicationModule));
        }

        SecretConfig secretConfig() {
            return DclCommonsModule_ProvideSecretConfigFactory.provideSecretConfig(this.dclCommonsModule, ApplicationModule_ProvideApplicationContextFactory.provideApplicationContext(this.applicationModule));
        }

        private void initialize(DclPaymentsModule dclPaymentsModule, DclCommonsModule dclCommonsModule, ApplicationModule applicationModule, PaymentsUIModule paymentsUIModule, NotificationModule notificationModule, AnalyticsModule analyticsModule, DclNetworkModule dclNetworkModule, DclNavigationComponent dclNavigationComponent) {
            this.provideApplicationContextProvider = ApplicationModule_ProvideApplicationContextFactory.create(applicationModule);
            Provider<CryptoSecurityUtils> provider = DoubleCheck.provider(DclCommonsModule_ProvideCryptoSecurityUtilsFactory.create(dclCommonsModule, CryptoSecurityUtilsImpl_Factory.create()));
            this.provideCryptoSecurityUtilsProvider = provider;
            this.provideDclSettingsPreferencesProvider = DoubleCheck.provider(DclCommonsModule_ProvideDclSettingsPreferencesFactory.create(dclCommonsModule, this.provideApplicationContextProvider, provider));
            Provider<SharedPreferences> provider2 = DoubleCheck.provider(DclCommonsModule_ProvideGtmConfigSharedPreferencesFactory.create(dclCommonsModule, this.provideApplicationContextProvider, this.provideCryptoSecurityUtilsProvider));
            this.provideGtmConfigSharedPreferencesProvider = provider2;
            RemoteGtmKeysRepeatingStore_Factory remoteGtmKeysRepeatingStore_FactoryCreate = RemoteGtmKeysRepeatingStore_Factory.create(provider2);
            this.remoteGtmKeysRepeatingStoreProvider = remoteGtmKeysRepeatingStore_FactoryCreate;
            this.dclSettingsProvider = DoubleCheck.provider(DclSettings_Factory.create(this.provideDclSettingsPreferencesProvider, remoteGtmKeysRepeatingStore_FactoryCreate));
            Provider<SharedPreferences> provider3 = SingleCheck.provider(DclCommonsModule_ProvideDclDataStoragePreferencesFactory.create(dclCommonsModule, this.provideApplicationContextProvider));
            this.provideDclDataStoragePreferencesProvider = provider3;
            this.dclDataStorageImplProvider = DoubleCheck.provider(DclDataStorageImpl_Factory.create(provider3));
            ApplicationModule_ProvideApplicationFactory applicationModule_ProvideApplicationFactoryCreate = ApplicationModule_ProvideApplicationFactory.create(applicationModule);
            this.provideApplicationProvider = applicationModule_ProvideApplicationFactoryCreate;
            this.provideTagManagerProvider = DclCommonsModule_ProvideTagManagerFactory.create(dclCommonsModule, applicationModule_ProvideApplicationFactoryCreate);
            AESDecryptionHandler_Factory aESDecryptionHandler_FactoryCreate = AESDecryptionHandler_Factory.create(this.provideApplicationContextProvider);
            this.aESDecryptionHandlerProvider = aESDecryptionHandler_FactoryCreate;
            this.provideDecryptionHandlerProvider = DclCommonsModule_ProvideDecryptionHandlerFactory.create(dclCommonsModule, aESDecryptionHandler_FactoryCreate);
            ApplicationModule_ProvideApplicationConfigurationFactory applicationModule_ProvideApplicationConfigurationFactoryCreate = ApplicationModule_ProvideApplicationConfigurationFactory.create(applicationModule);
            this.provideApplicationConfigurationProvider = applicationModule_ProvideApplicationConfigurationFactoryCreate;
            NewRelicAnalyticsHelper_Factory newRelicAnalyticsHelper_FactoryCreate = NewRelicAnalyticsHelper_Factory.create(applicationModule_ProvideApplicationConfigurationFactoryCreate);
            this.newRelicAnalyticsHelperProvider = newRelicAnalyticsHelper_FactoryCreate;
            DclCommonsModule_ProvideAppMetricsHelperFactory dclCommonsModule_ProvideAppMetricsHelperFactoryCreate = DclCommonsModule_ProvideAppMetricsHelperFactory.create(dclCommonsModule, newRelicAnalyticsHelper_FactoryCreate);
            this.provideAppMetricsHelperProvider = dclCommonsModule_ProvideAppMetricsHelperFactoryCreate;
            this.provideGtmConfigProvider = DoubleCheck.provider(DclCommonsModule_ProvideGtmConfigFactory.create(dclCommonsModule, this.provideTagManagerProvider, this.dclSettingsProvider, this.provideApplicationContextProvider, this.provideDecryptionHandlerProvider, dclCommonsModule_ProvideAppMetricsHelperFactoryCreate, this.remoteGtmKeysRepeatingStoreProvider));
            this.responseErrorHelperProvider = DoubleCheck.provider(ResponseErrorHelper_Factory.create());
            this.provideConnectivityManagerProvider = DclCommonsModule_ProvideConnectivityManagerFactory.create(dclCommonsModule, this.provideApplicationProvider);
            DclCommonsModule_ProvideWifiManagerFactory dclCommonsModule_ProvideWifiManagerFactoryCreate = DclCommonsModule_ProvideWifiManagerFactory.create(dclCommonsModule, this.provideApplicationProvider);
            this.provideWifiManagerProvider = dclCommonsModule_ProvideWifiManagerFactoryCreate;
            this.networkConnectionHelperProvider = DoubleCheck.provider(NetworkConnectionHelper_Factory.create(this.provideConnectivityManagerProvider, dclCommonsModule_ProvideWifiManagerFactoryCreate, this.provideGtmConfigProvider));
            this.provideOkHttpCacheProvider = DclCommonsModule_ProvideOkHttpCacheFactory.create(dclCommonsModule, this.provideApplicationProvider);
            DclCommonsModule_ProvideProxyConfigurationsPreferencesFactory dclCommonsModule_ProvideProxyConfigurationsPreferencesFactoryCreate = DclCommonsModule_ProvideProxyConfigurationsPreferencesFactory.create(dclCommonsModule, this.provideApplicationProvider);
            this.provideProxyConfigurationsPreferencesProvider = dclCommonsModule_ProvideProxyConfigurationsPreferencesFactoryCreate;
            this.proxyConfigurationsProvider = ProxyConfigurations_Factory.create(dclCommonsModule_ProvideProxyConfigurationsPreferencesFactoryCreate);
            DclCommonsModule_ProvideNetworkPreferencesFactory dclCommonsModule_ProvideNetworkPreferencesFactoryCreate = DclCommonsModule_ProvideNetworkPreferencesFactory.create(dclCommonsModule, this.provideApplicationProvider);
            this.provideNetworkPreferencesProvider = dclCommonsModule_ProvideNetworkPreferencesFactoryCreate;
            this.networkPreferencesProvider = NetworkPreferences_Factory.create(dclCommonsModule_ProvideNetworkPreferencesFactoryCreate);
        }

        private void initialize2(DclPaymentsModule dclPaymentsModule, DclCommonsModule dclCommonsModule, ApplicationModule applicationModule, PaymentsUIModule paymentsUIModule, NotificationModule notificationModule, AnalyticsModule analyticsModule, DclNetworkModule dclNetworkModule, DclNavigationComponent dclNavigationComponent) {
            DclCommonsModule_ProvideApiHeaderProviderPreferencesFactory dclCommonsModule_ProvideApiHeaderProviderPreferencesFactoryCreate = DclCommonsModule_ProvideApiHeaderProviderPreferencesFactory.create(dclCommonsModule, this.provideApplicationProvider);
            this.provideApiHeaderProviderPreferencesProvider = dclCommonsModule_ProvideApiHeaderProviderPreferencesFactoryCreate;
            this.apiHeaderProvider = ApiHeaderProvider_Factory.create(dclCommonsModule_ProvideApiHeaderProviderPreferencesFactoryCreate);
            RequestMetricsAnalytics_Factory requestMetricsAnalytics_FactoryCreate = RequestMetricsAnalytics_Factory.create(this.provideAppMetricsHelperProvider);
            this.requestMetricsAnalyticsProvider = requestMetricsAnalytics_FactoryCreate;
            this.requestIdentifiersInterceptorProvider = RequestIdentifiersInterceptor_Factory.create(this.apiHeaderProvider, requestMetricsAnalytics_FactoryCreate, this.provideGtmConfigProvider);
            this.provideGuestDataPreferencesProvider = DclCommonsModule_ProvideGuestDataPreferencesFactory.create(dclCommonsModule, this.provideApplicationContextProvider);
            this.provideKeyStoreProvider = DclCommonsModule_ProvideKeyStoreFactory.create(dclCommonsModule);
            DclCommonsModule_ProvideKeyGenParameterSpecFactory dclCommonsModule_ProvideKeyGenParameterSpecFactoryCreate = DclCommonsModule_ProvideKeyGenParameterSpecFactory.create(dclCommonsModule);
            this.provideKeyGenParameterSpecProvider = dclCommonsModule_ProvideKeyGenParameterSpecFactoryCreate;
            KeyStoreHelper_Factory keyStoreHelper_FactoryCreate = KeyStoreHelper_Factory.create(this.provideKeyStoreProvider, dclCommonsModule_ProvideKeyGenParameterSpecFactoryCreate, this.provideAppMetricsHelperProvider);
            this.keyStoreHelperProvider = keyStoreHelper_FactoryCreate;
            Provider<GuestData> provider = DoubleCheck.provider(GuestData_Factory.create(this.provideGuestDataPreferencesProvider, keyStoreHelper_FactoryCreate, this.provideAppMetricsHelperProvider));
            this.guestDataProvider = provider;
            this.addStateroomHeaderInterceptorProvider = AddStateroomHeaderInterceptor_Factory.create(provider);
            DclCommonsModule_ProvideVoyageShipDataPreferencesFactory dclCommonsModule_ProvideVoyageShipDataPreferencesFactoryCreate = DclCommonsModule_ProvideVoyageShipDataPreferencesFactory.create(dclCommonsModule, this.provideApplicationContextProvider);
            this.provideVoyageShipDataPreferencesProvider = dclCommonsModule_ProvideVoyageShipDataPreferencesFactoryCreate;
            Provider<VoyageShipData> provider2 = DoubleCheck.provider(VoyageShipData_Factory.create(dclCommonsModule_ProvideVoyageShipDataPreferencesFactoryCreate));
            this.voyageShipDataProvider = provider2;
            this.voyageNumberHeaderInterceptorProvider = VoyageNumberHeaderInterceptor_Factory.create(provider2);
            DclNetworkModule_ProvideUnauthorizedHelperFactory dclNetworkModule_ProvideUnauthorizedHelperFactoryCreate = DclNetworkModule_ProvideUnauthorizedHelperFactory.create(dclNetworkModule);
            this.provideUnauthorizedHelperProvider = dclNetworkModule_ProvideUnauthorizedHelperFactoryCreate;
            UnauthorizedInterceptor_Factory unauthorizedInterceptor_FactoryCreate = UnauthorizedInterceptor_Factory.create(dclNetworkModule_ProvideUnauthorizedHelperFactoryCreate);
            this.unauthorizedInterceptorProvider = unauthorizedInterceptor_FactoryCreate;
            this.provideRequestInterceptorsProvider = DclCommonsModule_ProvideRequestInterceptorsFactory.create(dclCommonsModule, this.requestIdentifiersInterceptorProvider, this.addStateroomHeaderInterceptorProvider, this.voyageNumberHeaderInterceptorProvider, unauthorizedInterceptor_FactoryCreate);
            this.responseErrorInterceptorProvider = ResponseErrorInterceptor_Factory.create(this.responseErrorHelperProvider);
            ShipValidationInterceptor_Factory shipValidationInterceptor_FactoryCreate = ShipValidationInterceptor_Factory.create(this.networkConnectionHelperProvider, this.guestDataProvider);
            this.shipValidationInterceptorProvider = shipValidationInterceptor_FactoryCreate;
            this.retrofitHelperProvider = DoubleCheck.provider(RetrofitHelper_Factory.create(this.provideApplicationConfigurationProvider, this.provideGtmConfigProvider, this.provideOkHttpCacheProvider, this.networkConnectionHelperProvider, this.proxyConfigurationsProvider, this.networkPreferencesProvider, this.provideRequestInterceptorsProvider, this.responseErrorInterceptorProvider, shipValidationInterceptor_FactoryCreate));
            PowerSaveModeReceiver_Factory powerSaveModeReceiver_FactoryCreate = PowerSaveModeReceiver_Factory.create(this.provideAppMetricsHelperProvider);
            this.powerSaveModeReceiverProvider = powerSaveModeReceiver_FactoryCreate;
            this.powerSaveModeManagerProvider = DoubleCheck.provider(PowerSaveModeManager_Factory.create(powerSaveModeReceiver_FactoryCreate));
            this.adobeNotificationsManagerProvider = DoubleCheck.provider(AdobeNotificationsManager_Factory.create(this.provideApplicationProvider));
            this.provideIBrazeProvider = DoubleCheck.provider(NotificationModule_ProvideIBrazeFactory.create(notificationModule, this.provideApplicationContextProvider));
            BrazeNewRelicAnalytics_Factory brazeNewRelicAnalytics_FactoryCreate = BrazeNewRelicAnalytics_Factory.create(this.newRelicAnalyticsHelperProvider);
            this.brazeNewRelicAnalyticsProvider = brazeNewRelicAnalytics_FactoryCreate;
            this.brazeManagerProvider = DoubleCheck.provider(BrazeManager_Factory.create(this.provideIBrazeProvider, brazeNewRelicAnalytics_FactoryCreate));
        }

        private void initialize3(DclPaymentsModule dclPaymentsModule, DclCommonsModule dclCommonsModule, ApplicationModule applicationModule, PaymentsUIModule paymentsUIModule, NotificationModule notificationModule, AnalyticsModule analyticsModule, DclNetworkModule dclNetworkModule, DclNavigationComponent dclNavigationComponent) {
            Provider<AdobeNotificationHelper> provider = DoubleCheck.provider(AdobeNotificationHelper_Factory.create());
            this.adobeNotificationHelperProvider = provider;
            this.universalNotificationWrapperProvider = DoubleCheck.provider(UniversalNotificationWrapper_Factory.create(this.provideApplicationProvider, this.brazeManagerProvider, provider));
            this.brazeSettingsProvider = DoubleCheck.provider(BrazeSettings_Factory.create(this.provideApplicationConfigurationProvider, this.provideApplicationContextProvider));
            NewRelicDeepLinkHandler_Factory newRelicDeepLinkHandler_FactoryCreate = NewRelicDeepLinkHandler_Factory.create(this.provideAppMetricsHelperProvider);
            this.newRelicDeepLinkHandlerProvider = newRelicDeepLinkHandler_FactoryCreate;
            this.provideCommonDclRouterProvider = DoubleCheck.provider(DclCommonsModule_ProvideCommonDclRouterFactory.create(dclCommonsModule, this.guestDataProvider, newRelicDeepLinkHandler_FactoryCreate));
            this.provideNotificationAuthenticationListenerProvider = DoubleCheck.provider(NotificationModule_ProvideNotificationAuthenticationListenerFactory.create(notificationModule, this.universalNotificationWrapperProvider));
            ApplicationModule_ProvideSharedPreferencesFactory applicationModule_ProvideSharedPreferencesFactoryCreate = ApplicationModule_ProvideSharedPreferencesFactory.create(applicationModule, this.provideApplicationContextProvider);
            this.provideSharedPreferencesProvider = applicationModule_ProvideSharedPreferencesFactoryCreate;
            this.template45PageViewModelProvider = Template45PageViewModel_Factory.create(applicationModule_ProvideSharedPreferencesFactoryCreate);
            Provider<BadgeHelper> provider2 = DoubleCheck.provider(DclCommonsModule_ProvideBadgeHelperFactory.create(dclCommonsModule));
            this.provideBadgeHelperProvider = provider2;
            this.dclFoundationBaseViewModelProvider = DclFoundationBaseViewModel_Factory.create(provider2, this.provideAppMetricsHelperProvider);
            Provider<ShipNetworkServiceApiClient> provider3 = DoubleCheck.provider(DclCommonsModule_ProvideNetworkVoyageServiceApiClientFactory.create(dclCommonsModule, this.retrofitHelperProvider, this.guestDataProvider, this.provideApplicationContextProvider));
            this.provideNetworkVoyageServiceApiClientProvider = provider3;
            this.provideShipNetworkServiceRepositoryProvider = DoubleCheck.provider(DclCommonsModule_ProvideShipNetworkServiceRepositoryFactory.create(dclCommonsModule, provider3));
            this.dclCommonsComponentProvider = InstanceFactory.create(this.dclCommonsComponentImpl);
            this.provideDefaultCoroutineDispatcherProvider = DoubleCheck.provider(CommonsModule_ProvideDefaultCoroutineDispatcherFactory.create());
            ShipTimeAnalytics_Factory shipTimeAnalytics_FactoryCreate = ShipTimeAnalytics_Factory.create(this.provideAppMetricsHelperProvider);
            this.shipTimeAnalyticsProvider = shipTimeAnalytics_FactoryCreate;
            this.shipNetworkViewModelProvider = ShipNetworkViewModel_Factory.create(this.provideShipNetworkServiceRepositoryProvider, this.provideGtmConfigProvider, this.networkConnectionHelperProvider, this.dclCommonsComponentProvider, this.provideDefaultCoroutineDispatcherProvider, shipTimeAnalytics_FactoryCreate, this.guestDataProvider, this.provideApplicationProvider);
            this.provideCoroutineDispatcherProvider = DoubleCheck.provider(DclCommonsModule_ProvideCoroutineDispatcherProviderFactory.create(dclCommonsModule));
            DclCommonsModule_ProvideAtHomeToOnboardPreferencesFactory dclCommonsModule_ProvideAtHomeToOnboardPreferencesFactoryCreate = DclCommonsModule_ProvideAtHomeToOnboardPreferencesFactory.create(dclCommonsModule, this.provideApplicationContextProvider, this.provideCryptoSecurityUtilsProvider);
            this.provideAtHomeToOnboardPreferencesProvider = dclCommonsModule_ProvideAtHomeToOnboardPreferencesFactoryCreate;
            this.atHomeToOnboardDataSourceProvider = DoubleCheck.provider(AtHomeToOnboardDataSource_Factory.create(dclCommonsModule_ProvideAtHomeToOnboardPreferencesFactoryCreate));
            this.provideDebugProxyInstallerProvider = DoubleCheck.provider(DclCommonsModule_ProvideDebugProxyInstallerFactory.create(dclCommonsModule, this.provideApplicationConfigurationProvider, this.proxyConfigurationsProvider));
            Provider<OneTrustProfileSyncDelegateHolder> provider4 = DoubleCheck.provider(DclCommonsModule_ProvideOneTrustProfileSyncDelegateHolderFactory.create(dclCommonsModule));
            this.provideOneTrustProfileSyncDelegateHolderProvider = provider4;
            this.provideOneTrustHelperProvider = DoubleCheck.provider(DclCommonsModule_ProvideOneTrustHelperFactory.create(dclCommonsModule, this.provideApplicationContextProvider, this.provideApplicationConfigurationProvider, this.provideDebugProxyInstallerProvider, provider4));
            DclCommonsModule_ProvideConsentTokenStoragePreferencesFactory dclCommonsModule_ProvideConsentTokenStoragePreferencesFactoryCreate = DclCommonsModule_ProvideConsentTokenStoragePreferencesFactory.create(dclCommonsModule, this.provideApplicationContextProvider);
            this.provideConsentTokenStoragePreferencesProvider = dclCommonsModule_ProvideConsentTokenStoragePreferencesFactoryCreate;
            this.consentTokenStorageProvider = DoubleCheck.provider(ConsentTokenStorage_Factory.create(dclCommonsModule_ProvideConsentTokenStoragePreferencesFactoryCreate, this.keyStoreHelperProvider, this.provideAppMetricsHelperProvider));
            this.provideOneTrustContextStoragePreferencesProvider = DclCommonsModule_ProvideOneTrustContextStoragePreferencesFactory.create(dclCommonsModule, this.provideApplicationContextProvider);
        }

        private void initialize4(DclPaymentsModule dclPaymentsModule, DclCommonsModule dclCommonsModule, ApplicationModule applicationModule, PaymentsUIModule paymentsUIModule, NotificationModule notificationModule, AnalyticsModule analyticsModule, DclNetworkModule dclNetworkModule, DclNavigationComponent dclNavigationComponent) {
            this.oneTrustContextStorageProvider = DoubleCheck.provider(OneTrustContextStorage_Factory.create(this.provideOneTrustContextStoragePreferencesProvider));
            Provider<Bus> provider = DoubleCheck.provider(CommonsModule_ProvideBusFactory.create());
            this.provideBusProvider = provider;
            this.provideStickyBusProvider = DoubleCheck.provider(CommonsModule_ProvideStickyBusFactory.create(provider));
            Provider<InvocationCache> provider2 = DoubleCheck.provider(DclPaymentsModule_ProvideInvocationCacheFactory.create(dclPaymentsModule));
            this.provideInvocationCacheProvider = provider2;
            Provider<InvocationCallableFactory> provider3 = DoubleCheck.provider(DclPaymentsModule_ProvideInvocationCallableFactoryFactory.create(dclPaymentsModule, this.provideStickyBusProvider, provider2));
            this.provideInvocationCallableFactoryProvider = provider3;
            this.provideProxyFactoryProvider = DoubleCheck.provider(DclPaymentsModule_ProvideProxyFactoryFactory.create(dclPaymentsModule, provider3));
            this.providesHttpUrlConnectionClientAdapterProvider = DoubleCheck.provider(DclPaymentsModule_ProvidesHttpUrlConnectionClientAdapterFactory.create(dclPaymentsModule));
            DclCommonsModule_ProvideGsonBuilderFactory dclCommonsModule_ProvideGsonBuilderFactoryCreate = DclCommonsModule_ProvideGsonBuilderFactory.create(dclCommonsModule);
            this.provideGsonBuilderProvider = dclCommonsModule_ProvideGsonBuilderFactoryCreate;
            DclCommonsModule_ProvideGsonDecoderFactory dclCommonsModule_ProvideGsonDecoderFactoryCreate = DclCommonsModule_ProvideGsonDecoderFactory.create(dclCommonsModule, dclCommonsModule_ProvideGsonBuilderFactoryCreate);
            this.provideGsonDecoderProvider = dclCommonsModule_ProvideGsonDecoderFactoryCreate;
            this.provideHttpApiClientProvider = DoubleCheck.provider(DclPaymentsModule_ProvideHttpApiClientFactory.create(dclPaymentsModule, this.providesHttpUrlConnectionClientAdapterProvider, dclCommonsModule_ProvideGsonDecoderFactoryCreate));
            ResourceProviderImpl_Factory resourceProviderImpl_FactoryCreate = ResourceProviderImpl_Factory.create(this.provideApplicationContextProvider);
            this.resourceProviderImplProvider = resourceProviderImpl_FactoryCreate;
            DclCommonsModule_ProvideResourceProviderFactory dclCommonsModule_ProvideResourceProviderFactoryCreate = DclCommonsModule_ProvideResourceProviderFactory.create(dclCommonsModule, resourceProviderImpl_FactoryCreate);
            this.provideResourceProvider = dclCommonsModule_ProvideResourceProviderFactoryCreate;
            DclCommonsEnvironment_Factory dclCommonsEnvironment_FactoryCreate = DclCommonsEnvironment_Factory.create(this.provideApplicationConfigurationProvider, dclCommonsModule_ProvideResourceProviderFactoryCreate);
            this.dclCommonsEnvironmentProvider = dclCommonsEnvironment_FactoryCreate;
            Provider<PaymentsEnvironment> provider4 = DoubleCheck.provider(DclPaymentsModule_ProvidePaymentsEnvironmentFactory.create(dclPaymentsModule, dclCommonsEnvironment_FactoryCreate));
            this.providePaymentsEnvironmentProvider = provider4;
            this.providePaymentsURLProvider = PaymentsUIModule_ProvidePaymentsURLFactory.create(paymentsUIModule, provider4, this.aESDecryptionHandlerProvider);
            this.provideWalletURLProvider = PaymentsUIModule_ProvideWalletURLFactory.create(paymentsUIModule, this.providePaymentsEnvironmentProvider, this.aESDecryptionHandlerProvider);
            PaymentsUIModule_ProvideClientApplicationVersionFactory paymentsUIModule_ProvideClientApplicationVersionFactoryCreate = PaymentsUIModule_ProvideClientApplicationVersionFactory.create(paymentsUIModule, this.provideApplicationConfigurationProvider);
            this.provideClientApplicationVersionProvider = paymentsUIModule_ProvideClientApplicationVersionFactoryCreate;
            NodePaymentApiClient_Factory nodePaymentApiClient_FactoryCreate = NodePaymentApiClient_Factory.create(this.provideHttpApiClientProvider, this.providePaymentsURLProvider, this.provideWalletURLProvider, paymentsUIModule_ProvideClientApplicationVersionFactoryCreate);
            this.nodePaymentApiClientProvider = nodePaymentApiClient_FactoryCreate;
            Provider<PaymentApiClient> provider5 = DoubleCheck.provider(PaymentsUIModule_ProvidePaymentApiClient.dpay_ui_releaseFactory.create(paymentsUIModule, this.provideProxyFactoryProvider, nodePaymentApiClient_FactoryCreate));
            this.providePaymentApiClient$dpay_ui_releaseProvider = provider5;
            PaymentsManagerImpl_Factory paymentsManagerImpl_FactoryCreate = PaymentsManagerImpl_Factory.create(provider5);
            this.paymentsManagerImplProvider = paymentsManagerImpl_FactoryCreate;
            this.providePaymentManager$dpay_ui_releaseProvider = DoubleCheck.provider(PaymentsUIModule_ProvidePaymentManager.dpay_ui_releaseFactory.create(paymentsUIModule, this.provideProxyFactoryProvider, paymentsManagerImpl_FactoryCreate));
            this.provideAnalyticsEnvironmentProvider = DoubleCheck.provider(DclPaymentsModule_ProvideAnalyticsEnvironmentFactory.create(dclPaymentsModule, this.dclCommonsEnvironmentProvider));
            this.provideCrashHelperProvider = DoubleCheck.provider(DclPaymentsModule_ProvideCrashHelperFactory.create(dclPaymentsModule));
            DclPaymentsModule_ProvideProductsConfigurationFactory dclPaymentsModule_ProvideProductsConfigurationFactoryCreate = DclPaymentsModule_ProvideProductsConfigurationFactory.create(dclPaymentsModule);
            this.provideProductsConfigurationProvider = dclPaymentsModule_ProvideProductsConfigurationFactoryCreate;
            this.provideProductsCustomFormattingUtilProvider = DoubleCheck.provider(DclPaymentsModule_ProvideProductsCustomFormattingUtilFactory.create(dclPaymentsModule, dclPaymentsModule_ProvideProductsConfigurationFactoryCreate));
        }

        private void initialize5(DclPaymentsModule dclPaymentsModule, DclCommonsModule dclCommonsModule, ApplicationModule applicationModule, PaymentsUIModule paymentsUIModule, NotificationModule notificationModule, AnalyticsModule analyticsModule, DclNetworkModule dclNetworkModule, DclNavigationComponent dclNavigationComponent) {
            Provider<AdobeAnalyticsHelper> provider = DoubleCheck.provider(AdobeAnalyticsHelper_Factory.create(this.provideAnalyticsEnvironmentProvider, this.provideCrashHelperProvider, this.provideProductsCustomFormattingUtilProvider));
            this.adobeAnalyticsHelperProvider = provider;
            this.provideAnalyticsHelperProvider = DoubleCheck.provider(DclPaymentsModule_ProvideAnalyticsHelperFactory.create(dclPaymentsModule, provider));
            this.provideAuthConfigProvider = DoubleCheck.provider(DclPaymentsModule_ProvideAuthConfigFactory.create(dclPaymentsModule));
            this.provideAuthenticatorHandlerProvider = DoubleCheck.provider(DclPaymentsModule_ProvideAuthenticatorHandlerFactory.create(dclPaymentsModule));
            AuthenticationAnalyticsHelper_Factory authenticationAnalyticsHelper_FactoryCreate = AuthenticationAnalyticsHelper_Factory.create(this.provideCrashHelperProvider);
            this.authenticationAnalyticsHelperProvider = authenticationAnalyticsHelper_FactoryCreate;
            this.provideDisneyAccountManagerProvider = DoubleCheck.provider(DclPaymentsModule_ProvideDisneyAccountManagerFactory.create(dclPaymentsModule, this.provideApplicationContextProvider, this.provideAuthConfigProvider, this.provideAuthenticatorHandlerProvider, authenticationAnalyticsHelper_FactoryCreate));
            Provider<AuthEnvironment> provider2 = DoubleCheck.provider(DclPaymentsModule_ProvideAuthEnvironmentFactory.create(dclPaymentsModule, this.dclCommonsEnvironmentProvider));
            this.provideAuthEnvironmentProvider = provider2;
            this.authenticationApiClientProvider = AuthenticationApiClient_Factory.create(this.provideHttpApiClientProvider, provider2, this.provideAuthConfigProvider);
            Provider<AuthenticationDataProvider> provider3 = DoubleCheck.provider(DclPaymentsModule_ProvideAuthenticationDataProviderFactory.create(dclPaymentsModule));
            this.provideAuthenticationDataProvider = provider3;
            this.provideAuthenticationManagerProvider = DoubleCheck.provider(DclPaymentsModule_ProvideAuthenticationManagerFactory.create(dclPaymentsModule, this.provideApplicationContextProvider, this.provideDisneyAccountManagerProvider, this.provideAuthEnvironmentProvider, this.authenticationApiClientProvider, this.provideAuthenticatorHandlerProvider, provider3));
            PaymentViewModel_Factory paymentViewModel_FactoryCreate = PaymentViewModel_Factory.create(this.provideStickyBusProvider, this.providePaymentManager$dpay_ui_releaseProvider, this.providePaymentsEnvironmentProvider);
            this.paymentViewModelProvider = paymentViewModel_FactoryCreate;
            this.providePaymentsViewModelFactoryProvider = DoubleCheck.provider(PaymentsUIModule_ProvidePaymentsViewModelFactoryFactory.create(paymentsUIModule, paymentViewModel_FactoryCreate));
            this.adobeNotificationTrackingHelperProvider = DoubleCheck.provider(AdobeNotificationTrackingHelper_Factory.create(this.provideAnalyticsHelperProvider));
            this.providesTimeProvider = DoubleCheck.provider(DclPaymentsModule_ProvidesTimeFactory.create(dclPaymentsModule));
            CreditCardEntryViewModel_Factory creditCardEntryViewModel_FactoryCreate = CreditCardEntryViewModel_Factory.create(this.provideStickyBusProvider, this.providePaymentManager$dpay_ui_releaseProvider);
            this.creditCardEntryViewModelProvider = creditCardEntryViewModel_FactoryCreate;
            this.provideCreditCardEntryViewModelProvider = PaymentsUIModule_ProvideCreditCardEntryViewModelFactory.create(paymentsUIModule, creditCardEntryViewModel_FactoryCreate);
            GiftCardsEntryViewModel_Factory giftCardsEntryViewModel_FactoryCreate = GiftCardsEntryViewModel_Factory.create(this.provideStickyBusProvider, this.providePaymentManager$dpay_ui_releaseProvider);
            this.giftCardsEntryViewModelProvider = giftCardsEntryViewModel_FactoryCreate;
            this.provideGiftCardsEntryViewModelProvider = PaymentsUIModule_ProvideGiftCardsEntryViewModelFactory.create(paymentsUIModule, giftCardsEntryViewModel_FactoryCreate);
            RewardsCardEntryViewModel_Factory rewardsCardEntryViewModel_FactoryCreate = RewardsCardEntryViewModel_Factory.create(this.provideStickyBusProvider, this.providePaymentManager$dpay_ui_releaseProvider);
            this.rewardsCardEntryViewModelProvider = rewardsCardEntryViewModel_FactoryCreate;
            this.provideRewardsCardEntryViewModelProvider = PaymentsUIModule_ProvideRewardsCardEntryViewModelFactory.create(paymentsUIModule, rewardsCardEntryViewModel_FactoryCreate);
            MapProviderFactory<Class<? extends ViewModel>, ViewModel> mapProviderFactoryNamedMapOfClassOfAndProviderOfViewModelBuilder = namedMapOfClassOfAndProviderOfViewModelBuilder(dclPaymentsModule, dclCommonsModule, applicationModule, paymentsUIModule, notificationModule, analyticsModule, dclNetworkModule, dclNavigationComponent);
            this.namedMapOfClassOfAndProviderOfViewModelProvider = mapProviderFactoryNamedMapOfClassOfAndProviderOfViewModelBuilder;
            this.provideViewModelFactoryProvider = DoubleCheck.provider(CommonsModule_ProvideViewModelFactoryFactory.create(mapProviderFactoryNamedMapOfClassOfAndProviderOfViewModelBuilder));
        }

        MapProviderFactory<Class<? extends ViewModel>, ViewModel> namedMapOfClassOfAndProviderOfViewModelBuilder(DclPaymentsModule dclPaymentsModule, DclCommonsModule dclCommonsModule, ApplicationModule applicationModule, PaymentsUIModule paymentsUIModule, NotificationModule notificationModule, AnalyticsModule analyticsModule, DclNetworkModule dclNetworkModule, DclNavigationComponent dclNavigationComponent) {
            MapProviderFactory.Builder builder = MapProviderFactory.builder(3);
            builder.put(CreditCardEntryViewModel.class, this.provideCreditCardEntryViewModelProvider);
            builder.put(GiftCardsEntryViewModel.class, this.provideGiftCardsEntryViewModelProvider);
            builder.put(RewardsCardEntryViewModel.class, this.provideRewardsCardEntryViewModelProvider);
            return builder.build();
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public Application provideApplication() {
            return ApplicationModule_ProvideApplicationFactory.provideApplication(this.applicationModule);
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public Context provideApplicationContext() {
            return ApplicationModule_ProvideApplicationContextFactory.provideApplicationContext(this.applicationModule);
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public ParkAppConfiguration provideApplicationConfiguration() {
            return ApplicationModule_ProvideApplicationConfigurationFactory.provideApplicationConfiguration(this.applicationModule);
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public DclSettings provideDclSettings() {
            return (DclSettings) this.dclSettingsProvider.get();
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public DclDataStorage provideDclDataStorage() {
            return (DclDataStorage) this.dclDataStorageImplProvider.get();
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public PerformancePreferences providePerformancePreferences() {
            return new PerformancePreferences(namedSharedPreferences());
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public NetworkPreferences provideNetworkPreferences() {
            return new NetworkPreferences(namedSharedPreferences2());
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public EntryPointPreferences provideEntryPointPreferences() {
            return new EntryPointPreferences(namedSharedPreferences3());
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper provideAdobeAnalyticsHelper() {
            return AnalyticsModule_ProvideAdobeAnalyticsHelperFactory.provideAdobeAnalyticsHelper(this.analyticsModule);
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public AppMetricsHelper provideAppMetricsHelper() {
            return DclCommonsModule_ProvideAppMetricsHelperFactory.provideAppMetricsHelper(this.dclCommonsModule, newRelicAnalyticsHelper());
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public PerformanceMetricsAnalytics providePerformanceMetricsAnalytics() {
            return new PerformanceMetricsAnalytics(provideAppMetricsHelper());
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public GtmConfig provideGtmConfig() {
            return (GtmConfig) this.provideGtmConfigProvider.get();
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public BannerHelper provideBannerHelper() {
            return new BannerHelper(AnalyticsModule_ProvideAdobeAnalyticsHelperFactory.provideAdobeAnalyticsHelper(this.analyticsModule), provideAppMetricsHelper(), provideApiHeaderProvider(), (ResponseErrorHelper) this.responseErrorHelperProvider.get());
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public GpsConnectionHelper provideGpsConnectionHelper() {
            return new GpsConnectionHelper(locationManager());
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public NetworkConnectionHelper provideNetworkConnectionHelper() {
            return (NetworkConnectionHelper) this.networkConnectionHelperProvider.get();
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public NotificationsPermissionHelper provideNotificationsPermissionHelper() {
            return new NotificationsPermissionHelper(notificationManagerCompat(), namedSharedPreferences4());
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public KeyStoreHelper provideKeyStoreHelper() {
            return new KeyStoreHelper(DclCommonsModule_ProvideKeyStoreFactory.provideKeyStore(this.dclCommonsModule), DclCommonsModule_ProvideKeyGenParameterSpecFactory.provideKeyGenParameterSpec(this.dclCommonsModule), provideAppMetricsHelper());
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public CacheControlInterceptor provideCacheControlInterceptor() {
            return new CacheControlInterceptor((NetworkConnectionHelper) this.networkConnectionHelperProvider.get());
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public ProxyConfigurations provideProxyConfigurations() {
            return new ProxyConfigurations(namedSharedPreferences5());
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public RetrofitHelper provideRetrofitHelper() {
            return (RetrofitHelper) this.retrofitHelperProvider.get();
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public FcmTokenData provideFcmTokenData() {
            return new FcmTokenData(namedSharedPreferences6());
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public FcmTokenMigrationEncrypt provideFcmTokenMigrationEncrypt() {
            return new FcmTokenMigrationEncrypt(namedSharedPreferences7());
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public NetworkConnectivityLiveData provideNetworkConnectivityLiveData() {
            return new NetworkConnectivityLiveData(ApplicationModule_ProvideApplicationFactory.provideApplication(this.applicationModule), (NetworkConnectionHelper) this.networkConnectionHelperProvider.get());
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public ShipConnectivityLiveData provideShipConnectivityLiveData() {
            return new ShipConnectivityLiveData(ApplicationModule_ProvideApplicationFactory.provideApplication(this.applicationModule), (NetworkConnectionHelper) this.networkConnectionHelperProvider.get());
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public RefreshSchedulerLiveData provideRefreshSchedulerLiveData() {
            return new RefreshSchedulerLiveData(DclCommonsModule_ProvideMainHandlerFactory.provideMainHandler(this.dclCommonsModule));
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public NotificationsPermissionStatusLiveData provideNotificationsPermissionStatusLiveData() {
            return new NotificationsPermissionStatusLiveData(provideNotificationsPermissionHelper());
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public CacheControl provideCacheControl() {
            return new CacheControl();
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public Executor provideExecutor() {
            return DclCommonsModule_ProvideExecutorFactory.provideExecutor(this.dclCommonsModule);
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public ApiHeaderProvider provideApiHeaderProvider() {
            return new ApiHeaderProvider(namedSharedPreferences8());
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public Navigator.NavigationListener provideNavigationListener() {
            return (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclNavigationComponent.provideNavigationListener());
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public PowerSaveModeManager providePowerSaveModeManager() {
            return (PowerSaveModeManager) this.powerSaveModeManagerProvider.get();
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public AdobeNotificationsManager provideAdobeNotificationsManager() {
            return (AdobeNotificationsManager) this.adobeNotificationsManagerProvider.get();
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public AdobePushNotificationsAnalytics provideAdobePushNotificationsAnalytics() {
            return new AdobePushNotificationsAnalytics(AnalyticsModule_ProvideAdobeAnalyticsHelperFactory.provideAdobeAnalyticsHelper(this.analyticsModule));
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public ResourceProvider provideResourcesProvider() {
            return DclCommonsModule_ProvideResourceProviderFactory.provideResourceProvider(this.dclCommonsModule, resourceProviderImpl());
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public SequenceDetector provideSequenceDetector() {
            return new SequenceDetector();
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public BrazeNewRelicAnalytics provideBrazeNewRelicAnalytics() {
            return new BrazeNewRelicAnalytics(newRelicAnalyticsHelper());
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public UniversalNotificationWrapper provideUniversalNotificationWrapper() {
            return (UniversalNotificationWrapper) this.universalNotificationWrapperProvider.get();
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public BrazeManager provideBrazeManager() {
            return (BrazeManager) this.brazeManagerProvider.get();
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public AdobeNotificationHelper provideAdobeNotificationHelper() {
            return (AdobeNotificationHelper) this.adobeNotificationHelperProvider.get();
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public BrazeSettings provideBrazeSettings() {
            return (BrazeSettings) this.brazeSettingsProvider.get();
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public CommonDclRouter provideCommonDclRouter() {
            return (CommonDclRouter) this.provideCommonDclRouterProvider.get();
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public AuthenticationListener notificationAuthenticationListener() {
            return (AuthenticationListener) this.provideNotificationAuthenticationListenerProvider.get();
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public Intent provideAppTroubleshootingQrIntent() {
            return ApplicationModule_ProvideAppTroubleshootingQrIntentFactory.provideAppTroubleshootingQrIntent(this.applicationModule);
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public Fragment providePrivacyFragment() {
            return ApplicationModule_ProvidePrivacyFragmentFactory.providePrivacyFragment(this.applicationModule);
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public Fragment provideHelpFragment() {
            return ApplicationModule_ProvideHelpFragmentFactory.provideHelpFragment(this.applicationModule);
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public SharedPreferences provideSharedPreferences() {
            ApplicationModule applicationModule = this.applicationModule;
            return ApplicationModule_ProvideSharedPreferencesFactory.provideSharedPreferences(applicationModule, ApplicationModule_ProvideApplicationContextFactory.provideApplicationContext(applicationModule));
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public SharedPreferences provideAtHomeToOnboardSharedPreferences() {
            return DclCommonsModule_ProvideAtHomeToOnboardPreferencesFactory.provideAtHomeToOnboardPreferences(this.dclCommonsModule, ApplicationModule_ProvideApplicationContextFactory.provideApplicationContext(this.applicationModule), (CryptoSecurityUtils) this.provideCryptoSecurityUtilsProvider.get());
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public void inject(DclFragment dclFragment) {
            injectDclFragment(dclFragment);
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public void inject(DclBaseSplashActivity dclBaseSplashActivity) {
            injectDclBaseSplashActivity(dclBaseSplashActivity);
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public void inject(Template45PageFragment template45PageFragment) {
            injectTemplate45PageFragment(template45PageFragment);
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public void inject(AboutAppFragment aboutAppFragment) {
            injectAboutAppFragment(aboutAppFragment);
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public void inject(AboutAppActivity aboutAppActivity) {
            injectAboutAppActivity(aboutAppActivity);
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public void inject(DclBaseActivity dclBaseActivity) {
            injectDclBaseActivity(dclBaseActivity);
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public void inject(PositionInLineTicker positionInLineTicker) {
            injectPositionInLineTicker(positionInLineTicker);
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public NewRelicDeepLinkHandler provideNewRelicDeepLinkHandler() {
            return new NewRelicDeepLinkHandler(provideAppMetricsHelper());
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public GuestData provideGuestData() {
            return (GuestData) this.guestDataProvider.get();
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public DecryptionHandler provideDecryptionHandler() {
            return DclCommonsModule_ProvideDecryptionHandlerFactory.provideDecryptionHandler(this.dclCommonsModule, aESDecryptionHandler());
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public ViewModelProvider.Factory provideViewModelFactory() {
            return dclCommonViewModelFactory();
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public BadgeHelper provideBadgeHelper() {
            return (BadgeHelper) this.provideBadgeHelperProvider.get();
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public CryptoSecurityUtils provideCryptoSecurityUtils() {
            return (CryptoSecurityUtils) this.provideCryptoSecurityUtilsProvider.get();
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public CoroutineDispatcherProvider provideCoroutineDispatcherProvider() {
            return (CoroutineDispatcherProvider) this.provideCoroutineDispatcherProvider.get();
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public VoyageShipData provideVoyageShipData() {
            return (VoyageShipData) this.voyageShipDataProvider.get();
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public AtHomeToOnboardDataSource provideAtHomeToOnboardDataSource() {
            return (AtHomeToOnboardDataSource) this.atHomeToOnboardDataSourceProvider.get();
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public NotificationUserHandler provideBrazeUserHandler() {
            return new NotificationUserHandler((AuthenticationListener) this.provideNotificationAuthenticationListenerProvider.get(), (CoroutineDispatcher) this.provideDefaultCoroutineDispatcherProvider.get());
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public RemoteGtmKeysRepeatingStore provideRemoteGtmKeysRepeatingStore() {
            return new RemoteGtmKeysRepeatingStore((SharedPreferences) this.provideGtmConfigSharedPreferencesProvider.get());
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public UnauthorizedHelper provideUnauthorizedHelper() {
            return DclNetworkModule_ProvideUnauthorizedHelperFactory.provideUnauthorizedHelper(this.dclNetworkModule);
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public ShipTimeCache provideShipTimeCache() {
            return new ShipTimeCache(namedSharedPreferences9());
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public ResponseErrorHelper provideResponseErrorHelper() {
            return (ResponseErrorHelper) this.responseErrorHelperProvider.get();
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public OneTrustHelper provideOneTrustHelper() {
            return (OneTrustHelper) this.provideOneTrustHelperProvider.get();
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public OneTrustProfileSyncDelegateHolder provideOneTrustProfileSyncDelegateHolder() {
            return (OneTrustProfileSyncDelegateHolder) this.provideOneTrustProfileSyncDelegateHolderProvider.get();
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public ConsentTokenStorage provideConsentTokenStorage() {
            return (ConsentTokenStorage) this.consentTokenStorageProvider.get();
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public OneTrustContextStorage provideOneTrustContextStorage() {
            return (OneTrustContextStorage) this.oneTrustContextStorageProvider.get();
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public PaymentsComponent providePaymentsComponent() {
            return new PaymentsComponentImpl(this.dclCommonsComponentImpl);
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public DclCommonsActivitySubComponent plus(DclCommonsActivityModule dclCommonsActivityModule) {
            Preconditions.checkNotNull(dclCommonsActivityModule);
            return new DclCommonsActivitySubComponentImpl(this.dclCommonsComponentImpl, dclCommonsActivityModule);
        }

        @Override // com.go.disney.disneycruise.di.DclCommonsComponent
        public HalfStackSubComponent plus(HalfStackModule halfStackModule) {
            Preconditions.checkNotNull(halfStackModule);
            return new HalfStackSubComponentImpl(this.dclCommonsComponentImpl, halfStackModule);
        }

        private DclFragment injectDclFragment(DclFragment dclFragment) {
            DclFragment_MembersInjector.injectBannerHelper(dclFragment, provideBannerHelper());
            DclFragment_MembersInjector.injectNavigationListener(dclFragment, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclNavigationComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(dclFragment, (VoyageShipData) this.voyageShipDataProvider.get());
            DclFragment_MembersInjector.injectGuestData(dclFragment, (GuestData) this.guestDataProvider.get());
            DclFragment_MembersInjector.injectAppMetricsHelper(dclFragment, provideAppMetricsHelper());
            return dclFragment;
        }

        private DclBaseSplashActivity injectDclBaseSplashActivity(DclBaseSplashActivity dclBaseSplashActivity) {
            DclBaseSplashActivity_MembersInjector.injectGtmConfig(dclBaseSplashActivity, (GtmConfig) this.provideGtmConfigProvider.get());
            DclBaseSplashActivity_MembersInjector.injectGpsConnectionHelper(dclBaseSplashActivity, provideGpsConnectionHelper());
            DclBaseSplashActivity_MembersInjector.injectAdobeAnalyticsHelper(dclBaseSplashActivity, AnalyticsModule_ProvideAdobeAnalyticsHelperFactory.provideAdobeAnalyticsHelper(this.analyticsModule));
            DclBaseSplashActivity_MembersInjector.injectAppMetricsHelper(dclBaseSplashActivity, provideAppMetricsHelper());
            DclBaseSplashActivity_MembersInjector.injectWorkManager(dclBaseSplashActivity, workManager());
            DclBaseSplashActivity_MembersInjector.injectLaunchTimeMeter(dclBaseSplashActivity, launchTimeMeter());
            DclBaseSplashActivity_MembersInjector.injectNetworkConnectionHelper(dclBaseSplashActivity, (NetworkConnectionHelper) this.networkConnectionHelperProvider.get());
            return dclBaseSplashActivity;
        }

        private Template45PageFragment injectTemplate45PageFragment(Template45PageFragment template45PageFragment) {
            DclFragment_MembersInjector.injectBannerHelper(template45PageFragment, provideBannerHelper());
            DclFragment_MembersInjector.injectNavigationListener(template45PageFragment, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclNavigationComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(template45PageFragment, (VoyageShipData) this.voyageShipDataProvider.get());
            DclFragment_MembersInjector.injectGuestData(template45PageFragment, (GuestData) this.guestDataProvider.get());
            DclFragment_MembersInjector.injectAppMetricsHelper(template45PageFragment, provideAppMetricsHelper());
            Template45PageFragment_MembersInjector.injectTemplate45ViewModelFactory(template45PageFragment, dclViewModelFactoryOfTemplate45PageViewModel());
            return template45PageFragment;
        }

        private AboutAppFragment injectAboutAppFragment(AboutAppFragment aboutAppFragment) {
            DclFragment_MembersInjector.injectBannerHelper(aboutAppFragment, provideBannerHelper());
            DclFragment_MembersInjector.injectNavigationListener(aboutAppFragment, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclNavigationComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(aboutAppFragment, (VoyageShipData) this.voyageShipDataProvider.get());
            DclFragment_MembersInjector.injectGuestData(aboutAppFragment, (GuestData) this.guestDataProvider.get());
            DclFragment_MembersInjector.injectAppMetricsHelper(aboutAppFragment, provideAppMetricsHelper());
            AboutAppFragment_MembersInjector.injectAppConfiguration(aboutAppFragment, ApplicationModule_ProvideApplicationConfigurationFactory.provideApplicationConfiguration(this.applicationModule));
            AboutAppFragment_MembersInjector.injectAppSettingsIntent(aboutAppFragment, ApplicationModule_ProvideAppSettingsIntentFactory.provideAppSettingsIntent(this.applicationModule));
            AboutAppFragment_MembersInjector.injectAppTroubleshootingQrIntent(aboutAppFragment, ApplicationModule_ProvideAppTroubleshootingQrIntentFactory.provideAppTroubleshootingQrIntent(this.applicationModule));
            AboutAppFragment_MembersInjector.injectAdobeAnalyticsHelper(aboutAppFragment, AnalyticsModule_ProvideAdobeAnalyticsHelperFactory.provideAdobeAnalyticsHelper(this.analyticsModule));
            AboutAppFragment_MembersInjector.injectFcmTokenData(aboutAppFragment, provideFcmTokenData());
            AboutAppFragment_MembersInjector.injectSequenceDetector(aboutAppFragment, new SequenceDetector());
            return aboutAppFragment;
        }

        private AboutAppActivity injectAboutAppActivity(AboutAppActivity aboutAppActivity) {
            DclBaseActivity_MembersInjector.injectBannerHelper(aboutAppActivity, provideBannerHelper());
            AboutAppActivity_MembersInjector.injectPrivacyFragment(aboutAppActivity, ApplicationModule_ProvidePrivacyFragmentFactory.providePrivacyFragment(this.applicationModule));
            AboutAppActivity_MembersInjector.injectHelpFragment(aboutAppActivity, ApplicationModule_ProvideHelpFragmentFactory.provideHelpFragment(this.applicationModule));
            return aboutAppActivity;
        }

        private DclBaseActivity injectDclBaseActivity(DclBaseActivity dclBaseActivity) {
            DclBaseActivity_MembersInjector.injectBannerHelper(dclBaseActivity, provideBannerHelper());
            return dclBaseActivity;
        }

        private PositionInLineTicker injectPositionInLineTicker(PositionInLineTicker positionInLineTicker) {
            PositionInLineTicker_MembersInjector.injectAppMetricsHelper(positionInLineTicker, provideAppMetricsHelper());
            return positionInLineTicker;
        }
    }
}
