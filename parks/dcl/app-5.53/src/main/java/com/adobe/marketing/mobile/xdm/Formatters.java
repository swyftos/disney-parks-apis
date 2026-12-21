package com.adobe.marketing.mobile.xdm;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public final class Formatters {
    public static List<Map<String, Object>> serializeFromList(List<? extends Property> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (Property property : list) {
                if (property != null) {
                    arrayList.add(property.serializeToXdm());
                }
            }
        }
        return arrayList;
    }

    private Formatters() {
    }
}
