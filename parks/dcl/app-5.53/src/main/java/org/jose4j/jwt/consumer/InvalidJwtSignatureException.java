package org.jose4j.jwt.consumer;

import java.util.Collections;
import org.jose4j.jws.JsonWebSignature;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class InvalidJwtSignatureException extends InvalidJwtException {
    public InvalidJwtSignatureException(JsonWebSignature jsonWebSignature, JwtContext jwtContext) {
        super("JWT rejected due to invalid signature.", Collections.singletonList(new ErrorCodeValidator.Error(9, "Invalid JWS Signature: " + jsonWebSignature)), jwtContext);
    }
}
