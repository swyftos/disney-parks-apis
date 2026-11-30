package com.venuenext.vncoredata.data.http;

import com.android.volley.a;
import com.android.volley.k;
import com.android.volley.n;
import com.android.volley.p;
import com.android.volley.toolbox.f;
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
public abstract class OAuthRequest<T> extends n<T> {
    private final p.b<T> mListener;
    protected OAuth m_OAuth;

    public OAuthRequest(String str, p.b<T> bVar, p.a aVar) {
        this(str, (OAuth) null, bVar, aVar);
    }

    protected static JSONArray parseResponseJsonArray(k kVar) throws JSONException, UnsupportedEncodingException {
        return new JSONArray(parseResponseString(kVar));
    }

    protected static JSONObject parseResponseJsonObject(k kVar) throws JSONException, UnsupportedEncodingException {
        return new JSONObject(parseResponseString(kVar));
    }

    protected static String parseResponseString(k kVar) throws UnsupportedEncodingException {
        return new String(kVar.b, f.d(kVar.c));
    }

    protected void deliverResponse(T t) {
        this.mListener.onResponse(t);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.android.volley.a */
    public Map<String, String> getHeaders() throws a {
        OAuth oAuth = this.m_OAuth;
        String authorizationHeader = null;
        if (oAuth != null) {
            try {
                authorizationHeader = oAuth.getAuthorizationHeader(getMethodString(), getUrl(), null, getParams());
            } catch (GeneralSecurityException unused) {
                throw new a();
            }
        }
        HashMap map = new HashMap(super.getHeaders());
        if (authorizationHeader != null) {
            map.put(Constants.AUTHORIZATION, authorizationHeader);
        }
        map.put("User-Agent", Requests.getInstance().getAgent());
        map.put("VNSession-Id", Requests.getInstance().getSessionId());
        map.put("Cache-Control", String.format("max-stale=%d", Integer.valueOf(Requests.getInstance().getHttpRequestStaleInSecs())));
        return map;
    }

    protected String getMethodString() {
        switch (getMethod()) {
            case -1:
                try {
                    return getBody() != null ? HybridContentServer.WebRequestMethodType.POST : HybridContentServer.WebRequestMethodType.GET;
                } catch (a unused) {
                    return HybridContentServer.WebRequestMethodType.GET;
                }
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

    public OAuthRequest(String str, OAuth oAuth, p.b<T> bVar, p.a aVar) {
        super(str, aVar);
        this.m_OAuth = oAuth;
        this.mListener = bVar;
    }

    public OAuthRequest(int i, String str, p.b<T> bVar, p.a aVar) {
        this(i, str, null, bVar, aVar);
    }

    public OAuthRequest(int i, String str, OAuth oAuth, p.b<T> bVar, p.a aVar) {
        super(i, str, aVar);
        this.m_OAuth = oAuth;
        this.mListener = bVar;
    }
}
