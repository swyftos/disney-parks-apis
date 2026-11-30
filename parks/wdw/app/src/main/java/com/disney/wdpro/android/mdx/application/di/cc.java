package com.disney.wdpro.android.mdx.application.di;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.android.mdx.contentprovider.model.constants.MDXFacilityType;
import com.disney.wdpro.android.mdx.models.finder.finderfilter.EntertainmentVenue;
import com.disney.wdpro.android.mdx.models.finder.finderfilter.ThemePark;
import com.disney.wdpro.android.mdx.models.finder.finderfilter.WaterPark;
import com.disney.wdpro.commerce_hybrid_ui.dine.activities.DineHybridActivity;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.dine.mvvm.booking.DineSearchActivity;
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

/* JADX INFO: loaded from: classes32.dex */
public class cc {
    private static final long OPP_FLOW_TIMEOUT = com.disney.wdpro.commons.x.N(30);

    class a implements OppNavigationConfig {
        final /* synthetic */ Context val$context;
        final /* synthetic */ com.disney.wdpro.commons.utils.l val$glueTextUtil;
        final /* synthetic */ Vendomatic val$vendomatic;

        a(Context context, com.disney.wdpro.commons.utils.l lVar, Vendomatic vendomatic) {
            this.val$context = context;
            this.val$glueTextUtil = lVar;
            this.val$vendomatic = vendomatic;
        }

        public Class<? extends Activity> getBaseActivityForDismissThirdLevel() {
            return FinderActivity.class;
        }

        public Class<? extends Activity> getBaseActivityForNotification() {
            return FinderActivity.class;
        }

        public NavigationEntry getFinderRestaurantListNavigationEntry() {
            return new IntentNavigationEntry.b(FinderActivity.createIntent(this.val$context)).m();
        }

        public NavigationEntry getReserveDiningNavigationEntry() {
            boolean zIsDineHybridEnabled = this.val$vendomatic.isDineHybridEnabled();
            Context context = this.val$context;
            return new IntentNavigationEntry.b(zIsDineHybridEnabled ? DineHybridActivity.createIntent(context) : DineSearchActivity.createIntent(context)).withAnimations(new com.disney.wdpro.support.anim.f()).m();
        }

        public Intent getRestaurantDetailsIntent(Facility facility) {
            return FinderDetailsActivity.createIntentForFacility(this.val$context, new gp.v(facility, facility.getFacets(), MDXFacilityType.DINING), false, (gp.q) null, -1, (String) null, (String) null, com.disney.wdpro.aligator.d.STACK, this.val$glueTextUtil.c(this.val$context.getString(vk.k.mobile_order_restaurant)));
        }

        public Intent getRestaurantListIntent() {
            return MobileOrderHomeActivity.Companion.createIntent(this.val$context, false);
        }

        public Intent getRestaurantListMapViewIntent() {
            return MobileOrderHomeActivity.Companion.createMapViewIntent(this.val$context);
        }
    }

    public static /* synthetic */ boolean a(String str) {
        return str != null;
    }

    private List<gp.b0> d() {
        return com.google.common.collect.q1.l(new gp.b0[]{ThemePark.MAGIC_KINGDOM, ThemePark.EPCOT, ThemePark.HOLLYWOOD_STUDIO, ThemePark.ANIMAL_KINGDOM, EntertainmentVenue.DISNEY_SPRINGS, WaterPark.BLIZZARD_BEACH, WaterPark.TYPHOON_LAGOON});
    }

