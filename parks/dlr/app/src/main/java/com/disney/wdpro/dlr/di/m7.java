package com.disney.wdpro.dlr.di;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.dine.mvvm.reservation.ReservationDetailFoundationActivity;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.analytics.EventConstantsKt;
import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.my_plans_ui.adapter.DiningDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.EECDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.FDSDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.FastPassDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.FlexEntitlementAdapter;
import com.disney.wdpro.my_plans_ui.adapter.HotelBenefitDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.LineEntitlementDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.NonBookableAttractionDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.NonBookableDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.NonBookableQSRDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.NonStandardFastPassDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.ParkPassDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.PersonalScheduleDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.ResortDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.ResortDlrDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.TruncatedDlrResortDelegateAdapter;
import com.disney.wdpro.my_plans_ui.decorator.MyPlansItemKey;
import com.disney.wdpro.my_plans_ui.model.UIDiningItem;
import com.disney.wdpro.my_plans_ui.model.UIDlrResortItem;
import com.disney.wdpro.my_plans_ui.model.UIEECItem;
import com.disney.wdpro.my_plans_ui.model.UIFDSItem;
import com.disney.wdpro.my_plans_ui.model.UIFastPassItem;
import com.disney.wdpro.my_plans_ui.model.UIFlexEntitlementItem;
import com.disney.wdpro.my_plans_ui.model.UIHotelBenefitItem;
import com.disney.wdpro.my_plans_ui.model.UIItineraryItem;
import com.disney.wdpro.my_plans_ui.model.UILineEntitlementItem;
import com.disney.wdpro.my_plans_ui.model.UIPersonalScheduleItem;
import com.disney.wdpro.my_plans_ui.model.UIResortItem;
import com.disney.wdpro.my_plans_ui.model.UITruncatedDlrResortItem;
import com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridActivity;
import com.disney.wdpro.my_plans_ui.ui.activity.MyPlansDetailsScreenActivity;
import com.disney.wdpro.my_plans_ui.ui.activity.ResortHybridEnvironment;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.service.model.resort_dlr.DlrResortItem;
import java.util.HashMap;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class m7 {
    public static final String ANALYTICS_CARD_MODEL_PROVIDER = "ANALYTICS_CARD_MODEL_PROVIDER";
    public static final String RESORT_NAVIGATION_ENTRY_PROVIDER = "resort_navigation_entry_provider";

    class a implements TruncatedDlrResortDelegateAdapter.TruncatedDlrResortAdapterConfiguration {
        final /* synthetic */ Context val$context;
        final /* synthetic */ com.disney.wdpro.support.recyclerview.d val$recyclerViewAnalyticsModelProvider;
        final /* synthetic */ ResortHybridEnvironment val$resortHybridEnvironment;

        a(Context context, ResortHybridEnvironment resortHybridEnvironment, com.disney.wdpro.support.recyclerview.d dVar) {
            this.val$context = context;
            this.val$resortHybridEnvironment = resortHybridEnvironment;
            this.val$recyclerViewAnalyticsModelProvider = dVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.disney.wdpro.analytics.m getCardAnalyticsModel(UITruncatedDlrResortItem uITruncatedDlrResortItem) {
            return this.val$recyclerViewAnalyticsModelProvider.getCardAnalyticsModel(uITruncatedDlrResortItem);
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public NavigationEntry getNavigationEntry(UITruncatedDlrResortItem uITruncatedDlrResortItem) {
            return new IntentNavigationEntry.b(m7.this.v(this.val$context, this.val$resortHybridEnvironment, uITruncatedDlrResortItem.getItineraryItem())).m();
        }
    }

    public static /* synthetic */ NavigationEntry g(DLREnvironment dLREnvironment, Context context, com.disney.wdpro.commons.adapter.g gVar) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(dLREnvironment.getEntryReservationUrl()));
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            return new IntentNavigationEntry.b(intent).m();
        }
        return null;
    }

    public static /* synthetic */ NavigationEntry i(UIResortItem uIResortItem) {
        uIResortItem.getItineraryItem();
        return null;
    }

    public static /* synthetic */ View k(ResortItem resortItem, im.b bVar, boolean z) {
        return null;
    }

    public static /* synthetic */ NavigationEntry p(Context context, com.disney.wdpro.commons.adapter.g gVar) {
        ((UIPersonalScheduleItem) gVar).getItineraryItem();
        return new IntentNavigationEntry.b(new Intent()).x(com.disney.wdpro.dlr.s.tabContainer, context.getString(com.disney.wdpro.dlr.t.foundationTransitionName)).q().m();
    }

    public static IntentNavigationEntry s(String str, String str2, String str3, Context context) {
        return new IntentNavigationEntry.b(com.disney.wdpro.commons.deeplink.o0.c(com.disney.wdpro.commons.deeplink.o0.a(context, new Uri.Builder().appendEncodedPath(com.disney.wdpro.commons.deeplink.q.DETAIL.getLink()).appendQueryParameter(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, str).appendQueryParameter("context", "expeditedAccess").appendQueryParameter("entitlementId", str2).appendQueryParameter("entitlementIdEntityType", str3).toString()))).x(com.disney.wdpro.dlr.s.tabContainer, context.getString(com.disney.wdpro.dlr.t.foundationTransitionName)).m();
    }

    public static IntentNavigationEntry t(ItineraryItem itineraryItem, Context context) {
        return new IntentNavigationEntry.b(com.disney.wdpro.commons.deeplink.o0.c(com.disney.wdpro.commons.deeplink.o0.a(context, new Uri.Builder().appendEncodedPath(com.disney.wdpro.commons.deeplink.w.NON_STANDARD_DETAIL.getLink()).appendQueryParameter("entitlementIds", itineraryItem.getId()).toString()))).x(com.disney.wdpro.dlr.s.tabContainer, context.getString(com.disney.wdpro.dlr.t.foundationTransitionName)).m();
    }

    public static IntentNavigationEntry u(ItineraryItem itineraryItem, Context context) {
        return new IntentNavigationEntry.b(com.disney.wdpro.commons.deeplink.o0.c(com.disney.wdpro.commons.deeplink.o0.a(context, new Uri.Builder().appendEncodedPath(com.disney.wdpro.commons.deeplink.w.PARK_PASS_DETAIL.getLink()).appendQueryParameter("entitlementIds", itineraryItem.getId().split(EventConstantsKt.CHECK_IN_SEMICOLON_SYMBOL)[0]).toString()))).x(com.disney.wdpro.dlr.s.tabContainer, context.getString(com.disney.wdpro.dlr.t.foundationTransitionName)).m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Intent v(Context context, ResortHybridEnvironment resortHybridEnvironment, ItineraryItem itineraryItem) {
        HashMap map = new HashMap();
        map.put("reservationNumber", ((DlrResortItem) itineraryItem).getReservationNumber());
        return ItineraryHybridActivity.createIntentForUrl(context, resortHybridEnvironment.getResortDetailsUrl(), map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ NavigationEntry w(Context context, ResortHybridEnvironment resortHybridEnvironment, UIDlrResortItem uIDlrResortItem) {
        return new IntentNavigationEntry.b(v(context, resortHybridEnvironment, uIDlrResortItem.getItineraryItem())).m();
    }

    @MyPlansItemKey(5012)
    @Named("my_plans_adapters")
    public com.disney.wdpro.commons.adapter.c A(final Context context, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar, FDSDelegateAdapter fDSDelegateAdapter) {
        return new com.disney.wdpro.support.recyclerview.b.b(fDSDelegateAdapter).f(new com.disney.wdpro.support.recyclerview.f() { // from class: com.disney.wdpro.dlr.di.x6
            public final NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
                return m7.t(((UIFDSItem) gVar).getItineraryItem(), context);
            }
        }).e(dVar).d();
    }

    @MyPlansItemKey(5004)
    @Named("my_plans_adapters")
    public com.disney.wdpro.commons.adapter.c B(final Context context, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar, FastPassDelegateAdapter fastPassDelegateAdapter) {
        return new com.disney.wdpro.support.recyclerview.b.b(fastPassDelegateAdapter).f(new com.disney.wdpro.support.recyclerview.f() { // from class: com.disney.wdpro.dlr.di.w6
            public final NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
                return m7.u(((UIFastPassItem) gVar).getItineraryItem(), context);
            }
        }).e(dVar).d();
    }

    @MyPlansItemKey(5014)
    @Named("my_plans_adapters")
    public com.disney.wdpro.commons.adapter.c C(final Context context, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar, FlexEntitlementAdapter flexEntitlementAdapter) {
        return new com.disney.wdpro.support.recyclerview.b.b(flexEntitlementAdapter).f(new com.disney.wdpro.support.recyclerview.f() { // from class: com.disney.wdpro.dlr.di.f7
            public final NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
                UIFlexEntitlementItem uIFlexEntitlementItem = (UIFlexEntitlementItem) gVar;
                return m7.s(uIFlexEntitlementItem.getFacilityId(), uIFlexEntitlementItem.getId(), uIFlexEntitlementItem.getType(), context);
            }
        }).e(dVar).d();
    }

    @MyPlansItemKey(5017)
    @Named("my_plans_adapters")
    public com.disney.wdpro.commons.adapter.c D(final Context context, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar, HotelBenefitDelegateAdapter hotelBenefitDelegateAdapter) {
        return new com.disney.wdpro.support.recyclerview.b.b(hotelBenefitDelegateAdapter).f(new com.disney.wdpro.support.recyclerview.f() { // from class: com.disney.wdpro.dlr.di.z6
            public final NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
                return m7.t(((UIHotelBenefitItem) gVar).getItineraryItem(), context);
            }
        }).e(dVar).d();
    }

    @MyPlansItemKey(5013)
    @Named("my_plans_adapters")
    public com.disney.wdpro.commons.adapter.c E(final Context context, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar, LineEntitlementDelegateAdapter lineEntitlementDelegateAdapter) {
        return new com.disney.wdpro.support.recyclerview.b.b(lineEntitlementDelegateAdapter).f(new com.disney.wdpro.support.recyclerview.f() { // from class: com.disney.wdpro.dlr.di.e7
            public final NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
                UILineEntitlementItem uILineEntitlementItem = (UILineEntitlementItem) gVar;
                return m7.s(uILineEntitlementItem.getFacilityId(), uILineEntitlementItem.getId(), uILineEntitlementItem.getType(), context);
            }
        }).e(dVar).d();
    }

    @MyPlansItemKey(5007)
    @Named("my_plans_adapters")
    public com.disney.wdpro.commons.adapter.c F(final Context context, NonBookableAttractionDelegateAdapter nonBookableAttractionDelegateAdapter, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar) {
        return new com.disney.wdpro.support.recyclerview.b.b(nonBookableAttractionDelegateAdapter).f(new com.disney.wdpro.support.recyclerview.f() { // from class: com.disney.wdpro.dlr.di.v6
            public final NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
                return new IntentNavigationEntry.b(new Intent()).x(com.disney.wdpro.dlr.s.tabContainer, context.getString(com.disney.wdpro.dlr.t.foundationTransitionName)).q().m();
            }
        }).e(dVar).d();
    }

    @MyPlansItemKey(5005)
    @Named("my_plans_adapters")
    public com.disney.wdpro.commons.adapter.c G(final Context context, NonBookableDelegateAdapter nonBookableDelegateAdapter, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar) {
        return new com.disney.wdpro.support.recyclerview.b.b(nonBookableDelegateAdapter).f(new com.disney.wdpro.support.recyclerview.f() { // from class: com.disney.wdpro.dlr.di.l7
            public final NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
                return new IntentNavigationEntry.b(new Intent()).x(com.disney.wdpro.dlr.s.tabContainer, context.getString(com.disney.wdpro.dlr.t.foundationTransitionName)).q().m();
            }
        }).e(dVar).d();
    }

    @MyPlansItemKey(5006)
    @Named("my_plans_adapters")
    public com.disney.wdpro.commons.adapter.c H(final Context context, NonBookableQSRDelegateAdapter nonBookableQSRDelegateAdapter, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar) {
        return new com.disney.wdpro.support.recyclerview.b.b(nonBookableQSRDelegateAdapter).f(new com.disney.wdpro.support.recyclerview.f() { // from class: com.disney.wdpro.dlr.di.i7
            public final NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
                return new IntentNavigationEntry.b(new Intent()).x(com.disney.wdpro.dlr.s.tabContainer, context.getString(com.disney.wdpro.dlr.t.foundationTransitionName)).q().m();
            }
        }).e(dVar).d();
    }

    @MyPlansItemKey(5010)
    @Named("my_plans_adapters")
    public com.disney.wdpro.commons.adapter.c I(final Context context, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar, NonStandardFastPassDelegateAdapter nonStandardFastPassDelegateAdapter) {
        return new com.disney.wdpro.support.recyclerview.b.b(nonStandardFastPassDelegateAdapter).f(new com.disney.wdpro.support.recyclerview.f() { // from class: com.disney.wdpro.dlr.di.h7
            public final NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
                return m7.t(((UIFastPassItem) gVar).getItineraryItem(), context);
            }
        }).e(dVar).d();
    }

    @MyPlansItemKey(5011)
    @Named("my_plans_adapters")
    public com.disney.wdpro.commons.adapter.c J(final Context context, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar, ParkPassDelegateAdapter parkPassDelegateAdapter, final DLREnvironment dLREnvironment) {
        return new com.disney.wdpro.support.recyclerview.b.b(parkPassDelegateAdapter).f(new com.disney.wdpro.support.recyclerview.f() { // from class: com.disney.wdpro.dlr.di.c7
            public final NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
                return m7.g(dLREnvironment, context, gVar);
            }
        }).e(dVar).d();
    }

    @MyPlansItemKey(5008)
    @Named("my_plans_adapters")
    public com.disney.wdpro.commons.adapter.c K(final Context context, PersonalScheduleDelegateAdapter personalScheduleDelegateAdapter, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar) {
        return new com.disney.wdpro.support.recyclerview.b.b(personalScheduleDelegateAdapter).f(new com.disney.wdpro.support.recyclerview.f() { // from class: com.disney.wdpro.dlr.di.j7
            public final NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
                return m7.p(context, gVar);
            }
        }).e(dVar).d();
    }

    @MyPlansItemKey(5001)
    @Named("my_plans_adapters")
    public com.disney.wdpro.commons.adapter.c L(ResortDelegateAdapter resortDelegateAdapter, @Named(RESORT_NAVIGATION_ENTRY_PROVIDER) com.disney.wdpro.support.recyclerview.f fVar, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar) {
        return new com.disney.wdpro.support.recyclerview.b.b(resortDelegateAdapter).f(fVar).e(dVar).d();
    }

    @MyPlansItemKey(5015)
    @Named("my_plans_adapters")
    public com.disney.wdpro.commons.adapter.c M(final Context context, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar, ResortDlrDelegateAdapter resortDlrDelegateAdapter, final ResortHybridEnvironment resortHybridEnvironment) {
        return new com.disney.wdpro.support.recyclerview.b.b(resortDlrDelegateAdapter).f(new com.disney.wdpro.support.recyclerview.f() { // from class: com.disney.wdpro.dlr.di.y6
            public final NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
                return this.a.w(context, resortHybridEnvironment, (UIDlrResortItem) gVar);
            }
        }).e(dVar).d();
    }

    @Singleton
    ResortDelegateAdapter.ResortDelegateAdapterConfiguration N(Context context, com.disney.wdpro.analytics.k kVar) {
        return new ResortDelegateAdapter.ResortDelegateAdapterConfiguration() { // from class: com.disney.wdpro.dlr.di.b7
            public final View getOlciWidget(ResortItem resortItem, im.b bVar, boolean z) {
                return m7.k(resortItem, bVar, z);
            }
        };
    }

    @Singleton
    @Named(RESORT_NAVIGATION_ENTRY_PROVIDER)
    com.disney.wdpro.support.recyclerview.f O(Context context) {
        return new com.disney.wdpro.support.recyclerview.f() { // from class: com.disney.wdpro.dlr.di.k7
            public final NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
                return m7.i((UIResortItem) gVar);
            }
        };
    }

    @MyPlansItemKey(5016)
    @Named("my_plans_adapters")
    public com.disney.wdpro.commons.adapter.c P(TruncatedDlrResortDelegateAdapter truncatedDlrResortDelegateAdapter) {
        return new com.disney.wdpro.support.recyclerview.b.b(truncatedDlrResortDelegateAdapter).d();
    }

    @Singleton
    TruncatedDlrResortDelegateAdapter.TruncatedDlrResortAdapterConfiguration Q(Context context, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar, ResortHybridEnvironment resortHybridEnvironment) {
        return new a(context, resortHybridEnvironment, dVar);
    }

    @Singleton
    @Named(ANALYTICS_CARD_MODEL_PROVIDER)
    com.disney.wdpro.support.recyclerview.d x(final MyPlansAnalytics myPlansAnalytics) {
        return new com.disney.wdpro.support.recyclerview.d() { // from class: com.disney.wdpro.dlr.di.a7
            public final com.disney.wdpro.analytics.m getCardAnalyticsModel(com.disney.wdpro.commons.adapter.g gVar) {
                return new com.disney.wdpro.analytics.m.a("PlanCardTap").a((HashMap) myPlansAnalytics.getContextInfoForCard((UIItineraryItem) gVar)).d();
            }
        };
    }

    @MyPlansItemKey(5003)
    @Named("my_plans_adapters")
    public com.disney.wdpro.commons.adapter.c y(final Context context, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar, DiningDelegateAdapter diningDelegateAdapter) {
        return new com.disney.wdpro.support.recyclerview.b.b(diningDelegateAdapter).f(new com.disney.wdpro.support.recyclerview.f() { // from class: com.disney.wdpro.dlr.di.g7
            public final NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
                Context context2 = context;
                return new IntentNavigationEntry.b(ReservationDetailFoundationActivity.createIntent(context2, ((UIDiningItem) gVar).getItineraryItem())).x(com.disney.wdpro.dlr.s.tabContainer, context2.getString(com.disney.wdpro.dlr.t.foundationTransitionName)).q().m();
            }
        }).e(dVar).d();
    }

    @MyPlansItemKey(5009)
    @Named("my_plans_adapters")
    com.disney.wdpro.commons.adapter.c z(final Context context, EECDelegateAdapter eECDelegateAdapter, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar) {
        return new com.disney.wdpro.support.recyclerview.b.b(eECDelegateAdapter).f(new com.disney.wdpro.support.recyclerview.f() { // from class: com.disney.wdpro.dlr.di.d7
            public final NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
                Context context2 = context;
                return new IntentNavigationEntry.b(MyPlansDetailsScreenActivity.createIntent(context2, 0, (UIEECItem) gVar)).v(100).x(com.disney.wdpro.dlr.s.tabContainer, context2.getString(com.disney.wdpro.dlr.t.foundationTransitionName)).m();
            }
        }).e(dVar).d();
    }
}
