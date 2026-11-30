package com.disney.wdpro.bookingservices.utils;

import com.disney.wdpro.bookingservices.model.fastpass.order.FastPassCheckoutBody;
import com.disney.wdpro.bookingservices.model.fastpass.order.FastPassOrderItem;
import com.google.common.base.k;
import com.google.common.collect.q1;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes34.dex */
public final class FastPassUtils {
    public static final String PRODUCT_STATE_ANALYTICS_STRING = "product_state";
    public static final String PRODUCT_STATE_NAME = "product_state_name";
    private static final int TWO_DECIMAL_POINTS = 2;

    public static /* synthetic */ FastPassCheckoutBody.JSONFastPassProduct a(SimpleDateFormat simpleDateFormat, String str, FastPassOrderItem fastPassOrderItem) {
        String str2 = simpleDateFormat.format(fastPassOrderItem.validityStartDate);
        return new FastPassCheckoutBody.JSONFastPassProduct(fastPassOrderItem.sku, str, fastPassOrderItem.quantity, str2, str2, "FastPass", new FastPassCheckoutBody.JSONUnitPrice(fastPassOrderItem.unitPrice));
    }

    public static String getTwoDecimalPointPriceString(BigDecimal bigDecimal) {
        return new BigDecimal(BigInteger.ZERO).setScale(2, 6).add(bigDecimal).toString();
    }

    public static List<FastPassCheckoutBody.JSONFastPassProduct> transform(List<FastPassOrderItem> list, final SimpleDateFormat simpleDateFormat, final String str) {
        k kVar = new k() { // from class: com.disney.wdpro.bookingservices.utils.a
            @Override // com.google.common.base.k
            public final Object apply(Object obj) {
                return FastPassUtils.a(simpleDateFormat, str, (FastPassOrderItem) obj);
            }
        };
        ArrayList arrayListI = q1.i();
        Iterator<FastPassOrderItem> it = list.iterator();
        while (it.hasNext()) {
            arrayListI.add((FastPassCheckoutBody.JSONFastPassProduct) kVar.apply(it.next()));
        }
        return arrayListI;
    }
}
