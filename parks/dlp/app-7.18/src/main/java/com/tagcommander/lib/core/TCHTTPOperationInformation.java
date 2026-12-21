package com.tagcommander.lib.core;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class TCHTTPOperationInformation implements Serializable {
    public String url;
    public String postData = "";
    public double timestamp = 0.0d;
    public EType hitType = EType.HTTP_REQUEST;
    public String partner = "";

    public enum EType {
        HTTP_REQUEST(1),
        SEGMENT_REQUEST(2),
        CONFIGURATION(3),
        VENDOR_DISCLOSURE(4),
        PARTNER(5);

        private final int value;

        EType(int i) {
            this.value = i;
        }

        public int getValue() {
            return this.value;
        }
    }

    public boolean hasPostData() {
        String str = this.postData;
        return (str == null || str.isEmpty()) ? false : true;
    }
}
