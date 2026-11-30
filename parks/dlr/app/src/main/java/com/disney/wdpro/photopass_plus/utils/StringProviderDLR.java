package com.disney.wdpro.photopass_plus.utils;

import com.disney.wdpro.photopass_plus.R;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class StringProviderDLR {
    private static Map<Integer, Integer> stringsMap = createMap();

    private StringProviderDLR() {
        throw new UnsupportedOperationException("Not instantiable class.");
    }

    private static Map<Integer, Integer> createMap() {
        HashMap map = new HashMap();
        map.put(Integer.valueOf(R.string.order_summary_purchase_spinner_text_purchasing), Integer.valueOf(R.string.order_summary_purchase_spinner_text_purchasing_dlr));
        map.put(Integer.valueOf(R.string.order_confirmation_generic), Integer.valueOf(R.string.order_confirmation_generic_dlr));
        map.put(Integer.valueOf(R.string.order_confirmation_one_day), Integer.valueOf(R.string.order_confirmation_one_day_dlr));
        map.put(Integer.valueOf(R.string.photo_pass_plus_error_not_adult_message), Integer.valueOf(R.string.photo_pass_plus_error_not_adult_message_dlr));
        map.put(Integer.valueOf(R.string.photo_pass_plus_data_not_loaded_message), Integer.valueOf(R.string.photo_pass_plus_data_not_loaded_message_dlr));
        return map;
    }

    public static int getCustomResId(int i) {
        return stringsMap.containsKey(Integer.valueOf(i)) ? stringsMap.get(Integer.valueOf(i)).intValue() : i;
    }
}
