package com.disney.wdpro.dlr.di;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commerce_hybrid_ui.dine.activities.DineHybridActivity;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.dine.mvvm.booking.DineSearchActivity;
import com.disney.wdpro.dlr.model.DLRFacilityType;
import com.disney.wdpro.dlr.model.EntertainmentVenue;
import com.disney.wdpro.dlr.model.ThemePark;
import com.disney.wdpro.dlr.settings.DLRCouchBaseChannel;
import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.dlr.settings.DLREnvironmentInstanceCreator;
import com.disney.wdpro.dlr.settings.DLRSecretConfig;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.opp.dine.common.MobileOrderEnvironment;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.OppNavigationConfig;
import com.disney.wdpro.opp.dine.common.data.config.CBSipAndSavorConfigDAO;
import com.disney.wdpro.opp.dine.common.data.config.SipAndSavorConfigRepository;
import com.disney.wdpro.opp.dine.common.data.copy.CBMobileOrderCopyDAO;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProviderImpl;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyRepository;
import com.disney.wdpro.opp.dine.data.services.order.arrival.ArrivalWindowEnvironment;
import com.disney.wdpro.opp.dine.data.services.order.moo.MobileOrderOrchestrationEnvironment;
import com.disney.wdpro.opp.dine.di.OppPinBubbleCtaProvider;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.MobileOrderHomeActivity;
import com.disney.wdpro.opp.dine.settings.MooSecretConfig;
import com.disney.wdpro.opp.dine.settings.OppMooEnvironmentsSecretConfig;
import com.disney.wdpro.opp.dine.settings.OppVenueNextSecretConfig;
import com.disney.wdpro.opp.dine.util.MobileOrderConfigUtil;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import com.disney.wdpro.park.activities.FinderActivity;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class r8 {
    private static final long OPP_FLOW_TIMEOUT = com.disney.wdpro.commons.x.N(30);

    private static class a implements OppNavigationConfig {
        private final Context context;
        private final Vendomatic vendomatic;

        public Class<? extends Activity> getBaseActivityForDismissThirdLevel() {
            return FinderActivity.class;
        }

        public Class<? extends Activity> getBaseActivityForNotification() {
            return FinderActivity.class;
        }

        public NavigationEntry getFinderRestaurantListNavigationEntry() {
            return new IntentNavigationEntry.b(FinderActivity.createIntent(this.context)).m();
        }

        public NavigationEntry getReserveDiningNavigationEntry() {
            return this.vendomatic.isDineHybridEnabled() ? new IntentNavigationEntry.b(DineHybridActivity.createIntent(this.context)).m() : DineSearchActivity.createNavigationEntry(this.context);
        }

        public Intent getRestaurantDetailsIntent(Facility facility) {
            return FinderDetailsActivity.createIntentForFacility(this.context, new ro.v(facility, facility.getFacets(), DLRFacilityType.DINING), false, (ro.q) null, -1, (String) null, (String) null, com.disney.wdpro.aligator.d.STACK, com.disney.wdpro.commons.utils.m.a(this.context.getString(com.disney.wdpro.dlr.t.mobile_order_restaurant)));
        }

        public Intent getRestaurantListIntent() {
            return MobileOrderHomeActivity.Companion.createIntent(this.context, false);
        }

        public Intent getRestaurantListMapViewIntent() {
            return MobileOrderHomeActivity.Companion.createMapViewIntent(this.context);
        }

        private a(Context context, Vendomatic vendomatic) {
            this.context = context;
            this.vendomatic = vendomatic;
        }
    }

    public static /* synthetic */ boolean c(String str) {
        return str != null;
    }

    private List<ro.a0> d() {
        return com.google.common.collect.n1.l(new ro.a0[]{ThemePark.DISNEYLAND_PARK, ThemePark.DISNEYLAND_CALIFORNIA, EntertainmentVenue.DOWNTOWN_DISNEY});
    }

    @Singleton
    ArrivalWindowEnvironment e(DLREnvironment dLREnvironment) {
        return dLREnvironment;
    }

    @Singleton
    public MobileOrderCopyProvider f(MobileOrderCopyProviderImpl mobileOrderCopyProviderImpl) {
        return mobileOrderCopyProviderImpl;
    }

    @Singleton
    public MobileOrderCopyRepository g(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar) {
        return new CBMobileOrderCopyDAO(wVar, DLRCouchBaseChannel.FOOD_AND_BEVERAGE);
    }

    @Singleton
    MobileOrderEnvironment h(final Context context, final com.disney.wdpro.commons.settings.b bVar, final OppVenueNextSecretConfig oppVenueNextSecretConfig) {
        return new MobileOrderEnvironment() { // from class: com.disney.wdpro.dlr.di.o8
            public final String getMobileOrderVenueNextEnvName() {
                return MobileOrderConfigUtil.getMobileOrderVenueNextEnvNameAsPref(context, bVar.f(), oppVenueNextSecretConfig.getOppVnSelectedEnvironmentIndex());
            }
        };
    }

    @Singleton
    public MobileOrderOrchestrationEnvironment i(@Named("OPP_MOO_APP_SETTINGS") com.disney.wdpro.commons.settings.b bVar, MooSecretConfig mooSecretConfig, DLREnvironment dLREnvironment, com.disney.wdpro.commons.n nVar) {
        return (mooSecretConfig.getMooAutomaticEnvironmentSelected() || nVar.j()) ? dLREnvironment : (MobileOrderOrchestrationEnvironment) bVar.e();
    }

    @Singleton
    OppConfiguration j(Context context, com.disney.wdpro.park.analytics.i iVar, DLRSecretConfig dLRSecretConfig, Vendomatic vendomatic) {
        a aVar = new a(context, vendomatic);
        ArrayList arrayList = new ArrayList();
        List<ro.a0> listD = d();
        if (!com.disney.wdpro.commons.utils.d.a(listD)) {
            arrayList.addAll(com.google.common.collect.e0.p(listD).y(new com.google.common.base.k() { // from class: com.disney.wdpro.dlr.di.p8
                public final Object apply(Object obj) {
                    return ((ro.a0) obj).getFacilityId();
                }
            }).k(new com.google.common.base.t() { // from class: com.disney.wdpro.dlr.di.q8
                public final boolean apply(Object obj) {
                    return r8.c((String) obj);
                }
            }).t());
        }
        return new OppConfiguration.Builder().setOppNavigationConfig(aVar).setCampaignNotificationIconRes(com.disney.wdpro.dlr.r.mickeydefault).setPromotionsAndDiscountsFaqUrl(context.getString(com.disney.wdpro.dlr.t.opp_dine_ui_promotions_discounts_faq_url)).setNotificationIntentProviderSettings("android.settings.SETTINGS").setDismissBuyFlowTimeOut(OPP_FLOW_TIMEOUT).setMobileOrderFacetId(context.getString(com.disney.wdpro.dlr.t.mobile_order)).setRestaurantListSectionsOrderIndexList(arrayList).setDisplayProp65Disclaimer(true).setDisplayPlantBaseDisclaimer(true).setPreviewMenuSetting(dLRSecretConfig.getMooPreviewMenuEnabled()).setArrivalWindowTimeRange(dLRSecretConfig.getMooArrivalWindowTimeRange()).setNotificationIconRes(com.disney.wdpro.dlr.r.ic_notification).setMerchandiseTermsAndConditionsFile(context.getString(com.disney.wdpro.dlr.t.opp_dine_merchandise_terms_and_conditions_dlr_file)).setLocationCoordinatesOverride(dLRSecretConfig.getLocationCoordinates()).setHybridMenuMinAppVersionOverride(dLRSecretConfig.getHybridMenuMinAppVersionOverride()).build();
    }

    @Singleton
    @Named("OPP_MOO_APP_SETTINGS")
    public com.disney.wdpro.commons.settings.b k(Context context, lm.f fVar, DLREnvironmentInstanceCreator dLREnvironmentInstanceCreator) {
        return new com.disney.wdpro.commons.settings.b(context, new OppMooEnvironmentsSecretConfig(context).fetch(), DLREnvironment.class, dLREnvironmentInstanceCreator, fVar.decryptAssetFile("environments.bin"));
    }

    @Singleton
    @Named("OPP_PIN_BUBBLE_CONFIGURATION")
    public com.disney.wdpro.facilityui.fragments.r3 l(sk0.a<OppAnalyticsHelper> aVar, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new OppPinBubbleCtaProvider(aVar, mobileOrderCopyProvider);
    }

    @Singleton
    public SipAndSavorConfigRepository m(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar) {
        return new CBSipAndSavorConfigDAO(wVar, DLRCouchBaseChannel.FOOD_AND_BEVERAGE);
    }
}
