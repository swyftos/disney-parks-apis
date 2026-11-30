package com.adobe.marketing.mobile.xdm;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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
