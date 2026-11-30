package com.venuenext.vncoredata.data.http;

import com.android.volley.b;
import com.android.volley.k;
import com.android.volley.m;
import com.android.volley.p;
import com.android.volley.toolbox.f;
import com.venuenext.vncoredata.utils.VenueNextLog;
import java.io.UnsupportedEncodingException;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public class OAuthJsonArrayRequest extends OAuthJsonRequest<JSONArray> {
    public OAuthJsonArrayRequest(String str, p.b<JSONArray> bVar, p.a aVar) {
        super(0, str, (String) null, bVar, aVar);
    }

    protected p<JSONArray> parseNetworkResponse(k kVar) {
        try {
            b.a aVarC = f.c(kVar);
            if (aVarC == null) {
                aVarC = new b.a();
            }
            aVarC.f = 0L;
            aVarC.e = 0L;
            aVarC.g.put("Cache-Control", "no-cache, no-store, must-revalidate");
            aVarC.g.put("Pragma", "no-cache");
            VenueNextLog.d("CACHE_CONTROL", "Adding control headers to request.\r\n\t" + aVarC.g.toString());
            return p.c(OAuthJsonRequest.parseResponseJsonArray(kVar), aVarC);
        } catch (UnsupportedEncodingException | JSONException e) {
            return p.a(new m(e));
        }
    }

    public OAuthJsonArrayRequest(String str, String str2, p.b<JSONArray> bVar, p.a aVar) {
        super(0, str, str2, bVar, aVar);
    }

    public OAuthJsonArrayRequest(String str, OAuth oAuth, p.b<JSONArray> bVar, p.a aVar) {
        super(0, str, null, oAuth, bVar, aVar);
    }

    public OAuthJsonArrayRequest(String str, String str2, OAuth oAuth, p.b<JSONArray> bVar, p.a aVar) {
        super(0, str, str2, oAuth, bVar, aVar);
    }
}
