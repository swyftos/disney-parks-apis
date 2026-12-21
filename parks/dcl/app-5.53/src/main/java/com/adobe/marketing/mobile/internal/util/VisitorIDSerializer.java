package com.adobe.marketing.mobile.internal.util;

import com.adobe.marketing.mobile.VisitorID;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class VisitorIDSerializer {
    private static final String ID = "ID";
    private static final String ID_ORIGIN = "ID_ORIGIN";
    private static final String ID_TYPE = "ID_TYPE";
    private static final String STATE = "STATE";

    public static Map<String, Object> convertVisitorId(VisitorID visitorID) {
        HashMap map = new HashMap();
        map.put("ID", visitorID.getId());
        map.put(ID_ORIGIN, visitorID.getIdOrigin());
        map.put("ID_TYPE", visitorID.getIdType());
        map.put("STATE", Integer.valueOf(visitorID.getAuthenticationState().getValue()));
        return map;
    }

    public static List<Map<String, Object>> convertVisitorIds(List<VisitorID> list) {
        ArrayList arrayList = new ArrayList();
        for (VisitorID visitorID : list) {
            if (visitorID != null) {
                arrayList.add(convertVisitorId(visitorID));
            }
        }
        return arrayList;
    }

    public static List<VisitorID> convertToVisitorIds(List<Map> list) {
        ArrayList arrayList = new ArrayList();
        for (Map map : list) {
            if (map != null) {
                arrayList.add(new VisitorID(String.valueOf(map.get(ID_ORIGIN)), String.valueOf(map.get("ID_TYPE")), String.valueOf(map.get("ID")), VisitorID.AuthenticationState.fromInteger(Integer.parseInt(String.valueOf(map.get("STATE"))))));
            }
        }
        return arrayList;
    }
}
