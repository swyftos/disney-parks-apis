package org.chromium.net.impl;

import android.net.http.UrlResponseInfo;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class x extends org.chromium.net.k0 {
    private final UrlResponseInfo a;
    private final String b;

    private x(UrlResponseInfo urlResponseInfo, String str) {
        this.a = urlResponseInfo;
        this.b = str;
    }

    public static x f(UrlResponseInfo urlResponseInfo) {
        if (g(urlResponseInfo)) {
            return null;
        }
        return new x(urlResponseInfo, ":0");
    }

    private static boolean g(UrlResponseInfo urlResponseInfo) {
        if (urlResponseInfo == null) {
            return true;
        }
        try {
            urlResponseInfo.getUrl();
            return false;
        } catch (NullPointerException unused) {
            return true;
        }
    }

    @Override // org.chromium.net.k0
    public Map<String, List<String>> a() {
        return this.a.getHeaders().getAsMap();
    }

    @Override // org.chromium.net.k0
    public List<Map.Entry<String, String>> b() {
        return this.a.getHeaders().getAsList();
    }

    @Override // org.chromium.net.k0
    public int c() {
        return this.a.getHttpStatusCode();
    }

    @Override // org.chromium.net.k0
    public String d() {
        return this.a.getHttpStatusText();
    }

    @Override // org.chromium.net.k0
    public String e() {
        return this.a.getNegotiatedProtocol();
    }
}
