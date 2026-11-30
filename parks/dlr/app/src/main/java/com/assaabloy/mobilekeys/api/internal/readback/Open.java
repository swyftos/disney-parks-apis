package com.assaabloy.mobilekeys.api.internal.readback;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class Open {
    private static final Long endpointId = 0L;
    private final String mobileKeyId;
    private final String seosOid;

    public Open(String str, String str2) {
        this.mobileKeyId = str;
        this.seosOid = str2;
    }

    @Deprecated(since = "7.0.0")
    public Long getEndpointId() {
        return endpointId;
    }

    public String getMobileKeyId() {
        return this.mobileKeyId;
    }

    public String getSeosOid() {
        return this.seosOid;
    }
}
