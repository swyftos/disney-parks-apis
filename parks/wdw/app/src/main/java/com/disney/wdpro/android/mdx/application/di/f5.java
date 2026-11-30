package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.beaconanalytics.models.BeaconAnalyticsEnvironment;
import com.disney.wdpro.bookingservices.model.CommerceCheckoutEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.common.models.CommerceHybridCustomHeader;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutEnvironment;
import com.disney.wdpro.commons.config.model.RemoteConfigEnvironment;
import com.disney.wdpro.eservices_ui.commons.business.CheckoutEnvironment;
import com.disney.wdpro.eservices_ui.commons.business.DTREnvironment;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsEnvironment;
import com.disney.wdpro.eservices_ui.dine_plans.business.DinePlansEnvironment;
import com.disney.wdpro.eservices_ui.folio.business.FolioEnvironment;
import com.disney.wdpro.eservices_ui.key.business.ResortKeyEnvironment;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.MagicBandEnvironment;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodingEnvironment;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.my_plans_ui.ui.activity.ResortHybridEnvironment;
import com.disney.wdpro.opp.dine.settings.MooSecretConfig;
import com.disney.wdpro.opp.dine.settings.OppVenueNextSecretConfig;
import com.disney.wdpro.payments.models.PaymentsEnvironment;
import com.disney.wdpro.secommerce.service.model.SpecialEventsEnvironment;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.disney.wdpro.service.model.dining.BookingEnvironment;
import com.disney.wdpro.ticket_sales_base_lib.business.TicketSalesEnvironment;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEnvironment;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes32.dex */
public class f5 {
    public static /* synthetic */ CommerceHybridCustomHeader a(h40.a aVar) {
        return new CommerceHybridCustomHeader(aVar.c(), aVar.d());
    }

    @Singleton
    ProfileEnvironment A(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    com.disney.wdpro.commons.settings.c B(c5 c5Var) {
        return c5Var;
    }

    @Singleton
    p50.d C(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    com.disney.wdpro.commons.settings.d D(c5 c5Var) {
        return c5Var;
    }

    @Singleton
    ResortKeyEnvironment E(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    RoomDetailsEnvironment F(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    y70.a G(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    SelfEncodingEnvironment H(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    com.disney.wdpro.park.fragments.r4 I() {
        return new com.disney.wdpro.android.mdx.fragments.x0();
    }

    @Singleton
    SpecialEventsEnvironment J(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    TicketSalesEnvironment K(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    com.disney.wdpro.park.settings.y L(c5 c5Var) {
        return c5Var;
    }

    @Singleton
    TicketsAndPassesEnvironment M(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    UniversalCheckoutEnvironment N(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    com.disney.wdpro.android.mdx.application.settings.e O(com.disney.wdpro.commons.settings.b bVar) {
        return (com.disney.wdpro.android.mdx.application.settings.e) bVar.e();
    }

    @Singleton
    bm.b P(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    i40.b Q(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    i40.c R(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    ResortHybridEnvironment S(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    RemoteConfigEnvironment T(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    BeaconAnalyticsEnvironment b(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    AuthEnvironment c(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    BookingEnvironment d(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    com.disney.wdpro.park.braze.b e(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    CheckoutEnvironment f(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    CommerceCheckoutEnvironment g(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    CommerceHybridEnvironment h(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    CommerceHybridSecretConfig i(c5 c5Var) {
        c5Var.setCommerceHybridCustomHeaders((List) c5Var.m().stream().map(new Function() { // from class: com.disney.wdpro.android.mdx.application.di.e5
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return f5.a((h40.a) obj);
            }
        }).collect(Collectors.toList()));
        return c5Var;
    }

    @Singleton
    com.disney.wdpro.commons.j j(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    com.disney.wdpro.dash.couchbase.j k(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    DTREnvironment l(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    DinePlansEnvironment m(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    FacilityEnvironment n(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    FolioEnvironment o(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    com.disney.wdpro.park.hubcampaign.c0 p(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    c5 q(Context context, com.disney.wdpro.commons.n nVar) {
        return new c5(context, nVar).fetch();
    }

    @Singleton
    com.disney.wdpro.commons.settings.b r(Context context, c5 c5Var, en.f fVar, com.disney.wdpro.android.mdx.application.settings.f fVar2) {
        return new com.disney.wdpro.commons.settings.b(context, c5Var, com.disney.wdpro.android.mdx.application.settings.e.class, fVar2, fVar.decryptAssetFile("environments.bin"));
    }

    @Singleton
    MagicBandEnvironment s(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    MooSecretConfig t(c5 c5Var) {
        return c5Var;
    }

    @Singleton
    com.disney.wdpro.park.onetrust.c u(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    OppVenueNextSecretConfig v(c5 c5Var) {
        return c5Var;
    }

    @Singleton
    com.disney.wdpro.park.settings.t w(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    com.disney.wdpro.park.settings.u x(c5 c5Var) {
        return c5Var;
    }

    @Singleton
    PaymentsEnvironment y(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    i40.d z(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }
}
