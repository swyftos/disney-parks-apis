package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.couchbase.lite.CBLError;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.android.mdx.activities.myplans.DetailActivity;
import com.disney.wdpro.android.mdx.models.my_plan.GuestEnteredItem;
import com.disney.wdpro.android.mdx.models.my_plan.NonBookableItem;
import com.disney.wdpro.dine.mvvm.reservation.ReservationDetailFoundationActivity;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.resort.ui.activities.ResortReservationDetailsActivity;
import com.disney.wdpro.eservices_ui.resort.ui.views.OlciWidgetExternal;
import com.disney.wdpro.itinerary_cache.couchbase.CBMyPlansDAO;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansDTO;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.adapter.DiningDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.EECDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.FDSDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.FastPassDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.FlexEntitlementAdapter;
import com.disney.wdpro.my_plans_ui.adapter.LineEntitlementDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.NonBookableAttractionDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.NonBookableDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.NonBookableQSRDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.NonStandardFastPassDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.ParkPassDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.PersonalScheduleDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.ResortDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.TruncatedResortDelegateAdapter;
import com.disney.wdpro.my_plans_ui.decorator.MyPlansItemKey;
import com.disney.wdpro.my_plans_ui.model.UIDiningItem;
import com.disney.wdpro.my_plans_ui.model.UIEECItem;
import com.disney.wdpro.my_plans_ui.model.UIFDSItem;
import com.disney.wdpro.my_plans_ui.model.UIFastPassItem;
import com.disney.wdpro.my_plans_ui.model.UIFlexEntitlementItem;
import com.disney.wdpro.my_plans_ui.model.UIItineraryItem;
import com.disney.wdpro.my_plans_ui.model.UILineEntitlementItem;
import com.disney.wdpro.my_plans_ui.model.UINonBookableItem;
import com.disney.wdpro.my_plans_ui.model.UINonBookableQSRItem;
import com.disney.wdpro.my_plans_ui.model.UIParkPassItem;
import com.disney.wdpro.my_plans_ui.model.UIPersonalScheduleItem;
import com.disney.wdpro.my_plans_ui.model.UIResortItem;
import com.disney.wdpro.my_plans_ui.model.UITruncatedResortItem;
import com.disney.wdpro.my_plans_ui.ui.activity.MyPlansDetailsScreenActivity;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.util.HashMap;
import java.util.List;
import java.util.function.Predicate;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes32.dex */
public class gb {
    public static final String ANALYTICS_CARD_MODEL_PROVIDER = "ANALYTICS_CARD_MODEL_PROVIDER";
    public static final String RESORT_NAVIGATION_ENTRY_PROVIDER = "resort_navigation_entry_provider";

    class a implements TruncatedResortDelegateAdapter.TruncatedResortDelegateAdapterConfiguration {
        final /* synthetic */ com.disney.wdpro.support.recyclerview.d val$recyclerViewAnalyticsModelProvider;
        final /* synthetic */ com.disney.wdpro.support.recyclerview.f val$resortNavigationEntryProvider;

