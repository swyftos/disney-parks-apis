package xv;

import android.content.Context;
import com.disney.hkdlcore.di.managers.HKDLRetrofitManager;
import com.disney.hkdlprofile.HKDLProfileConfiguration;
import com.disney.hkdlprofile.HKDLProfileNavEntriesBuilderProviderImpl;
import com.disney.hkdlprofile.HKDLProfileServiceProviderImpl;
import com.disney.hkdlprofile.LightBoxNavigator;
import com.disney.hkdlprofile.hkdlauthentication.HKDLOAuthNotifier;
import com.disney.hkdlprofile.lightbox.LightBoxSession;
import com.disney.hkdlprofile.lightbox.LightBoxSessionManager;
import com.disney.hkdlprofile.listeners.HKDLProfileNavigationListener;
import com.disney.hkdlprofile.model.HKDLProfileEnvironment;
import com.disney.hkdlprofile.network.ProfileApiService;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.SharedPrefUserDataStorage;
import com.disney.wdpro.httpclient.authentication.UserDataStorage;
import com.disney.wdpro.ma.das.domain.repositories.eligibility.cache.FdsUserEligibilityCache;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.identity.IdentityClient;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.profile_ui.identity.IdentityManagerImpl;
import com.disney.wdpro.profile_ui.manager.CastAsGuestManager;
import com.disney.wdpro.profile_ui.manager.CastAsGuestManagerImpl;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.model.AffiliationsCache;
import com.disney.wdpro.profile_ui.model.AffiliationsCacheSharePreferencesImpl;
import com.disney.wdpro.profile_ui.utils.ProfileIdentityNewRelicLogger;
import com.disney.wdpro.profile_ui.utils.ProfileNewRelicLogger;
import com.disney.wdpro.service.business.AgeBandManager;
import com.disney.wdpro.service.business.AgeBandManagerImpl;
import com.disney.wdpro.service.business.CastAsGuestApiClient;
import com.disney.wdpro.service.business.CastAsGuestApiClientImpl;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0082\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u008f\u00012\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJM\u0010)\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010(\u001a\u00020'H\u0007¢\u0006\u0004\b)\u0010*J\u001f\u0010.\u001a\u00020-2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u0002002\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b1\u00102J\u001f\u00106\u001a\u0002052\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u00104\u001a\u000203H\u0007¢\u0006\u0004\b6\u00107J\u001f\u0010=\u001a\u00020<2\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:H\u0007¢\u0006\u0004\b=\u0010>J\u0017\u0010B\u001a\u00020A2\u0006\u0010@\u001a\u00020?H\u0007¢\u0006\u0004\bB\u0010CJ\u0017\u0010G\u001a\u00020F2\u0006\u0010E\u001a\u00020DH\u0007¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020J2\u0006\u0010I\u001a\u00020FH\u0007¢\u0006\u0004\bK\u0010LJ\u0087\u0001\u0010g\u001a\u00020f2\u0006\u0010N\u001a\u00020M2\u0006\u0010P\u001a\u00020O2\u0006\u0010R\u001a\u00020Q2\u0006\u0010T\u001a\u00020S2\u0006\u0010V\u001a\u00020U2\u0006\u0010(\u001a\u00020W2\u0006\u0010Y\u001a\u00020X2\u0006\u0010[\u001a\u00020Z2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010]\u001a\u00020\\2\u0006\u0010_\u001a\u00020^2\u0006\u0010a\u001a\u00020`2\u0006\u0010c\u001a\u00020b2\b\b\u0001\u0010e\u001a\u00020dH\u0007¢\u0006\u0004\bg\u0010hJ5\u0010l\u001a\u00020D2\u0006\u0010i\u001a\u00020A2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010k\u001a\b\u0012\u0004\u0012\u00020f0jH\u0007¢\u0006\u0004\bl\u0010mJ\u0017\u0010q\u001a\u00020p2\u0006\u0010o\u001a\u00020nH\u0007¢\u0006\u0004\bq\u0010rJ\u0017\u0010t\u001a\u00020s2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\bt\u0010uJ\u0017\u0010y\u001a\u00020x2\u0006\u0010w\u001a\u00020vH\u0007¢\u0006\u0004\by\u0010zJ\u0017\u0010}\u001a\u00020|2\u0006\u0010{\u001a\u00020xH\u0007¢\u0006\u0004\b}\u0010~J\"\u0010\u0080\u0001\u001a\u00020\u007f2\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:H\u0007¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001JP\u0010\u0088\u0001\u001a\u00030\u0087\u00012\b\u0010\u0083\u0001\u001a\u00030\u0082\u00012\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010T\u001a\u00020S2\u0006\u0010;\u001a\u00020:2\u0007\u0010\u0084\u0001\u001a\u00020d2\u0007\u0010\u0085\u0001\u001a\u00020p2\u0007\u0010\u0086\u0001\u001a\u00020\u007fH\u0007¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J%\u0010\u008d\u0001\u001a\u00030\u008c\u00012\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u008b\u0001\u001a\u00030\u008a\u0001H\u0007¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001¨\u0006\u0090\u0001"}, d2 = {"Lxv/e5;", "", "<init>", "()V", "Ljw/f;", "hkdlEnvironment", "Lcom/disney/hkdlprofile/model/HKDLProfileEnvironment;", "i", "(Ljw/f;)Lcom/disney/hkdlprofile/model/HKDLProfileEnvironment;", "Lcom/disney/hkdlprofile/HKDLProfileNavEntriesBuilderProviderImpl;", "HKDLProfileNavEntriesBuilderProvider", "Lcom/disney/hkdlprofile/HKDLProfileServiceProviderImpl;", "hkDLProfileServiceProviderImpl", "Lcom/disney/hkdlprofile/HKDLProfileConfiguration;", "s", "(Lcom/disney/hkdlprofile/HKDLProfileNavEntriesBuilderProviderImpl;Lcom/disney/hkdlprofile/HKDLProfileServiceProviderImpl;)Lcom/disney/hkdlprofile/HKDLProfileConfiguration;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "hkdlProfileConfiguration", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;", "c", "(Landroid/content/Context;Lcom/disney/hkdlprofile/HKDLProfileConfiguration;)Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "proxyFactory", "Lew/d;", "hkdlProfileManagerImpl", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "o", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lew/d;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Lcom/squareup/otto/StickyEventBus;", "bus", "hKDLProfileConfiguration", "Lpv/c;", "adobeAJOAuthListener", "Lpv/a;", "brazeOAuthListener", "Ljava/util/Optional;", "Lcom/disney/wdpro/dash/dash_secure/h;", "dashSecureManager", "Lh10/l;", "screenReporterOAuthListener", "j", "(Landroid/content/Context;Lcom/squareup/otto/StickyEventBus;Lcom/disney/hkdlprofile/HKDLProfileConfiguration;Lpv/c;Lpv/a;Ljava/util/Optional;Lh10/l;)Lew/d;", "Lcom/disney/wdpro/profile_ui/manager/CastAsGuestManagerImpl;", "castAsGuestManager", "Lcom/disney/wdpro/profile_ui/manager/CastAsGuestManager;", "e", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/profile_ui/manager/CastAsGuestManagerImpl;)Lcom/disney/wdpro/profile_ui/manager/CastAsGuestManager;", "Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;", "a", "(Landroid/content/Context;)Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;", "Lcom/disney/wdpro/service/business/CastAsGuestApiClientImpl;", "castAsGuestApiClient", "Lcom/disney/wdpro/service/business/CastAsGuestApiClient;", "d", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/service/business/CastAsGuestApiClientImpl;)Lcom/disney/wdpro/service/business/CastAsGuestApiClient;", "Lqm/n;", "crashHelper", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "profileEnvironment", "Lcom/disney/wdpro/profile_ui/utils/ProfileNewRelicLogger;", "p", "(Lqm/n;Lcom/disney/wdpro/service/model/ProfileEnvironment;)Lcom/disney/wdpro/profile_ui/utils/ProfileNewRelicLogger;", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lcom/disney/hkdlprofile/lightbox/LightBoxSession;", "f", "(Lcom/disney/wdpro/commons/monitor/v;)Lcom/disney/hkdlprofile/lightbox/LightBoxSession;", "Lcom/disney/hkdlprofile/lightbox/LightBoxSessionManager;", "lightBoxSessionManager", "Lcom/disney/hkdlprofile/LightBoxNavigator;", "t", "(Lcom/disney/hkdlprofile/lightbox/LightBoxSessionManager;)Lcom/disney/hkdlprofile/LightBoxNavigator;", "lightBoxNavigator", "Lcom/disney/hkdlprofile/listeners/HKDLProfileNavigationListener;", "u", "(Lcom/disney/hkdlprofile/LightBoxNavigator;)Lcom/disney/hkdlprofile/listeners/HKDLProfileNavigationListener;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lc10/c;", "brazeHelper", "Lpv/f;", "hkdlAdobeOAuthListener", "Lso/a;", "disneyLocale", "La30/a;", "apptentiveCustomDataFieldHandler", "Lpv/b0;", "Lo20/f;", "locationUpdateDelegate", "Lo60/a;", "analyticsCacheUiPreference", "Lr60/a;", "subscriptionListsManager", "Lkp/a;", "cbAuthNotifier", "Lkp/d;", "cbAuthStorage", "Lcom/disney/wdpro/ma/das/domain/repositories/eligibility/cache/FdsUserEligibilityCache;", "fdsUserEligibilityCache", "Lkotlinx/coroutines/l0;", "mainDispatcher", "Lcom/disney/hkdlprofile/hkdlauthentication/HKDLOAuthNotifier;", "h", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lc10/c;Lpv/f;Lso/a;La30/a;Lpv/b0;Lo20/f;Lo60/a;Ljava/util/Optional;Lr60/a;Lkp/a;Lkp/d;Lcom/disney/wdpro/ma/das/domain/repositories/eligibility/cache/FdsUserEligibilityCache;Lkotlinx/coroutines/l0;)Lcom/disney/hkdlprofile/hkdlauthentication/HKDLOAuthNotifier;", "lightBoxSession", "Ljavax/inject/Provider;", "hkdlOAuthNotifier", "g", "(Lcom/disney/hkdlprofile/lightbox/LightBoxSession;Lcom/squareup/otto/StickyEventBus;Landroid/content/Context;Ljavax/inject/Provider;)Lcom/disney/hkdlprofile/lightbox/LightBoxSessionManager;", "Lxo/a;", "ageBandPolicy", "Lcom/disney/wdpro/service/business/AgeBandManager;", "b", "(Lxo/a;)Lcom/disney/wdpro/service/business/AgeBandManager;", "Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;", "r", "(Landroid/content/Context;)Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;", "Lcom/disney/hkdlcore/di/managers/HKDLRetrofitManager;", "retrofitManager", "Lretrofit2/Retrofit;", "q", "(Lcom/disney/hkdlcore/di/managers/HKDLRetrofitManager;)Lretrofit2/Retrofit;", "retrofit", "Lcom/disney/hkdlprofile/network/ProfileApiService;", "m", "(Lretrofit2/Retrofit;)Lcom/disney/hkdlprofile/network/ProfileApiService;", "Lcom/disney/wdpro/profile_ui/utils/ProfileIdentityNewRelicLogger;", "n", "(Lqm/n;Lcom/disney/wdpro/service/model/ProfileEnvironment;)Lcom/disney/wdpro/profile_ui/utils/ProfileIdentityNewRelicLogger;", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "coroutineDispatcher", "ageBandManager", "profileIdentityNewRelicLogger", "Lcom/disney/wdpro/profile_ui/identity/IdentityClient;", "k", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;Landroid/content/Context;Lso/a;Lcom/disney/wdpro/service/model/ProfileEnvironment;Lkotlinx/coroutines/l0;Lcom/disney/wdpro/service/business/AgeBandManager;Lcom/disney/wdpro/profile_ui/utils/ProfileIdentityNewRelicLogger;)Lcom/disney/wdpro/profile_ui/identity/IdentityClient;", "Lcom/disney/wdpro/profile_ui/identity/IdentityManagerImpl;", "identityManager", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager;", "l", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/profile_ui/identity/IdentityManagerImpl;)Lcom/disney/wdpro/profile_ui/identity/IdentityManager;", "Companion", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e5 {
    @Singleton
    public final AffiliationsCache a(Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        return new AffiliationsCacheSharePreferencesImpl(context, TimeUnit.DAYS.toMillis(180L));
    }

    @Singleton
    public final AgeBandManager b(xo.a ageBandPolicy) {
        Intrinsics.checkNotNullParameter(ageBandPolicy, "ageBandPolicy");
        return new AgeBandManagerImpl(ageBandPolicy);
    }

    @Singleton
    public final AuthenticationDataProvider c(Context context, HKDLProfileConfiguration hkdlProfileConfiguration) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(hkdlProfileConfiguration, "hkdlProfileConfiguration");
        return new g0(context, hkdlProfileConfiguration);
    }

    @Singleton
    public final CastAsGuestApiClient d(ProxyFactory proxyFactory, CastAsGuestApiClientImpl castAsGuestApiClient) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(castAsGuestApiClient, "castAsGuestApiClient");
        Object objCreateProxy = proxyFactory.createProxy(castAsGuestApiClient);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (CastAsGuestApiClient) objCreateProxy;
    }

    @Singleton
    public final CastAsGuestManager e(ProxyFactory proxyFactory, CastAsGuestManagerImpl castAsGuestManager) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(castAsGuestManager, "castAsGuestManager");
        Object objCreateProxy = proxyFactory.createProxy(castAsGuestManager);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (CastAsGuestManager) objCreateProxy;
    }

    @Singleton
    public final LightBoxSession f(com.disney.wdpro.commons.monitor.v reachabilityMonitor) {
        Intrinsics.checkNotNullParameter(reachabilityMonitor, "reachabilityMonitor");
        return new LightBoxSession(reachabilityMonitor);
    }

    @Singleton
    public final LightBoxSessionManager g(LightBoxSession lightBoxSession, StickyEventBus bus, Context context, Provider<HKDLOAuthNotifier> hkdlOAuthNotifier) {
        Intrinsics.checkNotNullParameter(lightBoxSession, "lightBoxSession");
        Intrinsics.checkNotNullParameter(bus, "bus");
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(hkdlOAuthNotifier, "hkdlOAuthNotifier");
        return new LightBoxSessionManager(lightBoxSession, bus, context, hkdlOAuthNotifier);
    }

    @Singleton
    public final HKDLOAuthNotifier h(AuthenticationManager authenticationManager, c10.c brazeHelper, pv.f hkdlAdobeOAuthListener, so.a disneyLocale, a30.a apptentiveCustomDataFieldHandler, pv.b0 screenReporterOAuthListener, o20.f locationUpdateDelegate, o60.a analyticsCacheUiPreference, Optional<com.disney.wdpro.dash.dash_secure.h> dashSecureManager, r60.a subscriptionListsManager, kp.a cbAuthNotifier, kp.d cbAuthStorage, FdsUserEligibilityCache fdsUserEligibilityCache, @Named("mainDispatcher") kotlinx.coroutines.l0 mainDispatcher) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(brazeHelper, "brazeHelper");
        Intrinsics.checkNotNullParameter(hkdlAdobeOAuthListener, "hkdlAdobeOAuthListener");
        Intrinsics.checkNotNullParameter(disneyLocale, "disneyLocale");
        Intrinsics.checkNotNullParameter(apptentiveCustomDataFieldHandler, "apptentiveCustomDataFieldHandler");
        Intrinsics.checkNotNullParameter(screenReporterOAuthListener, "screenReporterOAuthListener");
        Intrinsics.checkNotNullParameter(locationUpdateDelegate, "locationUpdateDelegate");
        Intrinsics.checkNotNullParameter(analyticsCacheUiPreference, "analyticsCacheUiPreference");
        Intrinsics.checkNotNullParameter(dashSecureManager, "dashSecureManager");
        Intrinsics.checkNotNullParameter(subscriptionListsManager, "subscriptionListsManager");
        Intrinsics.checkNotNullParameter(cbAuthNotifier, "cbAuthNotifier");
        Intrinsics.checkNotNullParameter(cbAuthStorage, "cbAuthStorage");
        Intrinsics.checkNotNullParameter(fdsUserEligibilityCache, "fdsUserEligibilityCache");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        HKDLOAuthNotifier hKDLOAuthNotifierBuild = new HKDLOAuthNotifier.Builder().addOAuthListener(new pv.a0(analyticsCacheUiPreference, dashSecureManager, subscriptionListsManager, cbAuthNotifier, cbAuthStorage, fdsUserEligibilityCache, mainDispatcher)).addOAuthListener(new pv.a(authenticationManager, brazeHelper, disneyLocale, apptentiveCustomDataFieldHandler, locationUpdateDelegate)).addOAuthListener(hkdlAdobeOAuthListener).addOAuthListener(screenReporterOAuthListener).build();
        Intrinsics.checkNotNullExpressionValue(hKDLOAuthNotifierBuild, "build(...)");
        return hKDLOAuthNotifierBuild;
    }

    @Singleton
    public final HKDLProfileEnvironment i(jw.f hkdlEnvironment) {
        Intrinsics.checkNotNullParameter(hkdlEnvironment, "hkdlEnvironment");
        return hkdlEnvironment;
    }

    @Singleton
    public final ew.d j(Context context, StickyEventBus bus, HKDLProfileConfiguration hKDLProfileConfiguration, pv.c adobeAJOAuthListener, pv.a brazeOAuthListener, Optional<com.disney.wdpro.dash.dash_secure.h> dashSecureManager, h10.l screenReporterOAuthListener) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(bus, "bus");
        Intrinsics.checkNotNullParameter(hKDLProfileConfiguration, "hKDLProfileConfiguration");
        Intrinsics.checkNotNullParameter(adobeAJOAuthListener, "adobeAJOAuthListener");
        Intrinsics.checkNotNullParameter(brazeOAuthListener, "brazeOAuthListener");
        Intrinsics.checkNotNullParameter(dashSecureManager, "dashSecureManager");
        Intrinsics.checkNotNullParameter(screenReporterOAuthListener, "screenReporterOAuthListener");
        return new ew.d(context, bus, hKDLProfileConfiguration, adobeAJOAuthListener, brazeOAuthListener, dashSecureManager, screenReporterOAuthListener, null);
    }

    @Singleton
    public final IdentityClient k(ProfileConfiguration profileConfiguration, Context context, so.a disneyLocale, ProfileEnvironment profileEnvironment, kotlinx.coroutines.l0 coroutineDispatcher, AgeBandManager ageBandManager, ProfileIdentityNewRelicLogger profileIdentityNewRelicLogger) {
        Intrinsics.checkNotNullParameter(profileConfiguration, "profileConfiguration");
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(disneyLocale, "disneyLocale");
        Intrinsics.checkNotNullParameter(profileEnvironment, "profileEnvironment");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        Intrinsics.checkNotNullParameter(ageBandManager, "ageBandManager");
        Intrinsics.checkNotNullParameter(profileIdentityNewRelicLogger, "profileIdentityNewRelicLogger");
        return IdentityClient.Companion.getIdentityClient(profileConfiguration.getIdentityVersion(), context, disneyLocale, profileEnvironment, profileIdentityNewRelicLogger, ageBandManager, coroutineDispatcher);
    }

    @Singleton
    public final IdentityManager l(ProxyFactory proxyFactory, IdentityManagerImpl identityManager) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(identityManager, "identityManager");
        Object objCreateProxy = proxyFactory.createProxy(identityManager);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (IdentityManager) objCreateProxy;
    }

    @Singleton
    public final ProfileApiService m(Retrofit retrofit) {
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Object objCreate = retrofit.create(ProfileApiService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (ProfileApiService) objCreate;
    }

    @Singleton
    public final ProfileIdentityNewRelicLogger n(qm.n crashHelper, ProfileEnvironment profileEnvironment) {
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(profileEnvironment, "profileEnvironment");
        String authzClientId = profileEnvironment.getAuthzClientId();
        if (authzClientId == null) {
            authzClientId = "";
        }
        return new ProfileIdentityNewRelicLogger(crashHelper, authzClientId);
    }

    @Singleton
    public final ProfileManager o(ProxyFactory proxyFactory, ew.d hkdlProfileManagerImpl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(hkdlProfileManagerImpl, "hkdlProfileManagerImpl");
        Object objCreateProxy = proxyFactory.createProxy(hkdlProfileManagerImpl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (ProfileManager) objCreateProxy;
    }

    @Singleton
    public final ProfileNewRelicLogger p(qm.n crashHelper, ProfileEnvironment profileEnvironment) {
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(profileEnvironment, "profileEnvironment");
        String authzClientId = profileEnvironment.getAuthzClientId();
        if (authzClientId == null) {
            authzClientId = "";
        }
        return new ProfileNewRelicLogger(crashHelper, authzClientId);
    }

    public final Retrofit q(HKDLRetrofitManager retrofitManager) {
        Intrinsics.checkNotNullParameter(retrofitManager, "retrofitManager");
        return HKDLRetrofitManager.profile$default(retrofitManager, (Function1) null, 1, (Object) null);
    }

    @Singleton
    public final UserDataStorage r(Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        return new SharedPrefUserDataStorage(context);
    }

    @Singleton
    public final HKDLProfileConfiguration s(HKDLProfileNavEntriesBuilderProviderImpl HKDLProfileNavEntriesBuilderProvider, HKDLProfileServiceProviderImpl hkDLProfileServiceProviderImpl) {
        Intrinsics.checkNotNullParameter(HKDLProfileNavEntriesBuilderProvider, "HKDLProfileNavEntriesBuilderProvider");
        Intrinsics.checkNotNullParameter(hkDLProfileServiceProviderImpl, "hkDLProfileServiceProviderImpl");
        return new HKDLProfileConfiguration.Builder().withHKDLProfileNavEntriesBuilderProvider(HKDLProfileNavEntriesBuilderProvider).withHKDLProfileServiceProvider(hkDLProfileServiceProviderImpl).build();
    }

    @Singleton
    public final LightBoxNavigator t(LightBoxSessionManager lightBoxSessionManager) {
        Intrinsics.checkNotNullParameter(lightBoxSessionManager, "lightBoxSessionManager");
        return new LightBoxNavigator(lightBoxSessionManager);
    }

    @Singleton
    public final HKDLProfileNavigationListener u(LightBoxNavigator lightBoxNavigator) {
        Intrinsics.checkNotNullParameter(lightBoxNavigator, "lightBoxNavigator");
        return new HKDLProfileNavigationListener(lightBoxNavigator);
    }
}
