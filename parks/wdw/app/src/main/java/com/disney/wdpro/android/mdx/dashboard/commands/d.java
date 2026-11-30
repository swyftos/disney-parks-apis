package com.disney.wdpro.android.mdx.dashboard.commands;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.manager.ReservationRetriever;
import com.disney.wdpro.facilityui.util.g;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.itinerary_cache.domain.interactor.params.ItineraryCacheParams;
import com.disney.wdpro.itinerary_cache.domain.interactor.params.ItineraryCachePlanParams;
import com.disney.wdpro.itinerary_cache.predicates.MyPlansPlansPredicate;
import com.disney.wdpro.my_plans_ui.model.UIDiningItem;
import com.disney.wdpro.my_plans_ui.model.UIEECItem;
import com.disney.wdpro.my_plans_ui.model.UIFDSItem;
import com.disney.wdpro.my_plans_ui.model.UIFastPassItem;
import com.disney.wdpro.my_plans_ui.model.UIItineraryItem;
import com.disney.wdpro.my_plans_ui.model.UINonBookableAttractionItem;
import com.disney.wdpro.my_plans_ui.model.UINonBookableItem;
import com.disney.wdpro.my_plans_ui.model.UINonBookableQSRItem;
import com.disney.wdpro.my_plans_ui.model.UINonStandardFastPassItem;
import com.disney.wdpro.my_plans_ui.model.UIParkPassItem;
import com.disney.wdpro.my_plans_ui.model.UIResortItem;
import com.disney.wdpro.my_plans_ui.model.transformer.DineItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.EECItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.FDSItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.FastPassItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.FastPassNonStandardItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.FastPassStandardItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.ItineraryItemTransformerFunction;
import com.disney.wdpro.my_plans_ui.model.transformer.ItineraryItemTransformerUtils;
import com.disney.wdpro.my_plans_ui.model.transformer.NonBookableItemsTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.NonBookableQSRTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.NonBookableTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.ParkPassItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.ResortItemTransformer;
import com.disney.wdpro.my_plans_ui.util.ItineraryComparator;
import com.disney.wdpro.park.dashboard.sources.q0;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.GuestRole;
import com.disney.wdpro.service.business.ItineraryServiceCallSource;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.fastpass.FastPassItem;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.model.line_entitlement.FDSItem;
import com.disney.wdpro.service.model.non_bookable.NonBookableItem;
import com.disney.wdpro.service.model.non_dine_reservable_experience.NDREItem;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.google.common.base.k;
import com.google.common.base.p;
import com.google.common.base.t;
import com.google.common.base.u;
import com.google.common.collect.b0;
import com.google.common.collect.g0;
import com.google.common.collect.g2;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import com.google.common.collect.y0;
import com.google.common.util.concurrent.i;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Future;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes32.dex */
@Singleton
public class d implements com.disney.wdpro.android.mdx.dashboard.commands.a {
    private AccessManager accessManager;
    private final AuthenticationManager authenticationManager;
    private ItineraryCacheApiClient itineraryCacheApiClient;
    private ItineraryItemTransformerFunction itineraryItemTransformerFunction;
    private ProfileUserInfoManager profileUserInfoManager;
    private ReservationRetriever reservationRetriever;
    private final x time;
    private q0 translateUIItineraryToNextPlan;

    /* JADX INFO: Access modifiers changed from: private */
    class a implements t<ItineraryItem> {
        private List<ItineraryType> itineraryTypes;

        public a(ItineraryType... itineraryTypeArr) {
            this.itineraryTypes = q1.l(itineraryTypeArr);
        }

        public static /* synthetic */ String a(Guest guest) {
            if (guest != null) {
                return guest.getXid();
            }
            return null;
        }

        private boolean c(ResortItem resortItem) {
            return Boolean.TRUE.equals(Boolean.valueOf(d.this.accessManager.isGuestManaged(resortItem)));
        }

        private boolean d(ItineraryItem itineraryItem) {
            return (itineraryItem instanceof ResortItem) && ItineraryType.findType(itineraryItem.getType()) == ItineraryType.RESORT_ITINERARY_TYPE && c((ResortItem) itineraryItem);
        }