        a(com.disney.wdpro.support.recyclerview.d dVar, com.disney.wdpro.support.recyclerview.f fVar) {
            this.val$recyclerViewAnalyticsModelProvider = dVar;
            this.val$resortNavigationEntryProvider = fVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.disney.wdpro.analytics.m getCardAnalyticsModel(UITruncatedResortItem uITruncatedResortItem) {
            return this.val$recyclerViewAnalyticsModelProvider.getCardAnalyticsModel(uITruncatedResortItem);
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public NavigationEntry getNavigationEntry(UITruncatedResortItem uITruncatedResortItem) {
            return this.val$resortNavigationEntryProvider.getNavigationEntry(uITruncatedResortItem);
        }
    }

    public static /* synthetic */ boolean b(com.disney.wdpro.commons.utils.a aVar, MyPlansDTO.HeaderDTO headerDTO) {
        return headerDTO.getValue() != null && Boolean.parseBoolean(headerDTO.getValue()) && aVar.c(headerDTO.getMinAppVersion(), (String) null);
    }

    public static /* synthetic */ View c(Context context, ResortItem resortItem, bn.b bVar, boolean z) {
        IntentNavigationEntry intentNavigationEntryC = am.d.c(am.d.d(context, z));
        OlciWidgetExternal olciWidgetExternal = new OlciWidgetExternal(context);
        olciWidgetExternal.setNavigationExecutor(bVar);
        olciWidgetExternal.setCancelNavigationEntry(intentNavigationEntryC);
        olciWidgetExternal.setResortItem(resortItem);
        olciWidgetExternal.setDividerDrawable(androidx.core.content.a.getDrawable(context, R.drawable.line_divider_olci_widget));
        olciWidgetExternal.setShowDividers(1);
        return olciWidgetExternal;
    }

    public static /* synthetic */ NavigationEntry f(MyPlansRepository myPlansRepository, Context context, UIParkPassItem uIParkPassItem) {
        Intent parkPassDetailIntent = myPlansRepository.getParkPassDetailIntent();
        return parkPassDetailIntent != null ? new IntentNavigationEntry.b(parkPassDetailIntent).m() : t(com.disney.wdpro.commons.deeplink.x.PARK_PASS_DETAIL, uIParkPassItem.getEntitlementId(), context);
    }

    public static /* synthetic */ NavigationEntry q(Context context, UIResortItem uIResortItem) {
        ResortItem itineraryItem = uIResortItem.getItineraryItem();
        return am.d.a(context, ResortReservationDetailsActivity.createIntentForReservation(context, itineraryItem.getReservationNumber(), am.d.c(am.d.d(context, uIResortItem instanceof UITruncatedResortItem)), (Boolean) null, (Boolean) null));
    }

    public static IntentNavigationEntry r(UIDiningItem uIDiningItem, Context context) {
        return new IntentNavigationEntry.b(ReservationDetailFoundationActivity.createIntent(context, uIDiningItem.getItineraryItem())).x(vk.g.tabContainer, context.getString(vk.k.foundationTransitionName)).m();
    }

    public static IntentNavigationEntry s(String str, String str2, String str3, Context context) {
        return new IntentNavigationEntry.b(com.disney.wdpro.commons.deeplink.q0.c(com.disney.wdpro.commons.deeplink.q0.a(context, new Uri.Builder().appendEncodedPath(com.disney.wdpro.commons.deeplink.r.DETAIL.getLink()).appendQueryParameter(MethodChannelParams.FACILITY_ID, str).appendQueryParameter(OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "expeditedAccess").appendQueryParameter("entitlementId", str2).appendQueryParameter("entitlementIdEntityType", str3).toString()))).x(vk.g.tabContainer, context.getString(vk.k.foundationTransitionName)).m();
    }

    public static DeepLinkNavigationEntry t(com.disney.wdpro.commons.deeplink.c cVar, String str, Context context) {
        return new DeepLinkNavigationEntry.b(com.disney.wdpro.commons.deeplink.q0.a(context, cVar.getLink())).i("entitlementIds", str).k();
    }

    public static IntentNavigationEntry u(UINonBookableItem uINonBookableItem, Context context) {
        return new IntentNavigationEntry.b(DetailActivity.h1(context, (NonBookableItem) wl.a.c().apply(uINonBookableItem.getItineraryItem()))).x(vk.g.tabContainer, context.getString(vk.k.foundationTransitionName)).v(9998).q().m();
    }

    public static IntentNavigationEntry v(Context context, String str) {
        return new IntentNavigationEntry.b(DetailActivity.createIntent(context, str)).x(vk.g.tabContainer, context.getString(vk.k.foundationTransitionName)).v(9998).q().m();
    }

    @MyPlansItemKey(CBLError.Code.INVALID_URL)
    @Named("my_plans_adapters")
    public com.disney.wdpro.commons.adapter.c A(final Context context, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar, FastPassDelegateAdapter fastPassDelegateAdapter) {
        return new com.disney.wdpro.support.recyclerview.b.b(fastPassDelegateAdapter).f(new com.disney.wdpro.support.recyclerview.f() { // from class: com.disney.wdpro.android.mdx.application.di.xa
            public final NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
                return gb.t(com.disney.wdpro.commons.deeplink.x.PARK_PASS_DETAIL, ((UIFastPassItem) gVar).getEntitlementId(), context);
            }
        }).e(dVar).d();
    }

