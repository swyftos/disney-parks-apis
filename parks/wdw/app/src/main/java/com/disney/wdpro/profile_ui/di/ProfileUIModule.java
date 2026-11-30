package com.disney.wdpro.profile_ui.di;

import android.content.Context;
import androidx.lifecycle.r1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import com.disney.wdpro.httpclient.authentication.SharedPrefUserDataStorage;
import com.disney.wdpro.httpclient.authentication.UserDataStorage;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.authentication.OneIdAuthenticationDataProvider;
import com.disney.wdpro.profile_ui.identity.IdentityClient;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.profile_ui.identity.IdentityManagerImpl;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigator;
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
import com.disney.wdpro.profile_ui.ui.viewmodels.ProfileViewModel;
import com.disney.wdpro.profile_ui.utils.ProfileIdentityNewRelicLogger;
import com.disney.wdpro.profile_ui.utils.ProfileNewRelicLogger;
import com.disney.wdpro.profile_ui.wallet.WalletWebAnalytics;
import com.disney.wdpro.service.business.AgeBandManager;
import com.disney.wdpro.service.business.AgeBandManagerImpl;
import com.disney.wdpro.service.business.CastAsGuestApiClient;
import com.disney.wdpro.service.business.CastAsGuestApiClientImpl;
import com.disney.wdpro.service.business.PaymentApiClient;
import com.disney.wdpro.service.business.PaymentApiClientImpl;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.business.UserApiClientImpl;
import com.disney.wdpro.service.model.ProfileEnvironment;
import java.util.concurrent.TimeUnit;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000®\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 m2\u00020\u0001:\u0001mB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\"\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b\"\u0010#J\u0017\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b'\u0010(J\u0019\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010)H\u0007¢\u0006\u0004\b,\u0010-J\u0017\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020.H\u0007¢\u0006\u0004\b1\u00102J\u001f\u00106\u001a\u0002052\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00104\u001a\u000203H\u0007¢\u0006\u0004\b6\u00107J\u001f\u0010;\u001a\u00020:2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00109\u001a\u000208H\u0007¢\u0006\u0004\b;\u0010<J!\u0010B\u001a\u00020A2\b\u0010>\u001a\u0004\u0018\u00010=2\u0006\u0010@\u001a\u00020?H\u0007¢\u0006\u0004\bB\u0010CJ!\u0010E\u001a\u00020D2\b\u0010>\u001a\u0004\u0018\u00010=2\u0006\u0010@\u001a\u00020?H\u0007¢\u0006\u0004\bE\u0010FJG\u0010O\u001a\u00020N2\u0006\u0010H\u001a\u00020G2\u0006\u0010*\u001a\u00020)2\u0006\u0010J\u001a\u00020I2\u0006\u0010@\u001a\u00020?2\u0006\u0010K\u001a\u00020A2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010M\u001a\u00020LH\u0007¢\u0006\u0004\bO\u0010PJ\u001f\u0010T\u001a\u00020S2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010R\u001a\u00020QH\u0007¢\u0006\u0004\bT\u0010UJ\u0017\u0010Y\u001a\u00020X2\u0006\u0010W\u001a\u00020VH\u0007¢\u0006\u0004\bY\u0010ZJ\u0017\u0010]\u001a\u00020\\2\u0006\u0010[\u001a\u00020NH\u0007¢\u0006\u0004\b]\u0010^J\u0017\u0010`\u001a\u00020_2\u0006\u0010*\u001a\u00020)H\u0007¢\u0006\u0004\b`\u0010aJ\u001f\u0010c\u001a\u00020b2\u0006\u0010*\u001a\u00020)2\u0006\u0010H\u001a\u00020GH\u0007¢\u0006\u0004\bc\u0010dJ\u0017\u0010h\u001a\u00020g2\u0006\u0010f\u001a\u00020eH\u0007¢\u0006\u0004\bh\u0010iJ\u0017\u0010k\u001a\u00020j2\u0006\u0010R\u001a\u00020SH\u0007¢\u0006\u0004\bk\u0010l¨\u0006n"}, d2 = {"Lcom/disney/wdpro/profile_ui/di/ProfileUIModule;", "", "<init>", "()V", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "proxyFactory", "Lcom/disney/wdpro/profile_ui/manager/AffiliationsAnalyticsManagerImpl;", "affiliationsAnalyticsManager", "Lcom/disney/wdpro/profile_ui/manager/AffiliationsAnalyticsManager;", "providesAffiliationsAnalyticsManager", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/profile_ui/manager/AffiliationsAnalyticsManagerImpl;)Lcom/disney/wdpro/profile_ui/manager/AffiliationsAnalyticsManager;", "Lcom/disney/wdpro/service/business/AgeBandManagerImpl;", "ageBandManager", "Lcom/disney/wdpro/service/business/AgeBandManager;", "provideAgeBandManager", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/service/business/AgeBandManagerImpl;)Lcom/disney/wdpro/service/business/AgeBandManager;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManagerAsyncApiCallsImpl;", "profileManagerAsyncApiCalls", "Lcom/disney/wdpro/profile_ui/manager/ProfileManagerAsyncApiCalls;", "provideProfileManagerAsyncApiCalls", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/profile_ui/manager/ProfileManagerAsyncApiCallsImpl;)Lcom/disney/wdpro/profile_ui/manager/ProfileManagerAsyncApiCalls;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManagerImpl;", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "provideProfileManager", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/profile_ui/manager/ProfileManagerImpl;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Lcom/disney/wdpro/service/business/PaymentApiClientImpl;", "paymentApiClient", "Lcom/disney/wdpro/service/business/PaymentApiClient;", "providePaymentApiClient", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/service/business/PaymentApiClientImpl;)Lcom/disney/wdpro/service/business/PaymentApiClient;", "Lcom/disney/wdpro/service/business/UserApiClientImpl;", "userApiClient", "Lcom/disney/wdpro/service/business/UserApiClient;", "provideUserApiClient", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/service/business/UserApiClientImpl;)Lcom/disney/wdpro/service/business/UserApiClient;", "Lcom/disney/wdpro/profile_ui/model/DefaultAvatarSorter;", "sorter", "Lcom/disney/wdpro/profile_ui/model/AvatarSorter;", "providesAvatarSorter", "(Lcom/disney/wdpro/profile_ui/model/DefaultAvatarSorter;)Lcom/disney/wdpro/profile_ui/model/AvatarSorter;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;", "provideAffiliationsCache", "(Landroid/content/Context;)Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;", "Lcom/disney/wdpro/profile_ui/manager/LegalRulesService;", "legalRulesService", "Lcom/disney/wdpro/profile_ui/model/MarketingRules;", "provideMarketingRules", "(Lcom/disney/wdpro/profile_ui/manager/LegalRulesService;)Lcom/disney/wdpro/profile_ui/model/MarketingRules;", "Lcom/disney/wdpro/service/business/CastAsGuestApiClientImpl;", "castAsGuestApiClient", "Lcom/disney/wdpro/service/business/CastAsGuestApiClient;", "provideCastAsGuestApiClient", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/service/business/CastAsGuestApiClientImpl;)Lcom/disney/wdpro/service/business/CastAsGuestApiClient;", "Lcom/disney/wdpro/profile_ui/manager/CastAsGuestManagerImpl;", "castAsGuestManager", "Lcom/disney/wdpro/profile_ui/manager/CastAsGuestManager;", "provideCastAsGuestManager", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/profile_ui/manager/CastAsGuestManagerImpl;)Lcom/disney/wdpro/profile_ui/manager/CastAsGuestManager;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "profileEnvironment", "Lcom/disney/wdpro/profile_ui/utils/ProfileIdentityNewRelicLogger;", "provideProfileIdentityNewRelicLogger", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/service/model/ProfileEnvironment;)Lcom/disney/wdpro/profile_ui/utils/ProfileIdentityNewRelicLogger;", "Lcom/disney/wdpro/profile_ui/utils/ProfileNewRelicLogger;", "provideProfileNewRelicLogger", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/service/model/ProfileEnvironment;)Lcom/disney/wdpro/profile_ui/utils/ProfileNewRelicLogger;", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/commons/i18n/a;", "disneyLocale", "profileIdentityNewRelicLogger", "Lkotlinx/coroutines/l0;", "coroutineDispatcher", "Lcom/disney/wdpro/profile_ui/identity/IdentityClient;", "provideIdentityClient", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;Landroid/content/Context;Lcom/disney/wdpro/commons/i18n/a;Lcom/disney/wdpro/service/model/ProfileEnvironment;Lcom/disney/wdpro/profile_ui/utils/ProfileIdentityNewRelicLogger;Lcom/disney/wdpro/service/business/AgeBandManager;Lkotlinx/coroutines/l0;)Lcom/disney/wdpro/profile_ui/identity/IdentityClient;", "Lcom/disney/wdpro/profile_ui/identity/IdentityManagerImpl;", "identityManager", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager;", "provideIdentityManager", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/profile_ui/identity/IdentityManagerImpl;)Lcom/disney/wdpro/profile_ui/identity/IdentityManager;", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigator;", "lightBoxNavigator", "Lcom/disney/wdpro/profile_ui/listeners/ProfileNavigationListener;", "providesProfileNavigationListener", "(Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigator;)Lcom/disney/wdpro/profile_ui/listeners/ProfileNavigationListener;", "identityClient", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;", "provideAuthenticationDataProvider", "(Lcom/disney/wdpro/profile_ui/identity/IdentityClient;)Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;", "Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;", "provideUserDataStorage", "(Landroid/content/Context;)Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;", "Lcom/disney/wdpro/profile_ui/di/ProfileDeepLinkNavigationProvider;", "provideDeepLinkNavigationProvider", "(Landroid/content/Context;Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)Lcom/disney/wdpro/profile_ui/di/ProfileDeepLinkNavigationProvider;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/profile_ui/wallet/WalletWebAnalytics;", "provideWalletWebAnalytics", "(Lcom/disney/wdpro/analytics/k;)Lcom/disney/wdpro/profile_ui/wallet/WalletWebAnalytics;", "Landroidx/lifecycle/r1;", "provideProfileViewModel", "(Lcom/disney/wdpro/profile_ui/identity/IdentityManager;)Landroidx/lifecycle/r1;", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ProfileUIModule {
    private static final long CACHE_EXPIRATION_DAYS = 180;

    @Singleton
    @NotNull
    public final AffiliationsCache provideAffiliationsCache(@Nullable Context context) {
        Intrinsics.checkNotNull(context);
        return new AffiliationsCacheSharePreferencesImpl(context, TimeUnit.DAYS.toMillis(CACHE_EXPIRATION_DAYS));
    }

    @Singleton
    @NotNull
    public final AgeBandManager provideAgeBandManager(@NotNull ProxyFactory proxyFactory, @NotNull AgeBandManagerImpl ageBandManager) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(ageBandManager, "ageBandManager");
        Object objCreateProxy = proxyFactory.createProxy(ageBandManager);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (AgeBandManager) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final AuthenticationDataProvider provideAuthenticationDataProvider(@NotNull IdentityClient identityClient) {
        Intrinsics.checkNotNullParameter(identityClient, "identityClient");
        return new OneIdAuthenticationDataProvider(identityClient);
    }

    @Singleton
    @NotNull
    public final CastAsGuestApiClient provideCastAsGuestApiClient(@NotNull ProxyFactory proxyFactory, @NotNull CastAsGuestApiClientImpl castAsGuestApiClient) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(castAsGuestApiClient, "castAsGuestApiClient");
        Object objCreateProxy = proxyFactory.createProxy(castAsGuestApiClient);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (CastAsGuestApiClient) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final CastAsGuestManager provideCastAsGuestManager(@NotNull ProxyFactory proxyFactory, @NotNull CastAsGuestManagerImpl castAsGuestManager) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(castAsGuestManager, "castAsGuestManager");
        Object objCreateProxy = proxyFactory.createProxy(castAsGuestManager);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (CastAsGuestManager) objCreateProxy;
    }

    @ProfileDeepLinkNavigationProviders
    @NotNull
    @Singleton
    @ProfileDeepLinkNavigationProvidersMapKey(ProfileDeepLinkNavigationProvider.class)
    public final ProfileDeepLinkNavigationProvider provideDeepLinkNavigationProvider(@NotNull Context context, @NotNull ProfileConfiguration profileConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(profileConfiguration, "profileConfiguration");
        return new ProfileDeepLinkNavigationProvider(context, profileConfiguration);
    }

    @Singleton
    @NotNull
    public final IdentityClient provideIdentityClient(@NotNull ProfileConfiguration profileConfiguration, @NotNull Context context, @NotNull com.disney.wdpro.commons.i18n.a disneyLocale, @NotNull ProfileEnvironment profileEnvironment, @NotNull ProfileIdentityNewRelicLogger profileIdentityNewRelicLogger, @NotNull AgeBandManager ageBandManager, @NotNull l0 coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(profileConfiguration, "profileConfiguration");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(disneyLocale, "disneyLocale");
        Intrinsics.checkNotNullParameter(profileEnvironment, "profileEnvironment");
        Intrinsics.checkNotNullParameter(profileIdentityNewRelicLogger, "profileIdentityNewRelicLogger");
        Intrinsics.checkNotNullParameter(ageBandManager, "ageBandManager");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        return IdentityClient.INSTANCE.getIdentityClient(profileConfiguration.getIdentityVersion(), context, disneyLocale, profileEnvironment, profileIdentityNewRelicLogger, ageBandManager, coroutineDispatcher);
    }

    @Singleton
    @NotNull
    public final IdentityManager provideIdentityManager(@NotNull ProxyFactory proxyFactory, @NotNull IdentityManagerImpl identityManager) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(identityManager, "identityManager");
        Object objCreateProxy = proxyFactory.createProxy(identityManager);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (IdentityManager) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final MarketingRules provideMarketingRules(@NotNull LegalRulesService legalRulesService) {
        Intrinsics.checkNotNullParameter(legalRulesService, "legalRulesService");
        return legalRulesService;
    }

    @Singleton
    @NotNull
    public final PaymentApiClient providePaymentApiClient(@NotNull ProxyFactory proxyFactory, @NotNull PaymentApiClientImpl paymentApiClient) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(paymentApiClient, "paymentApiClient");
        Object objCreateProxy = proxyFactory.createProxy(paymentApiClient);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (PaymentApiClient) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final ProfileIdentityNewRelicLogger provideProfileIdentityNewRelicLogger(@Nullable o crashHelper, @NotNull ProfileEnvironment profileEnvironment) {
        Intrinsics.checkNotNullParameter(profileEnvironment, "profileEnvironment");
        Intrinsics.checkNotNull(crashHelper);
        String authzClientId = profileEnvironment.getAuthzClientId();
        Intrinsics.checkNotNull(authzClientId);
        return new ProfileIdentityNewRelicLogger(crashHelper, authzClientId);
    }

    @Singleton
    @NotNull
    public ProfileManager provideProfileManager(@NotNull ProxyFactory proxyFactory, @NotNull ProfileManagerImpl profileManager) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Object objCreateProxy = proxyFactory.createProxy(profileManager);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (ProfileManager) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final ProfileManagerAsyncApiCalls provideProfileManagerAsyncApiCalls(@NotNull ProxyFactory proxyFactory, @NotNull ProfileManagerAsyncApiCallsImpl profileManagerAsyncApiCalls) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(profileManagerAsyncApiCalls, "profileManagerAsyncApiCalls");
        Object objCreateProxy = proxyFactory.createProxy(profileManagerAsyncApiCalls);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (ProfileManagerAsyncApiCalls) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final ProfileNewRelicLogger provideProfileNewRelicLogger(@Nullable o crashHelper, @NotNull ProfileEnvironment profileEnvironment) {
        Intrinsics.checkNotNullParameter(profileEnvironment, "profileEnvironment");
        Intrinsics.checkNotNull(crashHelper);
        String authzClientId = profileEnvironment.getAuthzClientId();
        Intrinsics.checkNotNull(authzClientId);
        return new ProfileNewRelicLogger(crashHelper, authzClientId);
    }

    @Named("view_models")
    @NotNull
    public final r1 provideProfileViewModel(@NotNull IdentityManager identityManager) {
        Intrinsics.checkNotNullParameter(identityManager, "identityManager");
        return new ProfileViewModel(identityManager);
    }

    @Singleton
    @NotNull
    public final UserApiClient provideUserApiClient(@NotNull ProxyFactory proxyFactory, @NotNull UserApiClientImpl userApiClient) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(userApiClient, "userApiClient");
        Object objCreateProxy = proxyFactory.createProxy(userApiClient);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (UserApiClient) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final UserDataStorage provideUserDataStorage(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new SharedPrefUserDataStorage(context);
    }

    @Singleton
    @NotNull
    public final WalletWebAnalytics provideWalletWebAnalytics(@NotNull k analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        return new WalletWebAnalytics(analyticsHelper);
    }

    @Singleton
    @NotNull
    public final AffiliationsAnalyticsManager providesAffiliationsAnalyticsManager(@NotNull ProxyFactory proxyFactory, @NotNull AffiliationsAnalyticsManagerImpl affiliationsAnalyticsManager) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(affiliationsAnalyticsManager, "affiliationsAnalyticsManager");
        Object objCreateProxy = proxyFactory.createProxy(affiliationsAnalyticsManager);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (AffiliationsAnalyticsManager) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final AvatarSorter providesAvatarSorter(@NotNull DefaultAvatarSorter sorter) {
        Intrinsics.checkNotNullParameter(sorter, "sorter");
        return sorter;
    }

    @Singleton
    @NotNull
    public final ProfileNavigationListener providesProfileNavigationListener(@NotNull LightBoxNavigator lightBoxNavigator) {
        Intrinsics.checkNotNullParameter(lightBoxNavigator, "lightBoxNavigator");
        return new ProfileNavigationListener(lightBoxNavigator);
    }
}
