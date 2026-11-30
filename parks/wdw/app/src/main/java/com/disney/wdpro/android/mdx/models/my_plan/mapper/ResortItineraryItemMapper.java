package com.disney.wdpro.android.mdx.models.my_plan.mapper;

import com.disney.wdpro.android.mdx.models.my_plan.ItineraryItem;
import com.disney.wdpro.android.mdx.models.my_plan.ItineraryItemsDTO;
import com.disney.wdpro.android.mdx.models.my_plan.ResortReservationItem;
import com.disney.wdpro.reservations_linking_ui.model.mapper.e;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes33.dex */
public class ResortItineraryItemMapper extends BaseItineraryItemMapper {
    private e partyMixMapper;

    public ResortItineraryItemMapper(Map<String, ItineraryItemsDTO.Friend> map, Map<String, ItineraryItemsDTO.Profile> map2, Map<String, ItineraryItemsDTO.Asset> map3) {
        super(map, map2, map3);
        this.partyMixMapper = new e();
    }

    private void mapCommon(ResortReservationItem resortReservationItem, ItineraryItemsDTO.Item item) {
        super.mapCommon((ItineraryItem) resortReservationItem, item);
        resortReservationItem.setConfirmationNumber(item.confirmationNumber);
        resortReservationItem.setReservationNumber(item.reservationNumber);
    }

    public List<ResortReservationItem> map(ItineraryItemsDTO.Item item) {
        String str;
        ArrayList arrayListI = q1.i();
        List<ItineraryItemsDTO.Accommodation> list = item.accommodations;
        if (list == null) {
            ResortReservationItem resortReservationItem = new ResortReservationItem();
            mapCommon(resortReservationItem, item);
            arrayListI.add(resortReservationItem);
            return arrayListI;
        }
        for (ItineraryItemsDTO.Accommodation accommodation : list) {
            ResortReservationItem resortReservationItem2 = new ResortReservationItem();
            mapCommon(resortReservationItem2, item);
            resortReservationItem2.setFacilityId(accommodation.facility);
            ItineraryItemsDTO.Room room = accommodation.room;
            if (room == null || (str = room.description) == null) {
                resortReservationItem2.setRoomDescription("");
            } else {
                resortReservationItem2.setRoomDescription(str);
            }
            resortReservationItem2.setGuests(mapGuests(accommodation.guests));
            resortReservationItem2.setName(findNameFromAssets(accommodation.facility));
            resortReservationItem2.setPartyMix(this.partyMixMapper.a(accommodation.partyMix));
            ItineraryItemsDTO.Asset assetFindAsset = findAsset(accommodation.facility);
            resortReservationItem2.setResortArea(assetFindAsset.resortAreaName);
            resortReservationItem2.setResortCheckinTime(assetFindAsset.standardCheckInTime);
            arrayListI.add(resortReservationItem2);
        }
        return arrayListI;
    }
}
