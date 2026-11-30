package com.disney.wdpro.android.mdx.application;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_core.di.DpepCoreSubComponent;
import com.disney.dpep_core.di.DpepCoreSubComponentProvider;
import com.disney.dpep_core.location.DpepCoreLocationRepository;
import com.disney.wdpro.android.mdx.application.di.p7;
import com.disney.wdpro.android.mdx.application.di.r8;
import com.disney.wdpro.ap_commerce_checkout.di.APCommerceCheckoutProvider;
import com.disney.wdpro.apcommerce.di.APCommerceUIComponentProvider;
import com.disney.wdpro.base_sales_ui_lib.di.TicketSalesUIComponentProvider;
import com.disney.wdpro.beaconanalytics.di.BeaconAnalyticsComponentProvider;
import com.disney.wdpro.beaconservices.di.BeaconServicesComponentProvider;
import com.disney.wdpro.commerce.admissionsoverview.di.AdmissionsOverviewComponentProvider;
import com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider;
import com.disney.wdpro.commercecheckout.di.CommerceCheckoutComponentProvider;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.dine.di.DiningComponentProvider;
import com.disney.wdpro.dinecheckin.checkin.di.DineCheckInComponentProvider;
import com.disney.wdpro.eservices_ui.commons.component.ResortCommonsComponentProvider;
import com.disney.wdpro.eservices_ui.key.component.ResortKeyComponentProvider;
import com.disney.wdpro.eservices_ui.olci.component.ResortOlciComponentProvider;
import com.disney.wdpro.eservices_ui.resort.component.ResortUIComponentProvider;
import com.disney.wdpro.eservices_ui.resort.self_encode.di.SelfEncodeComponentProvider;
import com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider;
import com.disney.wdpro.geofence.di.GeofenceComponentProvider;
import com.disney.wdpro.httpclient.a0;
import com.disney.wdpro.itinerary_cache.ItineraryComponentsProvider;
import com.disney.wdpro.locationservices.location_regions.di.DisneyLocationRegionsComponentProvider;
import com.disney.wdpro.ma.detail.ui.detail.di.MADetailUiSubcomponentProvider;
import com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider;
import com.disney.wdpro.magicble.di.MbleComponentProvider;
import com.disney.wdpro.mblecore.di.MbleCoreComponentProvider;
import com.disney.wdpro.mmdp.di.MmdpUiSubComponentProvider;
import com.disney.wdpro.my_plans_ui.di.MyPlansUIComponentProvider;
import com.disney.wdpro.opp.dine.di.OppDineComponentProvider;
import com.disney.wdpro.paymentsui.di.PaymentsComponentProvider;
import com.disney.wdpro.photopass_plus.di.PhotoPassPlusUIComponentProvider;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.reservation_mods.di.ReservationModsComponentProvider;
import com.disney.wdpro.sag.di.ScanAndGoComponentProvider;
import com.disney.wdpro.secommerce.di.SpecialEventCommerceComponentProvider;
import com.disney.wdpro.ticket_sales_managers.di.TicketSalesManagersProvider;
import com.disney.wdpro.ticketcommerce.di.TicketCommerceComponentProvider;
import com.disney.wdpro.ticketsandpasses.di.TicketsAndPassesComponentProvider;
import com.disney.wdpro.ticketsandpasses.linking.di.EntitlementLinkingComponentProvider;
import com.disney.wdpro.transportation.car_finder_ui.di.CarFinderComponentProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s90.p;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\r2\u00020\u000e2\u00020\u000f2\u00020\u00102\u00020\u00112\u00020\u00122\u00020\u00132\u00020\u00142\u00020\u00152\u00020\u00162\u00020\u00172\u00020\u00182\u00020\u00192\u00020\u001a2\u00020\u001b2\u00020\u001c2\u00020\u001d2\u00020\u001e2\u00020\u001f2\u00020 2\u00020!2\u00020\"2\u00020#2\u00020$2\u00020%2\u00020&2\u00020'2\u00020(2\u00020)2\u00020*2\u00020+2\u00020,2\u00020-2\u00020.2\u00020/2\u0002002\u0002012\u0002022\u0002032\u0002042\u0002052\u0002062\u0002072\u0002082\u0002092\u00020:R\u0014\u0010>\u001a\u00020;8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010A¨\u0006CÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/android/mdx/application/f;", "Lcom/disney/wdpro/profile_ui/di/ProfileUIComponentProvider;", "Lcom/disney/wdpro/commons/di/b;", "Lcom/disney/wdpro/base_sales_ui_lib/di/TicketSalesUIComponentProvider;", "Lcom/disney/wdpro/photopasslib/di/PhotoPassComponentProvider;", "Lcom/disney/wdpro/photopass_plus/di/PhotoPassPlusUIComponentProvider;", "Lcom/disney/wdpro/facilityui/b;", "Lcom/disney/wdpro/dine/di/DiningComponentProvider;", "Ls90/p;", "Lcom/disney/wdpro/family_and_friends_ui/di/FriendsUIComponentProvider;", "Lcom/disney/wdpro/my_plans_ui/di/MyPlansUIComponentProvider;", "Lcom/disney/wdpro/eservices_ui/resort/component/ResortUIComponentProvider;", "Lcom/disney/wdpro/eservices_ui/olci/component/ResortOlciComponentProvider;", "Lcom/disney/wdpro/reservation_mods/di/ReservationModsComponentProvider;", "Lcom/disney/wdpro/ticketsandpasses/di/TicketsAndPassesComponentProvider;", "Lcom/disney/wdpro/ticket_sales_managers/di/TicketSalesManagersProvider;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/opp/dine/di/OppDineComponentProvider;", "Lqq/c;", "Lcom/disney/wdpro/beaconservices/di/BeaconServicesComponentProvider;", "Lcom/disney/wdpro/beaconanalytics/di/BeaconAnalyticsComponentProvider;", "Lu60/p;", "Lcom/disney/wdpro/geofence/di/GeofenceComponentProvider;", "Lcom/disney/wdpro/ticketsandpasses/linking/di/EntitlementLinkingComponentProvider;", "Lcom/disney/wdpro/ap_commerce_checkout/di/APCommerceCheckoutProvider;", "Lcom/disney/wdpro/apcommerce/di/APCommerceUIComponentProvider;", "Lcom/disney/wdpro/eservices_ui/key/component/ResortKeyComponentProvider;", "Lcom/disney/wdpro/commercecheckout/di/CommerceCheckoutComponentProvider;", "Lcom/disney/wdpro/ticketcommerce/di/TicketCommerceComponentProvider;", "Lcm/k;", "Lcom/disney/wdpro/commerce/admissionsoverview/di/AdmissionsOverviewComponentProvider;", "Lcom/disney/wdpro/secommerce/di/SpecialEventCommerceComponentProvider;", "Lcom/disney/wdpro/magicble/di/MbleComponentProvider;", "Lcom/disney/wdpro/mblecore/di/MbleCoreComponentProvider;", "Lcom/disney/wdpro/paymentsui/di/PaymentsComponentProvider;", "Lcom/disney/wdpro/commerce_hybrid_ui/common/di/CommerceHybridComponentProvider;", "Lcom/disney/wdpro/locationservices/location_regions/di/DisneyLocationRegionsComponentProvider;", "Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;", "Lcom/disney/wdpro/android/mdx/application/di/p7;", "Lcom/disney/wdpro/mmdp/di/MmdpUiSubComponentProvider;", "Lcom/disney/wdpro/sag/di/ScanAndGoComponentProvider;", "Lcom/disney/wdpro/ma/orion/ui/di/OrionUiSubComponentProvider;", "Lcom/disney/wdpro/ma/detail/ui/detail/di/MADetailUiSubcomponentProvider;", "Lcom/disney/wdpro/dinecheckin/checkin/di/DineCheckInComponentProvider;", "Lcom/disney/wdpro/hawkeye/ui/di/l;", "Ls50/b;", "Lcom/disney/wdpro/eservices_ui/commons/component/ResortCommonsComponentProvider;", "Lcom/disney/wdpro/transportation/car_finder_ui/di/CarFinderComponentProvider;", "Lcom/disney/wdpro/httpclient/a0;", "Lcom/disney/wdpro/commons/b;", "Lcom/disney/wdpro/dash/e;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/di/SelfEncodeComponentProvider;", "Ljo/a;", "Lcom/disney/wdpro/itinerary_cache/ItineraryComponentsProvider;", "Lcom/disney/wdpro/analytics/h;", "Lcom/disney/wdpro/commons/di/p;", "Lcom/disney/dpep_core/di/DpepCoreSubComponentProvider;", "Lrk/c;", "Lho/c;", "Lcom/disney/dpep_core/di/DpepCoreSubComponent;", "getDpepCoreSubComponent", "()Lcom/disney/dpep_core/di/DpepCoreSubComponent;", "dpepCoreSubComponent", "Lrk/d;", "a", "()Lrk/d;", "secretSettingsSubComponent", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface f extends ProfileUIComponentProvider, com.disney.wdpro.commons.di.b, TicketSalesUIComponentProvider, PhotoPassComponentProvider, PhotoPassPlusUIComponentProvider, com.disney.wdpro.facilityui.b, DiningComponentProvider, p, FriendsUIComponentProvider, MyPlansUIComponentProvider, ResortUIComponentProvider, ResortOlciComponentProvider, ReservationModsComponentProvider, TicketsAndPassesComponentProvider, TicketSalesManagersProvider, OppDineComponentProvider, qq.c, BeaconServicesComponentProvider, BeaconAnalyticsComponentProvider, u60.p, GeofenceComponentProvider, EntitlementLinkingComponentProvider, APCommerceCheckoutProvider, APCommerceUIComponentProvider, ResortKeyComponentProvider, CommerceCheckoutComponentProvider, TicketCommerceComponentProvider, cm.k, AdmissionsOverviewComponentProvider, SpecialEventCommerceComponentProvider, MbleComponentProvider, MbleCoreComponentProvider, PaymentsComponentProvider, CommerceHybridComponentProvider, DisneyLocationRegionsComponentProvider, RecommenderComponentProvider, p7, MmdpUiSubComponentProvider, ScanAndGoComponentProvider, OrionUiSubComponentProvider, MADetailUiSubcomponentProvider, DineCheckInComponentProvider, com.disney.wdpro.hawkeye.ui.di.l, s50.b, ResortCommonsComponentProvider, CarFinderComponentProvider, a0, com.disney.wdpro.commons.b, com.disney.wdpro.dash.e, SelfEncodeComponentProvider, jo.a, ItineraryComponentsProvider, com.disney.wdpro.analytics.h, com.disney.wdpro.commons.di.p, DpepCoreSubComponentProvider, rk.c, ho.c {

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\"\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/disney/wdpro/android/mdx/application/f$a", "Lcom/disney/dpep_core/di/DpepCoreSubComponent;", "Lcom/disney/dpep_core/location/DpepCoreLocationRepository;", "kotlin.jvm.PlatformType", "locationRepository", "Lcom/disney/dpep_core/location/DpepCoreLocationRepository;", "getLocationRepository", "()Lcom/disney/dpep_core/location/DpepCoreLocationRepository;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "getRemoteConfiguration", "()Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a implements DpepCoreSubComponent {
        private final DpepCoreLocationRepository locationRepository;
        private final RemoteConfiguration remoteConfiguration;

        a(f fVar) {
            Intrinsics.checkNotNull(fVar, "null cannot be cast to non-null type com.disney.wdpro.android.mdx.application.di.MdxComponent");
            r8 r8Var = (r8) fVar;
            this.locationRepository = r8Var.n();
            this.remoteConfiguration = r8Var.getRemoteConfiguration();
        }

        @Override // com.disney.dpep_core.di.DpepCoreSubComponent
        public DpepCoreLocationRepository getLocationRepository() {
            return this.locationRepository;
        }

        @Override // com.disney.dpep_core.di.DpepCoreSubComponent
        public RemoteConfiguration getRemoteConfiguration() {
            return this.remoteConfiguration;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\"\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/disney/wdpro/android/mdx/application/f$b", "Lrk/d;", "Lrk/b;", "kotlin.jvm.PlatformType", "secretSettingsBridge", "Lrk/b;", "b", "()Lrk/b;", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class b implements rk.d {
        private final rk.b secretSettingsBridge;

        b(f fVar) {
            Intrinsics.checkNotNull(fVar, "null cannot be cast to non-null type com.disney.wdpro.android.mdx.application.di.MdxComponent");
            this.secretSettingsBridge = ((r8) fVar).b();
        }

        @Override // rk.d
        /* JADX INFO: renamed from: b, reason: from getter */
        public rk.b getSecretSettingsBridge() {
            return this.secretSettingsBridge;
        }
    }

    @NotNull
    default rk.d a() {
        return new b(this);
    }

    @NotNull
    default DpepCoreSubComponent getDpepCoreSubComponent() {
        return new a(this);
    }
}
