package com.adobe.marketing.mobile.identity;

import java.util.ArrayList;
import ld.k0;
import ld.r;
import ld.t;
import ld.w;
import ld.x;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class m implements ld.l {
    private final IdentityExtension a;
    private final int b = 30;

    m(IdentityExtension identityExtension) {
        this.a = identityExtension;
    }

    public static /* synthetic */ void c(m mVar, ld.m mVar2, k kVar, ld.o oVar) {
        mVar.getClass();
        if (oVar == null) {
            t.a("Identity", "IdentityHitsProcessing", "IdentityHitsDatabase.process : network connection is null. Will retry later.", new Object[0]);
            mVar2.a(false);
            return;
        }
        if (oVar.getResponseCode() == 200) {
            try {
                n nVarD = mVar.d(new JSONObject(ae.k.a(oVar.getInputStream())));
                t.e("Identity", "IdentityHitsProcessing", "IdentityHitsDatabase.process : ECID Service response data was parsed successfully.", new Object[0]);
                mVar.a.Y(nVarD, kVar.b());
                mVar2.a(true);
            } catch (JSONException e) {
                t.a("Identity", "IdentityHitsProcessing", "IdentityHitsDatabase.process : An unknown exception occurred while trying to process the response from the ECID Service: (%s).", e);
                mVar2.a(false);
            }
        } else if (o.a.contains(Integer.valueOf(oVar.getResponseCode()))) {
            t.a("Identity", "IdentityHitsProcessing", "IdentityHitsDatabase.process : A recoverable network error occurred with response code %d while processing ECID Service requests.  Will retry in 30 seconds.", Integer.valueOf(oVar.getResponseCode()));
            mVar2.a(false);
        } else {
            t.a("Identity", "IdentityHitsProcessing", "IdentityHitsDatabase.process : Discarding ECID Service request because of an un-recoverable network error with response code %d occurred while processing it.", Integer.valueOf(oVar.getResponseCode()));
            mVar.a.Y(null, kVar.b());
            mVar2.a(true);
        }
        oVar.close();
    }

    @Override // ld.l
    public int a(ld.d dVar) {
        return 30;
    }

    @Override // ld.l
    public void b(ld.d dVar, ld.m mVar) {
        e(dVar, 2, mVar);
    }

    n d(JSONObject jSONObject) {
        if (jSONObject == null) {
            t.a("Identity", "IdentityHitsProcessing", "createIdentityObjectFromResponseJsonObject: Unable to parse identity network response because the JSON object created was null.", new Object[0]);
            return null;
        }
        n nVar = new n();
        nVar.a = jSONObject.optString("d_blob", null);
        nVar.d = jSONObject.optString("error_msg", null);
        nVar.b = jSONObject.optString("d_mid", null);
        int iOptInt = jSONObject.optInt("dcs_region", -1);
        nVar.c = iOptInt != -1 ? Integer.toString(iOptInt) : null;
        nVar.e = jSONObject.optLong("id_sync_ttl", 600L);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("d_optout");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                try {
                    arrayList.add(jSONArrayOptJSONArray.getString(i));
                } catch (JSONException e) {
                    t.a("Identity", "IdentityHitsProcessing", "createIdentityObjectFromResponseJsonObject : Unable to read opt-out JSON array due to an exception: (%s).", e);
                }
            }
            nVar.f = arrayList;
        }
        return nVar;
    }

    public void e(ld.d dVar, int i, final ld.m mVar) {
        final k kVarA = k.a(dVar);
        if (kVarA == null) {
            mVar.a(true);
            return;
        }
        if (kVarA.c() == null || kVarA.b() == null) {
            t.a("Identity", "IdentityHitsProcessing", "IdentityHitsDatabase.process : Unable to process IdentityExtension hit because it does not contain a url or the trigger event.", new Object[0]);
            mVar.a(true);
        } else {
            t.a("Identity", "IdentityHitsProcessing", "IdentityHitsDatabase.process : Sending request: (%s).", kVarA.c());
            k0.f().h().a(new x(kVarA.c(), r.GET, null, o.a(true), i, i), new w() { // from class: com.adobe.marketing.mobile.identity.l
                @Override // ld.w
                public final void a(ld.o oVar) {
                    m.c(this.a, mVar, kVarA, oVar);
                }
            });
        }
    }
}
