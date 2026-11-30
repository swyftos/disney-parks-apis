package com.adobe.marketing.mobile.places;

import android.location.Location;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.adobe.marketing.mobile.Places;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateStatus;
import ed.k0;
import ed.t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class PlacesExtension extends Extension {
    ExtensionApi b;
    c c;
    l d;
    o e;

    protected PlacesExtension(ExtensionApi extensionApi) {
        super(extensionApi);
        this.b = extensionApi;
        this.e = new o(k0.f().d());
        this.d = new l(k0.f().h());
        this.c = new c(extensionApi);
    }

    public static /* synthetic */ void j(PlacesExtension placesExtension, Event event, b bVar, i iVar) {
        placesExtension.getClass();
        if (!iVar.b) {
            t.a("Places", "PlacesExtension", iVar.a, new Object[0]);
            placesExtension.c.g(new ArrayList(), iVar.e, event);
            return;
        }
        placesExtension.e.o(bVar.c());
        placesExtension.e.k(iVar);
        placesExtension.b.c(placesExtension.e.e(), event);
        c cVar = placesExtension.c;
        List<h> listB = iVar.b();
        n nVar = n.OK;
        cVar.g(listB, nVar, event);
        placesExtension.c.g(iVar.b(), nVar, null);
    }

    private MobilePrivacyStatus k(Map<String, Object> map) {
        return (map == null || !map.containsKey("global.privacy")) ? MobilePrivacyStatus.UNKNOWN : MobilePrivacyStatus.fromString(td.b.q(map, "global.privacy", "unknown"));
    }

    private void m(Event event, Map<String, Object> map) {
        t.e("Places", "PlacesExtension", "handleGeofenceEvent - Handling get geofence place event.", new Object[0]);
        b bVar = new b(map);
        if (k(map) == MobilePrivacyStatus.OPT_OUT) {
            t.a("Places", "PlacesExtension", "handleGeofenceEvent - Ignoring the geofence event, Privacy opted out.", new Object[0]);
            return;
        }
        this.e.o(bVar.c());
        m mVarL = this.e.l(event);
        this.b.c(this.e.e(), event);
        this.c.h(mVarL);
        this.c.e(mVarL);
    }

    private void n(Event event) {
        t.e("Places", "PlacesExtension", "handleGetLastKnownLocation - Handling get last known location event", new Object[0]);
        Location locationH = this.e.h();
        if (locationH == null) {
            this.c.f(999.999d, 999.999d, event);
        } else {
            this.c.f(locationH.getLatitude(), locationH.getLongitude(), event);
            this.c.f(locationH.getLatitude(), locationH.getLongitude(), null);
        }
    }

    private void o(final Event event, Map<String, Object> map) {
        t.e("Places", "PlacesExtension", "handleGetNearByPlaceEvent - Handling get near by place event.", new Object[0]);
        final b bVar = new b(map);
        if (!bVar.d()) {
            t.a("Places", "PlacesExtension", "handleGetNearByPlaceEvent - Ignoring the get nearby places event, Invalid Configuration", new Object[0]);
            this.c.g(new ArrayList(), n.CONFIGURATION_ERROR, event);
        } else if (k(map) != MobilePrivacyStatus.OPT_OUT) {
            this.d.e(event.o(), bVar, new j() { // from class: com.adobe.marketing.mobile.places.f
                @Override // com.adobe.marketing.mobile.places.j
                public final void a(i iVar) {
                    PlacesExtension.j(this.a, event, bVar, iVar);
                }
            });
        } else {
            t.a("Places", "PlacesExtension", "handleGetNearByPlaceEvent - Ignoring the get nearby places event, Privacy opted out.", new Object[0]);
            this.c.g(new ArrayList(), n.PRIVACY_OPTED_OUT, event);
        }
    }

    private void p(Event event) {
        t.e("Places", "PlacesExtension", "handleGetUserWithinPOIsEvent - Handling get user-within points of interest event.", new Object[0]);
        List<h> listF = this.e.f();
        this.c.i(listF, event);
        this.c.i(listF, null);
    }

    private void r(Event event) {
        String strQ = td.b.q(event.o(), "authstatus", null);
        if (!a.isValidStatus(strQ)) {
            t.a("Places", "PlacesExtension", "handleSetAuthorizationStatusEvent - Invalid Authorization status value is set to Places Extension. Please check PlacesAuthorizationStatus class.", new Object[0]);
        } else {
            this.e.n(strQ);
            this.b.c(this.e.e(), event);
        }
    }

    private void s() {
        t.a("Places", "PlacesExtension", "reset - Places shared state and persisted data has been reset.", new Object[0]);
        this.e.c();
        this.b.c(new HashMap(), null);
    }

    private Map<String, Object> t(Event event) {
        return this.b.g("com.adobe.module.configuration", event, false, SharedStateResolution.ANY).b();
    }

    private void u(Event event) {
        if (k(t(event)) == MobilePrivacyStatus.OPT_OUT) {
            t.a("Places", "PlacesExtension", "saveLastKnownLocation - Ignoring to save the last known location, Privacy opted out", new Object[0]);
            return;
        }
        Map<String, Object> mapO = event.o();
        double dM = td.b.m(mapO, "latitude", 999.999d);
        double dM2 = td.b.m(mapO, "longitude", 999.999d);
        if (p.d(dM) && p.e(dM2)) {
            this.e.m(dM, dM2);
        } else {
            t.a("Places", "PlacesExtension", "saveLastKnownLocation - Unable to save location, invalid latitude/longitude", new Object[0]);
        }
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String b() {
        return "Places";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String e() {
        return "com.adobe.module.places";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String f() {
        return Places.a();
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void g() {
        this.b.j("com.adobe.eventType.configuration", "com.adobe.eventSource.responseContent", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.places.d
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.l(event);
            }
        });
        this.b.j("com.adobe.eventType.places", "com.adobe.eventSource.requestContent", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.places.e
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.q(event);
            }
        });
        Map<String, Object> mapE = this.e.e();
        if (mapE == null || mapE.isEmpty()) {
            return;
        }
        this.b.c(mapE, null);
    }

    @Override // com.adobe.marketing.mobile.Extension
    public boolean i(Event event) {
        if (this.b.g("com.adobe.module.configuration", event, false, SharedStateResolution.ANY).a() == SharedStateStatus.SET) {
            return true;
        }
        t.a("Places", "PlacesExtension", "readyForEvent - Waiting for configuration to process places events.", new Object[0]);
        return false;
    }

    void l(Event event) {
        if (k(t(event)) == MobilePrivacyStatus.OPT_OUT) {
            t.a("Places", "PlacesExtension", "handleConfigurationResponseEvent - Stopping Places processing due to privacy opt-out.", new Object[0]);
            this.b.l();
            s();
        }
    }

    void q(Event event) {
        Map<String, Object> mapO = event.o();
        if (mapO == null || mapO.isEmpty()) {
            t.a("Places", "PlacesExtension", "handlePlacesRequestEvent - Ignoring Places Request event, eventData is empty.", new Object[0]);
            return;
        }
        String strQ = td.b.q(mapO, "requesttype", null);
        if (td.m.a(strQ)) {
            t.a("Places", "PlacesExtension", "handlePlacesRequestEvent - Ignoring Places Request event due to missing request type", new Object[0]);
        }
        strQ.getClass();
        switch (strQ) {
            case "requestprocessregionevent":
                m(event, t(event));
                break;
            case "requestgetnearbyplaces":
                Map<String, Object> mapT = t(event);
                u(event);
                o(event, mapT);
                break;
            case "requestgetlastknownlocation":
                n(event);
                break;
            case "requestgetuserwithinplaces":
                p(event);
                break;
            case "requestreset":
                s();
                break;
            case "requestsetauthorizationstatus":
                r(event);
                break;
            default:
                t.a("Places", "PlacesExtension", String.format("handlePlacesRequestEvent - Ignoring Places Request event due to a unrecognized request type - %s.", strQ), new Object[0]);
                break;
        }
    }
}
