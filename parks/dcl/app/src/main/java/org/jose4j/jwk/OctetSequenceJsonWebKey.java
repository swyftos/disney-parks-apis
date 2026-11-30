package org.jose4j.jwk;

import apptentive.com.android.encryption.KeyResolver23;
import java.util.Map;
import javax.crypto.spec.SecretKeySpec;
import org.jose4j.base64url.Base64Url;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: classes7.dex */
public class OctetSequenceJsonWebKey extends JsonWebKey {
    private byte[] octetSequence;

    public OctetSequenceJsonWebKey(Map<String, Object> map) throws JoseException {
        super(map);
        this.octetSequence = new Base64Url().base64UrlDecode(JsonWebKey.getStringRequired(map, "k"));
        this.key = new SecretKeySpec(this.octetSequence, KeyResolver23.ALGORITHM);
        removeFromOtherParams("k");
    }

    @Override // org.jose4j.jwk.JsonWebKey
    public String getKeyType() {
        return "oct";
    }

    private String getEncoded() {
        return Base64Url.encode(this.octetSequence);
    }

    @Override // org.jose4j.jwk.JsonWebKey
    protected void fillTypeSpecificParams(Map<String, Object> map, JsonWebKey.OutputControlLevel outputControlLevel) {
        if (JsonWebKey.OutputControlLevel.INCLUDE_SYMMETRIC.compareTo(outputControlLevel) >= 0) {
            map.put("k", getEncoded());
        }
    }
}
