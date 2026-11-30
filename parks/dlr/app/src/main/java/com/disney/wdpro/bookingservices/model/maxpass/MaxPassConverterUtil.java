package com.disney.wdpro.bookingservices.model.maxpass;

import com.disney.wdpro.bookingservices.model.TicketOrderItem;
import com.google.common.collect.n1;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class MaxPassConverterUtil {
    public static List<TicketOrderItem> convertMaxPassOrderItemToTicketOrderItem(List<MaxPassOrderItem> list) {
        ArrayList arrayListI = n1.i();
        if (list != null && list.size() > 0) {
            for (MaxPassOrderItem maxPassOrderItem : list) {
                arrayListI.add(new TicketOrderItem.Builder(maxPassOrderItem.getProductInstanceId(), "", maxPassOrderItem.getTitle(), maxPassOrderItem.getQuantity(), false, "", "").withProductSKU(maxPassOrderItem.getProductSKU()).withPerItemSubtotal(maxPassOrderItem.getPerItemSubtotal()).withCategoryId(maxPassOrderItem.getCategoryId()).build());
            }
        }
        return arrayListI;
    }

    public static List<TicketOrderItem> convertMaxPassOrderItemsToTicketOrderItemSummary(List<MaxPassOrderItem> list) {
        ArrayList arrayListI = n1.i();
        if (list != null && list.size() > 0) {
            MaxPassOrderItem maxPassOrderItem = list.get(0);
            int size = list.size();
            arrayListI.add(new TicketOrderItem.Builder(maxPassOrderItem.getProductInstanceId(), "", maxPassOrderItem.getTitle(), maxPassOrderItem.getQuantity() * size, false, "", "").withProductSKU(maxPassOrderItem.getProductSKU()).withPerItemSubtotal(maxPassOrderItem.getPerItemSubtotal()).withSubtotal(maxPassOrderItem.getPerItemSubtotal().multiply(new BigDecimal(size))).withCategoryId(maxPassOrderItem.getCategoryId()).build());
        }
        return arrayListI;
    }
}
