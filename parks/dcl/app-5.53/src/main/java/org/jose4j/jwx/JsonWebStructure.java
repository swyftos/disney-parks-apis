package org.jose4j.jwx;

import java.security.Key;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import org.jose4j.base64url.Base64Url;
import org.jose4j.jca.ProviderContext;
import org.jose4j.jwa.AlgorithmConstraints;
import org.jose4j.jwe.JsonWebEncryption;
import org.jose4j.jws.JsonWebSignature;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public abstract class JsonWebStructure {
    private static final ProviderContext DEFAULT_PROVIDER_CONTEXT = new ProviderContext();
    private byte[] integrity;
    private Key key;
    protected String rawCompactSerialization;
    protected Base64Url base64url = new Base64Url();
    protected Headers headers = new Headers();
    protected boolean doKeyValidation = true;
    private AlgorithmConstraints algorithmConstraints = AlgorithmConstraints.NO_CONSTRAINTS;
    private Set<String> knownCriticalHeaders = Collections.EMPTY_SET;
    private ProviderContext providerCtx = DEFAULT_PROVIDER_CONTEXT;

    protected boolean isSupportedCriticalHeader(String str) {
        return false;
    }

    protected void onNewKey() {
    }

    protected abstract void setCompactSerializationParts(String[] strArr) throws JoseException;

    public static JsonWebStructure fromCompactSerialization(String str) throws JoseException {
        JsonWebStructure jsonWebSignature;
        String[] strArrDeserialize = CompactSerializer.deserialize(str);
        if (strArrDeserialize.length == 5) {
            jsonWebSignature = new JsonWebEncryption();
        } else if (strArrDeserialize.length == 3) {
            jsonWebSignature = new JsonWebSignature();
        } else {
            throw new JoseException("Invalid JOSE Compact Serialization. Expecting either 3 or 5 parts for JWS or JWE respectively but was " + strArrDeserialize.length + ".");
        }
        jsonWebSignature.setCompactSerializationParts(strArrDeserialize);
        jsonWebSignature.rawCompactSerialization = str;
        return jsonWebSignature;
    }

    protected String getEncodedHeader() {
        return this.headers.getEncodedHeader();
    }

    protected void setEncodedHeader(String str) throws JoseException {
        checkNotEmptyPart(str, "Encoded Header");
        this.headers.setEncodedHeader(str);
    }

    public Headers getHeaders() {
        return this.headers;
    }

    protected void checkNotEmptyPart(String str, String str2) throws JoseException {
        if (str == null || str.length() == 0) {
            throw new JoseException("The " + str2 + " cannot be empty.");
        }
    }

    public String getHeader(String str) {
        return this.headers.getStringHeaderValue(str);
    }

    public String getAlgorithmHeaderValue() {
        return getHeader("alg");
    }

    public String getContentTypeHeaderValue() {
        return getHeader("cty");
    }

    public Key getKey() {
        return this.key;
    }

    public void setKey(Key key) {
        Key key2 = this.key;
        if (key != null ? key2 == null || !key.equals(key2) : key2 != null) {
            onNewKey();
        }
        this.key = key;
    }

    protected byte[] getIntegrity() {
        return this.integrity;
    }

    protected void setIntegrity(byte[] bArr) {
        this.integrity = bArr;
    }

    public boolean isDoKeyValidation() {
        return this.doKeyValidation;
    }

    public void setDoKeyValidation(boolean z) {
        this.doKeyValidation = z;
    }

    protected AlgorithmConstraints getAlgorithmConstraints() {
        return this.algorithmConstraints;
    }

    public void setAlgorithmConstraints(AlgorithmConstraints algorithmConstraints) {
        this.algorithmConstraints = algorithmConstraints;
    }

    protected void checkCrit() throws JoseException {
        Object objectHeaderValue = this.headers.getObjectHeaderValue("crit");
        if (objectHeaderValue != null) {
            try {
                for (String str : (List) objectHeaderValue) {
                    if (!this.knownCriticalHeaders.contains(str) && !isSupportedCriticalHeader(str)) {
                        throw new JoseException("Unrecognized header '" + str + "' marked as critical.");
                    }
                }
            } catch (ClassCastException unused) {
                throw new JoseException("crit header value not an array.");
            }
        }
    }

    protected ProviderContext getProviderCtx() {
        return this.providerCtx;
    }

    public void setProviderContext(ProviderContext providerContext) {
        this.providerCtx = providerContext;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(getHeaders().getFullHeaderAsJsonString());
        if (this.rawCompactSerialization != null) {
            sb.append("->");
            sb.append(this.rawCompactSerialization);
        }
        return sb.toString();
    }
}
