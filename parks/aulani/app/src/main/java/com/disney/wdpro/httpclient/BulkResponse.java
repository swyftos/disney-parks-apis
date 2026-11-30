package com.disney.wdpro.httpclient;

import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class BulkResponse {
    private static final String X_DISNEY_BULK_REQUEST_ERROR = "X-Disney-Bulk-Request-Error";
    private BulkResponseBody body;
    private String finalUrl;
    private Map<String, String> headers;
    private int responseCode;

    public int getResponseCode() {
        return this.responseCode;
    }

    public String getFinalUrl() {
        return this.finalUrl;
    }

    public Object getPayload() {
        BulkResponseBody bulkResponseBody = this.body;
        if (bulkResponseBody != null) {
            return bulkResponseBody.response;
        }
        return null;
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public static class BulkResponseBody {
        private Object response;

        public BulkResponseBody(Object obj) {
            this.response = obj;
        }
    }

    public String getErrorMessage() {
        Map<String, String> map = this.headers;
        if (map != null) {
            return map.get(X_DISNEY_BULK_REQUEST_ERROR);
        }
        return null;
    }
}
