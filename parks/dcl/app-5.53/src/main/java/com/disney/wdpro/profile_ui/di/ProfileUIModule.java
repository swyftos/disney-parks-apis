package com.disney.wdpro.profile_ui.di;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.SharedPrefUserDataStorage;
import com.disney.wdpro.httpclient.authentication.UserDataStorage;
import com.disney.wdpro.midichlorian.InvocationCache;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.authentication.OAuthNotifier;
import com.disney.wdpro.profile_ui.authentication.OneIdAuthenticationDataProvider;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigator;
import com.disney.wdpro.profile_ui.lightbox.LightBoxSession;
import com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager;
import com.disney.wdpro.profile_ui.listeners.ProfileNavigationListener;
import com.disney.wdpro.profile_ui.manager.AffiliationsAnalyticsManager;
import com.disney.wdpro.profile_ui.manager.AffiliationsAnalyticsManagerImpl;
import com.disney.wdpro.profile_ui.manager.CastAsGuestManager;
import com.disney.wdpro.profile_ui.manager.CastAsGuestManagerImpl;
import com.disney.wdpro.profile_ui.manager.LegalRulesService;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.manager.ProfileManagerAsyncApiCalls;
import com.disney.wdpro.profile_ui.manager.ProfileManagerAsyncApiCallsImpl;
import com.disney.wdpro.profile_ui.manager.ProfileManagerImpl;
import com.disney.wdpro.profile_ui.model.AffiliationsCache;
import com.disney.wdpro.profile_ui.model.AffiliationsCacheSharePreferencesImpl;
import com.disney.wdpro.profile_ui.model.AvatarSorter;
import com.disney.wdpro.profile_ui.model.DefaultAvatarSorter;
import com.disney.wdpro.profile_ui.model.MarketingRules;
import com.disney.wdpro.profile_ui.utils.ProfileNewRelicLogger;
import com.disney.wdpro.profile_ui.utils.ProfileOneIdNewRelicLogger;
import com.disney.wdpro.profile_ui.wallet.WalletWebAnalytics;
import com.disney.wdpro.service.business.CastAsGuestApiClient;
import com.disney.wdpro.service.business.CastAsGuestApiClientImpl;
import com.disney.wdpro.service.business.PaymentApiClient;
import com.disney.wdpro.service.business.PaymentApiClientImpl;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.business.UserApiClientImpl;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.squareup.otto.StickyEventBus;
import dagger.Module;
import dagger.Provides;
import java.util.concurrent.TimeUnit;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileUIModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 Y2\u00020\u0001:\u0001YB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J \u0010\u0019\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0007JP\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0007J\u0010\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0007J\u0018\u00103\u001a\u0002042\u0006\u0010\r\u001a\u00020\u000e2\u0006\u00105\u001a\u000206H\u0007J\u0018\u00107\u001a\u0002082\u0006\u0010\r\u001a\u00020\u000e2\u0006\u00109\u001a\u00020:H\u0017J\u0018\u0010;\u001a\u00020<2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020>H\u0007J\u001a\u0010?\u001a\u00020.2\b\u0010@\u001a\u0004\u0018\u00010A2\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J\u001a\u0010B\u001a\u00020\u001d2\b\u0010@\u001a\u0004\u0018\u00010A2\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J\u0018\u0010C\u001a\u00020D2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020FH\u0007J\u0010\u0010G\u001a\u00020*2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010H\u001a\u00020I2\u0006\u0010+\u001a\u00020,H\u0007J\u0018\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020\u000e2\u0006\u0010M\u001a\u00020NH\u0007J\u0010\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020RH\u0007J\u0018\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0007J\u0010\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020TH\u0007¨\u0006Z"}, d2 = {"Lcom/disney/wdpro/profile_ui/di/ProfileUIModule;", "", "()V", "provideAffiliationsCache", "Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;", "context", "Landroid/content/Context;", "provideAuthenticationDataProvider", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;", "lightBoxSession", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxSession;", "provideCastAsGuestApiClient", "Lcom/disney/wdpro/service/business/CastAsGuestApiClient;", "proxyFactory", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "castAsGuestApiClient", "Lcom/disney/wdpro/service/business/CastAsGuestApiClientImpl;", "provideCastAsGuestManager", "Lcom/disney/wdpro/profile_ui/manager/CastAsGuestManager;", "castAsGuestManager", "Lcom/disney/wdpro/profile_ui/manager/CastAsGuestManagerImpl;", "provideDeepLinkNavigationProvider", "Lcom/disney/wdpro/profile_ui/di/ProfileDeepLinkNavigationProvider;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "provideLightBoxSession", "profileEnvironment", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "profileOneIdNewRelicLogger", "Lcom/disney/wdpro/profile_ui/utils/ProfileOneIdNewRelicLogger;", "provideLightBoxSessionManager", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxSessionManager;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "bus", "Lcom/squareup/otto/StickyEventBus;", "oAuthNotifier", "Lcom/disney/wdpro/profile_ui/authentication/OAuthNotifier;", "affiliationsCache", "invocationCache", "Lcom/disney/wdpro/midichlorian/InvocationCache;", "userDataStorage", "Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "profileNewRelicLogger", "Lcom/disney/wdpro/profile_ui/utils/ProfileNewRelicLogger;", "provideMarketingRules", "Lcom/disney/wdpro/profile_ui/model/MarketingRules;", "legalRulesService", "Lcom/disney/wdpro/profile_ui/manager/LegalRulesService;", "providePaymentApiClient", "Lcom/disney/wdpro/service/business/PaymentApiClient;", "paymentApiClient", "Lcom/disney/wdpro/service/business/PaymentApiClientImpl;", "provideProfileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManagerImpl;", "provideProfileManagerAsyncApiCalls", "Lcom/disney/wdpro/profile_ui/manager/ProfileManagerAsyncApiCalls;", "profileManagerAsyncApiCalls", "Lcom/disney/wdpro/profile_ui/manager/ProfileManagerAsyncApiCallsImpl;", "provideProfileNewRelicLogger", "crashHelper", "Lcom/disney/wdpro/analytics/CrashHelper;", "provideProfileOneIdNewRelicLogger", "provideUserApiClient", "Lcom/disney/wdpro/service/business/UserApiClient;", "userApiClient", "Lcom/disney/wdpro/service/business/UserApiClientImpl;", "provideUserDataStorage", "provideWalletWebAnalytics", "Lcom/disney/wdpro/profile_ui/wallet/WalletWebAnalytics;", "providesAffiliationsAnalyticsManager", "Lcom/disney/wdpro/profile_ui/manager/AffiliationsAnalyticsManager;", "factory", "impl", "Lcom/disney/wdpro/profile_ui/manager/AffiliationsAnalyticsManagerImpl;", "providesAvatarSorter", "Lcom/disney/wdpro/profile_ui/model/AvatarSorter;", "sorter", "Lcom/disney/wdpro/profile_ui/model/DefaultAvatarSorter;", "providesLightBoxNavigator", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigator;", "lightBoxSessionManager", "providesProfileNavigationListener", "Lcom/disney/wdpro/profile_ui/listeners/ProfileNavigationListener;", "lightBoxNavigator", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Module(includes = {ProfileUIInjectorModule.class, ProfileUIEdgeToEdgeModule.class})
public class ProfileUIModule {
    @Provides
    @Singleton
    public final MarketingRules provideMarketingRules(LegalRulesService legalRulesService) {
        Intrinsics.checkNotNullParameter(legalRulesService, "legalRulesService");
        return legalRulesService;
    }

