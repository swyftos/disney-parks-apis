package com.disney.wdpro.httpclient;

import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class h0 {
    private String errorMessage;
    private List<a> errors = Collections.EMPTY_LIST;

    public static class a {
        private String message;
        private String typeId;

        public String c() {
            return this.typeId;
        }
    }

    static h0 build(String str, List<a> list) {
        h0 h0Var = new h0();
        h0Var.errorMessage = str;
        h0Var.errors = list;
        return h0Var;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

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
