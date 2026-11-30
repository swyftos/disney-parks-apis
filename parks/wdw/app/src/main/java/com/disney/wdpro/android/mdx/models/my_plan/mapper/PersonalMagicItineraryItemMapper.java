package com.disney.wdpro.android.mdx.models.my_plan.mapper;

import com.disney.wdpro.android.mdx.models.my_plan.ItineraryItemsDTO;
import com.disney.wdpro.android.mdx.models.my_plan.MemoryMakerPassItem;
import java.util.Map;

/* JADX INFO: loaded from: classes33.dex */
public class PersonalMagicItineraryItemMapper extends BaseItineraryItemMapper implements BaseMapper<ItineraryItemsDTO.Item, MemoryMakerPassItem> {
    public PersonalMagicItineraryItemMapper(Map<String, ItineraryItemsDTO.Friend> map, Map<String, ItineraryItemsDTO.Profile> map2, Map<String, ItineraryItemsDTO.Asset> map3) {
        super(map, map2, map3);
    }

    private com.disney.wdpro.android.mdx.fragments.my_plans.a getMemoryMakerStatus(ItineraryItemsDTO.Item item) {
        String str = item.status;
        com.disney.wdpro.android.mdx.fragments.my_plans.a aVar = com.disney.wdpro.android.mdx.fragments.my_plans.a.CREATED;
        if (aVar.getStatusName().equalsIgnoreCase(str)) {
            return aVar;
        }
        com.disney.wdpro.android.mdx.fragments.my_plans.a aVar2 = com.disney.wdpro.android.mdx.fragments.my_plans.a.CANCELLED;
        if (aVar2.getStatusName().equalsIgnoreCase(str)) {
            return aVar2;
        }
        com.disney.wdpro.android.mdx.fragments.my_plans.a aVar3 = com.disney.wdpro.android.mdx.fragments.my_plans.a.CONSUMED;
        if (aVar3.getStatusName().equalsIgnoreCase(str)) {
            return aVar3;
        }
        com.disney.wdpro.android.mdx.fragments.my_plans.a aVar4 = com.disney.wdpro.android.mdx.fragments.my_plans.a.ACTIVE;
        if (aVar4.getStatusName().equalsIgnoreCase(str)) {
            return aVar4;
        }
        com.disney.wdpro.android.mdx.fragments.my_plans.a aVar5 = com.disney.wdpro.android.mdx.fragments.my_plans.a.RESERVED;
        return aVar5.getStatusName().equalsIgnoreCase(str) ? aVar5 : com.disney.wdpro.android.mdx.fragments.my_plans.a.NONE;
    }

    @Override // com.disney.wdpro.android.mdx.models.my_plan.mapper.BaseMapper
    public MemoryMakerPassItem map(ItineraryItemsDTO.Item item) {
        MemoryMakerPassItem memoryMakerPassItem = new MemoryMakerPassItem();
        mapCommon(memoryMakerPassItem, item);
        memoryMakerPassItem.setType(item.type);
        memoryMakerPassItem.setName(item.entitlementName);
        memoryMakerPassItem.setEntitlementName(item.entitlementName);
        memoryMakerPassItem.setConfirmationNumber(item.confirmationNumber);
        memoryMakerPassItem.setReassignable(item.isMemoryMakerReassignable);
        memoryMakerPassItem.setAssignedGuestName(item.memoryMakerAssignedGuestName);
        memoryMakerPassItem.setStatus(getMemoryMakerStatus(item));
        return memoryMakerPassItem;
    }
}
