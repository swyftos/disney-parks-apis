package com.disney.wdpro.httpclient;

import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ServerError implements ServerAuthError {
    private String errorMessage;
    private List<Error> errors = Collections.emptyList();

    public static class Error implements ServerAuthError.Error {
        private String message;
        private String systemErrorCode;
        private String typeId;

        @Override // com.disney.wdpro.httpclient.ServerAuthError.Error
        public String getMessage() {
            return this.message;
        }

        @Override // com.disney.wdpro.httpclient.ServerAuthError.Error
        public String getTypeId() {
            return this.typeId;
        }

        @Override // com.disney.wdpro.httpclient.ServerAuthError.Error
        public String getSystemErrorCode() {
            return this.systemErrorCode;
        }

        static Error build(String str, String str2, String str3) {
            Error error = new Error();
            error.message = str;
            error.systemErrorCode = str3;
            error.typeId = str2;
            return error;
        }
    }

    @Override // com.disney.wdpro.httpclient.ServerAuthError
    public List<Error> getErrors() {
        return this.errors;
    }

    @Override // com.disney.wdpro.httpclient.ServerAuthError
    public String getErrorMessage() {
        return this.errorMessage;
    }

    void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Error error : this.errors) {
            sb.append(String.format(Locale.US, "Error - type: %s - message: %s", error.typeId, error.message));
        }
        return sb.toString();
    }

    static ServerError build(String str, List<Error> list) {
        ServerError serverError = new ServerError();
        serverError.errorMessage = str;
        serverError.errors = list;
        return serverError;
    }
}
