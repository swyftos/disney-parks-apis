package com.adobe.marketing.mobile;

import android.location.Location;
import com.adobe.marketing.mobile.places.PlacesExtension;
import com.adobe.marketing.mobile.places.n;
import com.adobe.marketing.mobile.places.p;
import com.google.android.gms.location.Geofence;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ld.t;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class Places {
    public static final Class<? extends Extension> a = PlacesExtension.class;

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.Places$1, reason: invalid class name */
    class AnonymousClass1 implements AdobeCallbackWithError<Event> {
        final AdobeCallbackWithError a;
        final /* synthetic */ AdobeCallback b;

        AnonymousClass1(AdobeCallback adobeCallback) {
            this.b = adobeCallback;
            this.a = adobeCallback instanceof AdobeCallbackWithError ? (AdobeCallbackWithError) adobeCallback : null;
        }

        private void d(AdobeError adobeError) {
            AdobeCallbackWithError adobeCallbackWithError = this.a;
            if (adobeCallbackWithError != null) {
                adobeCallbackWithError.a(adobeError);
            } else {
                this.b.b(new ArrayList());
            }
        }

        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
        public void a(AdobeError adobeError) {
            d(adobeError);
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(Event event) {
            Map<String, Object> mapO = event.o();
            if (mapO == null) {
                this.b.b(new ArrayList());
                return;
            }
            try {
                this.b.b(p.a(ae.b.h(Map.class, mapO, "userwithinpois")));
            } catch (ae.c e) {
                t.f("Places", "Places", String.format("Exception while reading POI from eventData. Returning empty POI list. Exception : %s", e.getLocalizedMessage()), new Object[0]);
                this.b.b(new ArrayList());
            }
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.Places$2, reason: invalid class name */
    class AnonymousClass2 implements AdobeCallbackWithError<Event> {
        final AdobeCallbackWithError a;
        final /* synthetic */ AdobeCallback b;

        AnonymousClass2(AdobeCallback adobeCallback) {
            this.b = adobeCallback;
            this.a = adobeCallback instanceof AdobeCallbackWithError ? (AdobeCallbackWithError) adobeCallback : null;
        }

        private void d(AdobeError adobeError) {
            AdobeCallbackWithError adobeCallbackWithError = this.a;
            if (adobeCallbackWithError != null) {
                adobeCallbackWithError.a(adobeError);
            } else {
                this.b.b(null);
            }
        }

        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
        public void a(AdobeError adobeError) {
            d(adobeError);
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(Event event) {
            Map<String, Object> mapO = event.o();
            if (mapO == null || mapO.isEmpty()) {
                t.f("Places", "Places", "Places response event have empty event data, returning null to getLastKnownLocation API call.", new Object[0]);
                this.b.b(null);
                return;
            }
            try {
                double dC = ae.b.c(mapO, "lastknownlatitude");
                double dC2 = ae.b.c(mapO, "lastknownlongitude");
                if (p.d(dC) && p.e(dC2)) {
                    Location location = new Location("com.adobe.places.lastknownlocation");
                    location.setLatitude(dC);
                    location.setLongitude(dC2);
                    this.b.b(location);
                    return;
                }
                t.f("Places", "Places", "Unable to read valid latitude and longitude from Places response event, returning null to getLastKnownLocation API call.", new Object[0]);
                this.b.b(null);
            } catch (ae.c unused) {
                t.b("Places", "Places", "Unable to read latitude and longitude from Places response event", new Object[0]);
                this.a.a(AdobeError.c);
            }
        }
    }

    private static final class EventDataKeys {
        private EventDataKeys() {
        }
    }

    private static final class EventName {
        private EventName() {
        }
    }

    private static final class PlacesRegion {
        private PlacesRegion() {
        }
    }

    private Places() {
    }

    private static List<Map<String, Object>> a(List<Geofence> list, String str) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (Geofence geofence : list) {
                if (geofence != null) {
                    HashMap map = new HashMap();
                    map.put("regionid", geofence.getRequestId());
                    map.put("regioneventtype", str);
                    arrayList.add(map);
                }
            }
        }
        return arrayList;
    }

    public static String b() {
        return "3.0.2";
    }

    public static void c(Location location, int i, AdobeCallback<List<com.adobe.marketing.mobile.places.h>> adobeCallback, AdobeCallback<n> adobeCallback2) {
        d(location, i, adobeCallback, adobeCallback2);
    }

    private static void d(Location location, int i, final AdobeCallback<List<com.adobe.marketing.mobile.places.h>> adobeCallback, final AdobeCallback<n> adobeCallback2) {
        HashMap map = new HashMap();
        map.put("latitude", Double.valueOf(location.getLatitude()));
        map.put("longitude", Double.valueOf(location.getLongitude()));
        map.put("count", Integer.valueOf(i));
        map.put("requesttype", "requestgetnearbyplaces");
        MobileCore.e(new Event.Builder("requestgetnearbyplaces", "com.adobe.eventType.places", "com.adobe.eventSource.requestContent").d(map).a(), 5000L, new AdobeCallbackWithError<Event>() { // from class: com.adobe.marketing.mobile.Places.3
            private void d(n nVar) {
                t.a("Places", "Places", "Error occurred while retrieving nearbyPOIs, Error code: %s.", nVar);
                AdobeCallback adobeCallback3 = adobeCallback2;
                if (adobeCallback3 != null) {
                    adobeCallback3.b(nVar);
                }
            }

            private void e(List<com.adobe.marketing.mobile.places.h> list) {
                AdobeCallback adobeCallback3 = adobeCallback;
                if (adobeCallback3 != null) {
                    adobeCallback3.b(list);
                }
            }

            @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
            public void a(AdobeError adobeError) {
                t.a("Places", "Places", "Error occurred while retrieving nearbyPOIs, Adobe Error: %s.", adobeError.a());
                d(n.UNKNOWN_ERROR);
            }

            @Override // com.adobe.marketing.mobile.AdobeCallback
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void b(Event event) {
                Map<String, Object> mapO = event.o();
                if (mapO == null) {
                    d(n.UNKNOWN_ERROR);
                    return;
                }
                try {
                    List listH = ae.b.h(Map.class, mapO, "nearbypois");
                    n nVarFromInt = n.fromInt(ae.b.d(mapO, "status"));
                    if (nVarFromInt == n.OK) {
                        e(p.a(listH));
                    } else {
                        d(nVarFromInt);
                    }
                } catch (ae.c unused) {
                    d(n.UNKNOWN_ERROR);
                }
            }
        });
    }

    private static String e(int i) {
        if (i != 1) {
            return i != 2 ? "none" : "exit";
        }
        return "entry";
    }

    public static void f(Geofence geofence, int i) {
        if (geofence == null) {
            t.f("Places", "Places", "Ignoring call to processGeofence. Geofence object is null.", new Object[0]);
        }
        String strE = e(i);
        if ("none".equals(strE)) {
            t.f("Places", "Places", "Ignoring call to processGeofence. TransitionType of the Geofence is not recognized.", new Object[0]);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(geofence);
        List<Map<String, Object>> listA = a(arrayList, strE);
        if (listA == null) {
            t.a("Places", "Places", "Ignoring call to processGeofence. No valid Places region found for the provided Geofence", new Object[0]);
        } else {
            g(listA);
        }
    }

    private static void g(List<Map<String, Object>> list) {
        for (Map<String, Object> map : list) {
            map.put("requesttype", "requestprocessregionevent");
            MobileCore.d(new Event.Builder("requestprocessregionevent", "com.adobe.eventType.places", "com.adobe.eventSource.requestContent").d(map).a());
        }
    }
}
