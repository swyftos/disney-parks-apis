package org.jose4j.jwt.consumer;

import org.jose4j.jwt.MalformedClaimException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public interface ErrorCodeValidator {
    Error validate(JwtContext jwtContext) throws MalformedClaimException;

    public static class Error {
        private int errorCode;
        private String errorMessage;

        public Error(int i, String str) {
            this.errorCode = i;
            this.errorMessage = str;
        }

        public String toString() {
            return "[" + this.errorCode + "] " + this.errorMessage;
        }
    }
}
