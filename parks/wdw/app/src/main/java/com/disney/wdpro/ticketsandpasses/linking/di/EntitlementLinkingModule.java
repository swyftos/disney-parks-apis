package com.disney.wdpro.ticketsandpasses.linking.di;

import android.content.Context;
import androidx.lifecycle.r1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.business.FriendsAndFamilyApiClient;
import com.disney.wdpro.service.business.FriendsAndFamilyApiClientImpl;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConfiguration;
import com.disney.wdpro.ticketsandpasses.linking.couchbase.CBCommerceLinkingDAO;
import com.disney.wdpro.ticketsandpasses.linking.couchbase.CommerceLinkingRepository;
import com.disney.wdpro.ticketsandpasses.linking.ui.helpers.LinkingHelper;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.FriendsAndFamilyManager;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.FriendsAndFamilyManagerImpl;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.KLinkManager;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.KSFLinkManagerImpl;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.KTMSLinkManagerImpl;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceErrorKeyManager;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManagerImpl;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.SFLinkResourceErrorKeyManagerImpl;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.TMSLinkResourceErrorKeyManagerImpl;
import com.disney.wdpro.ticketsandpasses.linking.ui.viewmodels.EntitlementLinkingConfirmFriendsAndFamilyViewModel;
import com.disney.wdpro.ticketsandpasses.linking.ui.viewmodels.EntitlementLinkingConfirmViewModel;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClientImpl;
import com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClientImpl;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes28.dex */
public class EntitlementLinkingModule {

    /* JADX INFO: renamed from: com.disney.wdpro.ticketsandpasses.linking.di.EntitlementLinkingModule$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark;

        static {
            int[] iArr = new int[DisneyThemePark.values().length];
            $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark = iArr;
            try {
                iArr[DisneyThemePark.WDW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[DisneyThemePark.DLR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Singleton
    protected CommerceLinkingRepository provideCommerceLinkingRepository(@Named("finderDB") w wVar) {
        return new CBCommerceLinkingDAO(wVar, wVar.F(i.a.COMMERCE));
    }

    @Singleton
    protected FriendsAndFamilyApiClient provideFriendsAndFamilyApiClient(ProxyFactory proxyFactory, FriendsAndFamilyApiClientImpl friendsAndFamilyApiClientImpl) {
        return (FriendsAndFamilyApiClient) proxyFactory.createProxy(friendsAndFamilyApiClientImpl);
    }

    @Singleton
    protected FriendsAndFamilyManager provideFriendsAndFamilyManager(ProxyFactory proxyFactory, FriendsAndFamilyManagerImpl friendsAndFamilyManagerImpl) {
        return (FriendsAndFamilyManager) proxyFactory.createProxy(friendsAndFamilyManagerImpl);
    }

    @Singleton
    protected LinkResourceErrorKeyManager provideLinkResourceKeyManager(Context context, EntitlementLinkingConfiguration entitlementLinkingConfiguration) {
        return AnonymousClass1.$SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[entitlementLinkingConfiguration.getThemePark().ordinal()] != 1 ? new TMSLinkResourceErrorKeyManagerImpl() : new SFLinkResourceErrorKeyManagerImpl(context);
    }

    @Singleton
    protected LinkResourceManager provideLinkResourceManager(Context context, CommerceLinkingRepository commerceLinkingRepository, EntitlementLinkingConfiguration entitlementLinkingConfiguration, LinkResourceErrorKeyManager linkResourceErrorKeyManager, RemoteConfiguration remoteConfiguration) {
        return new LinkResourceManagerImpl(entitlementLinkingConfiguration, commerceLinkingRepository, linkResourceErrorKeyManager);
    }

    @Named("view_models")
    protected r1 provideLinkingConfirmFriendsAndFamilyViewModel(KLinkManager kLinkManager, k kVar, LinkingHelper linkingHelper, LinkResourceManager linkResourceManager, n nVar) {
        return new EntitlementLinkingConfirmFriendsAndFamilyViewModel(kLinkManager, kVar, linkingHelper, linkResourceManager, nVar);
    }

    @Named("view_models")
    protected r1 provideLinkingConfirmViewModel(KLinkManager kLinkManager, k kVar, LinkingHelper linkingHelper, LinkResourceManager linkResourceManager) {
        return new EntitlementLinkingConfirmViewModel(kLinkManager, kVar, linkingHelper, linkResourceManager);
    }

    @Singleton
    protected LinkingHelper provideLinkingHelper(Context context, RemoteConfiguration remoteConfiguration, a aVar, LinkResourceManager linkResourceManager, n nVar, AuthenticationManager authenticationManager, KLinkManager kLinkManager, EntitlementLinkingConfiguration entitlementLinkingConfiguration) {
        return new LinkingHelper(context, remoteConfiguration, aVar, linkResourceManager, nVar, authenticationManager, kLinkManager, entitlementLinkingConfiguration);
    }

    @Singleton
    protected TicketsAndPassesApiClient provideTicketsAndPassesApiClient(ProxyFactory proxyFactory, TicketsAndPassesApiClientImpl ticketsAndPassesApiClientImpl) {
        return (TicketsAndPassesApiClient) proxyFactory.createProxy(ticketsAndPassesApiClientImpl);
    }

    @Singleton
    protected KLinkManager provideTicketsAndPassesLinkManager(ProxyFactory proxyFactory, EntitlementLinkingConfiguration entitlementLinkingConfiguration, TicketsAndPassesApiClient ticketsAndPassesApiClient, TicketsAndPassesTmsApiClient ticketsAndPassesTmsApiClient, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper, ProfileManager profileManager) {
        return (KLinkManager) proxyFactory.createProxy(AnonymousClass1.$SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[entitlementLinkingConfiguration.getThemePark().ordinal()] != 1 ? new KTMSLinkManagerImpl(ticketsAndPassesTmsApiClient, tnPClientServicesNewRelicCrashHelper, profileManager) : new KSFLinkManagerImpl(ticketsAndPassesApiClient, entitlementLinkingConfiguration, tnPClientServicesNewRelicCrashHelper));
    }

    @Singleton
    protected TicketsAndPassesTmsApiClient provideTicketsAndPassesTmsApiClient(ProxyFactory proxyFactory, TicketsAndPassesTmsApiClientImpl ticketsAndPassesTmsApiClientImpl) {
        return (TicketsAndPassesTmsApiClient) proxyFactory.createProxy(ticketsAndPassesTmsApiClientImpl);
    }
}
