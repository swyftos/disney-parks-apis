package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.dlr.settings.DLRCouchBaseChannel;
import com.disney.wdpro.dlr.settings.DLRCouchbaseDBName;
import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.eservices_ui.key.domain.ResortItemsChangeHandler;
import com.disney.wdpro.itinerary_cache.couchbase.CBMyPlansDAO;
import com.disney.wdpro.itinerary_cache.couchbase.CBMyPlansDashboardDAO;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansDashboardRepository;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.itinerary_cache.domain.interactor.GetMyPlansTtlInteractor;
import com.disney.wdpro.itinerary_cache.domain.interactor.GetMyPlansTtlInteractorImpl;
import com.disney.wdpro.itinerary_cache.domain.notification.ItineraryCacheChangesNotifier;
import com.disney.wdpro.my_plans_ui.MyPlansConfiguration;
import com.disney.wdpro.my_plans_ui.manager.MyPlansManager;
import com.disney.wdpro.my_plans_ui.model.UIDiningItem;
import com.disney.wdpro.my_plans_ui.model.UIDlrResortItem;
import com.disney.wdpro.my_plans_ui.model.UIEECItem;
import com.disney.wdpro.my_plans_ui.model.UIFDSItem;
import com.disney.wdpro.my_plans_ui.model.UIFastPassItem;
import com.disney.wdpro.my_plans_ui.model.UIFlexEntitlementItem;
import com.disney.wdpro.my_plans_ui.model.UIHotelBenefitItem;
import com.disney.wdpro.my_plans_ui.model.UILineEntitlementItem;
import com.disney.wdpro.my_plans_ui.model.UINonBookableAttractionItem;
import com.disney.wdpro.my_plans_ui.model.UINonBookableItem;
import com.disney.wdpro.my_plans_ui.model.UINonBookableQSRItem;
import com.disney.wdpro.my_plans_ui.model.UINonStandardFastPassItem;
import com.disney.wdpro.my_plans_ui.model.UIParkPassItem;
import com.disney.wdpro.my_plans_ui.model.transformer.DineItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.DlrResortItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.EECItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.FDSItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.FastPassItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.FastPassNonStandardItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.FastPassStandardItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.FlexEntitlementItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.HotelBenefitItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.LineEntitlementItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.NonBookableItemsTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.NonBookableQSRTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.NonBookableTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.ParkPassItemTransformer;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.service.ItineraryConfiguration;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.fastpass.FastPassItem;
import com.disney.wdpro.service.model.line_entitlement.FDSItem;
import com.disney.wdpro.service.model.line_entitlement.FlexEntitlementItem;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementItem;
import com.disney.wdpro.service.model.line_entitlement.ResortHotelBenefitItem;
import com.disney.wdpro.service.model.non_bookable.NonBookableItem;
import com.disney.wdpro.service.model.non_dine_reservable_experience.NDREItem;
import com.disney.wdpro.service.model.resort_dlr.DlrResortItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class h8 {
    @Singleton
    public GetMyPlansTtlInteractor a(MyPlansRepository myPlansRepository) {
        return new GetMyPlansTtlInteractorImpl(myPlansRepository, 180);
    }

    @Singleton
    ItineraryCacheChangesNotifier b(ResortItemsChangeHandler resortItemsChangeHandler) {
        return new ItineraryCacheChangesNotifier.Builder().addChangeListener(DlrResortItem.class, resortItemsChangeHandler).build();
    }

    @Singleton
    ItineraryConfiguration c(MyPlansRepository myPlansRepository, com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.park.settings.a0 a0Var) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.add("enableNdre=true");
        arrayList.add("enablefp=true");
        arrayList.add("enableparkpass=true");
        arrayList.add("enableea=true");
        arrayList.add("enableresort=true");
        map.put("X-Disney-Internal-Service-FeatureToggle", arrayList);
        return new ItineraryConfiguration.Builder().withItineraryPath("plan/dlr-itinerary-web-api/api/v1/itinerary-items").withCancelActivityReservationPath("plan/dlr-itinerary-web-api/api/v1/reservations/activity").withItineraryHeaders(map).withTripExploreEnabled(a0Var.a()).build();
    }

    @Singleton
    MyPlansConfiguration d(Context context, MyPlansManager myPlansManager, @Named("my_plans_adapters") Map<Integer, com.disney.wdpro.commons.adapter.c> map, OppConfiguration oppConfiguration) {
        HashMap map2 = new HashMap();
        map2.put(DiningItem.class, new DineItemTransformer(UIDiningItem.class));
        map2.put(NonBookableItem.class, new NonBookableItemsTransformer(new NonBookableTransformer(UINonBookableItem.class), new NonBookableQSRTransformer(UINonBookableQSRItem.class), new NonBookableTransformer(UINonBookableAttractionItem.class)));
        map2.put(FastPassItem.class, new FastPassItemTransformer(new FastPassStandardItemTransformer(UIFastPassItem.class), new FastPassNonStandardItemTransformer(UINonStandardFastPassItem.class), new ParkPassItemTransformer(UIParkPassItem.class)));
        map2.put(NDREItem.class, new EECItemTransformer(UIEECItem.class));
        map2.put(DlrResortItem.class, new DlrResortItemTransformer(UIDlrResortItem.class));
        map2.put(FDSItem.class, new FDSItemTransformer(UIFDSItem.class));
        map2.put(LineEntitlementItem.class, new LineEntitlementItemTransformer(UILineEntitlementItem.class));
        map2.put(FlexEntitlementItem.class, new FlexEntitlementItemTransformer(UIFlexEntitlementItem.class));
        map2.put(ResortHotelBenefitItem.class, new HotelBenefitItemTransformer(UIHotelBenefitItem.class));
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(com.disney.wdpro.commons.deeplink.o0.c(com.disney.wdpro.commons.deeplink.o0.a(context, new com.disney.wdpro.httpclient.k0.c().a(com.disney.wdpro.commons.deeplink.w.MY_GENIE_DAY.getLink()).c("tab", "day").toString()))).m();
        MyPlansConfiguration.Builder builderWithLinkToAccountNavigationEntry = new MyPlansConfiguration.Builder().withDestinationCode(DestinationCode.DLR).withMyPlansManager(myPlansManager).withCancelActivityReservationPhone("(714) 781-3463").withMyPlansManager(myPlansManager).withSectionAdapters(map).withTransformerMap(map2).withOrderFoodIntent(oppConfiguration.getOppNavigationConfig().getRestaurantListIntent()).withLinkToAccountNavigationEntry(new IntentNavigationEntry.b(com.disney.wdpro.commons.deeplink.o0.c(com.disney.wdpro.commons.deeplink.o0.a(context, com.disney.wdpro.commons.deeplink.q.LINK_TO_ACCOUNT.getLink()))).m());
        com.disney.wdpro.commons.deeplink.w wVar = com.disney.wdpro.commons.deeplink.w.REDEMPTION;
        return builderWithLinkToAccountNavigationEntry.withStdRedeemFlowDeepLink(wVar).withNonStdRedeemFlowDeepLink(wVar).withPartyOnBoardedNavigationEntry(intentNavigationEntryM).withPartyNotOnBoardedNavigationEntry(intentNavigationEntryM).build();
    }

    @Singleton
    protected MyPlansDashboardRepository e(com.disney.wdpro.dash.couchbase.m mVar) {
        return new CBMyPlansDashboardDAO(mVar.e(DLRCouchbaseDBName.FINDER), DLRCouchBaseChannel.MY_PLANS);
    }

    @Singleton
    protected MyPlansRepository f(com.disney.wdpro.dash.couchbase.m mVar, DLREnvironment dLREnvironment) {
        return new CBMyPlansDAO(mVar.e(DLRCouchbaseDBName.FINDER), DLRCouchBaseChannel.MY_PLANS, dLREnvironment);
    }
}
