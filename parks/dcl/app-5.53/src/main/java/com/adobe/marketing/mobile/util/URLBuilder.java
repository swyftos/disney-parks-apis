package com.adobe.marketing.mobile.util;

import com.adobe.marketing.mobile.services.Log;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class URLBuilder {
    private boolean sslEnabled = true;
    private String path = "";
    private String query = "";
    private String server = "";

    public enum EncodeType {
        NONE(1),
        ENCODE(2);

        public final int id;

        EncodeType(int i) {
            this.id = i;
        }
    }

    public URLBuilder enableSSL(boolean z) {
        this.sslEnabled = z;
        return this;
    }

    public URLBuilder setServer(String str) {
        this.server = str;
        return this;
    }

    public URLBuilder addPath(String str) {
        if (str != null && str.length() != 0) {
            this.path += "/" + UrlUtils.urlEncode(str);
        }
        return this;
    }

    public URLBuilder addQueryParameters(Map<String, String> map) {
        if (map != null && map.size() != 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                addQueryParameter(entry.getKey(), entry.getValue());
            }
        }
        return this;
    }

    public URLBuilder addQueryParameter(String str, String str2) {
        if (StringUtils.isNullOrEmpty(str) || StringUtils.isNullOrEmpty(str2)) {
            return this;
        }
        return addQuery(UrlUtils.urlEncode(str) + "=" + UrlUtils.urlEncode(str2), EncodeType.NONE);
    }

    public URLBuilder addQuery(String str) {
        return addQuery(str, EncodeType.ENCODE);
    }

    public URLBuilder addQuery(String str, EncodeType encodeType) {
        if (str != null && str.length() != 0) {
            if (encodeType == EncodeType.ENCODE) {
                str = UrlUtils.urlEncode(str);
            }
            String str2 = this.query;
            if (str2 == null || str2.length() == 0) {
                this.query = str;
            } else {
                this.query += "&" + str;
                return this;
            }
        }
        return this;
    }

    public String build() {
        if (StringUtils.isNullOrEmpty(this.server)) {
            Log.error("URLBuilder", "Failed to generate the URL for (server:%s,  path:%s, query:%s)", this.server, new Object[]{this.path, this.query});
            return null;
        }
        String str = this.query;
        String str2 = String.format("%s://%s%s%s%s", this.sslEnabled ? "https" : "http", this.server, this.path, str != null && str.length() > 0 ? "?" : "", this.query);
        try {
            new URL(str2).toURI();
            return str2;
        } catch (Exception e) {
            Log.error("MobileCore", "URLBuilder", "Failed to generate the URL for (server:%s,  path:%s, query:%s) (%s)", new Object[]{this.server, this.path, this.query, e});
            return null;
        }
    }
}
