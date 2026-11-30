package com.disney.wdpro.my_plans_ui.di;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.deeplink.c0;
import com.disney.wdpro.commons.deeplink.l0;
import com.disney.wdpro.commons.deeplink.z;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClientImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.my_plans_ui.adapter.ParkPassDelegateAdapter;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManager;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.disney.wdpro.my_plans_ui.manager.MyPlansManager;
import com.disney.wdpro.my_plans_ui.manager.MyPlansManagerImpl;
import com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridActivity;
import com.disney.wdpro.my_plans_ui.ui.activity.MyPlansDetailsScreenActivity;
import com.disney.wdpro.my_plans_ui.ui.activity.ResortHybridEnvironment;
import com.disney.wdpro.my_plans_ui.util.ItemMappingImpl;
import com.disney.wdpro.my_plans_ui.util.ItemsMapping;
import com.disney.wdpro.service.business.itinerary.ItineraryApiClient;
import com.disney.wdpro.service.business.itinerary.ItineraryApiClientImpl;
import com.google.common.base.y;
import java.util.HashMap;
import javax.inject.Singleton;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes10.dex */
public class MyPlansUIModule {
    private static final String ID_CONTEXT_VALUE = "CRSREFID";
    private static final String MODE_VALUE = "charge";
    private static final String TYPE_VALUE = "ExternalReference";