    @Provides
    @Singleton
    public final AvatarSorter providesAvatarSorter(DefaultAvatarSorter sorter) {
        Intrinsics.checkNotNullParameter(sorter, "sorter");
        return sorter;
    }

    @Provides
    @Singleton
    public final AffiliationsAnalyticsManager providesAffiliationsAnalyticsManager(ProxyFactory factory, AffiliationsAnalyticsManagerImpl impl) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(impl, "impl");
        Object objCreateProxy = factory.createProxy(impl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "factory.createProxy(impl)");
        return (AffiliationsAnalyticsManager) objCreateProxy;
    }

    @Provides
    @Singleton
    public final ProfileManagerAsyncApiCalls provideProfileManagerAsyncApiCalls(ProxyFactory proxyFactory, ProfileManagerAsyncApiCallsImpl profileManagerAsyncApiCalls) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(profileManagerAsyncApiCalls, "profileManagerAsyncApiCalls");
        Object objCreateProxy = proxyFactory.createProxy(profileManagerAsyncApiCalls);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "proxyFactory.createProxy…fileManagerAsyncApiCalls)");
        return (ProfileManagerAsyncApiCalls) objCreateProxy;
    }

    @Provides
    @Singleton
    public ProfileManager provideProfileManager(ProxyFactory proxyFactory, ProfileManagerImpl profileManager) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Object objCreateProxy = proxyFactory.createProxy(profileManager);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "proxyFactory.createProxy(profileManager)");
        return (ProfileManager) objCreateProxy;
    }

    @Provides
    @Singleton
    public final PaymentApiClient providePaymentApiClient(ProxyFactory proxyFactory, PaymentApiClientImpl paymentApiClient) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(paymentApiClient, "paymentApiClient");
        Object objCreateProxy = proxyFactory.createProxy(paymentApiClient);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "proxyFactory.createProxy(paymentApiClient)");
        return (PaymentApiClient) objCreateProxy;
    }

    @Provides
    @Singleton
    public final UserApiClient provideUserApiClient(ProxyFactory proxyFactory, UserApiClientImpl userApiClient) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(userApiClient, "userApiClient");
        Object objCreateProxy = proxyFactory.createProxy(userApiClient);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "proxyFactory.createProxy(userApiClient)");
        return (UserApiClient) objCreateProxy;
    }

    @Provides
    @Singleton
    public final AffiliationsCache provideAffiliationsCache(Context context) {
        Intrinsics.checkNotNull(context);
        return new AffiliationsCacheSharePreferencesImpl(context, TimeUnit.DAYS.toMillis(180L));
    }

    @Provides
    @Singleton
    public final CastAsGuestApiClient provideCastAsGuestApiClient(ProxyFactory proxyFactory, CastAsGuestApiClientImpl castAsGuestApiClient) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(castAsGuestApiClient, "castAsGuestApiClient");
        Object objCreateProxy = proxyFactory.createProxy(castAsGuestApiClient);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "proxyFactory.createProxy(castAsGuestApiClient)");
        return (CastAsGuestApiClient) objCreateProxy;
    }

    @Provides
    @Singleton
    public final CastAsGuestManager provideCastAsGuestManager(ProxyFactory proxyFactory, CastAsGuestManagerImpl castAsGuestManager) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(castAsGuestManager, "castAsGuestManager");
        Object objCreateProxy = proxyFactory.createProxy(castAsGuestManager);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "proxyFactory.createProxy(castAsGuestManager)");
        return (CastAsGuestManager) objCreateProxy;
    }

    @Provides
    @Singleton
    public final ProfileOneIdNewRelicLogger provideProfileOneIdNewRelicLogger(CrashHelper crashHelper, ProfileEnvironment profileEnvironment) {
        Intrinsics.checkNotNullParameter(profileEnvironment, "profileEnvironment");
        Intrinsics.checkNotNull(crashHelper);
        String authzClientId = profileEnvironment.getAuthzClientId();
        Intrinsics.checkNotNull(authzClientId);
        return new ProfileOneIdNewRelicLogger(crashHelper, authzClientId);
    }

    @Provides
    @Singleton
    public final ProfileNewRelicLogger provideProfileNewRelicLogger(CrashHelper crashHelper, ProfileEnvironment profileEnvironment) {
        Intrinsics.checkNotNullParameter(profileEnvironment, "profileEnvironment");
        Intrinsics.checkNotNull(crashHelper);
        String authzClientId = profileEnvironment.getAuthzClientId();
        Intrinsics.checkNotNull(authzClientId);
        return new ProfileNewRelicLogger(crashHelper, authzClientId);
    }

    @Provides
    @Singleton
    public final LightBoxSession provideLightBoxSession(Context context, ProfileEnvironment profileEnvironment, ProfileOneIdNewRelicLogger profileOneIdNewRelicLogger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(profileEnvironment, "profileEnvironment");
        Intrinsics.checkNotNullParameter(profileOneIdNewRelicLogger, "profileOneIdNewRelicLogger");
        return new LightBoxSession(context, profileEnvironment, profileOneIdNewRelicLogger);
    }

    @Provides
    @Singleton
    public final LightBoxSessionManager provideLightBoxSessionManager(LightBoxSession lightBoxSession, AuthenticationManager authenticationManager, StickyEventBus bus, OAuthNotifier oAuthNotifier, AffiliationsCache affiliationsCache, InvocationCache invocationCache, UserDataStorage userDataStorage, AnalyticsHelper analyticsHelper, ProfileNewRelicLogger profileNewRelicLogger) {
        Intrinsics.checkNotNullParameter(lightBoxSession, "lightBoxSession");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(bus, "bus");
        Intrinsics.checkNotNullParameter(oAuthNotifier, "oAuthNotifier");
        Intrinsics.checkNotNullParameter(affiliationsCache, "affiliationsCache");
        Intrinsics.checkNotNullParameter(invocationCache, "invocationCache");
        Intrinsics.checkNotNullParameter(userDataStorage, "userDataStorage");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(profileNewRelicLogger, "profileNewRelicLogger");
        return new LightBoxSessionManager(lightBoxSession, authenticationManager, bus, oAuthNotifier, affiliationsCache, invocationCache, userDataStorage, analyticsHelper, profileNewRelicLogger);
    }

    @Provides
    @Singleton
    public final LightBoxNavigator providesLightBoxNavigator(LightBoxSessionManager lightBoxSessionManager, AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(lightBoxSessionManager, "lightBoxSessionManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        return new LightBoxNavigator(lightBoxSessionManager, authenticationManager);
    }

    @Provides
    @Singleton
    public final ProfileNavigationListener providesProfileNavigationListener(LightBoxNavigator lightBoxNavigator) {
        Intrinsics.checkNotNullParameter(lightBoxNavigator, "lightBoxNavigator");
        return new ProfileNavigationListener(lightBoxNavigator);
    }

    @Provides
    @Singleton
    public final AuthenticationDataProvider provideAuthenticationDataProvider(LightBoxSession lightBoxSession) {
        Intrinsics.checkNotNullParameter(lightBoxSession, "lightBoxSession");
        return new OneIdAuthenticationDataProvider(lightBoxSession);
    }

    @Provides
    @Singleton
    public final UserDataStorage provideUserDataStorage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new SharedPrefUserDataStorage(context);
    }

    @Provides
    @Singleton
    public final ProfileDeepLinkNavigationProvider provideDeepLinkNavigationProvider(Context context, ProfileConfiguration profileConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(profileConfiguration, "profileConfiguration");
        return new ProfileDeepLinkNavigationProvider(context, profileConfiguration);
    }

    @Provides
    @Singleton
    public final WalletWebAnalytics provideWalletWebAnalytics(AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        return new WalletWebAnalytics(analyticsHelper);
    }
}
