package com.disney.wdpro.httpclient;

import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class i0 implements h0 {
    private String errorMessage;
    private List<a> errors = Collections.EMPTY_LIST;

    public static class a implements h0.a {
        private String message;
        private String systemErrorCode;
        private String typeId;

        static a build(String str, String str2, String str3) {
            a aVar = new a();
            aVar.message = str;
            aVar.systemErrorCode = str3;
            aVar.typeId = str2;
            return aVar;
        }

        @Override // com.disney.wdpro.httpclient.h0.a
        public String getMessage() {
            return this.message;
        }

        @Override // com.disney.wdpro.httpclient.h0.a
        public String getSystemErrorCode() {
            return this.systemErrorCode;
        }

        @Override // com.disney.wdpro.httpclient.h0.a
        public String getTypeId() {
            return this.typeId;
        }
    }

    static i0 build(String str, List<a> list) {
        i0 i0Var = new i0();
        i0Var.errorMessage = str;
        i0Var.errors = list;
        return i0Var;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    @Override // com.disney.wdpro.httpclient.h0
    public List<a> getErrors() {
        return this.errors;
    }

    void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (a aVar : this.errors) {
            sb.append(String.format(Locale.US, "Error - type: %s - message: %s", aVar.typeId, aVar.message));
        }
        return sb.toString();
    }
}
