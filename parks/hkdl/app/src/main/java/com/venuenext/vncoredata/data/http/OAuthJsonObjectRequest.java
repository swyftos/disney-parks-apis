package com.venuenext.vncoredata.data.http;

import com.android.volley.k;
import com.android.volley.m;
import com.android.volley.p;
import com.android.volley.toolbox.f;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public class OAuthJsonObjectRequest extends OAuthJsonRequest<JSONObject> {
    public OAuthJsonObjectRequest(String str, p.b<JSONObject> bVar, p.a aVar) {
        super(0, str, (String) null, bVar, aVar);
    }

    protected p<JSONObject> parseNetworkResponse(k kVar) {
        try {
            return p.c(OAuthJsonRequest.parseResponseJsonObject(kVar), f.c(kVar));
        } catch (UnsupportedEncodingException e) {
            return p.a(new m(e));
        } catch (JSONException e2) {
            return p.a(new m(e2));
        }
    }

    public OAuthJsonObjectRequest(String str, String str2, p.b<JSONObject> bVar, p.a aVar) {
        super(1, str, str2, bVar, aVar);
    }

    public OAuthJsonObjectRequest(String str, OAuth oAuth, p.b<JSONObject> bVar, p.a aVar) {
        super(0, str, null, oAuth, bVar, aVar);
    }

    public OAuthJsonObjectRequest(String str, String str2, OAuth oAuth, p.b<JSONObject> bVar, p.a aVar) {
        super(1, str, str2, oAuth, bVar, aVar);
    }

    public OAuthJsonObjectRequest(int i, String str, String str2, OAuth oAuth, p.b<JSONObject> bVar, p.a aVar) {
        super(i, str, str2, oAuth, bVar, aVar);
    }
}
