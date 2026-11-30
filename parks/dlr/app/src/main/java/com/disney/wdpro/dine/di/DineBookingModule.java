package com.disney.wdpro.dine.di;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commerce_hybrid_ui.dine.activities.DineHybridActivity;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.deeplink.a0;
import com.disney.wdpro.commons.deeplink.b;
import com.disney.wdpro.commons.deeplink.l;
import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dine.couchbase.CBCommerceDineDetailDAO;
import com.disney.wdpro.dine.couchbase.CBCommerceGlobalDAO;
import com.disney.wdpro.dine.couchbase.CommerceDineDetailRepository;
import com.disney.wdpro.dine.couchbase.CommerceGlobalRepository;
import com.disney.wdpro.dine.mvvm.booking.DineSearchActivity;
import com.disney.wdpro.dine.mvvm.reservation.ReservationDetailFoundationActivity;
import com.disney.wdpro.dine.service.manager.DineBookingManager;
import com.disney.wdpro.dine.service.manager.DineBookingManagerImpl;
import com.disney.wdpro.dine.service.manager.DineFacilityManager;
import com.disney.wdpro.dine.service.manager.DineFacilityManagerImpl;
import com.disney.wdpro.dine.service.manager.DineReservationOrchestrationManager;
import com.disney.wdpro.dine.service.manager.DineReservationOrchestrationManagerImpl;
import com.disney.wdpro.dine.service.manager.ReservationDetailManager;
import com.disney.wdpro.dine.service.manager.ReservationDetailManagerImpl;
import com.disney.wdpro.dine.service.manager.cms.CBCommerceDineDetailManager;
import com.disney.wdpro.dine.service.manager.cms.CBCommerceDineDetailManagerImpl;
import com.disney.wdpro.dine.service.manager.cms.DineCMSApiClient;
import com.disney.wdpro.dine.service.manager.cms.DineCMSApiClientImpl;
import com.disney.wdpro.dine.service.manager.cms.DineCMSManager;
import com.disney.wdpro.dine.service.manager.cms.DineCMSManagerImpl;
import com.disney.wdpro.dine.service.manager.cms.GlobalResourceManager;
import com.disney.wdpro.dine.service.manager.cms.GlobalResourceManagerImpl;
import com.disney.wdpro.dine.service.manager.order.booking.BookingReservationManager;
import com.disney.wdpro.dine.service.manager.order.booking.BookingReservationManagerImpl;
import com.disney.wdpro.dine.service.manager.order.modify.ModifyReservationManager;
import com.disney.wdpro.dine.service.manager.order.modify.ModifyReservationManagerImpl;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.facilityui.manager.e0;
import com.disney.wdpro.facilityui.manager.n;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.manager.ProfileManagerImpl;
import com.disney.wdpro.service.business.dining.DiningApiClient;
import com.disney.wdpro.service.business.dining.DiningApiClientImpl;
import com.disney.wdpro.service.business.dining.FeatureToggleWrapper;
import com.google.common.base.y;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class DineBookingModule {
    public static final String SYNCHRONOUS_FACILITY_MANAGER_INJECT_PARAM = "SyncFacilityManager";
    public static final String SYNCHRONOUS_PROFILE_MANAGER_INJECT_PARAM = "SyncProfileManager";

    public static /* synthetic */ IntentNavigationEntry a(Context context, Uri uri) {
        if (uri.toString().contains(l.ITINERARY.getLink())) {
            String queryParameter = uri.getQueryParameter("id");
            String strDecode = Uri.decode(uri.getQueryParameter(DineConstants.DEEP_LINK_COMPLETION_DEEP_LINK));
            if (y.b(queryParameter)) {
                return null;
            }
            return new IntentNavigationEntry.b(ReservationDetailFoundationActivity.createIntent(context, queryParameter, strDecode)).w(d.FOUNDATION).withLoginCheck().m();
        }
        if (!uri.toString().contains(DineConstants.DEEP_LINK_RESERVATION_DETAIL)) {
            return uri.toString().contains(DineConstants.DEEP_LINK_RESERVATION) ? new IntentNavigationEntry.b(DineHybridActivity.createIntent(context, uri.getQueryParameter("id"), uri.getQueryParameter("partySize"), uri.getQueryParameter(DineConstants.DEEP_LINK_PARAMETER_DATE), uri.getQueryParameter(DineConstants.DEEP_LINK_COMPLETION_DEEP_LINK), (String) null)).v(DineSearchActivity.DINE_SEARCH_REQUEST_CODE).withAnimations(new com.disney.wdpro.support.anim.d()).w(d.STACK).m() : new IntentNavigationEntry.b(DineHybridActivity.createIntent(context, uri.getQueryParameter("id"), (String) null, (String) null, (String) null, (String) null)).v(DineSearchActivity.DINE_SEARCH_REQUEST_CODE).withAnimations(new com.disney.wdpro.support.anim.d()).w(d.STACK).m();
        }
        String strDecode2 = Uri.decode(uri.getQueryParameter(DineConstants.DEEP_LINK_COMPLETION_DEEP_LINK));
        String queryParameter2 = uri.getQueryParameter("confirmationNumber");
        if (y.b(queryParameter2)) {
            return null;
        }
        return ReservationDetailFoundationActivity.newNavigationEntry(context, queryParameter2, strDecode2);
    }

    @Singleton
    protected DineCMSManager provideCMSManager(DineCMSManagerImpl dineCMSManagerImpl) {
        return dineCMSManagerImpl;
    }

    @Singleton
    protected CBCommerceDineDetailManager provideCommerceDineDetailManager(CommerceDineDetailRepository commerceDineDetailRepository) {
        return new CBCommerceDineDetailManagerImpl(commerceDineDetailRepository);
    }

    @Singleton
    protected CommerceDineDetailRepository provideCommerceDineDetailRepository(@Named("finderDB") w wVar) {
        return new CBCommerceDineDetailDAO(wVar, wVar.F(i.a.COMMERCE));
    }

    @Singleton
    protected CommerceGlobalRepository provideCommerceGlobalRepository(@Named("finderDB") w wVar) {
        return new CBCommerceGlobalDAO(wVar, wVar.F(i.a.COMMERCE));
    }

    @Singleton
    BookingReservationManager provideCreateDineOrderManager(ProxyFactory proxyFactory, BookingReservationManagerImpl bookingReservationManagerImpl) {
        return (BookingReservationManager) proxyFactory.createProxy(bookingReservationManagerImpl);
    }

    a0 provideDeepLinkNavigationProvider(final Context context, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        b bVar = new b();
        bVar.register(l.DINING.getLink(), new Function1() { // from class: com.disney.wdpro.dine.di.a
            public final Object invoke(Object obj) {
                return DineBookingModule.a(context, (Uri) obj);
            }
        });
        return bVar;
    }

    @Singleton
    DineCMSApiClient provideDineCMSApiClient(DineCMSApiClientImpl dineCMSApiClientImpl) {
        return dineCMSApiClientImpl;
    }

    @Singleton
    DineReservationOrchestrationManager provideDineReservationOrchestrationManager(ProxyFactory proxyFactory, DineReservationOrchestrationManagerImpl dineReservationOrchestrationManagerImpl) {
        return (DineReservationOrchestrationManager) proxyFactory.createProxy(dineReservationOrchestrationManagerImpl);
    }

    @Singleton
    DiningApiClient provideDiningApiClient(ProxyFactory proxyFactory, DiningApiClientImpl diningApiClientImpl) {
        return (DiningApiClient) proxyFactory.createProxy(diningApiClientImpl);
    }

    @Singleton
    FeatureToggleWrapper provideFeatureToggleWrapper(RemoteConfiguration remoteConfiguration, @Named("isDineBookingEndpointEnabled") boolean z) {
        return new FeatureToggleWrapper(z);
    }

    @Singleton
    protected GlobalResourceManager provideGlobalResourceManager(CommerceGlobalRepository commerceGlobalRepository) {
        return new GlobalResourceManagerImpl(commerceGlobalRepository);
    }

    @Named("isDineBookingEndpointEnabled")
    Boolean provideIsDineBookingEndpointEnabled(RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        return Boolean.valueOf(aVar.b((String) remoteConfiguration.getAsType("minAppVersionForDineBookingEndpoint", String.class), false));
    }

    @Singleton
    ModifyReservationManager provideModifyDineOrderManager(ProxyFactory proxyFactory, ModifyReservationManagerImpl modifyReservationManagerImpl) {
        return (ModifyReservationManager) proxyFactory.createProxy(modifyReservationManagerImpl);
    }

    @Singleton
    ReservationDetailManager provideReservationDetailManager(ProxyFactory proxyFactory, ReservationDetailManagerImpl reservationDetailManagerImpl) {
        return (ReservationDetailManager) proxyFactory.createProxy(reservationDetailManagerImpl);
    }

    @Singleton
    @Named(SYNCHRONOUS_FACILITY_MANAGER_INJECT_PARAM)
    n provideSynchronousFacilityUIManager(e0 e0Var) {
        return e0Var;
    }

    @Singleton
    @Named(SYNCHRONOUS_PROFILE_MANAGER_INJECT_PARAM)
    ProfileManager provideSynchronousProfileManager(ProfileManagerImpl profileManagerImpl) {
        return profileManagerImpl;
    }

    @Singleton
    DineBookingManager providesDineBookingManager(ProxyFactory proxyFactory, DineBookingManagerImpl dineBookingManagerImpl) {
        return (DineBookingManager) proxyFactory.createProxy(dineBookingManagerImpl);
    }

    @Singleton
    DineFacilityManager providesDineFacilityManager(ProxyFactory proxyFactory, DineFacilityManagerImpl dineFacilityManagerImpl) {
        return (DineFacilityManager) proxyFactory.createProxy(dineFacilityManagerImpl);
    }
}