        private boolean e(ItineraryType itineraryType, String str, String str2) {
            return str2 != null && str2.equals(str) && ItineraryType.NON_DINE_RESERVABLE_EXPERIENCE.equals(itineraryType);
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean apply(ItineraryItem itineraryItem) {
            boolean zBefore;
            ItineraryType itineraryTypeFindType = ItineraryType.findType(itineraryItem.getType());
            if (!this.itineraryTypes.contains(itineraryTypeFindType)) {
                return false;
            }
            if (itineraryTypeFindType == ItineraryType.RESORT_ITINERARY_TYPE) {
                zBefore = itineraryItem.getEndDateTime().before(d.this.time.w());
            } else if (itineraryItem.getEndDateTime() != null) {
                zBefore = itineraryItem.getEndDateTime().before(d.this.time.i().getTime());
            } else {
                zBefore = (itineraryTypeFindType == ItineraryType.DINING_ITINERARY_TYPE || itineraryTypeFindType == ItineraryType.NON_BOOKABLE_ITINERARY_TYPE || itineraryTypeFindType == ItineraryType.NON_DINE_RESERVABLE_EXPERIENCE) ? itineraryItem.getStartDateTime().before(d.this.time.i().getTime()) : false;
            }
            if (zBefore) {
                return false;
            }
            y0 y0VarU = g0.q(itineraryItem.getGuests()).y(new k() { // from class: com.disney.wdpro.android.mdx.dashboard.commands.c
                public final Object apply(Object obj) {
                    return d.a.a((Guest) obj);
                }
            }).k(u.j()).u();
            String xid = d.this.profileUserInfoManager.getXid();
            return y0VarU.contains(xid) || e(itineraryTypeFindType, itineraryItem.getOwnerId(), xid) || d(itineraryItem);
        }
    }

    @Inject
    public d(AuthenticationManager authenticationManager, x xVar, ItineraryItemTransformerUtils itineraryItemTransformerUtils, ReservationRetriever reservationRetriever, q0 q0Var, ItineraryCacheApiClient itineraryCacheApiClient, AccessManager accessManager, ProfileUserInfoManager profileUserInfoManager) {
        this.authenticationManager = authenticationManager;
        this.time = xVar;
        this.itineraryItemTransformerFunction = i(itineraryItemTransformerUtils);
        this.reservationRetriever = reservationRetriever;
        this.translateUIItineraryToNextPlan = q0Var;
        this.itineraryCacheApiClient = itineraryCacheApiClient;
        this.accessManager = accessManager;
        this.profileUserInfoManager = profileUserInfoManager;
    }

    private ItineraryItemTransformerFunction i(ItineraryItemTransformerUtils itineraryItemTransformerUtils) {
        HashMap mapT = t1.t();
        mapT.put(DiningItem.class, new DineItemTransformer(UIDiningItem.class));
        mapT.put(NonBookableItem.class, new NonBookableItemsTransformer(new NonBookableTransformer(UINonBookableItem.class), new NonBookableQSRTransformer(UINonBookableQSRItem.class), new NonBookableTransformer(UINonBookableAttractionItem.class)));
        mapT.put(ResortItem.class, new ResortItemTransformer(UIResortItem.class, itineraryItemTransformerUtils));
        mapT.put(NDREItem.class, new EECItemTransformer(UIEECItem.class));
        mapT.put(FDSItem.class, new FDSItemTransformer(UIFDSItem.class));
        mapT.put(FastPassItem.class, new FastPassItemTransformer(new FastPassStandardItemTransformer(UIFastPassItem.class), new FastPassNonStandardItemTransformer(UINonStandardFastPassItem.class), new ParkPassItemTransformer(UIParkPassItem.class)));
        return new ItineraryItemTransformerFunction(1, mapT);
    }

    private com.disney.wdpro.park.dashboard.sources.g0 j(g0<ItineraryItem> g0Var) {
        a aVar = new a(ItineraryType.NON_BOOKABLE_ITINERARY_TYPE, ItineraryType.DINING_ITINERARY_TYPE, ItineraryType.FASTPASS_ITINERARY_TYPE, ItineraryType.NON_DINE_RESERVABLE_EXPERIENCE, ItineraryType.FDS_TYPE);
        final ArrayList arrayListI = q1.i();
        final ArrayList arrayListI2 = q1.i();
        ArrayList arrayListJ = q1.j(g0Var.k(aVar).y(this.itineraryItemTransformerFunction).k(new t() { // from class: com.disney.wdpro.android.mdx.dashboard.commands.b
            public final boolean apply(Object obj) {
                return this.a.l(arrayListI2, arrayListI, (UIItineraryItem) obj);
            }
        }).k(u.j()).u());
        Collections.sort(arrayListJ, new ItineraryComparator());
        if (!arrayListI.isEmpty()) {
            Collections.sort(arrayListI, new ItineraryComparator());
            arrayListJ.addAll(arrayListI);
        }
        if (com.disney.wdpro.commons.utils.d.a(arrayListJ) && !arrayListI2.isEmpty()) {
            Collections.sort(arrayListI2, new ItineraryComparator());
            arrayListJ.addAll(arrayListI2);
        }
        if (com.disney.wdpro.commons.utils.d.a(arrayListJ)) {
            return null;
        }
        UIItineraryItem uIItineraryItem = (UIItineraryItem) arrayListJ.get(0);
        if (uIItineraryItem.getFacilityId() != null) {
            return this.translateUIItineraryToNextPlan.a(uIItineraryItem);
        }
        return null;
    }

