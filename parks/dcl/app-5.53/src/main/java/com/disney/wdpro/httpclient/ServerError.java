package com.disney.wdpro.httpclient;

import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class ServerError {
    private String errorMessage;
    private List<Error> errors = Collections.EMPTY_LIST;

    public static class Error {
        private String message;
        private String systemErrorCode;
        private String typeId;

        public String getMessage() {
            return this.message;
        }

        public String getTypeId() {
            return this.typeId;
        }

        public String getSystemErrorCode() {
            return this.systemErrorCode;
        }
    }

    public List<Error> getErrors() {
        return this.errors;
    }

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
