package com.disney.wdpro.dlr.dashboard.manager;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.itinerary_cache.domain.interactor.params.ItineraryCacheParams;
import com.disney.wdpro.itinerary_cache.predicates.MyPlansPlansPredicate;
import com.disney.wdpro.my_plans_ui.model.UIDiningItem;
import com.disney.wdpro.my_plans_ui.model.UIEECItem;
import com.disney.wdpro.my_plans_ui.model.UIItineraryItem;
import com.disney.wdpro.my_plans_ui.model.transformer.DineItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.EECItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.ItineraryItemTransformerFunction;
import com.disney.wdpro.my_plans_ui.util.ItineraryComparator;
import com.disney.wdpro.park.dashboard.sources.g0;
import com.disney.wdpro.park.dashboard.sources.q0;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.GuestRole;
import com.disney.wdpro.service.business.ItineraryServiceCallSource;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.model.non_dine_reservable_experience.NDREItem;
import com.google.common.base.t;
import com.google.common.base.u;
import com.google.common.collect.e0;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class a implements com.disney.wdpro.park.dashboard.manager.a {
    private final o crashHelper;
    private final ItineraryCacheApiClient itineraryCacheApiClient;
    private final ItineraryItemTransformerFunction itineraryItemTransformerFunction;
    private final x time;
    private final q0 translateUIItineraryToNextPlan;

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.dashboard.manager.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0000a {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$service$business$ItineraryType;

        static {
            int[] iArr = new int[ItineraryType.values().length];
            $SwitchMap$com$disney$wdpro$service$business$ItineraryType = iArr;
            try {
                iArr[ItineraryType.NON_DINE_RESERVABLE_EXPERIENCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.DINING_ITINERARY_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private class b implements t<ItineraryItem> {
        public b() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean apply(ItineraryItem itineraryItem) {
            if (itineraryItem == null || itineraryItem.getStartDateTime().before(a.this.time.i().getTime()) || (itineraryItem.getEndDateTime() != null && itineraryItem.getEndDateTime().before(a.this.time.i().getTime()))) {
                return false;
            }
            int i = C0000a.$SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.findType(itineraryItem.getType()).ordinal()];
            return i == 1 || i == 2;
        }
    }

    @Inject
    public a(x xVar, ItineraryCacheApiClient itineraryCacheApiClient, o oVar, q0 q0Var) {
        this.time = xVar;
        this.itineraryCacheApiClient = itineraryCacheApiClient;
        this.crashHelper = oVar;
        this.translateUIItineraryToNextPlan = q0Var;
        HashMap mapT = q1.t();
        mapT.put(DiningItem.class, new DineItemTransformer(UIDiningItem.class));
        mapT.put(NDREItem.class, new EECItemTransformer(UIEECItem.class));
        this.itineraryItemTransformerFunction = new ItineraryItemTransformerFunction(1, mapT);
    }

    private UIItineraryItem c(boolean z) throws IOException {
        e0 e0VarP = e0.p(this.itineraryCacheApiClient.retrieveMyPlans(new ItineraryCacheParams.Builder().destinationCode(DestinationCode.DLR).invalidateCache(z).withServiceCallSource(ItineraryServiceCallSource.DASHBOARD).guestRoles(new GuestRole[]{GuestRole.PARTICIPANT_GUEST_ROLE, GuestRole.OWNER_GUEST_ROLE}).withParticipantValidation(true).withPlansRequestType(MyPlansPlansPredicate.Type.FULL_PLANS).itineraryTypes(n1.l(new ItineraryType[]{ItineraryType.DINING_ITINERARY_TYPE, ItineraryType.FASTPASS_ITINERARY_TYPE, ItineraryType.NON_BOOKABLE_ITINERARY_TYPE, ItineraryType.NON_DINE_RESERVABLE_EXPERIENCE, ItineraryType.FDS_TYPE, ItineraryType.GENIE_PLUS, ItineraryType.LINE_ENTITLEMENT_ITINERARY_TYPE, ItineraryType.FLEX_ENTITLEMENT, ItineraryType.VIRTUAL_QUEUE_POSITION})).build()).getItineraryItems());
        ArrayList arrayListI = n1.i();
        arrayListI.addAll(e0VarP.k(new b()).y(this.itineraryItemTransformerFunction).k(u.j()).t());
        ArrayList arrayListI2 = n1.i();
        if (d.a(arrayListI) && !arrayListI2.isEmpty()) {
            arrayListI.addAll(arrayListI2);
        }
        Collections.sort(arrayListI, new ItineraryComparator());
        if (d.a(arrayListI)) {
            return null;
        }
        UIItineraryItem uIItineraryItem = (g) arrayListI.get(0);
        if (uIItineraryItem instanceof UIItineraryItem) {
            return uIItineraryItem;
        }
        return null;
    }

    public g0 a(boolean z) {
        try {
            UIItineraryItem uIItineraryItemC = c(z);
            if (uIItineraryItemC == null || uIItineraryItemC.getFacilityId() == null) {
                return null;
            }
            return this.translateUIItineraryToNextPlan.a(uIItineraryItemC);
        } catch (Exception e) {
            this.crashHelper.recordHandledException(new Exception("DASHBOARD - Failed to translate next itinerary item to next plan", e));
            return null;
        }
    }
}
