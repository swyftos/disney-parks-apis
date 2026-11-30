package com.disney.wdpro.service.business.itinerary;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.service.ItineraryConfiguration;
import com.disney.wdpro.service.analytics.new_relic.ItineraryNewRelicManager;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.GuestLocatorGroupsType;
import com.disney.wdpro.service.business.GuestRole;
import com.disney.wdpro.service.business.ItineraryItemFactory;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.dto.FriendDTO;
import com.disney.wdpro.service.dto.ItineraryDTO;
import com.disney.wdpro.service.dto.ProfileDTO;
import com.disney.wdpro.service.model.commons.ItineraryResponse;
import com.disney.wdpro.service.model.deserializer.DateDeserializer;
import com.disney.wdpro.service.model.dining.BookingEnvironment;
import com.disney.wdpro.service.model.itinerary.ItineraryFacilityItem;
import com.disney.wdpro.service.model.itinerary.ItineraryFriend;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.model.itinerary.ItineraryProfile;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.service.utils.Constants;
import com.google.common.base.k;
import com.google.common.base.s;
import com.google.common.base.t;
import com.google.common.base.u;
import com.google.common.collect.e0;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class ItineraryApiClientImpl implements ItineraryApiClient {
    private y client;
    private o crashHelper;
    private BookingEnvironment environment;
    private ItineraryConfiguration itineraryConfig;
    private x time;

    /* JADX INFO: renamed from: com.disney.wdpro.service.business.itinerary.ItineraryApiClientImpl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$service$business$ItineraryType;

        static {
            int[] iArr = new int[ItineraryType.values().length];
            $SwitchMap$com$disney$wdpro$service$business$ItineraryType = iArr;
            try {
                iArr[ItineraryType.FDS_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.LINE_ENTITLEMENT_ITINERARY_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.FLEX_ENTITLEMENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.PREMIUM_ENTITLEMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.RESORT_HOTEL_BENEFIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @Inject
    public ItineraryApiClientImpl(y yVar, BookingEnvironment bookingEnvironment, x xVar, ItineraryConfiguration itineraryConfiguration, o oVar) {
        this.client = yVar;
        this.environment = bookingEnvironment;
        this.time = xVar;
        this.itineraryConfig = itineraryConfiguration;
        this.crashHelper = oVar;
    }

    public static /* synthetic */ ItineraryItem a(ItineraryDTO itineraryDTO, DestinationCode destinationCode, x xVar, ItineraryDTO.ItemDTO itemDTO) {
        ItineraryType itineraryTypeFindType = ItineraryType.findType(itemDTO.getType());
        if (itineraryTypeFindType != null) {
            return ItineraryItemFactory.create(itineraryTypeFindType, itemDTO, itineraryDTO.getAssets(), itineraryDTO.getProfiles(), itineraryDTO.getFriends(), destinationCode, xVar);
        }
        return null;
    }

    public static /* synthetic */ boolean b(ItineraryItem itineraryItem) {
        if (itineraryItem instanceof ItineraryFacilityItem) {
            return ((ItineraryFacilityItem) itineraryItem).getFacilityId() != null;
        }
        return ((itineraryItem instanceof ResortItem) && ((ResortItem) itineraryItem).getFacilityId() == null) ? false : true;
    }

    private static t<ItineraryItem> getFilterNullFacilitiesPredicate() {
        return new t() { // from class: com.disney.wdpro.service.business.itinerary.b
            public final boolean apply(Object obj) {
                return ItineraryApiClientImpl.b((ItineraryItem) obj);
            }
        };
    }

    private static k<ItineraryDTO.ItemDTO, ItineraryItem> getTransformItineraryDTOsFunction(final ItineraryDTO itineraryDTO, final DestinationCode destinationCode, final x xVar) {
        return new k() { // from class: com.disney.wdpro.service.business.itinerary.a
            public final Object apply(Object obj) {
                return ItineraryApiClientImpl.a(itineraryDTO, destinationCode, xVar, (ItineraryDTO.ItemDTO) obj);
            }
        };
    }

    void addPlanTypesToRequestBuilder(l.d<ItineraryDTO> dVar, ItineraryApiRequest itineraryApiRequest) {
        for (ItineraryType itineraryType : itineraryApiRequest.getItineraryTypes() != null ? new ArrayList(itineraryApiRequest.getItineraryTypes()) : new ArrayList(Arrays.asList(ItineraryType.values()))) {
            int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$service$business$ItineraryType[itineraryType.ordinal()];
            if (i != 1 && i != 2 && i != 3 && i != 4 && i != 5) {
                dVar.u(Constants.ITEM_TYPES, itineraryType.getItemType());
            }
        }
    }

    @Override // com.disney.wdpro.service.business.itinerary.ItineraryApiClient
    public boolean cancelActivityReservation(String str) throws IOException {
        s.e(!com.google.common.base.y.b(str), "confirmation number must not be null or empty");
        this.client.b(this.environment.getItineraryServiceBaseUrl(), Void.class).b().f(this.itineraryConfig.getCancelActivityReservationPath()).g(str).m().i();
        return true;
    }

    @Override // com.disney.wdpro.service.business.itinerary.ItineraryApiClient
    public void invalidateItineraryServicesCache() {
    }

    /* JADX INFO: renamed from: noCache, reason: merged with bridge method [inline-methods] */
    public ItineraryApiClient m59noCache() {
        return null;
    }

    /* JADX INFO: renamed from: preload, reason: merged with bridge method [inline-methods] */
    public ItineraryApiClient m60preload() {
        return null;
    }

    @Override // com.disney.wdpro.service.business.itinerary.ItineraryApiClient
    public e0<ItineraryItem> retrieveItineraryItems(ItineraryApiRequest itineraryApiRequest) throws IOException {
        return e0.p(retrieveMyPlans(itineraryApiRequest).getItineraryItems());
    }

    @Override // com.disney.wdpro.service.business.itinerary.ItineraryApiClient
    public ItineraryResponse retrieveMyPlans(ItineraryApiRequest itineraryApiRequest) throws IOException {
        s.e(!com.google.common.base.y.b(itineraryApiRequest.getSwid()), "User SWID must not be null or empty");
        s.e(!com.google.common.base.y.b(this.itineraryConfig.getItineraryPath()), "Itinerary path must not be null or empty");
        s.t(itineraryApiRequest.getDestinationCode(), "Destination Code must not be null");
        s.t(itineraryApiRequest.getItineraryServiceCallSource(), "ItineraryServicesCallSource must not be null");
        l.d<ItineraryDTO> dVarB = this.client.c(this.environment.getItineraryServiceBaseUrl(), ItineraryDTO.class).b();
        if (this.itineraryConfig.getItineraryHeaders() != null) {
            for (Map.Entry<String, List<String>> entry : this.itineraryConfig.getItineraryHeaders().entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                StringBuilder sb = new StringBuilder();
                if (value == null) {
                    break;
                }
                for (int i = 0; i < value.size(); i++) {
                    sb.append(i > 0 ? SpecialEventCommerceConstants.PRODUCT_STRING_JOINER_SEMI_COLON + value.get(i) : value.get(i));
                }
                dVarB.t(key, sb.toString());
            }
        }
        dVarB.f(this.itineraryConfig.getItineraryPath());
        dVarB.g(itineraryApiRequest.getSwid());
        Date startDate = itineraryApiRequest.getStartDate();
        Date endDate = itineraryApiRequest.getEndDate();
        if (startDate == null) {
            startDate = this.time.w();
            endDate = this.time.a(startDate, 1, 1);
        }
        SimpleDateFormat simpleDateFormatY = this.time.y();
        String str = simpleDateFormatY.format(startDate);
        String str2 = simpleDateFormatY.format(endDate);
        dVarB.u("start-date", str);
        dVarB.u("end-date", str2);
        dVarB.u(Constants.GUEST_LOCATORS, itineraryApiRequest.getSwid() + Constants.GUEST_LOCATOR_TYPE + "swid");
        if (itineraryApiRequest.getGuestRoles() != null) {
            Iterator<GuestRole> it = itineraryApiRequest.getGuestRoles().iterator();
            while (it.hasNext()) {
                dVarB.u("guest-role", it.next().getGuestRole());
            }
        }
        if (itineraryApiRequest.getGuestLocatorGroups() != null) {
            Iterator<GuestLocatorGroupsType> it2 = itineraryApiRequest.getGuestLocatorGroups().iterator();
            while (it2.hasNext()) {
                dVarB.u(Constants.GUEST_LOCATOR_GROUPS, it2.next().getItemType());
            }
            if (this.itineraryConfig.isTripExploreEnabled() && itineraryApiRequest.getGuestLocatorGroups().contains(GuestLocatorGroupsType.MY_FAMILY)) {
                Set<GuestLocatorGroupsType> guestLocatorGroups = itineraryApiRequest.getGuestLocatorGroups();
                GuestLocatorGroupsType guestLocatorGroupsType = GuestLocatorGroupsType.TRIPS_PARTY;
                if (!guestLocatorGroups.contains(guestLocatorGroupsType)) {
                    dVarB.u(Constants.GUEST_LOCATOR_GROUPS, guestLocatorGroupsType.getItemType());
                }
            }
        }
        addPlanTypesToRequestBuilder(dVarB, itineraryApiRequest);
        dVarB.u("destination", itineraryApiRequest.getDestinationCode().getDestinationCode());
        h.a aVar = new h.a();
        aVar.a().registerTypeAdapter(Date.class, new DateDeserializer());
        dVarB.y(aVar);
        double dNanoTime = System.nanoTime();
        f0 f0VarI = dVarB.i();
        double dNanoTime2 = (System.nanoTime() - dNanoTime) / 1.0E9d;
        ItineraryNewRelicManager.recordStatusCode(this.crashHelper, this.environment.getAuthzClientId(), f0VarI.d());
        DestinationCode destinationCode = itineraryApiRequest.getDestinationCode();
        ItineraryDTO itineraryDTO = (ItineraryDTO) f0VarI.c();
        List<ItineraryDTO.ItemDTO> items = itineraryDTO.getItems();
        e0 e0VarK = e0.p(items).y(getTransformItineraryDTOsFunction(itineraryDTO, destinationCode, this.time)).k(u.j()).k(getFilterNullFacilitiesPredicate());
        ItineraryNewRelicManager.recordRetrieveItineraryItems(this.crashHelper, this.environment.getAuthzClientId(), dNanoTime2, items, e0VarK, itineraryApiRequest.getItineraryServiceCallSource());
        if (itineraryApiRequest.getPredicates() != null) {
            Iterator<t<ItineraryItem>> it3 = itineraryApiRequest.getPredicates().iterator();
            while (it3.hasNext()) {
                e0VarK = e0VarK.k(it3.next());
            }
        }
        HashMap map = new HashMap();
        if (itineraryDTO.getProfiles() != null) {
            for (ProfileDTO profileDTO : itineraryDTO.getProfiles().values()) {
                if (profileDTO != null && !com.google.common.base.y.b(profileDTO.getId())) {
                    map.put(profileDTO.getId(), ItineraryProfile.fromProfileDTO(profileDTO));
                }
            }
        }
        HashMap map2 = new HashMap();
        if (itineraryDTO.getFriends() != null) {
            for (FriendDTO friendDTO : itineraryDTO.getFriends().values()) {
                if (friendDTO != null && !com.google.common.base.y.b(friendDTO.getProfileId())) {
                    map2.put(friendDTO.getProfileId(), ItineraryFriend.fromFriendDTO(friendDTO));
                }
            }
        }
        return new ItineraryResponse.Builder(itineraryDTO.isOnboardingPartyToday(), e0VarK.t()).statusCode(f0VarI.d()).withLoggedInGuestId(itineraryDTO.getLoggedInGuestId()).withDestinationId(itineraryDTO.getDestinationId()).withProfiles(map).withFriends(map2).build();
    }
}
