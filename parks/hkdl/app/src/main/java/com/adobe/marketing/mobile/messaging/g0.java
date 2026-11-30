package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.MessagingEdgeEventType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class g0 {
    private final MessagingEdgeEventType a;
    private final String b;
    private final f0 c;
    private final String d;
    private final List<String> e;

    g0(MessagingEdgeEventType messagingEdgeEventType, String str, f0 f0Var, String str2, List<String> list) {
        this.a = messagingEdgeEventType;
        this.b = str;
        this.c = f0Var;
        this.d = str2;
        this.e = list;
    }

    Map<String, Object> a() {
        if (this.c == null) {
            ed.t.f("Messaging", "PropositionInteraction", "Unable to create proposition details data, PropositionInfo was not found for this message.", new Object[0]);
            return null;
        }
        if (this.a == null) {
            ed.t.f("Messaging", "PropositionInteraction", "Unable to create proposition details data, MessagingEdgeEventType was not found for this message.", new Object[0]);
            return null;
        }
        HashMap map = new HashMap();
        map.put("id", this.c.a);
        map.put("scope", this.c.b);
        Object map2 = this.c.c;
        if (map2 == null) {
            map2 = new HashMap();
        }
        map.put("scopeDetails", map2);
        if (!td.m.a(this.d)) {
            HashMap map3 = new HashMap();
            map3.put("id", this.d);
            if (!y.d(this.e)) {
                HashMap map4 = new HashMap();
                map4.put("tokens", String.join(",", this.e));
                map3.put("characteristics", map4);
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(map3);
            map.put("items", arrayList);
        }
        return map;
    }

    Map<String, Object> b() {
        Map<String, Object> mapA = a();
        if (mapA == null) {
            ed.t.f("Messaging", "PropositionInteraction", "Unable to create proposition interaction data, proposition details were unable to be generated for this message.", new Object[0]);
            return null;
        }
        HashMap map = new HashMap();
        map.put(this.a.getPropositionEventType(), 1);
        HashMap map2 = new HashMap();
        map2.put("propositionEventType", map);
        map2.put("propositions", Collections.singletonList(mapA));
        return i0.a(map2, this.b, this.a);
    }
}