    @Singleton
    ArrivalWindowEnvironment e(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    public MobileOrderCopyProvider f(MobileOrderCopyProviderImpl mobileOrderCopyProviderImpl) {
        return mobileOrderCopyProviderImpl;
    }

    @Singleton
    public MobileOrderCopyRepository g(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar) {
        return new CBMobileOrderCopyDAO(wVar, com.disney.wdpro.android.mdx.application.settings.d.FOOD_AND_BEVERAGE);
    }

    @Singleton
    MobileOrderEnvironment h(final Context context, final com.disney.wdpro.commons.settings.b bVar, final OppVenueNextSecretConfig oppVenueNextSecretConfig) {
        return new MobileOrderEnvironment() { // from class: com.disney.wdpro.android.mdx.application.di.zb
            public final String getMobileOrderVenueNextEnvName() {
                return MobileOrderConfigUtil.getMobileOrderVenueNextEnvNameAsPref(context, bVar.f(), oppVenueNextSecretConfig.getOppVnSelectedEnvironmentIndex());
            }
        };
    }

    @Singleton
    public MobileOrderOrchestrationEnvironment i(@Named("OPP_MOO_APP_SETTINGS") com.disney.wdpro.commons.settings.b bVar, MooSecretConfig mooSecretConfig, com.disney.wdpro.android.mdx.application.settings.e eVar, com.disney.wdpro.commons.n nVar) {
        return (mooSecretConfig.getMooAutomaticEnvironmentSelected() || nVar.j()) ? eVar : (MobileOrderOrchestrationEnvironment) bVar.e();
    }

    @Singleton
    OppConfiguration j(Context context, c5 c5Var, Vendomatic vendomatic, com.disney.wdpro.commons.utils.l lVar) {
        a aVar = new a(context, lVar, vendomatic);
        ArrayList arrayList = new ArrayList();
        List<gp.b0> listD = d();
        if (!com.disney.wdpro.commons.utils.d.a(listD)) {
            arrayList.addAll(com.google.common.collect.g0.q(listD).y(new com.google.common.base.k() { // from class: com.disney.wdpro.android.mdx.application.di.ac
                public final Object apply(Object obj) {
                    return ((gp.b0) obj).getFacilityId();
                }
            }).k(new com.google.common.base.t() { // from class: com.disney.wdpro.android.mdx.application.di.bc
                public final boolean apply(Object obj) {
                    return cc.a((String) obj);
                }
            }).u());
        }
        return new OppConfiguration.Builder().setOppNavigationConfig(aVar).setCampaignNotificationIconRes(vk.e.mickeydefault).setDinePlanBalanceFaqUrl(context.getString(vk.k.opp_dine_ui_dine_plan_balance_faq_url)).setPromotionsAndDiscountsFaqUrl(context.getString(vk.k.opp_dine_ui_discounts_faq_url)).setNotificationIntentProviderSettings("android.settings.SETTINGS").setDismissBuyFlowTimeOut(OPP_FLOW_TIMEOUT).setMobileOrderFacetId(context.getString(vk.k.mobile_order)).setRestaurantListSectionsOrderIndexList(arrayList).setDisplayPlantBaseDisclaimer(true).setPreviewMenuSetting(c5Var.getMooPreviewMenuEnabled()).setArrivalWindowTimeRange(c5Var.getMooArrivalWindowTimeRange()).setNotificationIconRes(vk.e.ic_notification).setMerchandiseTermsAndConditionsFile(context.getString(vk.k.opp_dine_merchandise_terms_and_conditions_wdw_file)).setDisplayMerchandiseDinePlanDisclaimer(true).setLocationCoordinatesOverride(c5Var.u()).setGetDirectionsFeature(true).setHybridMenuMinAppVersionOverride(c5Var.getHybridMenuMinAppVersionOverride()).build();
    }

    @Singleton
    @Named("OPP_MOO_APP_SETTINGS")
    public com.disney.wdpro.commons.settings.b k(Context context, en.f fVar, com.disney.wdpro.android.mdx.application.settings.f fVar2) {
        return new com.disney.wdpro.commons.settings.b(context, new OppMooEnvironmentsSecretConfig(context).fetch(), com.disney.wdpro.android.mdx.application.settings.e.class, fVar2, fVar.decryptAssetFile("environments.bin"));
    }

    @Singleton
    @Named("OPP_PIN_BUBBLE_CONFIGURATION")
    public com.disney.wdpro.facilityui.fragments.t3 l(im0.a<OppAnalyticsHelper> aVar, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new OppPinBubbleCtaProvider(aVar, mobileOrderCopyProvider);
    }

    @Singleton
    public SipAndSavorConfigRepository m(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar) {
        return new CBSipAndSavorConfigDAO(wVar, com.disney.wdpro.android.mdx.application.settings.d.FOOD_AND_BEVERAGE);
    }
}
