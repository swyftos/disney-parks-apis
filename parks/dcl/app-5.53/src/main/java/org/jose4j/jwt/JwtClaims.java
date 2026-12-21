package org.jose4j.jwt;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jivesoftware.smack.roster.packet.SubscriptionPreApproval;
import org.jose4j.json.JsonUtil;
import org.jose4j.jwt.consumer.ErrorCodeValidator;
import org.jose4j.jwt.consumer.InvalidJwtException;
import org.jose4j.jwt.consumer.JwtContext;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class JwtClaims {
    private Map<String, Object> claimsMap;
    private String rawJson;

    public JwtClaims() {
        this.claimsMap = new LinkedHashMap();
    }

    private JwtClaims(String str, JwtContext jwtContext) throws InvalidJwtException {
        this.rawJson = str;
        try {
            this.claimsMap = new LinkedHashMap(JsonUtil.parseJson(str));
        } catch (JoseException e) {
            throw new InvalidJwtException("Unable to parse what was expected to be the JWT Claim Set JSON: \"" + str + "\"", new ErrorCodeValidator.Error(16, "Invalid JSON."), e, jwtContext);
        }
    }

    public static JwtClaims parse(String str, JwtContext jwtContext) throws InvalidJwtException {
        return new JwtClaims(str, jwtContext);
    }

    public String getIssuer() throws MalformedClaimException {
        return (String) getClaimValue("iss", String.class);
    }

    public String getSubject() throws MalformedClaimException {
        return (String) getClaimValue(SubscriptionPreApproval.ELEMENT, String.class);
    }

    public boolean hasAudience() {
        return hasClaim("aud");
    }

    public List<String> getAudience() throws MalformedClaimException {
        Object obj = this.claimsMap.get("aud");
        if (obj instanceof String) {
            return Collections.singletonList((String) obj);
        }
        if ((obj instanceof List) || obj == null) {
            return toStringList((List) obj, "aud");
        }
        throw new MalformedClaimException("The value of the 'aud' claim is not an array of strings or a single string value.");
    }

    private List<String> toStringList(List list, String str) throws MalformedClaimException {
        if (list == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            try {
                arrayList.add((String) obj);
            } catch (ClassCastException e) {
                throw new MalformedClaimException("The array value of the '" + str + "' claim contains non string values " + classCastMsg(e, obj), e);
            }
        }
        return arrayList;
    }

    public NumericDate getExpirationTime() throws MalformedClaimException {
        return getNumericDateClaimValue("exp");
    }

    public NumericDate getNotBefore() throws MalformedClaimException {
        return getNumericDateClaimValue("nbf");
    }

    public NumericDate getIssuedAt() throws MalformedClaimException {
        return getNumericDateClaimValue("iat");
    }

    public String getJwtId() throws MalformedClaimException {
        return (String) getClaimValue("jti", String.class);
    }

    public <T> T getClaimValue(String str, Class<T> cls) throws MalformedClaimException {
        Object obj = this.claimsMap.get(str);
        try {
            return cls.cast(obj);
        } catch (ClassCastException e) {
            throw new MalformedClaimException("The value of the '" + str + "' claim is not the expected type " + classCastMsg(e, obj), e);
        }
    }

    public Object getClaimValue(String str) {
        return this.claimsMap.get(str);
    }

    public boolean hasClaim(String str) {
        return getClaimValue(str) != null;
    }

    private String classCastMsg(ClassCastException classCastException, Object obj) {
        return "(" + obj + " - " + classCastException.getMessage() + ")";
    }

    public NumericDate getNumericDateClaimValue(String str) throws MalformedClaimException {
        Number number = (Number) getClaimValue(str, Number.class);
        if (number != null) {
            return NumericDate.fromSeconds(number.longValue());
        }
        return null;
    }

    public Map<String, Object> getClaimsMap(Set<String> set) {
        if (set == null) {
            set = Collections.EMPTY_SET;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.claimsMap);
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            linkedHashMap.remove(it.next());
        }
        return linkedHashMap;
    }

    public Map<String, Object> getClaimsMap() {
        return getClaimsMap(null);
    }

    public String getRawJson() {
        return this.rawJson;
    }

    public String toString() {
        return "JWT Claims Set:" + this.claimsMap;
    }
}
