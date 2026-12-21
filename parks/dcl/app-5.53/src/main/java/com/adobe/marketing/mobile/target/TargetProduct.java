package com.adobe.marketing.mobile.target;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.DataReaderException;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class TargetProduct {
    private static final String CLASS_NAME = "TargetProduct";
    private final String categoryId;
    private final String id;

    public TargetProduct(String str, String str2) {
        this.id = str;
        this.categoryId = str2;
    }

    public String getId() {
        return this.id;
    }

    public String getCategoryId() {
        return this.categoryId;
    }

    Map<String, String> toEventData() {
        HashMap map = new HashMap();
        map.put("id", this.id);
        map.put("categoryId", this.categoryId);
        return map;
    }

    static TargetProduct fromEventData(Map<String, String> map) {
        if (TargetUtils.isNullOrEmpty(map)) {
            Log.debug("Target", CLASS_NAME, "Cannot create TargetProduct object, provided data Map is empty or null.", new Object[0]);
            return null;
        }
        try {
            String string = DataReader.getString(map, "id");
            if (StringUtils.isNullOrEmpty(string)) {
                Log.debug("Target", CLASS_NAME, "Cannot create TargetProduct object, provided data Map doesn't contain valid product ID.", new Object[0]);
                return null;
            }
            return new TargetProduct(string, DataReader.getString(map, "categoryId"));
        } catch (DataReaderException unused) {
            Log.warning("Target", CLASS_NAME, "Cannot create TargetProduct object, provided data contains invalid fields.", new Object[0]);
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            TargetProduct targetProduct = (TargetProduct) obj;
            String str = this.id;
            if (str == null ? targetProduct.id != null : !str.equals(targetProduct.id)) {
                return false;
            }
            String str2 = this.categoryId;
            if (str2 != null) {
                return str2.equals(targetProduct.categoryId);
            }
            if (targetProduct.categoryId == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.id, this.categoryId);
    }
}
