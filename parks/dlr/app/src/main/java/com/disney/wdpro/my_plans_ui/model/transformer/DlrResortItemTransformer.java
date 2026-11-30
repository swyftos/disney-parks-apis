package com.disney.wdpro.my_plans_ui.model.transformer;

import com.disney.wdpro.my_plans_ui.model.UIDlrResortItem;
import com.disney.wdpro.service.model.resort_dlr.DlrResortItem;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class DlrResortItemTransformer extends ItineraryItemTransformer<DlrResortItem, UIDlrResortItem> {
    public DlrResortItemTransformer(Class<? extends UIDlrResortItem> cls) {
        super(cls);
    }

    @Override // com.disney.wdpro.my_plans_ui.model.transformer.ItineraryItemTransformer
    public UIDlrResortItem transform(DlrResortItem dlrResortItem, int i) {
        UIDlrResortItem uIDlrResortItem = null;
        if (dlrResortItem == null) {
            return null;
        }
        try {
            UIDlrResortItem uIDlrResortItemNewInstance = getClassTarget().newInstance();
            try {
                uIDlrResortItemNewInstance.setId(dlrResortItem.getId());
                uIDlrResortItemNewInstance.setFacilityId(dlrResortItem.getFacilityId());
                uIDlrResortItemNewInstance.setType(dlrResortItem.getType());
                uIDlrResortItemNewInstance.setFacilityId(dlrResortItem.getFacilityId());
                uIDlrResortItemNewInstance.setName(dlrResortItem.getName());
                uIDlrResortItemNewInstance.setStartDate(dlrResortItem.getStartDateTime());
                uIDlrResortItemNewInstance.setEndDate(dlrResortItem.getEndDateTime());
                uIDlrResortItemNewInstance.setResortArea(dlrResortItem.getResortArea());
                uIDlrResortItemNewInstance.setItineraryItem(dlrResortItem);
                uIDlrResortItemNewInstance.setCardType(i);
                return uIDlrResortItemNewInstance;
            } catch (IllegalAccessException unused) {
                uIDlrResortItem = uIDlrResortItemNewInstance;
                getClassTarget().getName();
                return uIDlrResortItem;
            } catch (InstantiationException unused2) {
                uIDlrResortItem = uIDlrResortItemNewInstance;
                getClassTarget().getName();
                return uIDlrResortItem;
            }
        } catch (IllegalAccessException unused3) {
        } catch (InstantiationException unused4) {
        }
    }
}
