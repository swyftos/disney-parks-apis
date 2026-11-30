package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.beaconanalytics.models.BeaconAnalyticsEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.common.models.CommerceHybridCustomHeader;
import com.disney.wdpro.commons.config.model.RemoteConfigEnvironment;
import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.dlr.settings.DLREnvironmentInstanceCreator;
import com.disney.wdpro.dlr.settings.DLRSecretConfig;
import com.disney.wdpro.dlr.settings.DLRSettingsFragment;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.my_plans_ui.ui.activity.ResortHybridEnvironment;
import com.disney.wdpro.opp.dine.settings.MooSecretConfig;
import com.disney.wdpro.opp.dine.settings.OppVenueNextSecretConfig;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.disney.wdpro.service.model.dining.BookingEnvironment;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class a4 {
    public static /* synthetic */ CommerceHybridCustomHeader a(t30.a aVar) {
        return new CommerceHybridCustomHeader(aVar.c(), aVar.d());
    }

    @Singleton
    u30.d A(DLREnvironment dLREnvironment) {
        return dLREnvironment;
    }

    @Singleton
    ResortHybridEnvironment B(DLREnvironment dLREnvironment) {
        return dLREnvironment;
    }

    @Singleton
    RemoteConfigEnvironment C(DLREnvironment dLREnvironment) {
        return dLREnvironment;
    }

    @Singleton
    BeaconAnalyticsEnvironment b(DLREnvironment dLREnvironment) {
        return dLREnvironment;
    }

    @Singleton
    com.disney.wdpro.httpclient.authentication.b c(DLREnvironment dLREnvironment) {
        return dLREnvironment;
    }

    @Singleton
    BookingEnvironment d(DLREnvironment dLREnvironment) {
        return dLREnvironment;
    }

    @Singleton
    CommerceHybridSecretConfig e(DLRSecretConfig dLRSecretConfig) {
        dLRSecretConfig.setCommerceHybridCustomHeaders((List) dLRSecretConfig.getCustomHeaders().stream().map(new Function() { // from class: com.disney.wdpro.dlr.di.z3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return a4.a((t30.a) obj);
            }
        }).collect(Collectors.toList()));
        return dLRSecretConfig;
    }

    @Singleton
    com.disney.wdpro.commons.j f(DLREnvironment dLREnvironment) {
        return dLREnvironment;
    }

    @Singleton
    com.disney.wdpro.dash.couchbase.j g(DLREnvironment dLREnvironment) {
        return dLREnvironment;
    }

    @Singleton
    DLREnvironment h(com.disney.wdpro.commons.settings.b bVar) {
        return (DLREnvironment) bVar.e();
    }

    @Singleton
    DLRSecretConfig i(Context context, com.disney.wdpro.commons.n nVar) {
        return new DLRSecretConfig(context, nVar).fetch();
    }

    @Singleton
    com.disney.wdpro.commons.settings.b j(Context context, DLRSecretConfig dLRSecretConfig, lm.f fVar, DLREnvironmentInstanceCreator dLREnvironmentInstanceCreator) {
        return new com.disney.wdpro.commons.settings.b(context, dLRSecretConfig, DLREnvironment.class, dLREnvironmentInstanceCreator, fVar.decryptAssetFile("environments.bin"));
    }

    com.disney.wdpro.park.fragments.r4 k() {
        return new DLRSettingsFragment();
    }

    @Singleton
    FacilityEnvironment l(DLREnvironment dLREnvironment) {
        return dLREnvironment;
    }

    @Singleton
    MooSecretConfig m(DLRSecretConfig dLRSecretConfig) {
        return dLRSecretConfig;
    }

    @Singleton
    OppVenueNextSecretConfig n(DLRSecretConfig dLRSecretConfig) {
        return dLRSecretConfig;
    }

    @Singleton
    com.disney.wdpro.park.settings.t o(DLREnvironment dLREnvironment) {
        return dLREnvironment;
    }

    @Singleton
    com.disney.wdpro.park.settings.u p(DLRSecretConfig dLRSecretConfig) {
        return dLRSecretConfig;
    }

    @Singleton
    ProfileEnvironment q(DLREnvironment dLREnvironment) {
        return dLREnvironment;
    }

    @Singleton
    com.disney.wdpro.commons.settings.c r(DLRSecretConfig dLRSecretConfig) {
        return dLRSecretConfig;
    }

    @Singleton
    com.disney.wdpro.commons.settings.d s(DLRSecretConfig dLRSecretConfig) {
        return dLRSecretConfig;
    }

    @Singleton
    com.disney.wdpro.park.braze.b t(DLREnvironment dLREnvironment) {
        return dLREnvironment;
    }

    @Singleton
    com.disney.wdpro.park.hubcampaign.c0 u(DLREnvironment dLREnvironment) {
        return dLREnvironment;
    }

    @Singleton
    il.b v(DLREnvironment dLREnvironment) {
        return dLREnvironment;
    }

    @Singleton
    u30.b w(DLREnvironment dLREnvironment) {
        return dLREnvironment;
    }

    @Singleton
    u30.c x(DLREnvironment dLREnvironment) {
        return dLREnvironment;
    }

    @Singleton
    com.disney.wdpro.park.onetrust.c y(DLREnvironment dLREnvironment) {
        return dLREnvironment;
    }

    @Singleton
    ln.c z(DLREnvironment dLREnvironment) {
        return dLREnvironment;
    }
}
