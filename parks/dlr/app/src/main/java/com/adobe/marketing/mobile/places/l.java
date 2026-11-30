package com.adobe.marketing.mobile.places;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import ld.a0;
import ld.r;
import ld.t;
import ld.w;
import ld.x;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class l {
    private final a0 a;

    l(a0 a0Var) {
        this.a = a0Var;
    }

    public static /* synthetic */ void a(l lVar, i iVar, j jVar, ld.o oVar) {
        lVar.getClass();
        if (oVar == null) {
            iVar.a("Unable to get nearby places, connection is null", n.CONNECTIVITY_ERROR);
            jVar.a(iVar);
            return;
        }
        try {
            if (oVar.getResponseCode() != 200) {
                oVar.close();
                iVar.a(String.format("Unable to get nearby places, connection failed with status %s, message %s", Integer.valueOf(oVar.getResponseCode()), oVar.c()), n.CONNECTIVITY_ERROR);
                jVar.a(iVar);
                return;
            }
            String strA = ae.k.a(oVar.getInputStream());
            if (ae.m.a(strA)) {
                iVar.a("Unable to get nearby places, server response is empty", n.SERVER_RESPONSE_ERROR);
                jVar.a(iVar);
                return;
            }
            t.a("Places", "PlacesQueryService", "Received Places Query Response : %s", strA);
            JSONObject jSONObject = new JSONObject(strA).getJSONObject("places");
            iVar.d = lVar.d(jSONObject);
            iVar.c = lVar.c(jSONObject);
            iVar.b = true;
            iVar.e = n.OK;
            jVar.a(iVar);
        } catch (Exception e) {
            iVar.a(String.format("Unable to get nearby places, Failed with exception: %s", e), n.SERVER_RESPONSE_ERROR);
            jVar.a(iVar);
        } finally {
            oVar.close();
        }
    }

    private h b(JSONObject jSONObject) {
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("p");
            if (jSONArray.length() != 7) {
                t.a("Places", "PlacesQueryService", "poiJson does not have the expected format", new Object[0]);
                return null;
            }
            String strOptString = jSONArray.optString(0, null);
            if (strOptString == null) {
                t.a("Places", "PlacesQueryService", "Ignoring a POI, invalid identifier", new Object[0]);
                return null;
            }
            String strOptString2 = jSONArray.optString(1, "unnamed");
            try {
                double d = Double.parseDouble(jSONArray.optString(2, String.valueOf(999.999d)));
                double d2 = Double.parseDouble(jSONArray.optString(3, String.valueOf(999.999d)));
                if (p.d(d) && p.e(d2)) {
                    h hVar = new h(strOptString, strOptString2, d, d2, jSONArray.optInt(4, 100), jSONArray.optString(5, ""), jSONArray.optInt(6, TextModalViewModel.MAX_IMAGE_WIDTH));
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("x");
                    if (jSONObjectOptJSONObject != null) {
                        hVar.h(p.c(jSONObjectOptJSONObject));
                    }
                    return hVar;
                }
                t.f("Places", "PlacesQueryService", "Ignoring POI with identifier %s, invalid latitude/ longitude", strOptString);
                return null;
            } catch (Exception unused) {
                t.f("Places", "PlacesQueryService", "Ignoring POI with identifier %s, exception occurred while reading latitude/ longitude", strOptString);
                return null;
            }
        } catch (JSONException e) {
            t.f("Places", "PlacesQueryService", String.format("Unable to create a PlacesPOI object with json %s. JSONException: %s", jSONObject, e.getLocalizedMessage()), new Object[0]);
            return null;
        }
    }

    private List<h> c(JSONObject jSONObject) throws JSONException {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("userWithin");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                h hVarB = b(jSONArrayOptJSONArray.getJSONObject(i));
                if (hVarB != null) {
                    hVarB.i(true);
                    arrayList.add(hVarB);
                }
            }
        }
        return arrayList;
    }

    private List<h> d(JSONObject jSONObject) throws JSONException {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pois");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                h hVarB = b(jSONArrayOptJSONArray.getJSONObject(i));
                if (hVarB != null) {
                    hVarB.i(false);
                    arrayList.add(hVarB);
                }
            }
        }
        return arrayList;
    }

    private String f(Map<String, Object> map, b bVar) {
        double dM = ae.b.m(map, "latitude", 999.999d);
        double dM2 = ae.b.m(map, "longitude", 999.999d);
        int iO = ae.b.o(map, "count", 20);
        if (p.d(dM) && p.e(dM2)) {
            return new ae.o().f(true).g(bVar.a()).a("placesedgequery").c("latitude", Double.toString(dM)).c("longitude", Double.toString(dM2)).c("limit", Integer.toString(iO)).e();
        }
        t.a("Places", "PlacesQueryService", "Unable to get nearby places, invalid latitude/longitude", new Object[0]);
        return null;
    }

    void e(Map<String, Object> map, b bVar, final j jVar) {
        final i iVar = new i();
        if (this.a == null) {
            iVar.a("Ignoring the get nearby places event, Networking services not available.", n.INVALID_LATLONG_ERROR);
            jVar.a(iVar);
            return;
        }
        String strF = f(map, bVar);
        if (strF == null) {
            iVar.a("Ignoring the get nearby places event, unable to form query URL", n.INVALID_LATLONG_ERROR);
            jVar.a(iVar);
            return;
        }
        String str = strF + bVar.b();
        t.a("Places", "PlacesQueryService", "Getting nearby places:  %s", str);
        this.a.a(new x(str, r.GET, null, null, 2, 2), new w() { // from class: com.adobe.marketing.mobile.places.k
            @Override // ld.w
            public final void a(ld.o oVar) {
                l.a(this.a, iVar, jVar, oVar);
            }
        });
    }
}
