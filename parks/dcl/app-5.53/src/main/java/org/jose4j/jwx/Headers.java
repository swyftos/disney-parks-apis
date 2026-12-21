package org.jose4j.jwx;

import java.util.LinkedHashMap;
import java.util.Map;
import org.jose4j.base64url.Base64Url;
import org.jose4j.json.JsonUtil;
import org.jose4j.jwk.PublicJsonWebKey;
import org.jose4j.lang.JoseException;
import org.jose4j.lang.JsonHelp;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class Headers {
    private String encodedHeader;
    private String header;
    protected Base64Url base64url = new Base64Url();
    private Map<String, Object> headerMap = new LinkedHashMap();

    public String getFullHeaderAsJsonString() {
        if (this.header == null) {
            this.header = JsonUtil.toJson(this.headerMap);
        }
        return this.header;
    }

    public String getEncodedHeader() {
        if (this.encodedHeader == null) {
            this.encodedHeader = this.base64url.base64UrlEncodeUtf8ByteRepresentation(getFullHeaderAsJsonString());
        }
        return this.encodedHeader;
    }

    public String getStringHeaderValue(String str) {
        return JsonHelp.getString(this.headerMap, str);
    }

    public Long getLongHeaderValue(String str) {
        return JsonHelp.getLong(this.headerMap, str);
    }

    public Object getObjectHeaderValue(String str) {
        return this.headerMap.get(str);
    }

    public PublicJsonWebKey getPublicJwkHeaderValue(String str, String str2) throws JoseException {
        return PublicJsonWebKey.Factory.newPublicJwk((Map) getObjectHeaderValue(str), str2);
    }

    void setEncodedHeader(String str) throws JoseException {
        this.encodedHeader = str;
        String strBase64UrlDecodeToUtf8String = this.base64url.base64UrlDecodeToUtf8String(str);
        this.header = strBase64UrlDecodeToUtf8String;
        this.headerMap = JsonUtil.parseJson(strBase64UrlDecodeToUtf8String);
    }
}