    @MyPlansItemKey(5014)
    @Named("my_plans_adapters")
    public com.disney.wdpro.commons.adapter.c B(final Context context, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar, FlexEntitlementAdapter flexEntitlementAdapter) {
        return new com.disney.wdpro.support.recyclerview.b.b(flexEntitlementAdapter).f(new com.disney.wdpro.support.recyclerview.f() { // from class: com.disney.wdpro.android.mdx.application.di.pa
            public final NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
                UIFlexEntitlementItem uIFlexEntitlementItem = (UIFlexEntitlementItem) gVar;
                return gb.s(uIFlexEntitlementItem.getFacilityId(), uIFlexEntitlementItem.getId(), uIFlexEntitlementItem.getType(), context);
            }
        }).e(dVar).d();
    }

    @MyPlansItemKey(5013)
    @Named("my_plans_adapters")
    public com.disney.wdpro.commons.adapter.c C(final Context context, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar, LineEntitlementDelegateAdapter lineEntitlementDelegateAdapter) {
        return new com.disney.wdpro.support.recyclerview.b.b(lineEntitlementDelegateAdapter).f(new com.disney.wdpro.support.recyclerview.f() { // from class: com.disney.wdpro.android.mdx.application.di.ya
            public final NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
                UILineEntitlementItem uILineEntitlementItem = (UILineEntitlementItem) gVar;
                return gb.s(uILineEntitlementItem.getFacilityId(), uILineEntitlementItem.getId(), uILineEntitlementItem.getType(), context);
            }
        }).e(dVar).d();
    }

    @MyPlansItemKey(CBLError.Code.TLS_CERT_EXPIRED)
    @Named("my_plans_adapters")
    public com.disney.wdpro.commons.adapter.c D(final Context context, NonBookableAttractionDelegateAdapter nonBookableAttractionDelegateAdapter, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar) {
        return new com.disney.wdpro.support.recyclerview.b.b(nonBookableAttractionDelegateAdapter).f(new com.disney.wdpro.support.recyclerview.f() { // from class: com.disney.wdpro.android.mdx.application.di.qa
            public final NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
                return gb.v(context, ((UINonBookableItem) gVar).getId());
            }
        }).e(dVar).d();
    }

    @MyPlansItemKey(CBLError.Code.TOO_MANY_REDIRECTS)
    @Named("my_plans_adapters")
    public com.disney.wdpro.commons.adapter.c E(final Context context, NonBookableDelegateAdapter nonBookableDelegateAdapter, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar) {
        return new com.disney.wdpro.support.recyclerview.b.b(nonBookableDelegateAdapter).f(new com.disney.wdpro.support.recyclerview.f() { // from class: com.disney.wdpro.android.mdx.application.di.cb
            public final NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
                return gb.u((UINonBookableItem) gVar, context);
            }
        }).e(dVar).d();
    }

    @MyPlansItemKey(CBLError.Code.TLS_HANDSHAKE_FAILED)
    @Named("my_plans_adapters")
    public com.disney.wdpro.commons.adapter.c F(final Context context, NonBookableQSRDelegateAdapter nonBookableQSRDelegateAdapter, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar) {
        return new com.disney.wdpro.support.recyclerview.b.b(nonBookableQSRDelegateAdapter).f(new com.disney.wdpro.support.recyclerview.f() { // from class: com.disney.wdpro.android.mdx.application.di.db
            public final NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
                return gb.v(context, ((UINonBookableQSRItem) gVar).getId());
            }
        }).e(dVar).d();
    }

    @MyPlansItemKey(CBLError.Code.TLS_CLIENT_CERT_REJECTED)
    @Named("my_plans_adapters")
    public com.disney.wdpro.commons.adapter.c G(final Context context, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar, NonStandardFastPassDelegateAdapter nonStandardFastPassDelegateAdapter) {
        return new com.disney.wdpro.support.recyclerview.b.b(nonStandardFastPassDelegateAdapter).f(new com.disney.wdpro.support.recyclerview.f() { // from class: com.disney.wdpro.android.mdx.application.di.bb
            public final NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
                return gb.t(com.disney.wdpro.commons.deeplink.x.NON_STANDARD_DETAIL, ((UIFastPassItem) gVar).getId(), context);
            }
        }).e(dVar).d();
    }

    @MyPlansItemKey(CBLError.Code.TLS_CERT_UNKNOWN_ROOT)
    @Named("my_plans_adapters")
    public com.disney.wdpro.commons.adapter.c H(final com.disney.wdpro.commons.utils.a aVar, final MyPlansRepository myPlansRepository, final Context context, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar, ParkPassDelegateAdapter parkPassDelegateAdapter) {
        List headersByItineraryOverrideHeaderType = myPlansRepository.getHeadersByItineraryOverrideHeaderType(CBMyPlansDAO.OverrideHeaderType.PEARL);
        return new com.disney.wdpro.support.recyclerview.b.b(parkPassDelegateAdapter).f(headersByItineraryOverrideHeaderType != null ? headersByItineraryOverrideHeaderType.stream().anyMatch(new Predicate() { // from class: com.disney.wdpro.android.mdx.application.di.sa
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return gb.b(aVar, (MyPlansDTO.HeaderDTO) obj);
            }
        }) : false ? new com.disney.wdpro.support.recyclerview.f() { // from class: com.disney.wdpro.android.mdx.application.di.ta
            public final NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
                return gb.f(myPlansRepository, context, (UIParkPassItem) gVar);
            }
        } : new com.disney.wdpro.support.recyclerview.f() { // from class: com.disney.wdpro.android.mdx.application.di.ua
            public final NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
                return gb.t(com.disney.wdpro.commons.deeplink.x.PARK_PASS_DETAIL, ((UIParkPassItem) gVar).getEntitlementId(), context);
            }
        }).e(dVar).d();
    }

    @MyPlansItemKey(CBLError.Code.TLS_CERT_UNTRUSTED)
    @Named("my_plans_adapters")
    public com.disney.wdpro.commons.adapter.c I(final Context context, PersonalScheduleDelegateAdapter personalScheduleDelegateAdapter, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar) {
        return new com.disney.wdpro.support.recyclerview.b.b(personalScheduleDelegateAdapter).f(new com.disney.wdpro.support.recyclerview.f() { // from class: com.disney.wdpro.android.mdx.application.di.ra
            public final NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
                Context context2 = context;
                return new IntentNavigationEntry.b(DetailActivity.g1(context2, (GuestEnteredItem) wl.a.d().apply(((UIPersonalScheduleItem) gVar).getItineraryItem()))).x(vk.g.tabContainer, context2.getString(vk.k.foundationTransitionName)).q().m();
            }
        }).e(dVar).d();
    }

    @MyPlansItemKey(CBLError.Code.DNS_FAILURE)
    @Named("my_plans_adapters")
    public com.disney.wdpro.commons.adapter.c J(ResortDelegateAdapter resortDelegateAdapter, @Named(RESORT_NAVIGATION_ENTRY_PROVIDER) com.disney.wdpro.support.recyclerview.f fVar, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar) {
        return new com.disney.wdpro.support.recyclerview.b.b(resortDelegateAdapter).f(fVar).e(dVar).d();
    }

    @Singleton
    ResortDelegateAdapter.ResortDelegateAdapterConfiguration K(final Context context, com.disney.wdpro.analytics.k kVar) {
        return new ResortDelegateAdapter.ResortDelegateAdapterConfiguration() { // from class: com.disney.wdpro.android.mdx.application.di.ab
            public final View getOlciWidget(ResortItem resortItem, bn.b bVar, boolean z) {
                return gb.c(context, resortItem, bVar, z);
            }
        };
    }

    @Singleton
    @Named(RESORT_NAVIGATION_ENTRY_PROVIDER)
    com.disney.wdpro.support.recyclerview.f L(final Context context) {
        return new com.disney.wdpro.support.recyclerview.f() { // from class: com.disney.wdpro.android.mdx.application.di.za
            public final NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
                return gb.q(context, (UIResortItem) gVar);
            }
        };
    }

    @MyPlansItemKey(CBLError.Code.UNKNOWN_HOST)
    @Named("my_plans_adapters")
    public com.disney.wdpro.commons.adapter.c M(TruncatedResortDelegateAdapter truncatedResortDelegateAdapter) {
        return truncatedResortDelegateAdapter;
    }

    @Singleton
    TruncatedResortDelegateAdapter.TruncatedResortDelegateAdapterConfiguration N(@Named(RESORT_NAVIGATION_ENTRY_PROVIDER) com.disney.wdpro.support.recyclerview.f fVar, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar) {
        return new a(dVar, fVar);
    }

    @Singleton
    @Named(ANALYTICS_CARD_MODEL_PROVIDER)
    com.disney.wdpro.support.recyclerview.d w(final MyPlansAnalytics myPlansAnalytics) {
        return new com.disney.wdpro.support.recyclerview.d() { // from class: com.disney.wdpro.android.mdx.application.di.va
            public final com.disney.wdpro.analytics.m getCardAnalyticsModel(com.disney.wdpro.commons.adapter.g gVar) {
                return new com.disney.wdpro.analytics.m.a("PlanCardTap").a((HashMap) myPlansAnalytics.getContextInfoForCard((UIItineraryItem) gVar)).d();
            }
        };
    }

    @MyPlansItemKey(CBLError.Code.TIMEOUT)
    @Named("my_plans_adapters")
    public com.disney.wdpro.commons.adapter.c x(final Context context, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar, DiningDelegateAdapter diningDelegateAdapter) {
        return new com.disney.wdpro.support.recyclerview.b.b(diningDelegateAdapter).f(new com.disney.wdpro.support.recyclerview.f() { // from class: com.disney.wdpro.android.mdx.application.di.wa
            public final NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
                return gb.r((UIDiningItem) gVar, context);
            }
        }).e(dVar).d();
    }

    @MyPlansItemKey(CBLError.Code.TLS_CLIENT_CERT_REQUIRED)
    @Named("my_plans_adapters")
    com.disney.wdpro.commons.adapter.c y(final Context context, EECDelegateAdapter eECDelegateAdapter, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar) {
        return new com.disney.wdpro.support.recyclerview.b.b(eECDelegateAdapter).f(new com.disney.wdpro.support.recyclerview.f() { // from class: com.disney.wdpro.android.mdx.application.di.eb
            public final NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
                Context context2 = context;
                return new IntentNavigationEntry.b(MyPlansDetailsScreenActivity.createIntent(context2, 0, (UIEECItem) gVar)).v(100).x(vk.g.tabContainer, context2.getString(vk.k.foundationTransitionName)).m();
            }
        }).e(dVar).d();
    }

    @MyPlansItemKey(CBLError.Code.INVALID_REDIRECT)
    @Named("my_plans_adapters")
    public com.disney.wdpro.commons.adapter.c z(final Context context, @Named(ANALYTICS_CARD_MODEL_PROVIDER) com.disney.wdpro.support.recyclerview.d dVar, FDSDelegateAdapter fDSDelegateAdapter) {
        return new com.disney.wdpro.support.recyclerview.b.b(fDSDelegateAdapter).f(new com.disney.wdpro.support.recyclerview.f() { // from class: com.disney.wdpro.android.mdx.application.di.fb
            public final NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
                return gb.t(com.disney.wdpro.commons.deeplink.x.NON_STANDARD_DETAIL, ((UIFDSItem) gVar).getId(), context);
            }
        }).e(dVar).d();
    }
}
