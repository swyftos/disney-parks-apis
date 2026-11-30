package com.disney.wdpro.service.utils;

import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.dto.ItineraryDTO;
import com.disney.wdpro.service.model.itinerary.Asset;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.itinerary.ItineraryFacilityItem;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.model.non_bookable.NonBookableItem;
import com.disney.wdpro.service.model.non_bookable.PersonalScheduleItem;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.service.utils.ItineraryItemUtils;
import com.google.common.base.k;
import com.google.common.base.t;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class ItineraryItemUtils {
    public static final String DATE_PATTERN_GENIE_VALIDITY = "yyyy-MM-dd'T'hh:mm:ss";

    public static /* synthetic */ String a(Map map, String str) {
        return (String) ((ItineraryDTO.AssetDTO) map.get(str)).getLocation().c();
    }

    public static /* synthetic */ boolean b(Guest guest) {
        return guest.isParticipant() && guest.getRedemptionsRemaining() > 0;
    }

    public static /* synthetic */ boolean c(ItineraryDTO.ItemAssetDTO itemAssetDTO) {
        return (itemAssetDTO.getContent() == null || itemAssetDTO.getContent().isEmpty()) ? false : true;
    }

    public static /* synthetic */ boolean g(Map map, String str) {
        return (map.get(str) == null || !((ItineraryDTO.AssetDTO) map.get(str)).getLocation().d() || ((String) ((ItineraryDTO.AssetDTO) map.get(str)).getLocation().c()).isEmpty()) ? false : true;
    }

    public static k<ItineraryDTO.ItemAssetDTO, Asset> getAssetTransformation() {
        return new k() { // from class: f70.b
            public final Object apply(Object obj) {
                ItineraryDTO.ItemAssetDTO itemAssetDTO = (ItineraryDTO.ItemAssetDTO) obj;
                return new Asset.Builder().content(itemAssetDTO.getContent() != null ? itemAssetDTO.getContent() : null).location(itemAssetDTO.getLocation().d() ? (String) itemAssetDTO.getLocation().c() : null).land(itemAssetDTO.getLand().d() ? (String) itemAssetDTO.getLand().c() : null).excluded(itemAssetDTO.isExcluded()).original(itemAssetDTO.isOriginal()).build();
            }
        };
    }

    public static k<ItineraryDTO.ItemAssetDTO, String> getFacilitiesTransformation() {
        return new k() { // from class: f70.d
            public final Object apply(Object obj) {
                return ((ItineraryDTO.ItemAssetDTO) obj).getContent();
            }
        };
    }

    public static String getFacilityId(ItineraryItem itineraryItem) {
        if (ItineraryType.DINING_ITINERARY_TYPE.getItemType().equals(itineraryItem.getType()) || ItineraryType.FASTPASS_ITINERARY_TYPE.getItemType().equals(itineraryItem.getType()) || ItineraryType.FDS_TYPE.getItemType().equals(itineraryItem.getType()) || ItineraryType.LINE_ENTITLEMENT_ITINERARY_TYPE.getItemType().equals(itineraryItem.getType()) || ItineraryType.NON_DINE_RESERVABLE_EXPERIENCE.getItemType().equals(itineraryItem.getType()) || ItineraryType.NON_BOOKABLE_ITINERARY_TYPE.getItemType().equals(itineraryItem.getType())) {
            ItineraryFacilityItem itineraryFacilityItem = (ItineraryFacilityItem) itineraryItem;
            return itineraryFacilityItem.getFacilityId() != null ? itineraryFacilityItem.getFacilityId() : "";
        }
        if (ItineraryType.RESORT_ITINERARY_TYPE.getItemType().equals(itineraryItem.getType())) {
            ResortItem resortItem = (ResortItem) itineraryItem;
            if (resortItem.getFacilityId() != null) {
                return resortItem.getFacilityId();
            }
        }
        return "";
    }

    public static k<String, String> getLocationsTransformation(final Map<String, ItineraryDTO.AssetDTO> map) {
        return new k() { // from class: f70.a
            public final Object apply(Object obj) {
                return ItineraryItemUtils.a(map, (String) obj);
            }
        };
    }

    public static String getParkName(ItineraryItem itineraryItem) {
        if (ItineraryType.DINING_ITINERARY_TYPE.getItemType().equals(itineraryItem.getType()) || ItineraryType.FASTPASS_ITINERARY_TYPE.getItemType().equals(itineraryItem.getType()) || ItineraryType.FDS_TYPE.getItemType().equals(itineraryItem.getType()) || ItineraryType.LINE_ENTITLEMENT_ITINERARY_TYPE.getItemType().equals(itineraryItem.getType()) || ItineraryType.NON_DINE_RESERVABLE_EXPERIENCE.getItemType().equals(itineraryItem.getType()) || ItineraryType.NON_BOOKABLE_ITINERARY_TYPE.getItemType().equals(itineraryItem.getType())) {
            ItineraryFacilityItem itineraryFacilityItem = (ItineraryFacilityItem) itineraryItem;
            return itineraryFacilityItem.getLocation() != null ? itineraryFacilityItem.getLocation() : "";
        }
        if (ItineraryType.PERSONAL_SCHEDULE_ITINERARY_TYPE.getItemType().equals(itineraryItem.getType())) {
            PersonalScheduleItem personalScheduleItem = (PersonalScheduleItem) itineraryItem;
            return personalScheduleItem.getFacilityName() != null ? personalScheduleItem.getFacilityName() : "";
        }
        if (ItineraryType.RESORT_ITINERARY_TYPE.getItemType().equals(itineraryItem.getType())) {
            ResortItem resortItem = (ResortItem) itineraryItem;
            if (resortItem.getResortArea() != null) {
                return resortItem.getResortArea();
            }
        }
        return "";
    }

    public static String getPlanName(ItineraryItem itineraryItem) {
        if (ItineraryType.DINING_ITINERARY_TYPE.getItemType().equals(itineraryItem.getType()) || ItineraryType.FASTPASS_ITINERARY_TYPE.getItemType().equals(itineraryItem.getType()) || ItineraryType.FDS_TYPE.getItemType().equals(itineraryItem.getType()) || ItineraryType.LINE_ENTITLEMENT_ITINERARY_TYPE.getItemType().equals(itineraryItem.getType()) || ItineraryType.NON_DINE_RESERVABLE_EXPERIENCE.getItemType().equals(itineraryItem.getType())) {
            ItineraryFacilityItem itineraryFacilityItem = (ItineraryFacilityItem) itineraryItem;
            return itineraryFacilityItem.getFacilityName() != null ? itineraryFacilityItem.getFacilityName() : "";
        }
        if (ItineraryType.NON_BOOKABLE_ITINERARY_TYPE.getItemType().equals(itineraryItem.getType())) {
            NonBookableItem nonBookableItem = (NonBookableItem) itineraryItem;
            return nonBookableItem.getEntitlementName() != null ? nonBookableItem.getEntitlementName() : "";
        }
        if (ItineraryType.PERSONAL_SCHEDULE_ITINERARY_TYPE.getItemType().equals(itineraryItem.getType())) {
            PersonalScheduleItem personalScheduleItem = (PersonalScheduleItem) itineraryItem;
            return personalScheduleItem.getEntitlementName() != null ? personalScheduleItem.getEntitlementName() : "";
        }
        if (ItineraryType.RESORT_ITINERARY_TYPE.getItemType().equals(itineraryItem.getType())) {
            ResortItem resortItem = (ResortItem) itineraryItem;
            if (resortItem.getName() != null) {
                return resortItem.getName();
            }
        }
        return "";
    }

    public static t<Guest> guestsWithRedemptionsRemainingPredicate() {
        return new t() { // from class: f70.e
            public final boolean apply(Object obj) {
                return ItineraryItemUtils.b((Guest) obj);
            }
        };
    }

    public static t<ItineraryDTO.ItemAssetDTO> notNullOrEmptyFacilitiesPredicate() {
        return new t() { // from class: f70.f
            public final boolean apply(Object obj) {
                return ItineraryItemUtils.c((ItineraryDTO.ItemAssetDTO) obj);
            }
        };
    }

    public static t<String> notNullOrEmptyLocationsPredicate(final Map<String, ItineraryDTO.AssetDTO> map) {
        return new t() { // from class: f70.g
            public final boolean apply(Object obj) {
                return ItineraryItemUtils.g(map, (String) obj);
            }
        };
    }

    public static t<String> sameLocationPredicate(final String str) {
        return new t() { // from class: f70.c
            public final boolean apply(Object obj) {
                return ((String) obj).equals(str);
            }
        };
    }
}
