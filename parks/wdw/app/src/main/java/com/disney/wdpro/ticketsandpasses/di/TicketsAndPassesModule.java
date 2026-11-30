package com.disney.wdpro.ticketsandpasses.di;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.calendar.activities.CommerceCalendarHybridActivity;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.deeplink.c0;
import com.disney.wdpro.commons.deeplink.m0;
import com.disney.wdpro.commons.deeplink.n0;
import com.disney.wdpro.commons.deeplink.o0;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.passport.flutter.ui.PassportFlutterActivity;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.ui.anim.SlidingUpAnimation;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.ticketsandpasses.CouchbaseResourceConstants;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.analytics.AnalyticsManager;
import com.disney.wdpro.ticketsandpasses.analytics.DLRAnalyticsManagerImpl;
import com.disney.wdpro.ticketsandpasses.analytics.ShanghaiAnalyticsManagerImpl;
import com.disney.wdpro.ticketsandpasses.analytics.WDWAnalyticsManagerImpl;
import com.disney.wdpro.ticketsandpasses.couchbase.CBCommerceGlobalDAO;
import com.disney.wdpro.ticketsandpasses.couchbase.CBCommerceTnPDAO;
import com.disney.wdpro.ticketsandpasses.couchbase.CBParkHoursScheduleDAO;
import com.disney.wdpro.ticketsandpasses.couchbase.CommerceGlobalRepository;
import com.disney.wdpro.ticketsandpasses.couchbase.CommerceTnPRepository;
import com.disney.wdpro.ticketsandpasses.data.EntitlementsDataEvent;
import com.disney.wdpro.ticketsandpasses.flutter.ui.TicketsAndPassesFlutterActivity;
import com.disney.wdpro.ticketsandpasses.hybrid.APHybridBlockoutDeepLinkNavigationHelper;
import com.disney.wdpro.ticketsandpasses.link.TicketsAndPassesLinkValidator;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConstants;
import com.disney.wdpro.ticketsandpasses.linking.couchbase.CommerceLinking;
import com.disney.wdpro.ticketsandpasses.linking.couchbase.CommerceLinkingRepository;
import com.disney.wdpro.ticketsandpasses.linking.ui.helpers.LinkingHelper;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.FriendsAndFamilyManager;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager;
import com.disney.wdpro.ticketsandpasses.linking.utils.StringUtils;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.cms.TicketsAndPassesCMSApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.cms.TicketsAndPassesCMSApiClientImpl;
import com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClient;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import com.disney.wdpro.ticketsandpasses.ui.managers.CalendarDataManager;
import com.disney.wdpro.ticketsandpasses.ui.managers.CalendarDataManagerImpl;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManagerImpl;
import com.disney.wdpro.ticketsandpasses.ui.managers.EntitlementsManager;
import com.disney.wdpro.ticketsandpasses.ui.managers.EvasEntitlementManagerImpl;
import com.disney.wdpro.ticketsandpasses.ui.managers.OfflineContentManager;
import com.disney.wdpro.ticketsandpasses.ui.managers.OfflineContentManagerImpl;
import com.disney.wdpro.ticketsandpasses.ui.managers.ParkHoursScheduleRepository;
import com.disney.wdpro.ticketsandpasses.ui.managers.PersistenceManager;
import com.disney.wdpro.ticketsandpasses.ui.managers.PersistenceManagerImpl;
import com.disney.wdpro.ticketsandpasses.ui.managers.ShanghaiEntitlementsManagerImpl;
import com.disney.wdpro.ticketsandpasses.ui.managers.TicketsAndPassesProfileManager;
import com.disney.wdpro.ticketsandpasses.ui.managers.TicketsAndPassesProfileManagerImpl;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesDeepLinkUtils;
import com.google.common.base.y;
import com.google.common.collect.q1;
import java.util.Arrays;
import java.util.List;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
public class TicketsAndPassesModule {

