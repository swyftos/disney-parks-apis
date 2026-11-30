package com.disney.wdpro.opp.dine.ui.util;

import android.content.res.Resources;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.model.DinePlanCouponItem;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public final class DinePlanCouponStringUtils {
    private DinePlanCouponStringUtils() {
    }

    public static String getItemString(Resources resources, DinePlanCouponItem dinePlanCouponItem) {
        return getItemString(resources, dinePlanCouponItem.getItemType(), dinePlanCouponItem.getCount());
    }

    public static int mapCouponCodeToCouponType(String str) {
        str.getClass();
        if (str.equals("RM")) {
            return 3;
        }
        return !str.equals("SN") ? 1 : 2;
    }

    public static String getItemString(Resources resources, int i, int i2) {
        int i3;
        if (i == 1) {
            i3 = R.plurals.opp_dine_cart_item_footer_type_meal;
        } else if (i != 2) {
            i3 = i != 3 ? R.plurals.opp_dine_cart_item_footer_type_meal : R.plurals.opp_dine_cart_item_footer_type_mug;
        } else {
            i3 = R.plurals.opp_dine_cart_item_footer_type_snack;
        }
        return resources.getQuantityString(i3, i2, Integer.valueOf(i2));
    }
}
