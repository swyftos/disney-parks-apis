package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.android.mdx.application.MdxApplication;
import com.disney.wdpro.android.mdx.models.finder.MapConfigurationProvider;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.eservices_ui.commons.component.ResortConfiguration;
import com.disney.wdpro.eservices_ui.commons.data.couchbase.ResortConfigurationDataSource;
import com.disney.wdpro.eservices_ui.commons.data.repository.ResortConfigurationRepository;
import com.disney.wdpro.eservices_ui.commons.manager.ReservationRetriever;
import com.disney.wdpro.eservices_ui.key.actions.ActivationAction;
import com.disney.wdpro.eservices_ui.key.actions.DeactivationAction;
import com.disney.wdpro.eservices_ui.key.domain.DigitalKeyConfiguration;
import com.disney.wdpro.eservices_ui.olci.config.OlciConfig;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.cta.provider.MagicBandsCTAProvider;
import com.disney.wdpro.eservices_ui.resort.ui.activities.ResortReservationDetailsActivity;
import com.disney.wdpro.eservices_ui.resort.ui.ctas.ResortCTAComposite;
import com.disney.wdpro.eservices_ui.resort.ui.ctas.provider.CallResortCTAProvider;
import com.disney.wdpro.eservices_ui.resort.ui.ctas.provider.DigitalKeyCTAProvider;
import com.disney.wdpro.eservices_ui.resort.ui.ctas.provider.DiningPlanCTAProvider;
import com.disney.wdpro.eservices_ui.resort.ui.ctas.provider.FindResortOnMapProvider;
import com.disney.wdpro.eservices_ui.resort.ui.ctas.provider.FolioChargesCTAProvider;
import com.disney.wdpro.eservices_ui.resort.ui.ctas.provider.GetDirectionsToResortCTAProvider;
import com.disney.wdpro.eservices_ui.resort.ui.ctas.provider.NextBusCTAProvider;
import com.disney.wdpro.eservices_ui.resort.ui.ctas.provider.ResortCTAProvider;
import com.disney.wdpro.httpclient.OptionalTypeAdapterFactory;
import com.disney.wdpro.httpclient.authentication.AuthConfig;
import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.my_plans_ui.ui.activity.MyPlansLandingActivity;
import com.disney.wdpro.park.activities.FinderActivity;
import com.disney.wdpro.park.model.AnalyticsConfiguration;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProviderImpl;
import com.disney.wdpro.profile_ui.ui.ResetPinNavigationEntry;
import com.disney.wdpro.reservation_mods.ReservationModsConfiguration;
import com.disney.wdpro.reservation_mods.cta.CancelReservationCTAProvider;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.ticketsandpasses.di.TicketsAndPassesNavigationEntriesProvider;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConfiguration;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueTakeOverAction;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes32.dex */
public class m0 {
    public static final TimeZone ORLANDO_TIME_ZONE = TimeZone.getTimeZone("America/New_York");

    class a implements q50.a {
        final /* synthetic */ com.disney.wdpro.analytics.k val$analyticsHelper;

        a(com.disney.wdpro.analytics.k kVar) {
            this.val$analyticsHelper = kVar;
        }

        public void a(String str, String str2, Map<String, String> map) {
            this.val$analyticsHelper.d(str, str2, map);
        }

        public void b(String str, Map<String, String> map) {
            this.val$analyticsHelper.b(str, map);
        }
    }

    private static class b implements com.disney.wdpro.analytics.j {
        private Context context;
        private im0.a<AuthenticationManager> manager;
        private com.disney.wdpro.commons.n parkAppConfiguration;

        b(im0.a<AuthenticationManager> aVar, Context context, com.disney.wdpro.commons.n nVar) {
            this.manager = aVar;
            this.context = context;
            this.parkAppConfiguration = nVar;
        }

        public String a() {
            return this.context.getString(vk.k.app_name);
        }

        public String b() {
            return this.parkAppConfiguration.b();
        }

        public String c() {
            return ((MdxApplication) this.context).I();
        }

        public boolean d() {
            return this.parkAppConfiguration.j();
        }

        public String getSwid() {
            return ((AuthenticationManager) this.manager.get()).getUserSwid();
        }

        public String getVersionName() {
            return this.parkAppConfiguration.f();
        }
    }

    private static class c implements ResortConfiguration {
        private final Context context;

        public c(Context context) {
            this.context = context;
        }

        public Class getActivityToFinishFlow() {
            return MyPlansLandingActivity.class;
        }

        public DestinationCode getDestinationCode() {
            return DestinationCode.WDW;
        }

        public NavigationEntry getLoginCancelledNavigationEntry() {
            return new IntentNavigationEntry.b(new Intent(this.context, (Class<?>) FinderActivity.class)).o().q().m();
        }

        public String getResortCallCenterPhoneNumber() {
            return this.context.getString(vk.k.my_resort_park_phone_number);
        }
    }