    /* JADX INFO: renamed from: com.disney.wdpro.ticketsandpasses.di.TicketsAndPassesModule$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark;

        static {
            int[] iArr = new int[DisneyThemePark.values().length];
            $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark = iArr;
            try {
                iArr[DisneyThemePark.SHDR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[DisneyThemePark.DLR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[DisneyThemePark.WDW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static /* synthetic */ IntentNavigationEntry a(TicketsAndPassesNavigationEntriesProvider ticketsAndPassesNavigationEntriesProvider, boolean z, Context context, Uri uri) {
        if (uri.toString().contains(m0.LINKING.getLink())) {
            return ticketsAndPassesNavigationEntriesProvider.getLinkTicketsAndPassesNavigationEntry();
        }
        if (uri.toString().contains(m0.OVERVIEW.getLink())) {
            return ticketsAndPassesNavigationEntriesProvider.getBuyTicketsAndPassesNavigationEntry();
        }
        String string = uri.toString();
        m0 m0Var = m0.VIEW;
        if (string.contains(m0Var.getLink())) {
            return z ? createTicketsAndPassesFlutterFoundationEntry(context, extractSuffixAfterLink(uri, m0Var.getLink())) : ticketsAndPassesEntryWithVisualId(ticketsAndPassesNavigationEntriesProvider.getTicketsAndPassesNavigationEntry(), uri);
        }
        return ticketsAndPassesNavigationEntriesProvider.getSpecialEventsNavigationEntry(uri.getQueryParameter(TicketsAndPassesConstants.KEY_PRODUCT_TYPE));
    }

    public static /* synthetic */ IntentNavigationEntry b(Context context, Uri uri) {
        String string = uri.toString();
        int iIndexOf = string.indexOf(TicketsAndPassesConstants.DEEP_LINK_PASSPORT);
        return new IntentNavigationEntry.b(PassportFlutterActivity.Companion.a(context, iIndexOf != -1 ? string.substring(iIndexOf + 8) : "")).w(com.disney.wdpro.aligator.d.STACK).o().q().withLoginCheck().m();
    }

