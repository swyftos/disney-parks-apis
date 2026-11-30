package com.disney.wdpro.opp.dine.data.services.order.mappers;

import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.venuenext.vnfmdata.data.ModifierGroup;
import com.venuenext.vnfmdata.data.ProductGroup;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
class VnProductMapper {
    VnProductMapper() {
    }

    static HashMap<ModifierGroup, ProductGroup.List> getModifierGroupListHashMap(List<MenuProduct> list, ModifierGroup.List list2) {
        HashMap<ModifierGroup, ProductGroup.List> map = new HashMap<>();
        if (list != null) {
            for (MenuProduct menuProduct : list) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    ModifierGroup modifierGroup = (ModifierGroup) it.next();
                    ProductGroup productGroup = modifierGroup.getModifierCategory().getProductGroups().getProductGroup(menuProduct.getId());
                    if (productGroup != null) {
                        ProductGroup.List list3 = map.get(modifierGroup);
                        if (list3 == null) {
                            list3 = new ProductGroup.List();
                            map.put(modifierGroup, list3);
                        }
                        list3.add(productGroup);
                        break;
                    }
                }
            }
        }
        return map;
    }
}