    private ResortItem k(boolean z, t<ItineraryItem> tVar) throws IOException {
        if (z) {
            this.reservationRetriever.invalidateCache();
        }
        List reservationList = this.reservationRetriever.getReservationList();
        y0<ResortItem> y0VarJ = q1.j(reservationList);
        if (tVar != null) {
            y0VarJ = g0.q(reservationList).k(tVar).u();
        }
        ResortItem resortItem = null;
        for (ResortItem resortItem2 : y0VarJ) {
            if (resortItem == null || b0.k().g(resortItem.getStartDateTime(), resortItem2.getStartDateTime(), g2.natural().nullsLast()).g(resortItem.getEndDateTime(), resortItem2.getEndDateTime(), g2.natural().nullsLast()).g(resortItem.getName(), resortItem2.getName(), g2.natural().nullsLast()).j() > 0) {
                resortItem = resortItem2;
            }
        }
        return resortItem;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean l(List list, List list2, UIItineraryItem uIItineraryItem) {
        if ((uIItineraryItem instanceof UIFastPassItem) && ((UIFastPassItem) uIItineraryItem).isParkReservation()) {
            if (!uIItineraryItem.getStartDate().before(this.time.i().getTime())) {
                return true;
            }
            list.add(uIItineraryItem);
            return false;
        }
        if (uIItineraryItem instanceof UINonStandardFastPassItem) {
            Date startDate = uIItineraryItem.getStartDate();
            Date endDate = uIItineraryItem.getEndDate();
            if (startDate != null && endDate != null && g.b(startDate.getTime(), endDate.getTime())) {
                list2.add(uIItineraryItem);
                return false;
            }
        }
        return true;
    }

    @Override // com.disney.wdpro.android.mdx.dashboard.commands.a
    public com.disney.wdpro.park.dashboard.sources.g0 a() {
        Iterable iterableI = q1.i();
        try {
            iterableI = this.itineraryCacheApiClient.retrieveMyPlans(new ItineraryCacheParams.Builder().destinationCode(DestinationCode.WDW).invalidateCache(false).withServiceCallSource(ItineraryServiceCallSource.DASHBOARD).guestRoles(new GuestRole[]{GuestRole.PARTICIPANT_GUEST_ROLE, GuestRole.OWNER_GUEST_ROLE}).withParticipantValidation(true).loggedGuestAndFamilyPlansOnly(true).itineraryTypes(q1.l(new ItineraryType[]{ItineraryType.DINING_ITINERARY_TYPE, ItineraryType.FASTPASS_ITINERARY_TYPE, ItineraryType.NON_BOOKABLE_ITINERARY_TYPE, ItineraryType.NON_DINE_RESERVABLE_EXPERIENCE, ItineraryType.FDS_TYPE, ItineraryType.GENIE_PLUS, ItineraryType.LINE_ENTITLEMENT_ITINERARY_TYPE, ItineraryType.FLEX_ENTITLEMENT, ItineraryType.VIRTUAL_QUEUE_POSITION})).withPlansRequestType(MyPlansPlansPredicate.Type.FULL_PLANS).build()).getItineraryItems();
        } catch (Exception unused) {
        }
        return j(g0.q(iterableI));
    }

    @Override // com.disney.wdpro.android.mdx.dashboard.commands.a
    public Future<p<com.disney.wdpro.android.mdx.models.my_plan.NonBookableItem>> b(String str) {
        com.google.common.util.concurrent.p pVarE = i.e(p.a());
        try {
            NonBookableItem nonBookableItemRetrieveItineraryItemById = this.itineraryCacheApiClient.retrieveItineraryItemById(new ItineraryCachePlanParams.Builder(str, ItineraryType.NON_BOOKABLE_ITINERARY_TYPE).withDestinationCode(DestinationCode.WDW).withServiceCallSource(ItineraryServiceCallSource.DASHBOARD).build());
            return nonBookableItemRetrieveItineraryItemById != null ? i.e(p.e((com.disney.wdpro.android.mdx.models.my_plan.NonBookableItem) wl.a.c().apply(nonBookableItemRetrieveItineraryItemById))) : pVarE;
        } catch (Exception e) {
            return i.d(e);
        }
    }

    @Override // com.disney.wdpro.android.mdx.dashboard.commands.a
    public p<ResortItem> c() throws IOException {
        return p.b(k(false, new a(ItineraryType.RESORT_ITINERARY_TYPE)));
    }

    @Override // com.disney.wdpro.android.mdx.dashboard.commands.a
    public Future<p<ResortItem>> d() {
        try {
            ItineraryType itineraryType = ItineraryType.RESORT_ITINERARY_TYPE;
            ResortItem resortItemK = k(false, new a(itineraryType));
            if (resortItemK == null) {
                resortItemK = k(true, new a(itineraryType));
            }
            return i.e(p.b(resortItemK));
        } catch (IOException e) {
            return i.d(e);
        }
    }
}
