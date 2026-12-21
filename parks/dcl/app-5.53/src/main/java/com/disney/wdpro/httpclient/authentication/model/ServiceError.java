package com.disney.wdpro.httpclient.authentication.model;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class ServiceError implements Serializable {
    private static final long serialVersionUID = 1;
    private String correlationId;
    private List<ErrorEntry> errors;
    private String keyCategory;

    public String getKeyCategory() {
        return this.keyCategory;
    }

    public String getCorrelationId() {
        return this.correlationId;
    }

    public List<ErrorEntry> getErrors() {
        return this.errors;
    }

    public ErrorEntry getErrorByCode(String str) {
        List<ErrorEntry> list = this.errors;
        if (list == null) {
            return null;
        }
        for (ErrorEntry errorEntry : list) {
            if (str.equals(errorEntry.code)) {
                return errorEntry;
            }
        }
        return null;
    }

    public ErrorEntry getErrorByInputName(String str, String str2) {
        List<ErrorEntry> list = this.errors;
        if (list == null) {
            return null;
        }
        for (ErrorEntry errorEntry : list) {
            if (str.equals(errorEntry.code) && str2.equals(errorEntry.inputName)) {
                return errorEntry;
            }
        }
        return null;
    }

    public static class ErrorEntry implements Serializable {
        private static final long serialVersionUID = 1;
        private String category;
        private String code;
        private String developerMessage;
        private String inputName;

        public String getCode() {
            return this.code;
        }

        public String getCategory() {
            return this.category;
        }

        public String getInputName() {
            return this.inputName;
        }

        public String getDeveloperMessage() {
            return this.developerMessage;
        }
    }
}
