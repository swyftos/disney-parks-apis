package org.jose4j.jwt.consumer;

import java.util.Collections;
import java.util.Set;
import org.jose4j.jwt.MalformedClaimException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class IssValidator implements ErrorCodeValidator {
    private Set<String> expectedIssuers;
    private boolean requireIssuer;

    public IssValidator(String str, boolean z) {
        if (str != null) {
            this.expectedIssuers = Collections.singleton(str);
        }
        this.requireIssuer = z;
    }

    @Override // org.jose4j.jwt.consumer.ErrorCodeValidator
    public ErrorCodeValidator.Error validate(JwtContext jwtContext) throws MalformedClaimException {
        String issuer = jwtContext.getJwtClaims().getIssuer();
        if (issuer == null) {
            if (!this.requireIssuer) {
                return null;
            }
            return new ErrorCodeValidator.Error(11, "No Issuer (iss) claim present but was expecting " + expectedValue());
        }
        Set<String> set = this.expectedIssuers;
        if (set == null || set.contains(issuer)) {
            return null;
        }
        return new ErrorCodeValidator.Error(12, "Issuer (iss) claim value (" + issuer + ") doesn't match expected value of " + expectedValue());
    }

    private String expectedValue() {
        if (this.expectedIssuers.size() == 1) {
            return this.expectedIssuers.iterator().next();
        }
        return "one of " + this.expectedIssuers;
    }
}