    public static /* synthetic */ List a(CancelReservationCTAProvider cancelReservationCTAProvider, ResortReservationModel resortReservationModel) {
        cancelReservationCTAProvider.setCancelReservationRequestCode(258);
        return cancelReservationCTAProvider.getCTAs(resortReservationModel.getReservation());
    }

    public static /* synthetic */ Unit c(Context context, com.disney.wdpro.aligator.c cVar, String str) {
        cVar.w(ResortReservationDetailsActivity.createIntentForReservation(context, str, (NavigationEntry) null, (Boolean) null, (Boolean) null)).withAnimations(new com.disney.wdpro.support.anim.f()).o().navigate();
        return Unit.INSTANCE;
    }

    @Singleton
    com.disney.wdpro.park.c7 A(com.disney.wdpro.android.mdx.business.h hVar) {
        return hVar;
    }

    @Named("view_models")
    androidx.lifecycle.r1 B(com.disney.wdpro.android.mdx.dashboard.commands.a aVar) {
        return new vl.e(aVar);
    }

    @Singleton
    ResortConfiguration C(Context context) {
        return new c(context);
    }

    @Singleton
    com.disney.wdpro.m D(com.disney.wdpro.android.mdx.application.n nVar) {
        com.disney.wdpro.n nVar2 = new com.disney.wdpro.n();
        nVar2.c(nVar.getTicketsAndPassesNavigationEntry());
        return nVar2.b();
    }

    @Singleton
    com.disney.wdpro.commons.i E(com.disney.wdpro.android.mdx.application.d dVar) {
        return dVar;
    }

    @Singleton
    TicketsAndPassesNavigationEntriesProvider F(com.disney.wdpro.android.mdx.application.n nVar) {
        return nVar;
    }

    @Singleton
    com.disney.wdpro.facilityui.fragments.finder.d G(com.disney.wdpro.android.mdx.application.l lVar) {
        return lVar;
    }

    @Singleton
    com.disney.wdpro.park.v H(com.disney.wdpro.android.mdx.application.l lVar) {
        return lVar;
    }

    @Singleton
    ol.a I(ol.b bVar) {
        return bVar;
    }

    @Singleton
    ProfileConfiguration J(RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, c5 c5Var, com.disney.wdpro.android.mdx.application.settings.e eVar, ProfileNavEntriesBuilderProviderImpl profileNavEntriesBuilderProviderImpl, ResetPinNavigationEntry resetPinNavigationEntry) {
        return new com.disney.wdpro.android.mdx.profile.manager.b.a().withRemoteConfiguration(remoteConfiguration).withAppVersionUtils(aVar).withResetPinAvailable(true).withProfileNavEntriesBuilderProvider(profileNavEntriesBuilderProviderImpl).withResetPin(resetPinNavigationEntry.getNavigationEntry()).withScreenRecordingEnabled(c5Var.x()).withWalletIdConfig(eVar.K()).build();
    }

    @Singleton
    ResortConfigurationRepository K(com.disney.wdpro.dash.couchbase.m mVar) {
        return new ResortConfigurationDataSource(mVar.e("finder.82610"), com.disney.wdpro.android.mdx.application.settings.d.RESORT_UI);
    }

    @Singleton
    com.disney.wdpro.commons.v.a L(VirtualQueueTakeOverAction virtualQueueTakeOverAction) {
        return new com.disney.wdpro.commons.v.a().b(virtualQueueTakeOverAction, new Class[]{FinderActivity.class});
    }

    @Singleton
    com.disney.wdpro.commons.x M(com.disney.wdpro.commons.i18n.a aVar) {
        return new com.disney.wdpro.commons.x(ORLANDO_TIME_ZONE, aVar.b());
    }

    @Singleton
    AnalyticsConfiguration e(com.disney.wdpro.commons.settings.b bVar) {
        return new AnalyticsConfiguration("AA207e81d16227092ec5baa69841929a72d7d9f119", "-nr", "20261022.2", "8.26.1", com.disney.wdpro.android.mdx.application.d.PREF_ENVIRONMENT_PRODUCTION, bVar.f());
    }

    @Singleton
    com.disney.wdpro.analytics.j f(im0.a<AuthenticationManager> aVar, Context context, com.disney.wdpro.commons.n nVar) {
        return new b(aVar, context, nVar);
    }

    @Singleton
    com.disney.wdpro.analytics.k g(com.disney.wdpro.analytics.j jVar, com.disney.wdpro.analytics.o oVar, hl.d dVar, com.disney.wdpro.analytics.l lVar, com.disney.wdpro.analytics.n nVar) {
        return new com.disney.wdpro.analytics.f(jVar, oVar, dVar, lVar, nVar);
    }

    @Singleton
    com.disney.wdpro.analytics.l h(com.disney.wdpro.park.analytics.q qVar) {
        return qVar;
    }

    @Singleton
    public com.disney.wdpro.park.analytics.i i(Context context) {
        return new com.disney.wdpro.park.analytics.i(context, jl.a.APP_INSTANCE_ID_QUALIFIER);
    }

