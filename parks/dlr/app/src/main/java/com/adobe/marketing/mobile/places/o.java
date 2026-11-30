package com.adobe.marketing.mobile.places;

import android.location.Location;
import com.adobe.marketing.mobile.Event;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ld.t;
import ld.v;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Instrumented
class o {
    LinkedHashMap<String, h> a = new LinkedHashMap<>();
    h b;
    h c;
    h d;
    String e;
    v f;
    long g;
    long h;

    o(ld.h hVar) {
        this.f = hVar.a("placesdatastore");
        i();
    }

    private void a(i iVar) {
        this.a.clear();
        List<h> list = iVar.c;
        if (list != null && !list.isEmpty()) {
            for (h hVar : iVar.c) {
                this.a.put(hVar.d(), hVar);
            }
        }
        List<h> list2 = iVar.d;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        for (h hVar2 : iVar.d) {
            this.a.put(hVar2.d(), hVar2);
        }
    }

    private h b() {
        LinkedHashMap<String, h> linkedHashMap = this.a;
        h hVar = null;
        if (linkedHashMap == null) {
            return null;
        }
        for (h hVar2 : linkedHashMap.values()) {
            if (hVar2.b() && hVar2.a(hVar)) {
                hVar = hVar2;
            }
        }
        return hVar;
    }

    private boolean g() {
        return ae.n.h() < this.g;
    }

