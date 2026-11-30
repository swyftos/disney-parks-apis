package com.venuenext.vncoredata.data.http;

import com.android.volley.a;
import com.android.volley.p;
import com.android.volley.toolbox.f;
import com.android.volley.toolbox.k;
import com.venuenext.vncoredata.utils.VenueNextLog;
import com.wdpr.ee.ra.rahybrid.server.HybridContentServer;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class OAuthJsonRequest<T> extends k<T> {
    protected Object m_ClientData;
    public Map<String, String> m_Headers;
    protected OAuth m_OAuth;

    public OAuthJsonRequest(String str, String str2, p.b<T> bVar, p.a aVar) {
        this(str, str2, (OAuth) null, bVar, aVar);
    }

    public static JSONArray parseResponseJsonArray(com.android.volley.k kVar) throws JSONException, UnsupportedEncodingException {
        return new JSONArray(parseResponseString(kVar));
    }

    public static JSONObject parseResponseJsonObject(com.android.volley.k kVar) throws JSONException, UnsupportedEncodingException {
        return new JSONObject(parseResponseString(kVar));
    }

    public static String parseResponseString(com.android.volley.k kVar) throws UnsupportedEncodingException {
        return new String(kVar.b, f.e(kVar.c, Constants.UTF_8));
    }

    public void addContentTag(String str) {
        addHeader("if-none-match", str);
    }

    public void addHeader(String str, String str2) {
        if (str2 != null) {
            this.m_Headers.put(str, str2);
        } else {
            this.m_Headers.remove(str);
        }
    }

    public Object getClientData() {
        return this.m_ClientData;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.android.volley.a */
    public Map<String, String> getHeaders() throws a {
        String authorizationHeader = null;
        if (this.m_OAuth != null) {
            try {
                byte[] body = getBody();
                authorizationHeader = this.m_OAuth.getAuthorizationHeader(getMethodString(), getUrl(), body != null ? OAuth.computeSHA1(body) : null, null);
            } catch (UnsupportedEncodingException | GeneralSecurityException unused) {
                throw new a();
            }
        }
        HashMap map = new HashMap(super/*com.android.volley.n*/.getHeaders());
        if (authorizationHeader != null) {
            map.put(Constants.AUTHORIZATION, authorizationHeader);
        }
        map.put("Accept", "*/*");
        map.put("User-Agent", Requests.getInstance().getAgent());
        map.put("VNSession-Id", Requests.getInstance().getSessionId());
        map.put("Cache-Control", String.format("max-stale=%d", Integer.valueOf(Requests.getInstance().getHttpRequestStaleInSecs())));
        if (!this.m_Headers.isEmpty()) {
            for (String str : this.m_Headers.keySet()) {
                map.put(str, this.m_Headers.get(str));
            }
        }
        setShouldCache(false);
        map.put("Cache-Control", "no-cache, no-store");
        return map;
    }

    protected String getMethodString() {
        switch (getMethod()) {
            case -1:
                return getBody() != null ? HybridContentServer.WebRequestMethodType.POST : HybridContentServer.WebRequestMethodType.GET;
            case 0:
                return HybridContentServer.WebRequestMethodType.GET;
            case 1:
                return HybridContentServer.WebRequestMethodType.POST;
            case 2:
                return HybridContentServer.WebRequestMethodType.PUT;
            case 3:
                return HybridContentServer.WebRequestMethodType.DELETE;
            case 4:
                return HybridContentServer.WebRequestMethodType.HEAD;
            case 5:
                return HybridContentServer.WebRequestMethodType.OPTIONS;
            case 6:
                return "TRACE";
            case 7:
                return "PATCH";
            default:
                throw new IllegalStateException("Unknown method type.");
        }
    }

    public OAuth getOAuth() {
        return this.m_OAuth;
    }

    public void setClientData(Object obj) {
        this.m_ClientData = obj;
    }

    public OAuthJsonRequest(String str, String str2, OAuth oAuth, p.b<T> bVar, p.a aVar) {
        super(str, str2, bVar, aVar);
        this.m_Headers = new HashMap();
        this.m_OAuth = oAuth;
    }

    public OAuthJsonRequest(int i, String str, String str2, p.b<T> bVar, p.a aVar) {
        this(i, str, str2, null, bVar, aVar);
    }

    public OAuthJsonRequest(int i, String str, String str2, OAuth oAuth, p.b<T> bVar, p.a aVar) {
        super(i, str, str2, bVar, aVar);
        this.m_Headers = new HashMap();
        this.m_OAuth = oAuth;
        VenueNextLog.d("OAuthJsonRequest", str);
    }
}
