package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.MessagingEdgeEventType;
import com.adobe.marketing.mobile.MobileCore;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import uc.LaunchRule;
import uc.RuleConsequence;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class g {
    private static final List<String> o = new a();
    final MessagingExtension a;
    private final q b;
    private final ExtensionApi c;
    private final uc.k d;
    private final com.adobe.marketing.mobile.messaging.d e;
    private Map<o0, List<d0>> f;
    private Map<String, f0> g;
    private final Map<String, List<o0>> h;
    private Map<o0, List<d0>> i;
    private final Map<o0, List<LaunchRule>> j;
    private final Map<o0, List<LaunchRule>> k;
    private final Map<o0, List<LaunchRule>> l;
    private Map<o0, List<d0>> m;
    private td.j<Event> n;

    class a extends ArrayList<String> {
        a() {
            add("https://ns.adobe.com/personalization/html-content-item");
            add("https://ns.adobe.com/personalization/json-content-item");
            add("https://ns.adobe.com/personalization/ruleset-item");
        }
    }

    class b extends HashMap<String, Object> {
        b() {
            put("eventType", "personalization.request");
        }
    }

    class c implements AdobeCallbackWithError<Event> {
        final /* synthetic */ Event a;

        c(Event event) {
            this.a = event;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
        public void a(AdobeError adobeError) {
            g.this.h.remove(this.a.x());
            g.this.n.t();
            ed.t.f("Messaging", "EdgePersonalizationResponseHandler", "Unable to run completion logic for a personalization request event - error occurred: %s", adobeError.a());
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(Event event) {
            String strG = l.g(event);
            HashMap map = new HashMap();
            map.put("endingEventId", strG);
            g.this.c.e(new Event.Builder("Finalize propositions response", "com.adobe.eventType.messaging", "com.adobe.eventSource.contentComplete").d(map).b(event).a());
        }
    }

    class d extends ArrayList<j0> {
        final /* synthetic */ j0 a;

        d(j0 j0Var) {
            this.a = j0Var;
            add(j0Var);
        }
    }

    g(MessagingExtension messagingExtension, ExtensionApi extensionApi, uc.k kVar, com.adobe.marketing.mobile.messaging.d dVar) {
        this(messagingExtension, extensionApi, kVar, dVar, null);
    }

    private void d(List<d0> list, o0 o0Var) {
        List<d0> arrayList = this.m.get(o0Var);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (d0 d0Var : list) {
            if (arrayList.contains(d0Var)) {
                arrayList.remove(d0Var);
            } else {
                List<j0> listD = d0Var.d();
                if (!listD.isEmpty()) {
                    arrayList2.add(listD.get(0));
                }
            }
            arrayList.add(d0Var);
            com.adobe.marketing.mobile.messaging.c.b().d(d0Var.d().get(0).e());
        }
        this.m.put(o0Var, arrayList);
        if (!arrayList2.isEmpty()) {
            u(arrayList2, null, MessagingEdgeEventType.TRIGGER);
        }
        int size2 = arrayList.size();
        if (size != size2) {
            Locale localeN = ed.k0.f().e().n();
            ed.t.e("Messaging", "EdgePersonalizationResponseHandler", size2 > 0 ? String.format(localeN, "User has qualified for %d content card(s) for surface %s", Integer.valueOf(size2), o0Var.c()) : String.format(localeN, "User has not qualified for any content card(s) for surface %s", o0Var.c()), new Object[0]);
        }
    }

    private void e(String str) throws Throwable {
        List<o0> list = this.h.get(str);
        if (y.d(list)) {
            return;
        }
        a0 a0Var = new a0(this.i, list, this.c);
        Set<o0> setKeySet = this.i.keySet();
        ArrayList arrayList = new ArrayList(list);
        arrayList.removeAll(setKeySet);
        x(a0Var.b, arrayList);
        w(a0Var.a, arrayList);
        this.b.d(a0Var.c, arrayList);
        z(a0Var.d, list);
    }

    private void f(Event event, List<o0> list) {
        this.h.put(event.x(), list);
        this.n.o(event);
    }

    private void g(List<RuleConsequence> list) {
        List<String> arrayList = new ArrayList<>();
        try {
            Iterator<RuleConsequence> it = list.iterator();
            while (it.hasNext()) {
                Map<String, Object> mapA = it.next().a();
                if (td.h.a(mapA)) {
                    return;
                }
                List<String> listF = td.b.f(td.b.j(Object.class, mapA, "data"), "remoteAssets");
                if (!y.d(listF)) {
                    for (String str : listF) {
                        if (td.p.a(str) && !arrayList.contains(str)) {
                            ed.t.a("Messaging", "EdgePersonalizationResponseHandler", "Image asset to be cached (%s) ", str);
                            arrayList.add(str);
                        }
                    }
                }
            }
            this.b.c(arrayList);
        } catch (td.c e) {
            ed.t.f("Messaging", "EdgePersonalizationResponseHandler", "Failed to cache image asset, exception occurred %s", e.getLocalizedMessage());
        }
    }

    private List<LaunchRule> h(Map<o0, List<LaunchRule>> map) {
        Collection<List<LaunchRule>> collectionValues = map.values();
        ArrayList arrayList = new ArrayList();
        Iterator<List<LaunchRule>> it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next());
        }
        return arrayList;
    }

    private void j(List<o0> list) {
        Map<o0, List<d0>> mapS = s(list);
        if (td.h.a(mapS)) {
            ed.t.e("Messaging", "EdgePersonalizationResponseHandler", "Not dispatching a notification event, personalization:decisions response does not contain propositions.", new Object[0]);
            return;
        }
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<o0, List<d0>>> it = mapS.entrySet().iterator();
        while (it.hasNext()) {
            Iterator<d0> it2 = it.next().getValue().iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next().i());
            }
        }
        map.put("propositions", arrayList);
        this.c.e(new Event.Builder("Message propositions notification", "com.adobe.eventType.messaging", "com.adobe.eventSource.notification").d(map).a());
    }

    private void k(String str) throws Throwable {
        e(str);
        this.h.remove(str);
        this.i.clear();
        com.adobe.marketing.mobile.messaging.b bVarN = this.a.n(str);
        if (bVarN != null) {
            bVarN.c.b(Boolean.TRUE);
        }
    }

    private Map<o0, List<d0>> m(Event event) {
        d0 d0Var;
        Map<o0, List<d0>> map = new HashMap<>();
        Map<o0, List<j0>> mapF = this.e.f(event);
        if (!td.h.a(mapF)) {
            for (Map.Entry<o0, List<j0>> entry : mapF.entrySet()) {
                ArrayList arrayList = new ArrayList();
                for (j0 j0Var : entry.getValue()) {
                    f0 f0Var = this.g.get(j0Var.i());
                    if (f0Var != null) {
                        try {
                            d0 d0Var2 = new d0(f0Var.a, f0Var.b, f0Var.c, new d(j0Var));
                            Iterator it = arrayList.iterator();
                            do {
                                if (!it.hasNext()) {
                                    d0Var = null;
                                    break;
                                }
                                d0Var = (d0) it.next();
                            } while (!d0Var.h().equals(d0Var2.h()));
                            if (d0Var != null) {
                                j0Var.d = new SoftReference<>(d0Var);
                                d0Var.d().add(j0Var);
                            } else {
                                j0Var.d = new SoftReference<>(d0Var2);
                                arrayList.add(d0Var2);
                            }
                        } catch (p unused) {
                        }
                    }
                }
                map = y.g(entry.getKey(), arrayList, map);
            }
        }
        return map;
    }

    private void r(n0 n0Var, Map<n0, Map<o0, List<LaunchRule>>> map, List<o0> list, Map<o0, List<LaunchRule>> map2) {
        Map<o0, List<LaunchRule>> map3 = map.get(n0Var);
        if (map3 == null) {
            for (o0 o0Var : list) {
                ed.t.e("Messaging", "EdgePersonalizationResponseHandler", "Removing definitions for surface %s with schema type %s.", o0Var.c(), n0Var.toString());
                map2.remove(o0Var);
            }
            return;
        }
        Set<o0> setKeySet = map3.keySet();
        ed.t.e("Messaging", "EdgePersonalizationResponseHandler", "Updating definitions for surfaces %s with schema type %s.", setKeySet.toString(), n0Var.toString());
        map2.putAll(map3);
        ArrayList<o0> arrayList = new ArrayList(list);
        arrayList.removeAll(setKeySet);
        for (o0 o0Var2 : arrayList) {
            ed.t.e("Messaging", "EdgePersonalizationResponseHandler", "Removing definitions for surface %s with schema type %s.", o0Var2.c(), n0Var.toString());
            map2.remove(o0Var2);
        }
    }

    private Map<o0, List<d0>> s(List<o0> list) {
        HashMap map = new HashMap();
        for (o0 o0Var : list) {
            List<d0> list2 = this.f.get(o0Var);
            if (!y.d(list2)) {
                map.put(o0Var, list2);
            }
        }
        return map;
    }

    private void u(List<j0> list, String str, MessagingEdgeEventType messagingEdgeEventType) {
        Map<String, Object> mapA = new h0(messagingEdgeEventType, str, list).a();
        if (mapA == null) {
            ed.t.a("Messaging", "EdgePersonalizationResponseHandler", "Cannot send batched proposition interaction, could not generate XDM data.", new Object[0]);
            return;
        }
        for (j0 j0Var : list) {
            SoftReference<d0> softReference = j0Var.d;
            if (softReference != null && softReference.get() != null) {
                e0.a(j0Var.j().c(), messagingEdgeEventType, str);
            }
        }
        this.a.G(mapA);
    }

    private void w(Map<String, f0> map, List<o0> list) {
        this.g.putAll(map);
        if (y.d(list)) {
            return;
        }
        for (Map.Entry entry : new HashMap(this.g).entrySet()) {
            if (list.contains(o0.b(((f0) entry.getValue()).b))) {
                this.g.remove(entry.getKey());
            }
        }
    }

    private void x(Map<o0, List<d0>> map, List<o0> list) {
        HashMap map2 = new HashMap(this.f);
        map2.putAll(map);
        Iterator<o0> it = list.iterator();
        while (it.hasNext()) {
            map2.remove(it.next());
        }
        this.f = map2;
    }

    private void z(Map<n0, Map<o0, List<LaunchRule>>> map, List<o0> list) {
        n0 n0Var = n0.INAPP;
        r(n0Var, map, list, this.j);
        n0 n0Var2 = n0.CONTENT_CARD;
        r(n0Var2, map, list, this.k);
        n0 n0Var3 = n0.EVENT_HISTORY_OPERATION;
        r(n0Var3, map, list, this.l);
        if (map.get(n0Var2) != null) {
            this.e.d(h(this.k));
            y(new Event.Builder("Seed content cards", "com.adobe.eventType.messaging", "com.adobe.eventSource.requestContent").a());
        }
        if (map.get(n0Var) == null && map.get(n0Var3) == null) {
            return;
        }
        List<LaunchRule> listH = h(this.j);
        if (map.get(n0Var) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<LaunchRule> it = listH.iterator();
            while (it.hasNext()) {
                arrayList.addAll(it.next().b());
            }
            g(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(listH);
        arrayList2.addAll(h(this.l));
        this.d.d(arrayList2);
    }

    void i(j0 j0Var) {
        if (j0Var == null) {
            return;
        }
        try {
            c0.b bVar = (c0.b) c0.c().a(this.a, j0Var, this.b.f(), this.g.get(j0Var.i()));
            bVar.h();
            bVar.f();
        } catch (p | IllegalStateException e) {
            ed.t.f("Messaging", "EdgePersonalizationResponseHandler", "Unable to create an in-app message, an exception occurred during creation: %s", e.getLocalizedMessage());
        }
    }

    void l(Event event, List<o0> list) {
        com.adobe.marketing.mobile.messaging.b bVarO = this.a.o(event.x());
        ArrayList arrayList = new ArrayList();
        if (list == null || list.isEmpty()) {
            o0 o0Var = new o0();
            if (o0Var.c().equals("unknown")) {
                ed.t.f("Messaging", "EdgePersonalizationResponseHandler", "Unable to update messages, couldn't create a valid app surface.", new Object[0]);
                if (bVarO != null) {
                    bVarO.c.b(Boolean.FALSE);
                    return;
                }
                return;
            }
            arrayList.add(o0Var);
        } else {
            for (o0 o0Var2 : list) {
                if (o0Var2.d()) {
                    arrayList.add(o0Var2);
                }
            }
            if (arrayList.isEmpty()) {
                ed.t.a("Messaging", "EdgePersonalizationResponseHandler", "Unable to update messages, no valid surfaces found.", new Object[0]);
                if (bVarO != null) {
                    bVarO.c.b(Boolean.FALSE);
                    return;
                }
                return;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<o0> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().c());
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        map3.put("schemas", o);
        map3.put("surfaces", arrayList2);
        map2.put("personalization", map3);
        map.put("query", map2);
        map.put("xdm", new b());
        HashMap map4 = new HashMap();
        HashMap map5 = new HashMap();
        HashMap map6 = new HashMap();
        map6.put("in-app-response-format", 2);
        map5.put("ajo", map6);
        map4.put("__adobe", map5);
        map.put("data", map4);
        HashMap map7 = new HashMap();
        map7.put("sendCompletion", Boolean.TRUE);
        map.put("request", map7);
        Event eventA = new Event.Builder("Retrieve message definitions", "com.adobe.eventType.edge", "com.adobe.eventSource.requestContent").d(map).b(event).a();
        f(eventA, arrayList);
        if (bVarO != null) {
            bVarO.b = eventA.x();
            MessagingExtension.l(bVarO);
        }
        MobileCore.e(eventA, 10000L, new c(eventA));
    }

    Map<String, List<o0>> n() {
        return this.h;
    }

    void o(Event event) {
        String strG = l.g(event);
        if (td.m.a(strG)) {
            return;
        }
        if (this.h.containsKey(strG) || "TESTING_ID".equals(strG)) {
            ed.t.e("Messaging", "EdgePersonalizationResponseHandler", "Processing propositions from personalization:decisions network response for event %s.", strG);
            List listU = td.b.u(Object.class, event.o(), "payload", null);
            if (y.d(listU)) {
                ed.t.e("Messaging", "EdgePersonalizationResponseHandler", "Ignoring personalization:decisions response with no propositions.", new Object[0]);
                return;
            }
            List<d0> listE = l.e(listU);
            if (y.d(listE)) {
                ed.t.e("Messaging", "EdgePersonalizationResponseHandler", "Ignoring personalization:decisions response with no propositions.", new Object[0]);
                return;
            }
            for (d0 d0Var : listE) {
                this.i = y.f(o0.b(d0Var.f()), d0Var, this.i);
            }
        }
    }

    void p(j0 j0Var) {
        if (j0Var == null) {
            return;
        }
        h hVarF = j0Var.f();
        if (hVarF == null) {
            ed.t.a("Messaging", "EdgePersonalizationResponseHandler", "Ignoring event history rule consequence with id %s, not in expected format.", j0Var.i());
            return;
        }
        String strA = hVarF.a();
        String strB = hVarF.b();
        if (td.m.a(strA) || td.m.a(strB)) {
            ed.t.a("Messaging", "EdgePersonalizationResponseHandler", "Ignoring event history rule consequence with id %s, activity id or event type is empty.", j0Var.i());
            return;
        }
        if (strB.equals("unqualify") || strB.equals("disqualify")) {
            for (Map.Entry<o0, List<d0>> entry : this.m.entrySet()) {
                o0 key = entry.getKey();
                List<d0> value = entry.getValue();
                List<d0> arrayList = new ArrayList<>(value);
                for (d0 d0Var : value) {
                    if (strA.equals(d0Var.c())) {
                        ed.t.a("Messaging", "EdgePersonalizationResponseHandler", "Removing content card proposition with activity id %s for surface %s from in-memory cache.", strA, key.c());
                        arrayList.remove(d0Var);
                        com.adobe.marketing.mobile.messaging.c.b().c(d0Var.h());
                    }
                }
                this.m.put(key, arrayList);
            }
        }
    }

    void q(Event event) {
        String strC = l.c(event);
        List<o0> list = this.h.get(strC);
        if (td.m.a(strC) || y.d(list)) {
            return;
        }
        ed.t.e("Messaging", "EdgePersonalizationResponseHandler", "End of streaming response events for requesting event %s", strC);
        k(strC);
        j(list);
        ed.t.a("Messaging", "EdgePersonalizationResponseHandler", "handleProcessCompletedEvent - Starting serial work dispatcher.", new Object[0]);
        this.n.t();
    }

    void t(List<o0> list, Event event) {
        ArrayList arrayList = new ArrayList();
        if (y.d(list)) {
            ed.t.a("Messaging", "EdgePersonalizationResponseHandler", "Unable to retrieve messages, no surfaces were requested.", new Object[0]);
            this.c.e(l.a(event, com.adobe.marketing.mobile.messaging.a.m));
            return;
        }
        for (o0 o0Var : list) {
            if (o0Var.d()) {
                arrayList.add(o0Var);
            }
        }
        if (arrayList.isEmpty()) {
            ed.t.a("Messaging", "EdgePersonalizationResponseHandler", "Unable to retrieve messages, no valid surfaces found.", new Object[0]);
            this.c.e(l.a(event, com.adobe.marketing.mobile.messaging.a.m));
            return;
        }
        HashMap map = new HashMap(this.m);
        map.keySet().retainAll(arrayList);
        Map<o0, List<d0>> mapS = s(arrayList);
        for (Map.Entry entry : map.entrySet()) {
            mapS = y.g((o0) entry.getKey(), (List) entry.getValue(), mapS);
        }
        HashMap map2 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        Iterator<Map.Entry<o0, List<d0>>> it = mapS.entrySet().iterator();
        while (it.hasNext()) {
            Iterator<d0> it2 = it.next().getValue().iterator();
            while (it2.hasNext()) {
                arrayList2.add(it2.next().i());
            }
        }
        map2.put("propositions", arrayList2);
        this.c.e(new Event.Builder("Message propositions response", "com.adobe.eventType.messaging", "com.adobe.eventSource.responseContent").d(map2).c(event).a());
    }

    void v(td.j<Event> jVar) {
        this.n = jVar;
    }

    void y(Event event) {
        for (Map.Entry<o0, List<d0>> entry : m(event).entrySet()) {
            d(entry.getValue(), entry.getKey());
        }
    }

    g(MessagingExtension messagingExtension, ExtensionApi extensionApi, uc.k kVar, com.adobe.marketing.mobile.messaging.d dVar, q qVar) {
        Map<o0, List<d0>> mapG;
        this.f = new HashMap();
        this.g = new HashMap();
        this.h = new HashMap();
        this.i = new HashMap();
        this.j = new HashMap();
        this.k = new HashMap();
        this.l = new HashMap();
        this.m = new HashMap();
        this.a = messagingExtension;
        this.c = extensionApi;
        this.d = kVar;
        this.e = dVar;
        qVar = qVar == null ? new q() : qVar;
        this.b = qVar;
        if (!qVar.a() || (mapG = qVar.g()) == null || mapG.isEmpty()) {
            return;
        }
        ed.t.e("Messaging", "EdgePersonalizationResponseHandler", "Retrieved cached propositions, attempting to load the propositions into the rules engine.", new Object[0]);
        this.f = mapG;
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<o0, List<d0>>> it = mapG.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getKey());
        }
        Map<o0, List<LaunchRule>> map = new a0(mapG, arrayList, extensionApi).d.get(n0.INAPP);
        if (map != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<Map.Entry<o0, List<LaunchRule>>> it2 = map.entrySet().iterator();
            while (it2.hasNext()) {
                arrayList2.addAll(it2.next().getValue());
            }
            if (y.d(arrayList2)) {
                return;
            }
            this.d.d(arrayList2);
        }
    }
}