    public static /* synthetic */ IntentNavigationEntry a(Context context, String str, Uri uri) {
        String queryParameter = uri.getQueryParameter("reservationNumber");
        String queryParameter2 = uri.getQueryParameter("hotelCode");
        if (queryParameter == null || queryParameter2 == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("reservationId", queryParameter);
        map.put("hotelCode", queryParameter2);
        map.put(EADetailsManagerImpl.TYPE, TYPE_VALUE);
        map.put("idContext", ID_CONTEXT_VALUE);
        return new IntentNavigationEntry.b(ItineraryHybridActivity.createIntentForUrl(context, str, map)).w(com.disney.wdpro.aligator.d.STACK).m();
    }

    public static /* synthetic */ IntentNavigationEntry b(Context context, String str, Uri uri) {
        String queryParameter = uri.getQueryParameter("reservationNumber");
        if (queryParameter == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("reservationNumber", queryParameter);
        return new IntentNavigationEntry.b(ItineraryHybridActivity.createIntentForUrl(context, str, map)).w(com.disney.wdpro.aligator.d.FOUNDATION).m();
    }

    public static /* synthetic */ IntentNavigationEntry c(Context context, String str, Uri uri) {
        String queryParameter = uri.getQueryParameter("reservationNumber");
        String queryParameter2 = uri.getQueryParameter("hotelCode");
        if (queryParameter == null || queryParameter2 == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("reservationId", queryParameter);
        map.put("hotelCode", queryParameter2);
        map.put("idType", TYPE_VALUE);
        map.put("mode", MODE_VALUE);
        map.put("idContext", ID_CONTEXT_VALUE);
        return new IntentNavigationEntry.b(ItineraryHybridActivity.createIntentForUrl(context, str, map)).w(com.disney.wdpro.aligator.d.STACK).withLoginCheck().m();
    }

    public static /* synthetic */ IntentNavigationEntry d(Context context, String str, Uri uri) {
        String queryParameter = uri.getQueryParameter("reservationNumber");
        String queryParameter2 = uri.getQueryParameter("hotelCode");
        if (queryParameter == null || queryParameter2 == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("reservationId", queryParameter);
        map.put("hotelCode", queryParameter2);
        return new IntentNavigationEntry.b(ItineraryHybridActivity.createIntentForUrl(context, str, map)).w(com.disney.wdpro.aligator.d.STACK).m();
    }

    public static /* synthetic */ IntentNavigationEntry e(Context context, Uri uri) {
        String queryParameter = uri.getQueryParameter("id");
        String strE = y.e(Uri.decode(uri.getQueryParameter("completionDeepLink")));
        if (queryParameter != null) {
            return new IntentNavigationEntry.b(MyPlansDetailsScreenActivity.createEECDetailIntent(context, queryParameter, strE)).v(100).x(R.id.tabContainer, context.getString(R.string.foundationTransitionName)).m();
        }
        return null;
    }

    @Singleton
    c0 provideEnchantingExtrasDeepLinks(final Context context) {
        com.disney.wdpro.commons.deeplink.b bVar = new com.disney.wdpro.commons.deeplink.b();
        bVar.register(z.EEC_DETAIL_SCREEN.getLink(), new Function1() { // from class: com.disney.wdpro.my_plans_ui.di.e
            public final Object invoke(Object obj) {
                return MyPlansUIModule.e(context, (Uri) obj);
            }
        });
        return bVar;
    }

    @Singleton
    EADetailsManager provideExpeditedAccessDetailsManager(ProxyFactory proxyFactory, EADetailsManagerImpl eADetailsManagerImpl) {
        return (EADetailsManager) proxyFactory.createProxy(eADetailsManagerImpl);
    }

    @Singleton
    c0 provideHybridDeepLinkChargeBarcode(final Context context, ResortHybridEnvironment resortHybridEnvironment) {
        com.disney.wdpro.commons.deeplink.b bVar = new com.disney.wdpro.commons.deeplink.b();
        final String resortChargeBarcodeUrl = resortHybridEnvironment.getResortChargeBarcodeUrl();
        bVar.register(l0.CHARGE_BARCODE.getLink(), new Function1() { // from class: com.disney.wdpro.my_plans_ui.di.a
            public final Object invoke(Object obj) {
                return MyPlansUIModule.c(context, resortChargeBarcodeUrl, (Uri) obj);
            }
        });
        return bVar;
    }

    @Singleton
    c0 provideHybridDeepLinkCheckIn(final Context context, ResortHybridEnvironment resortHybridEnvironment) {
        com.disney.wdpro.commons.deeplink.b bVar = new com.disney.wdpro.commons.deeplink.b();
        final String resortCheckInUrl = resortHybridEnvironment.getResortCheckInUrl();
        bVar.register(l0.OLCI.getLink(), new Function1() { // from class: com.disney.wdpro.my_plans_ui.di.b
            public final Object invoke(Object obj) {
                return MyPlansUIModule.d(context, resortCheckInUrl, (Uri) obj);
            }
        });
        return bVar;
    }

    @Singleton
    c0 provideHybridDeepLinkCheckOut(final Context context, ResortHybridEnvironment resortHybridEnvironment) {
        com.disney.wdpro.commons.deeplink.b bVar = new com.disney.wdpro.commons.deeplink.b();
        final String resortCheckOutUrl = resortHybridEnvironment.getResortCheckOutUrl();
        bVar.register(l0.OLCO.getLink(), new Function1() { // from class: com.disney.wdpro.my_plans_ui.di.c
            public final Object invoke(Object obj) {
                return MyPlansUIModule.a(context, resortCheckOutUrl, (Uri) obj);
            }
        });
        return bVar;
    }

    @Singleton
    c0 provideHybridDeepLinkDetail(final Context context, ResortHybridEnvironment resortHybridEnvironment) {
        com.disney.wdpro.commons.deeplink.b bVar = new com.disney.wdpro.commons.deeplink.b();
        final String resortDetailsUrl = resortHybridEnvironment.getResortDetailsUrl();
        bVar.register(l0.RESERVATION_DETAILS.getLink(), new Function1() { // from class: com.disney.wdpro.my_plans_ui.di.d
            public final Object invoke(Object obj) {
                return MyPlansUIModule.b(context, resortDetailsUrl, (Uri) obj);
            }
        });
        return bVar;
    }

    @Singleton
    c0 provideHybridResortClaimDeepLink(Context context, ResortHybridEnvironment resortHybridEnvironment) {
        com.disney.wdpro.commons.deeplink.b bVar = new com.disney.wdpro.commons.deeplink.b();
        bVar.register(l0.CLAIM.getLink(), new IntentNavigationEntry.b(ItineraryHybridActivity.createIntentForUrl(context, resortHybridEnvironment.getResortClaimUrl(), new HashMap())).w(com.disney.wdpro.aligator.d.STACK).m());
        return bVar;
    }

    @Singleton
    c0 provideHybridResortSummaryListDeepLink(Context context, ResortHybridEnvironment resortHybridEnvironment) {
        com.disney.wdpro.commons.deeplink.b bVar = new com.disney.wdpro.commons.deeplink.b();
        bVar.register(l0.SUMMARY_LIST.getLink(), new IntentNavigationEntry.b(ItineraryHybridActivity.createIntentForUrl(context, resortHybridEnvironment.getResortSummaryListUrl(), new HashMap())).w(com.disney.wdpro.aligator.d.FOUNDATION).m());
        return bVar;
    }

    @Singleton
    ItemsMapping provideItemMapping(ProxyFactory proxyFactory, ItemMappingImpl itemMappingImpl) {
        return (ItemsMapping) proxyFactory.createProxy(itemMappingImpl);
    }

    @Singleton
    ItineraryApiClient provideItineraryApiClient(ProxyFactory proxyFactory, ItineraryApiClientImpl itineraryApiClientImpl) {
        return (ItineraryApiClient) proxyFactory.createProxy(itineraryApiClientImpl);
    }

    @Singleton
    ItineraryCacheApiClient provideItineraryCacheApiClient(ProxyFactory proxyFactory, ItineraryCacheApiClientImpl itineraryCacheApiClientImpl) {
        return (ItineraryCacheApiClient) proxyFactory.createProxy(itineraryCacheApiClientImpl);
    }

    @Singleton
    MyPlansManager provideMyPlansManager(ProxyFactory proxyFactory, MyPlansManagerImpl myPlansManagerImpl) {
        return (MyPlansManager) proxyFactory.createProxy(myPlansManagerImpl);
    }

    public ParkPassDelegateAdapter.ParkPassDelegateAdapterConfiguration provideParkPassDelegateAdapterConfiguration(MyPlansRepository myPlansRepository, x xVar, k kVar, com.disney.wdpro.commons.utils.a aVar) {
        return new ParkPassDelegateAdapter.ParkPassDelegateAdapterConfiguration(xVar, myPlansRepository, kVar, aVar);
    }
}
