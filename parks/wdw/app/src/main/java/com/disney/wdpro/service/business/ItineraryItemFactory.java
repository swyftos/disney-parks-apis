package com.disney.wdpro.service.business;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.secommerce.util.RecyclerViewConstants;
import com.disney.wdpro.service.dto.FriendDTO;
import com.disney.wdpro.service.dto.ItineraryDTO;
import com.disney.wdpro.service.dto.ProfileDTO;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.fastpass.FastPassItem;
import com.disney.wdpro.service.model.genie_plus.GeniePlusItem;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.model.line_entitlement.FDSItem;
import com.disney.wdpro.service.model.line_entitlement.FlexEntitlementItem;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementItem;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementKind;
import com.disney.wdpro.service.model.line_entitlement.PremiumEntitlementItem;
import com.disney.wdpro.service.model.line_entitlement.ResortHotelBenefitItem;
import com.disney.wdpro.service.model.non_bookable.NonBookableItem;
import com.disney.wdpro.service.model.non_bookable.PersonalScheduleItem;
import com.disney.wdpro.service.model.non_dine_reservable_experience.NDREItem;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.service.model.resort_dlr.DlrResortItem;
import com.disney.wdpro.service.model.virtual_queue.VirtualQueueItem;
import java.util.Map;

/* JADX INFO: loaded from: classes27.dex */
public class ItineraryItemFactory {

    /* JADX INFO: renamed from: com.disney.wdpro.service.business.ItineraryItemFactory$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$service$business$ItineraryType;

        static {
            int[] iArr = new int[ItineraryType.values().length];
            $SwitchMap$com$disney$wdpro$service$business$ItineraryType = iArr;
            try {
                iArr[ItineraryType.RESORT_ITINERARY_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.DINING_ITINERARY_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.FASTPASS_ITINERARY_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.NON_BOOKABLE_ITINERARY_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.PERSONAL_SCHEDULE_ITINERARY_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.NON_DINE_RESERVABLE_EXPERIENCE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.GENIE_PLUS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.VIRTUAL_QUEUE_POSITION.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private ItineraryItemFactory() {
    }

    public static ItineraryItem create(ItineraryType itineraryType, ItineraryDTO.ItemDTO itemDTO, Map<String, ItineraryDTO.AssetDTO> map, Map<String, ProfileDTO> map2, Map<String, FriendDTO> map3, DestinationCode destinationCode, x xVar) {
        switch (AnonymousClass1.$SwitchMap$com$disney$wdpro$service$business$ItineraryType[itineraryType.ordinal()]) {
            case 1:
                return DestinationCode.DLR.equals(destinationCode) ? new DlrResortItem.Builder(itemDTO, map, map2, map3).build() : new ResortItem.Builder(itemDTO, map, map2, map3).build();
            case 2:
                return new DiningItem.Builder(itemDTO, map, map2, map3).build();
            case 3:
                return getItineraryItemByKind(itemDTO, map, map2, map3);
            case RecyclerViewConstants.TEXT_AND_DESCRIPTION_ITEM /* 4 */:
                return new NonBookableItem.Builder(itemDTO, map, map2, map3).build();
            case 5:
                return new PersonalScheduleItem.Builder(itemDTO, map, map2, map3).build();
            case RecyclerViewConstants.IMPORTANT_DETAILS_ITEM /* 6 */:
                return new NDREItem.Builder(itemDTO, map, map2, map3).build();
            case RecyclerViewConstants.CALENDAR_ITEM /* 7 */:
                return new GeniePlusItem.Builder(itemDTO, map, map2, map3, xVar).build();
            case 8:
                return new VirtualQueueItem.Builder(itemDTO, map, map2, map3).build();
            default:
                throw new UnsupportedOperationException("Type not supported");
        }
    }

    private static ItineraryItem getItineraryItemByKind(ItineraryDTO.ItemDTO itemDTO, Map<String, ItineraryDTO.AssetDTO> map, Map<String, ProfileDTO> map2, Map<String, FriendDTO> map3) {
        if (itemDTO.getKind().d()) {
            String str = (String) itemDTO.getKind().c();
            if (LineEntitlementKind.STANDARD.getKindName().equals(str)) {
                return new LineEntitlementItem.Builder(itemDTO, map, map2, map3).build();
            }
            if (LineEntitlementKind.FLEX.getKindName().equals(str)) {
                return new FlexEntitlementItem.Builder(itemDTO, map, map2, map3).build();
            }
            if (LineEntitlementKind.FDS.getKindName().equals(str)) {
                return new FDSItem.Builder(itemDTO, map, map2, map3).build();
            }
            if (LineEntitlementKind.ULT.getKindName().equals(str)) {
                return new PremiumEntitlementItem.Builder(itemDTO, map, map2, map3).build();
            }
            if (LineEntitlementKind.RHB.getKindName().equals(str)) {
                return new ResortHotelBenefitItem.Builder(itemDTO, map, map2, map3).build();
            }
        }
        return new FastPassItem.Builder(itemDTO, map, map2, map3).build();
    }
}
