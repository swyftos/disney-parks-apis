package com.disney.wdpro.android.mdx.models.my_plan.mapper;

import android.text.TextUtils;
import com.disney.wdpro.android.mdx.models.my_plan.DiningReservationItem;
import com.disney.wdpro.android.mdx.models.my_plan.ItineraryItemsDTO;
import com.disney.wdpro.reservations_linking_ui.model.k;
import java.util.Map;

/* JADX INFO: loaded from: classes33.dex */
public class DiningItineraryItemMapper extends BaseItineraryItemMapper {
    private PartyMixMapper partyMixMapper;

    private class PartyMixMapper {
        private static final String ADULT = "adults";
        private static final String CHILD = "children";
        private static final String INFANT = "infants";

        private PartyMixMapper() {
        }

        public k map(Map<String, Integer> map) {
            k kVar = new k();
            if (map != null) {
                if (map.containsKey(ADULT)) {
                    kVar.b(map.get(ADULT).intValue());
                }
                if (map.containsKey(CHILD)) {
                    kVar.c(map.get(CHILD).intValue());
                }
                if (map.containsKey(INFANT)) {
                    kVar.d(map.get(INFANT).intValue());
                }
                kVar.e(0);
                kVar.f(0);
            }
            return kVar;
        }
    }

    public DiningItineraryItemMapper(Map<String, ItineraryItemsDTO.Friend> map, Map<String, ItineraryItemsDTO.Profile> map2, Map<String, ItineraryItemsDTO.Asset> map3) {
        super(map, map2, map3);
        this.partyMixMapper = new PartyMixMapper();
    }

    public DiningReservationItem map(ItineraryItemsDTO.Item item) {
        DiningReservationItem diningReservationItem = new DiningReservationItem();
        mapCommon(diningReservationItem, item);
        diningReservationItem.setConfirmationNumber(item.confirmationNumber);
        diningReservationItem.setPartyMix(this.partyMixMapper.map(item.partyMix));
        diningReservationItem.setMealPeriod(item.mealPeriod);
        ItineraryItemsDTO.Asset assetFindAsset = findAsset(item.asset);
        if (assetFindAsset != null) {
            diningReservationItem.setResortArea(findNameFromAssets(assetFindAsset.resortArea));
            String str = assetFindAsset.facilityId;
            diningReservationItem.setFacilityId(str);
            String strFindLocationFromAssets = findLocationFromAssets(str);
            if (TextUtils.isEmpty(strFindLocationFromAssets)) {
                diningReservationItem.setLocation(findLocationFromAssets(item.asset));
            } else {
                diningReservationItem.setLocation(strFindLocationFromAssets);
            }
            String strFindLandFromAssets = findLandFromAssets(str);
            if (!TextUtils.isEmpty(strFindLandFromAssets)) {
                diningReservationItem.setLand(strFindLandFromAssets);
                return diningReservationItem;
            }
            diningReservationItem.setLand(findLandFromAssets(item.asset));
        }
        return diningReservationItem;
    }
}
