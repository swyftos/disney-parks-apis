package org.jose4j.jwt.consumer;

import org.jose4j.jwt.MalformedClaimException;

/* JADX INFO: loaded from: classes7.dex */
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
