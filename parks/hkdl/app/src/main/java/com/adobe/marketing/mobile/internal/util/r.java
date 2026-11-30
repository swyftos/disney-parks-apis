package com.adobe.marketing.mobile.internal.util;

import com.adobe.marketing.mobile.VisitorID;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class r {
    public static List<VisitorID> a(List<Map> list) {
        ArrayList arrayList = new ArrayList();
        for (Map map : list) {
            if (map != null) {
                arrayList.add(new VisitorID(String.valueOf(map.get("ID_ORIGIN")), String.valueOf(map.get("ID_TYPE")), String.valueOf(map.get("ID")), VisitorID.AuthenticationState.fromInteger(Integer.parseInt(String.valueOf(map.get("STATE"))))));
            }
        }
        return arrayList;
    }

    public static Map<String, Object> b(VisitorID visitorID) {
        HashMap map = new HashMap();
        map.put("ID", visitorID.b());
        map.put("ID_ORIGIN", visitorID.c());
        map.put("ID_TYPE", visitorID.d());
        map.put("STATE", Integer.valueOf(visitorID.a().getValue()));
        return map;
    }
}
