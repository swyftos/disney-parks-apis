package com.adobe.marketing.mobile.places;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.ExtensionApi;
import ed.t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class c {
    private final ExtensionApi a;

    class a extends HashMap<String, Object> {
        final /* synthetic */ h a;

        a(h hVar) {
            this.a = hVar;
            put("poiDetail", c.this.d(hVar));
        }
    }

    class b extends HashMap<String, Object> {
        final /* synthetic */ String a;
        final /* synthetic */ Map b;

        class a extends HashMap<String, Object> {
            a() {
                put("POIinteraction", b.this.b);
            }
        }

        b(String str, Map map) {
            this.a = str;
            this.b = map;
            put("eventType", str);
            put("placeContext", new a());
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.places.c$c, reason: collision with other inner class name */
    class C0036c extends HashMap<String, Object> {
        final /* synthetic */ Map a;

        C0036c(Map map) {
            this.a = map;
            put("xdm", map);
        }
    }

    class d extends HashMap<String, Object> {
        final /* synthetic */ h a;

        d(h hVar) {
            this.a = hVar;
            put("poiID", hVar.d());
            put("name", hVar.f());
            put("metadata", c.this.c(hVar));
        }
    }

    class e extends HashMap<String, Object> {
        final /* synthetic */ Map.Entry a;

        e(Map.Entry entry) {
            this.a = entry;
            put("key", entry.getKey());
            put("value", entry.getValue());
        }
    }

    class f extends HashMap<String, Object> {
        final /* synthetic */ List a;

        f(List list) {
            this.a = list;
            put("list", list);
        }
    }

    c(ExtensionApi extensionApi) {
        this.a = extensionApi;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Object> c(h hVar) {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, String>> it = hVar.e().entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(new e(it.next()));
        }
        return new f(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Object> d(h hVar) {
        return new d(hVar);
    }

    void e(m mVar) {
        String strL = mVar.l();
        if (td.m.a(strL)) {
            t.f("Places", "PlacesDispatcher", "Invalid region type : %s, Ignoring to send places experience edge event.", mVar.m());
            return;
        }
        this.a.e(new Event.Builder("Location Tracking Event", "com.adobe.eventType.edge", "com.adobe.eventSource.requestContent", new String[]{"xdm.eventType", "xdm.placeContext.POIinteraction.poiDetail.poiID"}).d(new C0036c(new b(strL, new a(mVar.n())))).a());
    }

    void f(double d2, double d3, Event event) {
        HashMap map = new HashMap();
        map.put("lastknownlatitude", Double.valueOf(d2));
        map.put("lastknownlongitude", Double.valueOf(d3));
        if (event != null) {
            t.a("Places", "PlacesDispatcher", "dispatchLastKnownLocation - Dispatching last known location event for `getLastKnownLocation` API callback with latitude: %s and longitude: %s", Double.valueOf(d2), Double.valueOf(d3));
            this.a.e(new Event.Builder("responsegetlastknownlocation", "com.adobe.eventType.places", "com.adobe.eventSource.responseContent").d(map).c(event).a());
        } else {
            t.a("Places", "PlacesDispatcher", "dispatchLastKnownLocation - Dispatching last known location event for other listeners with latitude: %s and longitude: %s", Double.valueOf(d2), Double.valueOf(d3));
            this.a.e(new Event.Builder("responsegetlastknownlocation", "com.adobe.eventType.places", "com.adobe.eventSource.responseContent").d(map).a());
        }
    }

    void g(List<h> list, n nVar, Event event) {
        HashMap map = new HashMap();
        map.put("nearbypois", p.b(list));
        map.put("status", Integer.valueOf(nVar.getValue()));
        if (event != null) {
            t.a("Places", "PlacesDispatcher", "dispatchNearbyPlaces - Dispatching nearby places response event for `getNearbyPointsOfInterest` API callback with %d POIs", Integer.valueOf(list.size()));
            this.a.e(new Event.Builder("responsegetnearbyplaces", "com.adobe.eventType.places", "com.adobe.eventSource.responseContent").d(map).c(event).a());
        } else {
            t.a("Places", "PlacesDispatcher", "dispatchNearbyPlaces - Dispatching nearby places response event for all other listeners with %d POIs", Integer.valueOf(list.size()));
            this.a.e(new Event.Builder("responsegetnearbyplaces", "com.adobe.eventType.places", "com.adobe.eventSource.responseContent").d(map).a());
        }
    }

    void h(m mVar) {
        if (mVar == null) {
            return;
        }
        Event eventA = new Event.Builder("responseprocessregionevent", "com.adobe.eventType.places", "com.adobe.eventSource.responseContent").d(mVar.o()).a();
        t.a("Places", "PlacesDispatcher", "dispatchRegionEvent - Dispatching Places Region Event for %s with eventType %s", mVar.f(), mVar.m());
        this.a.e(eventA);
    }

    void i(List<h> list, Event event) {
        HashMap map = new HashMap();
        map.put("userwithinpois", p.b(list));
        if (event != null) {
            t.a("Places", "PlacesDispatcher", "dispatchUserWithinPOIs - Dispatching user within POIs event for `getCurrentPointsOfInterest` API callback with %d POIs", Integer.valueOf(list.size()));
            this.a.e(new Event.Builder("responsegetuserwithinplaces", "com.adobe.eventType.places", "com.adobe.eventSource.responseContent").d(map).c(event).a());
        } else {
            t.a("Places", "PlacesDispatcher", "dispatchUserWithinPOIs - Dispatching user within POIs event for other listeners with %d POIs", Integer.valueOf(list.size()));
            this.a.e(new Event.Builder("responsegetuserwithinplaces", "com.adobe.eventType.places", "com.adobe.eventSource.responseContent").d(map).a());
        }
    }
}
