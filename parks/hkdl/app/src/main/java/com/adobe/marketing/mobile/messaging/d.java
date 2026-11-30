package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.ExtensionApi;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import uc.RuleConsequence;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class d extends uc.k {
    final ExtensionApi g;

    d(String str, ExtensionApi extensionApi) {
        super(str, extensionApi);
        this.g = extensionApi;
    }

    Map<o0, List<j0>> f(Event event) {
        j0 j0VarB;
        e eVarE;
        o0 o0VarB;
        if (event == null) {
            throw new IllegalArgumentException("Cannot evaluate null event.");
        }
        List<RuleConsequence> listA = a(event);
        if (y.d(listA)) {
            return null;
        }
        HashMap map = new HashMap();
        for (RuleConsequence ruleConsequence : listA) {
            if (ruleConsequence != null && (j0VarB = j0.b(ruleConsequence)) != null && (eVarE = j0VarB.e()) != null) {
                Map<String, Object> mapA = eVarE.a();
                if (!td.h.a(mapA) && (o0VarB = o0.b(td.b.q(mapA, "surface", ""))) != null) {
                    if (map.get(o0VarB) != null) {
                        ArrayList arrayList = new ArrayList((Collection) map.get(o0VarB));
                        arrayList.add(j0VarB);
                        map.put(o0VarB, arrayList);
                    } else {
                        map.put(o0VarB, Collections.singletonList(j0VarB));
                    }
                }
            }
        }
        return map;
    }
}
