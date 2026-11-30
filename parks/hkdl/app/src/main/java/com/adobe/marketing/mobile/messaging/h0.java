package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.MessagingEdgeEventType;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class h0 {
    private final MessagingEdgeEventType a;
    private final String b;
    private final List<j0> c;

    h0(MessagingEdgeEventType messagingEdgeEventType, String str, List<j0> list) {
        this.a = messagingEdgeEventType;
        this.b = str;
        this.c = list;
    }

    private List<Map<String, Object>> b(List<g0> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<g0> it = list.iterator();
        while (it.hasNext()) {
            Map<String, Object> mapA = it.next().a();
            if (mapA == null) {
                ed.t.a("Messaging", "BatchedPropositionInteraction", "Invalid PropositionInteraction, unable to create proposition details.", new Object[0]);
            } else {
                arrayList.add(mapA);
            }
        }
        return arrayList;
    }

    private Map<String, Object> c(List<f0> list, List<String> list2) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < list.size()) {
            arrayList.add(new g0(this.a, this.b, list.get(i), i < list2.size() ? list2.get(i) : null, null));
            i++;
        }
        List<Map<String, Object>> listB = b(arrayList);
        if (y.d(listB)) {
            ed.t.a("Messaging", "BatchedPropositionInteraction", "Unable to create batched proposition interaction data, no valid proposition details found.", new Object[0]);
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap();
        map.put(this.a.getPropositionEventType(), 1);
        HashMap map2 = new HashMap();
        map2.put("propositionEventType", map);
        map2.put("propositions", listB);
        return i0.a(map2, this.b, this.a);
    }

    Map<String, Object> a() {
        List<j0> list = this.c;
        if (list == null || list.isEmpty()) {
            ed.t.a("Messaging", "BatchedPropositionInteraction", "Cannot generate batched interaction XDM, proposition items collection is null or empty.", new Object[0]);
            return null;
        }
        if (this.a == null) {
            ed.t.a("Messaging", "BatchedPropositionInteraction", "Cannot generate batched interaction XDM, MessagingEdgeEventType was not found for this message.", new Object[0]);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (j0 j0Var : this.c) {
            if (j0Var != null) {
                SoftReference<d0> softReference = j0Var.d;
                if (softReference == null || softReference.get() == null) {
                    ed.t.a("Messaging", "BatchedPropositionInteraction", "Cannot include proposition item (%s) in batched interaction, proposition reference is not available.", j0Var.i());
                } else {
                    f0 f0VarA = f0.a(j0Var.j());
                    if (f0VarA == null) {
                        ed.t.a("Messaging", "BatchedPropositionInteraction", "Cannot include proposition item (%s) in batched interaction, could not create PropositionInfo.", j0Var.i());
                    } else {
                        arrayList.add(f0VarA);
                        arrayList2.add(j0Var.i());
                    }
                }
            }
        }
        if (!arrayList.isEmpty()) {
            return c(arrayList, arrayList2);
        }
        ed.t.a("Messaging", "BatchedPropositionInteraction", "Cannot generate batched interaction XDM, no valid proposition items found.", new Object[0]);
        return null;
    }
}