    @Singleton
    com.disney.wdpro.park.a j(com.disney.wdpro.android.mdx.application.i iVar) {
        return iVar;
    }

    @Singleton
    AuthConfig k(Context context) {
        return new AuthConfig.Builder().withJwt("async-messaging").withSSO().build();
    }

    @Singleton
    protected en.f l(en.a aVar) {
        return aVar;
    }

    @Singleton
    DigitalKeyConfiguration m() {
        return new DigitalKeyConfiguration.Builder().setApplicationId("AAH-DISNEY").setLockServiceCodes(new Integer[]{9, 33}).build();
    }

    @Singleton
    public EntitlementLinkingConfiguration n(com.disney.wdpro.android.mdx.application.d dVar) {
        return dVar;
    }

    @Named("view_models")
    public androidx.lifecycle.r1 o(com.disney.wdpro.park.viewmodels.c cVar) {
        return cVar;
    }

    @Singleton
    Gson p(GsonBuilder gsonBuilder) {
        return gsonBuilder.create();
    }

    @Singleton
    GsonBuilder q() {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(new OptionalTypeAdapterFactory());
        return gsonBuilder;
    }

    @Singleton
    com.disney.wdpro.httpclient.h.a r(GsonBuilder gsonBuilder) {
        return new com.disney.wdpro.httpclient.h.a(gsonBuilder);
    }

    @Singleton
    com.disney.wdpro.commons.k s(MapConfigurationProvider mapConfigurationProvider) {
        return mapConfigurationProvider;
    }

    @Singleton
    OlciConfig t(final Context context) {
        return new OlciConfig.Builder(new Function2() { // from class: com.disney.wdpro.android.mdx.application.di.i0
            public final Object invoke(Object obj, Object obj2) {
                return m0.c(context, (com.disney.wdpro.aligator.c) obj, (String) obj2);
            }
        }).build();
    }

    @Singleton
    q50.a u(com.disney.wdpro.analytics.k kVar) {
        return new a(kVar);
    }

    @Singleton
    p50.a v(final AuthenticationDataProvider authenticationDataProvider) {
        return new p50.a() { // from class: com.disney.wdpro.android.mdx.application.di.k0
            public final String getAuthToken() {
                return authenticationDataProvider.provideAccessToken();
            }
        };
    }

    @Singleton
    p50.f w(final AuthenticationDataProvider authenticationDataProvider) {
        return new p50.f() { // from class: com.disney.wdpro.android.mdx.application.di.l0
            public final String getSwid() {
                return authenticationDataProvider.provideUserSwid();
            }
        };
    }

    @Singleton
    public l60.i x(com.disney.wdpro.park.p pVar, DeactivationAction deactivationAction, ActivationAction activationAction) {
        return new l60.i.a().h(FinderActivity.class).f("DB_RESET", pVar).f("DIGITAL_KEY_DEACTIVATED", deactivationAction).f("DIGITAL_KEY_NEW_KEY", activationAction).g();
    }

    @Singleton
    public ReservationModsConfiguration y(final ReservationRetriever reservationRetriever, com.disney.wdpro.commons.settings.b bVar, Context context) {
        ReservationModsConfiguration.Builder builderWithConversationId = new ReservationModsConfiguration.Builder().withEnvironmentName(bVar.f()).withConversationId(((MdxApplication) context.getApplicationContext()).I());
        Objects.requireNonNull(reservationRetriever);
        return builderWithConversationId.withCancelReservationSuccessCallback(new ReservationModsConfiguration.CancelReservationCallback() { // from class: com.disney.wdpro.android.mdx.application.di.j0
            public final void onSuccess() {
                reservationRetriever.invalidateCache();
            }
        }).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Singleton
    ResortCTAProvider z(DigitalKeyCTAProvider digitalKeyCTAProvider, MagicBandsCTAProvider magicBandsCTAProvider, DiningPlanCTAProvider diningPlanCTAProvider, FolioChargesCTAProvider folioChargesCTAProvider, GetDirectionsToResortCTAProvider getDirectionsToResortCTAProvider, CallResortCTAProvider callResortCTAProvider, FindResortOnMapProvider findResortOnMapProvider, NextBusCTAProvider nextBusCTAProvider, final CancelReservationCTAProvider cancelReservationCTAProvider) {
        return new ResortCTAComposite(new ResortCTAProvider[]{magicBandsCTAProvider, digitalKeyCTAProvider, diningPlanCTAProvider, folioChargesCTAProvider, nextBusCTAProvider, getDirectionsToResortCTAProvider, callResortCTAProvider, findResortOnMapProvider, new ResortCTAProvider() { // from class: com.disney.wdpro.android.mdx.application.di.h0
            public final List getCTAs(ResortReservationModel resortReservationModel) {
                return m0.a(cancelReservationCTAProvider, resortReservationModel);
            }
        }});
    }
}
