package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import com.disney.id.android.Guest;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class PayloadItem implements Serializable {
    final Map<String, Object> data;
    final String id;
    final String schema;

    PayloadItem(Map<String, Object> map) throws Exception {
        String string = DataReader.getString(map, "id");
        this.id = string;
        String string2 = DataReader.getString(map, "schema");
        this.schema = string2;
        Map<String, Object> typedMap = DataReader.getTypedMap(Object.class, map, Guest.DATA);
        this.data = typedMap;
        if (StringUtils.isNullOrEmpty(string) || StringUtils.isNullOrEmpty(string2) || MapUtils.isNullOrEmpty(typedMap)) {
            throw new Exception("id, schema, and data are required for constructing PayloadItem objects.");
        }
    }
}