    private void i() {
        if (this.f == null) {
            t.f("Places", "PlacesState", "Unable to load POI's from persistence, placesDataStore not available.", new Object[0]);
            return;
        }
        this.a = new LinkedHashMap<>();
        String string = this.f.getString("nearbypois", "");
        if (!ae.m.a(string)) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    this.a.put(next, new h(jSONObject.getJSONObject(next)));
                }
            } catch (JSONException unused) {
                t.f("Places", "Unable to load cached POI from JSON String : %s", string, new Object[0]);
            }
        }
        String string2 = this.f.getString("currentpoi", "");
        if (!ae.m.a(string2)) {
            try {
                h hVar = new h(string2);
                this.b = hVar;
                t.a("Places", "PlacesState", "CurrentPOI is loaded from persistence : %s", hVar);
            } catch (JSONException e) {
                t.f("Places", "PlacesState", "Unable to load currentPOI from persistence : Exception - %s", e);
            }
        }
        String string3 = this.f.getString("lastenteredpoi", "");
        if (!ae.m.a(string3)) {
            try {
                h hVar2 = new h(string3);
                this.c = hVar2;
                t.a("Places", "PlacesState", "Last Entered POI is loaded from persistence : %s", hVar2);
            } catch (JSONException e2) {
                t.f("Places", "PlacesState", "Unable to load last entered POI from persistence : Exception - %s ", e2);
            }
        }
        String string4 = this.f.getString("lastexitedpoi", "");
        if (!ae.m.a(string4)) {
            try {
                this.d = new h(string4);
            } catch (JSONException e3) {
                t.f("Places", "PlacesState", "Unable to load last exited POI from persistence : Exception - %s", e3);
            }
        }
        this.e = this.f.getString("authstatus", a.DEFAULT_VALUE);
        this.g = this.f.getLong("places_membership_valid_until", 0L);
    }

    private void j() {
        if (this.f == null) {
            t.b("Places", "PlacesState", "Unable to persist POI's in persistence, placesDataStore not available.", new Object[0]);
            return;
        }
        LinkedHashMap<String, h> linkedHashMap = this.a;
        if (linkedHashMap == null || linkedHashMap.isEmpty()) {
            this.f.remove("nearbypois");
        } else {
            try {
                JSONObject jSONObject = new JSONObject();
                for (String str : this.a.keySet()) {
                    jSONObject.put(str, new JSONObject(this.a.get(str).k()));
                }
                String string = JSONObjectInstrumentation.toString(jSONObject);
                this.f.setString("nearbypois", string);
                t.e("Places", "PlacesState", "nearbyPOIs persisted, %s", string);
            } catch (Exception e) {
                t.f("Places", "PlacesState", String.format("Unable to persist nearByPOIs in persistence, Exception: %s", e.getLocalizedMessage()), new Object[0]);
            }
        }
        h hVar = this.b;
        if (hVar != null) {
            String strJ = hVar.j();
            this.f.setString("currentpoi", strJ);
            t.e("Places", "PlacesState", "currentPOI persisted, %s", strJ);
        } else {
            this.f.remove("currentpoi");
        }
        h hVar2 = this.c;
        if (hVar2 != null) {
            String strJ2 = hVar2.j();
            this.f.setString("lastenteredpoi", strJ2);
            t.e("Places", "PlacesState", "lastEnteredPOI persisted, %s", strJ2);
        } else {
            this.f.remove("lastenteredpoi");
        }
        h hVar3 = this.d;
        if (hVar3 != null) {
            String strJ3 = hVar3.j();
            this.f.setString("lastexitedpoi", strJ3);
            t.e("Places", "lastExitedPOI persisted, %s", strJ3, new Object[0]);
        } else {
            this.f.remove("lastexitedpoi");
        }
        this.f.setLong("places_membership_valid_until", this.g);
    }

    private void p() {
        this.g = ae.n.h() + this.h;
    }

    void c() {
        this.a.clear();
        this.d = null;
        this.c = null;
        this.b = null;
        this.g = 0L;
        j();
        m(999.999d, 999.999d);
        n(a.DEFAULT_VALUE);
    }

    void d() {
        this.b = null;
        this.c = null;
        this.d = null;
        this.g = 0L;
        v vVar = this.f;
        if (vVar == null) {
            t.f("Places", "PlacesState", "Unable to clear membership data, placesDataStore not available.", new Object[0]);
            return;
        }
        vVar.remove("currentpoi");
        this.f.remove("lastenteredpoi");
        this.f.remove("lastexitedpoi");
        this.f.remove("places_membership_valid_until");
    }

    Map<String, Object> e() {
        HashMap map = new HashMap();
        if (!g()) {
            d();
        }
        LinkedHashMap<String, h> linkedHashMap = this.a;
        if (linkedHashMap != null && !linkedHashMap.isEmpty()) {
            map.put("nearbypois", p.b(new ArrayList(this.a.values())));
        }
        String str = this.e;
        if (str != null) {
            map.put("authstatus", str);
        }
        h hVar = this.b;
        if (hVar != null) {
            map.put("currentpoi", hVar.k());
        }
        h hVar2 = this.c;
        if (hVar2 != null) {
            map.put("lastenteredpoi", hVar2.k());
        }
        h hVar3 = this.d;
        if (hVar3 != null) {
            map.put("lastexitedpoi", hVar3.k());
        }
        map.put("validuntil", Long.valueOf(this.g));
        return map;
    }

    List<h> f() {
        ArrayList arrayList = new ArrayList();
        for (h hVar : this.a.values()) {
            if (hVar.b()) {
                arrayList.add(hVar);
            }
        }
        return arrayList;
    }

    Location h() {
        v vVar = this.f;
        if (vVar == null) {
            t.f("Places", "PlacesState", "Unable to persist authorization status, PlacesDataStore not available.", new Object[0]);
            return null;
        }
        double d = vVar.getDouble("lastknownlatitude", 999.999d);
        double d2 = this.f.getDouble("lastknownlongitude", 999.999d);
        if (!p.d(d) || !p.e(d2)) {
            return null;
        }
        Location location = new Location("com.adobe.lastKnownLocation");
        location.setLatitude(d);
        location.setLongitude(d2);
        return location;
    }

    void k(i iVar) {
        this.b = null;
        List<h> list = iVar.c;
        if (list != null && !list.isEmpty()) {
            this.b = new h(iVar.c.get(0));
            this.c = new h(iVar.c.get(0));
        }
        a(iVar);
        p();
        j();
    }

    m l(Event event) {
        Map<String, Object> mapO = event.o();
        String strQ = ae.b.q(mapO, "regionid", null);
        String strQ2 = ae.b.q(mapO, "regioneventtype", "none");
        if (ae.m.a(strQ)) {
            t.f("Places", "Invalid regionId, Ignoring to process geofence event", strQ, new Object[0]);
            return null;
        }
        h hVar = this.a.get(strQ);
        if (hVar == null) {
            t.f("Places", "Unable to find POI details for regionId : %s, Ignoring to process geofence event", strQ, new Object[0]);
            return null;
        }
        if (strQ2.equals("entry")) {
            hVar.i(true);
            this.c = hVar;
            this.b = hVar.a(this.b) ? hVar : this.b;
            p();
            j();
            return new m(hVar, "entry", event.u());
        }
        if (!strQ2.equals("exit")) {
            t.f("Places", "PlacesState", "Unknown region type : %s, Ignoring process geofence event", strQ2);
            return null;
        }
        if (hVar.equals(this.b)) {
            this.b = null;
        }
        hVar.i(false);
        this.b = b();
        this.d = new h(hVar);
        p();
        j();
        return new m(hVar, "exit", event.u());
    }

    void m(double d, double d2) {
        if (this.f == null) {
            t.f("Places", "PlacesState", "Unable to persist authorization status, PlacesDatastore not available.", new Object[0]);
            return;
        }
        if (p.d(d) && p.e(d2)) {
            this.f.setDouble("lastknownlatitude", d);
            this.f.setDouble("lastknownlongitude", d2);
        } else {
            this.f.remove("lastknownlatitude");
            this.f.remove("lastknownlongitude");
        }
    }

    void n(String str) {
        this.e = str;
        if (str == null) {
            this.e = a.DEFAULT_VALUE;
        }
        v vVar = this.f;
        if (vVar == null) {
            t.f("Places", "PlacesState", "localStorage services from mobile core is not available, unable to persist authorization status", new Object[0]);
        } else {
            vVar.setString("authstatus", this.e);
            t.e("Places", "PlacesState", String.format("Authorization status persisted, %s", this.e), new Object[0]);
        }
    }

    void o(long j) {
        this.h = j;
    }
}