    public static /* synthetic */ IntentNavigationEntry c(TicketsAndPassesNavigationEntriesProvider ticketsAndPassesNavigationEntriesProvider, boolean z, Context context, TicketsAndPassesConfiguration ticketsAndPassesConfiguration, PersistenceManager persistenceManager, AuthenticationManager authenticationManager, CouchbaseResourceManager couchbaseResourceManager, CommerceHybridEnvironment commerceHybridEnvironment, Uri uri) {
        ListOfEntitlementsResponse cachedListOfEntitlementsResponse;
        if (uri.toString().contains(com.disney.wdpro.commons.deeplink.d.LINKING.getLink())) {
            return ticketsAndPassesNavigationEntriesProvider.getLinkTicketsAndPassesNavigationEntry();
        }
        if (uri.toString().contains(com.disney.wdpro.commons.deeplink.d.OVERVIEW.getLink())) {
            return ticketsAndPassesNavigationEntriesProvider.getBuyTicketsAndPassesNavigationEntry();
        }
        if (!uri.toString().contains(TicketsAndPassesConstants.DEEP_LINK_TICKET_TO_AP_UPGRADE)) {
            String string = uri.toString();
            com.disney.wdpro.commons.deeplink.d dVar = com.disney.wdpro.commons.deeplink.d.VIEW;
            if (string.contains(dVar.getLink())) {
                return z ? createTicketsAndPassesFlutterFoundationEntry(context, extractSuffixAfterLink(uri, dVar.getLink())) : ticketsAndPassesEntryWithVisualId(ticketsAndPassesNavigationEntriesProvider.getTicketsAndPassesNavigationEntry(), uri);
            }
            if (uri.toString().contains(TicketsAndPassesConstants.DEEP_LINK_BLOCKOUT_CALENDAR)) {
                return getBlockoutCalendarNavigationEntry(uri, ticketsAndPassesConfiguration, ticketsAndPassesNavigationEntriesProvider, couchbaseResourceManager, commerceHybridEnvironment, context, z);
            }
            return uri.toString().contains(TicketsAndPassesConstants.DEEP_LINK_PASSES_RENEW) ? ticketsAndPassesConfiguration.getAPRenewalNavigationEntry(null) : ticketsAndPassesNavigationEntriesProvider.getAPSalesNavigationEntry();
        }
        String strExtractVisualIdFromUri = TicketsAndPassesDeepLinkUtils.extractVisualIdFromUri(uri);
        if (!y.b(strExtractVisualIdFromUri) && (cachedListOfEntitlementsResponse = getCachedListOfEntitlementsResponse(ticketsAndPassesConfiguration, persistenceManager, authenticationManager, z)) != null) {
            try {
                return ticketsAndPassesConfiguration.getAPUpgradeNavigationEntry(cachedListOfEntitlementsResponse, strExtractVisualIdFromUri, null);
            } catch (Exception e) {
                e.getMessage();
                return z ? createTicketsAndPassesFlutterFoundationEntry(context, extractSuffixAfterLink(uri, com.disney.wdpro.commons.deeplink.d.VIEW.getLink())) : ticketsAndPassesEntryWithVisualId(ticketsAndPassesNavigationEntriesProvider.getTicketsAndPassesNavigationEntry(), uri);
            }
        }
        return getDefaultPassesEntryForUpgrade(uri, z, context, ticketsAndPassesNavigationEntriesProvider);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static IntentNavigationEntry createTicketsAndPassesFlutterFoundationEntry(Context context, String str) {
        return new IntentNavigationEntry.b(TicketsAndPassesFlutterActivity.INSTANCE.newIntent(context, str)).w(com.disney.wdpro.aligator.d.FOUNDATION).o().q().withLoginCheck().m();
    }

    public static /* synthetic */ IntentNavigationEntry d(TicketsAndPassesNavigationEntriesProvider ticketsAndPassesNavigationEntriesProvider, boolean z, Context context, Uri uri) {
        if (uri.toString().contains(n0.BUY.getLink())) {
            return ticketsAndPassesNavigationEntriesProvider.getTicketSalesNavigationEntry(uri.getQueryParameter(TicketsAndPassesConstants.KEY_PRODUCT_ID), uri.getQueryParameter(TicketsAndPassesConstants.KEY_AFFILIATION));
        }
        if (uri.toString().contains(n0.LINKING.getLink())) {
            return ticketsAndPassesNavigationEntriesProvider.getLinkTicketsAndPassesNavigationEntry();
        }
        if (uri.toString().contains(n0.OVERVIEW.getLink())) {
            return ticketsAndPassesNavigationEntriesProvider.getBuyTicketsAndPassesNavigationEntry();
        }
        String string = uri.toString();
        n0 n0Var = n0.VIEW;
        if (string.contains(n0Var.getLink())) {
            return z ? createTicketsAndPassesFlutterFoundationEntry(context, extractSuffixAfterLink(uri, n0Var.getLink())) : ticketsAndPassesEntryWithVisualId(ticketsAndPassesNavigationEntriesProvider.getTicketsAndPassesNavigationEntry(), uri);
        }
        return z ? createTicketsAndPassesFlutterFoundationEntry(context, extractSuffixAfterLink(uri, n0.TICKETS.getLink())) : ticketsAndPassesNavigationEntriesProvider.getTicketsAndPassesNavigationEntry();
    }

    private static String extractSuffixAfterLink(Uri uri, String str) {
        String string = uri.toString();
        int iIndexOf = string.indexOf(str);
        return iIndexOf == -1 ? "" : string.substring(iIndexOf + str.length());
    }

    private static IntentNavigationEntry getBlockoutCalendarNavigationEntry(Uri uri, TicketsAndPassesConfiguration ticketsAndPassesConfiguration, TicketsAndPassesNavigationEntriesProvider ticketsAndPassesNavigationEntriesProvider, CouchbaseResourceManager couchbaseResourceManager, CommerceHybridEnvironment commerceHybridEnvironment, Context context, boolean z) {
        String queryParameter = uri.getQueryParameter(TicketsAndPassesConstants.KEY_ID);
        if ("true".equals(uri.getQueryParameter(TicketsAndPassesConstants.KEY_IS_MEP))) {
            String calendarPath = couchbaseResourceManager.getCalendarPath(CouchbaseResourceConstants.MAIN_ENTRANCE_PASS);
            if (y.b(calendarPath)) {
                return z ? createTicketsAndPassesFlutterFoundationEntry(context, "") : ticketsAndPassesEntryWithVisualId(ticketsAndPassesNavigationEntriesProvider.getTicketsAndPassesNavigationEntry(), uri);
            }
            return new IntentNavigationEntry.b(CommerceCalendarHybridActivity.createIntent(context, "mepAccessCalendar", StringUtils.formatUrlForEnvironment(commerceHybridEnvironment.getHybridAdmissionCalendarUrl(), calendarPath, "passes/"))).w(com.disney.wdpro.aligator.d.STACK).withAnimations(new SlidingUpAnimation()).m();
        }
        boolean z2 = false;
        boolean z3 = ticketsAndPassesConfiguration.getThemePark() == DisneyThemePark.WDW;
        String calendarPathWDW = z3 ? getCalendarPathWDW(queryParameter, couchbaseResourceManager) : getCalendarPathDLR(queryParameter, couchbaseResourceManager);
        boolean zB = y.b(calendarPathWDW);
        if (z3 && !y.b(queryParameter) && !zB && isLegacyPass(queryParameter, couchbaseResourceManager)) {
            z2 = true;
        }
        if (zB) {
            return z ? createTicketsAndPassesFlutterFoundationEntry(context, "") : ticketsAndPassesEntryWithVisualId(ticketsAndPassesNavigationEntriesProvider.getTicketsAndPassesNavigationEntry(), uri);
        }
        if (!z2) {
            calendarPathWDW = StringUtils.formatUrlForEnvironment(commerceHybridEnvironment.getHybridAdmissionCalendarUrl(), calendarPathWDW, "passes/");
        }
        return new IntentNavigationEntry.b(CommerceCalendarHybridActivity.createIntent(context, "admissionCalendar", calendarPathWDW)).w(com.disney.wdpro.aligator.d.STACK).withAnimations(new SlidingUpAnimation()).m();
    }

    @Nullable
    private static ListOfEntitlementsResponse getCachedListOfEntitlementsResponse(TicketsAndPassesConfiguration ticketsAndPassesConfiguration, PersistenceManager persistenceManager, AuthenticationManager authenticationManager, boolean z) {
        ListOfEntitlementsResponse listOfEntitlementsResponseRetrieveEntitlementsFromFlutterDisk;
        try {
            String userSwid = authenticationManager.getUserSwid();
            if (y.b(userSwid)) {
                return null;
            }
            if (ticketsAndPassesConfiguration.getThemePark().equals(DisneyThemePark.DLR) && z && (listOfEntitlementsResponseRetrieveEntitlementsFromFlutterDisk = persistenceManager.retrieveEntitlementsFromFlutterDisk(userSwid)) != null) {
                return listOfEntitlementsResponseRetrieveEntitlementsFromFlutterDisk;
            }
            EntitlementsDataEvent entitlementsDataEventRetrieveEntitlementsFromDisk = persistenceManager.retrieveEntitlementsFromDisk(userSwid);
            if (entitlementsDataEventRetrieveEntitlementsFromDisk != null) {
                return entitlementsDataEventRetrieveEntitlementsFromDisk.getListOfEntitlementsResponse();
            }
            return null;
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    private static String getCalendarPathDLR(String str, CouchbaseResourceManager couchbaseResourceManager) {
        String calendarPath = y.b(str) ? couchbaseResourceManager.getCalendarPath("default") : couchbaseResourceManager.getCalendarPath(str);
        return (y.b(str) || !y.b(calendarPath)) ? calendarPath : couchbaseResourceManager.getCalendarPath("default");
    }

    private static String getCalendarPathWDW(String str, CouchbaseResourceManager couchbaseResourceManager) {
        String calendarPath = y.b(str) ? couchbaseResourceManager.getCalendarPath("default") : couchbaseResourceManager.getCalendarPath(str);
        if (y.b(str) || !isLegacyPass(str, couchbaseResourceManager)) {
            return (y.b(str) || !y.b(calendarPath)) ? calendarPath : couchbaseResourceManager.getCalendarPath("default");
        }
        return couchbaseResourceManager.getCalendarPath(CouchbaseResourceConstants.LEGACY_PASS_CALENDAR_CTA_URL);
    }

    private static IntentNavigationEntry getDefaultPassesEntryForUpgrade(Uri uri, boolean z, Context context, TicketsAndPassesNavigationEntriesProvider ticketsAndPassesNavigationEntriesProvider) {
        return z ? createTicketsAndPassesFlutterFoundationEntry(context, "") : ticketsAndPassesEntryWithVisualId(ticketsAndPassesNavigationEntriesProvider.getTicketsAndPassesNavigationEntry(), uri);
    }

    private static boolean isLegacyPass(String str, CouchbaseResourceManager couchbaseResourceManager) {
        String config = couchbaseResourceManager.getConfig(CouchbaseResourceConstants.LEGACY_PASSES_LIST);
        return (y.b(config) ? q1.i() : Arrays.asList(config.split(","))).contains(str);
    }

    private static boolean shouldUseTnpUplift(TicketsAndPassesConfiguration ticketsAndPassesConfiguration, com.disney.wdpro.commons.utils.a aVar, String str) {
        return ticketsAndPassesConfiguration.getThemePark().equals(DisneyThemePark.DLR) && aVar.b(str, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static IntentNavigationEntry ticketsAndPassesEntryWithVisualId(IntentNavigationEntry intentNavigationEntry, Uri uri) {
        return TicketsAndPassesDeepLinkUtils.applyVisualIdToNavigationEntry(intentNavigationEntry, uri);
    }

    @Singleton
    protected AnalyticsManager provideAnalyticsManager(TicketsAndPassesConfiguration ticketsAndPassesConfiguration) {
        int i = AnonymousClass2.$SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[ticketsAndPassesConfiguration.getThemePark().ordinal()];
        if (i != 1) {
            return i != 3 ? new DLRAnalyticsManagerImpl() : new WDWAnalyticsManagerImpl();
        }
        return new ShanghaiAnalyticsManagerImpl();
    }

    @Singleton
    protected CalendarDataManager provideCalendarDataManager(CalendarDataManagerImpl calendarDataManagerImpl) {
        return calendarDataManagerImpl;
    }

    @Singleton
    protected CommerceGlobalRepository provideCommerceGlobalRepository(@Named("finderDB") w wVar) {
        return new CBCommerceGlobalDAO(wVar, wVar.F(com.disney.wdpro.dash.couchbase.i.a.COMMERCE));
    }

    @Singleton
    protected CommerceTnPRepository provideCommerceTnPRepository(@Named("finderDB") w wVar) {
        return new CBCommerceTnPDAO(wVar, wVar.F(com.disney.wdpro.dash.couchbase.i.a.COMMERCE));
    }

    @Singleton
    protected CouchbaseResourceManager provideCouchbaseResourceManager(CommerceGlobalRepository commerceGlobalRepository, CommerceTnPRepository commerceTnPRepository, com.disney.wdpro.commons.utils.a aVar) {
        return new CouchbaseResourceManagerImpl(commerceGlobalRepository, commerceTnPRepository, aVar);
    }

    @Singleton
    protected EntitlementsManager provideEntitlementsManager(TicketsAndPassesConfiguration ticketsAndPassesConfiguration, UserApiClient userApiClient, ProfileManager profileManager, TicketsAndPassesApiClient ticketsAndPassesApiClient, TicketsAndPassesTmsApiClient ticketsAndPassesTmsApiClient, CalendarDataManager calendarDataManager, FriendsAndFamilyManager friendsAndFamilyManager, o oVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, x xVar, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper, AvatarApiClient avatarApiClient, CouchbaseResourceManager couchbaseResourceManager, AuthenticationManager authenticationManager) {
        return AnonymousClass2.$SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[ticketsAndPassesConfiguration.getThemePark().ordinal()] != 1 ? new EvasEntitlementManagerImpl(userApiClient, profileManager, ticketsAndPassesApiClient, ticketsAndPassesTmsApiClient, calendarDataManager, friendsAndFamilyManager, oVar, remoteConfiguration, aVar, ticketsAndPassesConfiguration, xVar, tnPClientServicesNewRelicCrashHelper, avatarApiClient, couchbaseResourceManager, authenticationManager) : new ShanghaiEntitlementsManagerImpl(userApiClient, profileManager, ticketsAndPassesApiClient, ticketsAndPassesTmsApiClient, friendsAndFamilyManager, oVar, ticketsAndPassesConfiguration, xVar, tnPClientServicesNewRelicCrashHelper, avatarApiClient, authenticationManager, remoteConfiguration, aVar);
    }

    @Singleton
    protected OfflineContentManager provideOfflineContentManager(ProxyFactory proxyFactory, OfflineContentManagerImpl offlineContentManagerImpl) {
        return (OfflineContentManager) proxyFactory.createProxy(offlineContentManagerImpl);
    }

    @Singleton
    protected ParkHoursScheduleRepository provideParkHoursScheduleRepository(@Named("finderDB") w wVar) {
        return new CBParkHoursScheduleDAO(wVar, wVar.F(com.disney.wdpro.dash.couchbase.i.a.CALENDAR));
    }

    @Singleton
    protected PersistenceManager providePersistenceManager(PersistenceManagerImpl persistenceManagerImpl) {
        return persistenceManagerImpl;
    }

    TicketsAndPassesCMSApiClient provideTicketsAndPassesCMSApiClient(ProxyFactory proxyFactory, TicketsAndPassesCMSApiClientImpl ticketsAndPassesCMSApiClientImpl) {
        return (TicketsAndPassesCMSApiClient) proxyFactory.createProxy(ticketsAndPassesCMSApiClientImpl);
    }

    @Singleton
    c0 provideTicketsAndPassesDeepLinks(final Context context, final TicketsAndPassesNavigationEntriesProvider ticketsAndPassesNavigationEntriesProvider, APHybridBlockoutDeepLinkNavigationHelper aPHybridBlockoutDeepLinkNavigationHelper, final TicketsAndPassesConfiguration ticketsAndPassesConfiguration, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, final CouchbaseResourceManager couchbaseResourceManager, final CommerceHybridEnvironment commerceHybridEnvironment, final PersistenceManager persistenceManager, final AuthenticationManager authenticationManager) {
        final boolean zShouldUseTnpUplift = shouldUseTnpUplift(ticketsAndPassesConfiguration, aVar, (String) remoteConfiguration.getAsType("minAppVersionForTnpUplift", String.class));
        com.disney.wdpro.commons.deeplink.b bVar = new com.disney.wdpro.commons.deeplink.b();
        bVar.register(n0.ROOT_CHOOSE_TICKETS.getLink(), ticketsAndPassesNavigationEntriesProvider.getBuyTicketsAndPassesNavigationEntry());
        bVar.register(n0.CHOOSE_TICKETS.getLink(), ticketsAndPassesNavigationEntriesProvider.getBuyTicketsAndPassesNavigationEntry());
        if (zShouldUseTnpUplift) {
            bVar.register(n0.ROOT_MY_TICKETS.getLink(), createTicketsAndPassesFlutterFoundationEntry(context, ""));
            bVar.register(n0.MY_TICKETS.getLink(), createTicketsAndPassesFlutterFoundationEntry(context, ""));
            bVar.register(o0.TICKETS_AND_PASSES.getLink(), new Function1() { // from class: com.disney.wdpro.ticketsandpasses.di.a
                public final Object invoke(Object obj) {
                    return TicketsAndPassesModule.createTicketsAndPassesFlutterFoundationEntry(context, TicketsAndPassesModule.extractSuffixAfterLink((Uri) obj, o0.TICKETS_AND_PASSES.getLink()));
                }
            });
        } else {
            bVar.register(n0.ROOT_MY_TICKETS.getLink(), ticketsAndPassesNavigationEntriesProvider.getTicketsAndPassesNavigationEntry());
            bVar.register(n0.MY_TICKETS.getLink(), ticketsAndPassesNavigationEntriesProvider.getTicketsAndPassesNavigationEntry());
            bVar.register(o0.TICKETS_AND_PASSES.getLink(), new Function1() { // from class: com.disney.wdpro.ticketsandpasses.di.b
                public final Object invoke(Object obj) {
                    return TicketsAndPassesModule.ticketsAndPassesEntryWithVisualId(ticketsAndPassesNavigationEntriesProvider.getTicketsAndPassesNavigationEntry(), (Uri) obj);
                }
            });
        }
        bVar.register(o0.LINK_TICKETS_AND_PASSES.getLink(), ticketsAndPassesNavigationEntriesProvider.getLinkTicketsAndPassesNavigationEntry());
        bVar.register(n0.ROOT_TICKET_SALES.getLink(), new Function1() { // from class: com.disney.wdpro.ticketsandpasses.di.c
            public final Object invoke(Object obj) {
                Uri uri = (Uri) obj;
                return ticketsAndPassesNavigationEntriesProvider.getTicketSalesNavigationEntry(uri.getQueryParameter(TicketsAndPassesConstants.KEY_PRODUCT_ID), uri.getQueryParameter(TicketsAndPassesConstants.KEY_AFFILIATION));
            }
        });
        bVar.register(n0.THEME_PARK_TICKET.getLink(), new Function1() { // from class: com.disney.wdpro.ticketsandpasses.di.d
            public final Object invoke(Object obj) {
                Uri uri = (Uri) obj;
                return ticketsAndPassesNavigationEntriesProvider.getTicketSalesNavigationEntry(uri.getQueryParameter(TicketsAndPassesConstants.KEY_PRODUCT_ID), uri.getQueryParameter(TicketsAndPassesConstants.KEY_AFFILIATION));
            }
        });
        bVar.register(APHybridBlockoutDeepLinkNavigationHelper.AP_BLOCKOUT_HYBRID_DEEP_LINK, aPHybridBlockoutDeepLinkNavigationHelper.getNavigationEntry());
        bVar.register(n0.TICKETS.getLink(), new Function1() { // from class: com.disney.wdpro.ticketsandpasses.di.e
            public final Object invoke(Object obj) {
                return TicketsAndPassesModule.d(ticketsAndPassesNavigationEntriesProvider, zShouldUseTnpUplift, context, (Uri) obj);
            }
        });
        bVar.register(com.disney.wdpro.commons.deeplink.d.PASSES.getLink(), new Function1() { // from class: com.disney.wdpro.ticketsandpasses.di.f
            public final Object invoke(Object obj) {
                return TicketsAndPassesModule.c(ticketsAndPassesNavigationEntriesProvider, zShouldUseTnpUplift, context, ticketsAndPassesConfiguration, persistenceManager, authenticationManager, couchbaseResourceManager, commerceHybridEnvironment, (Uri) obj);
            }
        });
        bVar.register(m0.SPECIAL_EVENTS.getLink(), new Function1() { // from class: com.disney.wdpro.ticketsandpasses.di.g
            public final Object invoke(Object obj) {
                return TicketsAndPassesModule.a(ticketsAndPassesNavigationEntriesProvider, zShouldUseTnpUplift, context, (Uri) obj);
            }
        });
        bVar.register(TicketsAndPassesConstants.DEEP_LINK_PASSPORT, new Function1() { // from class: com.disney.wdpro.ticketsandpasses.di.h
            public final Object invoke(Object obj) {
                return TicketsAndPassesModule.b(context, (Uri) obj);
            }
        });
        bVar.register(TicketsAndPassesConstants.DEEP_LINK_TNP_UPLIFT, new Function1() { // from class: com.disney.wdpro.ticketsandpasses.di.i
            public final Object invoke(Object obj) {
                return TicketsAndPassesModule.createTicketsAndPassesFlutterFoundationEntry(context, TicketsAndPassesModule.extractSuffixAfterLink((Uri) obj, TicketsAndPassesConstants.DEEP_LINK_TNP_UPLIFT));
            }
        });
        return bVar;
    }

    @Singleton
    protected TicketsAndPassesProfileManager provideTicketsAndPassesProfileManager(ProfileManager profileManager) {
        return new TicketsAndPassesProfileManagerImpl(profileManager);
    }

    protected y80.d provideTicketsAndPassesValidator(final RemoteConfiguration remoteConfiguration, final LinkingHelper linkingHelper, final n nVar, final TicketsAndPassesConfiguration ticketsAndPassesConfiguration, final CommerceLinkingRepository commerceLinkingRepository, final com.disney.wdpro.commons.utils.a aVar, final LinkResourceManager linkResourceManager) {
        return new y80.d() { // from class: com.disney.wdpro.ticketsandpasses.di.TicketsAndPassesModule.1
            @NotNull
            public y80.b getType() {
                return y80.b.TICKETS_AND_PASSES_VALIDATOR;
            }

            @NotNull
            public y80.a getValidator() {
                return new TicketsAndPassesLinkValidator(remoteConfiguration, nVar, ticketsAndPassesConfiguration, linkingHelper, aVar, linkResourceManager);
            }

            @Nullable
            public List<String> provideInitialValidationRegex() {
                return (com.disney.wdpro.commons.utils.d.a(commerceLinkingRepository.getCommerceLinking()) || commerceLinkingRepository.getCommerceLinking().get(0) == null || ((CommerceLinking) commerceLinkingRepository.getCommerceLinking().get(0)).getValidationRegexs() == null || ((CommerceLinking) commerceLinkingRepository.getCommerceLinking().get(0)).getValidationRegexs().get(EntitlementLinkingConstants.ENTITLEMENT_CODE_REGEX) == null) ? q1.i() : q1.l(new String[]{((CommerceLinking) commerceLinkingRepository.getCommerceLinking().get(0)).getValidationRegexs().get(EntitlementLinkingConstants.ENTITLEMENT_CODE_REGEX)});
            }
        };
    }
}
