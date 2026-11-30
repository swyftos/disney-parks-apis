package com.adobe.marketing.mobile;

import android.location.Location;
import com.adobe.marketing.mobile.places.PlacesExtension;
import com.adobe.marketing.mobile.places.n;
import com.adobe.marketing.mobile.places.p;
import ed.t;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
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
                this.b.b(p.a(td.b.h(Map.class, mapO, "userwithinpois")));
            } catch (td.c e) {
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
                double dC = td.b.c(mapO, "lastknownlatitude");
                double dC2 = td.b.c(mapO, "lastknownlongitude");
                if (p.d(dC) && p.e(dC2)) {
                    Location location = new Location("com.adobe.places.lastknownlocation");
                    location.setLatitude(dC);
                    location.setLongitude(dC2);
                    this.b.b(location);
                    return;
                }
                t.f("Places", "Places", "Unable to read valid latitude and longitude from Places response event, returning null to getLastKnownLocation API call.", new Object[0]);
                this.b.b(null);
            } catch (td.c unused) {
                t.b("Places", "Places", "Unable to read latitude and longitude from Places response event", new Object[0]);
                this.a.a(AdobeError.c);
            }
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.Places$3, reason: invalid class name */
    class AnonymousClass3 implements AdobeCallbackWithError<Event> {
        final /* synthetic */ AdobeCallback a;
        final /* synthetic */ AdobeCallback b;

        AnonymousClass3(AdobeCallback adobeCallback, AdobeCallback adobeCallback2) {
            this.a = adobeCallback;
            this.b = adobeCallback2;
        }

        private void d(n nVar) {
            t.a("Places", "Places", "Error occurred while retrieving nearbyPOIs, Error code: %s.", nVar);
            AdobeCallback adobeCallback = this.a;
            if (adobeCallback != null) {
                adobeCallback.b(nVar);
            }
        }

        private void e(List<com.adobe.marketing.mobile.places.h> list) {
            AdobeCallback adobeCallback = this.b;
            if (adobeCallback != null) {
                adobeCallback.b(list);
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
                List listH = td.b.h(Map.class, mapO, "nearbypois");
                n nVarFromInt = n.fromInt(td.b.d(mapO, "status"));
                if (nVarFromInt == n.OK) {
                    e(p.a(listH));
                } else {
                    d(nVarFromInt);
                }
            } catch (td.c unused) {
                d(n.UNKNOWN_ERROR);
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

    public static String a() {
        return "3.0.2";
    }
}
