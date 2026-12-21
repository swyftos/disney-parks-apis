package com.adobe.marketing.mobile.target;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.DataReaderException;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class TargetOrder {
    private static final String CLASS_NAME = "TargetOrder";
    private final String id;
    private final List<String> purchasedProductIds;
    private final double total;

    public TargetOrder(String str, double d, List<String> list) {
        this.id = str;
        this.total = d;
        this.purchasedProductIds = list;
    }

    public String getId() {
        return this.id;
    }

    public double getTotal() {
        return this.total;
    }

    public List<String> getPurchasedProductIds() {
        return this.purchasedProductIds;
    }

    Map<String, Object> toEventData() {
        HashMap map = new HashMap();
        map.put("id", this.id);
        map.put("total", Double.valueOf(this.total));
        map.put("purchasedProductIds", this.purchasedProductIds);
        return map;
    }

    static TargetOrder fromEventData(Map<String, Object> map) {
        if (TargetUtils.isNullOrEmpty(map)) {
            Log.debug("Target", CLASS_NAME, "Cannot create TargetOrder object, provided data Map is empty or null.", new Object[0]);
            return null;
        }
        try {
            String string = DataReader.getString(map, "id");
            if (StringUtils.isNullOrEmpty(string)) {
                Log.debug("Target", CLASS_NAME, "Cannot create TargetOrder object, provided data Map doesn't contain valid order ID.", new Object[0]);
                return null;
            }
            return new TargetOrder(string, DataReader.getDouble(map, "total"), DataReader.getStringList(map, "purchasedProductIds"));
        } catch (DataReaderException e) {
            Log.warning("Target", CLASS_NAME, "Cannot create TargetOrder object, provided data contains invalid fields (%s).", new Object[]{e.getLocalizedMessage()});
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            TargetOrder targetOrder = (TargetOrder) obj;
            String str = this.id;
            if (str == null ? targetOrder.id != null : !str.equals(targetOrder.id)) {
                return false;
            }
            if (this.total != targetOrder.total) {
                return false;
            }
            List<String> list = this.purchasedProductIds;
            if (list != null) {
                return list.equals(targetOrder.purchasedProductIds);
            }
            if (targetOrder.purchasedProductIds == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.id, Double.valueOf(this.total), this.purchasedProductIds);
    }
}
