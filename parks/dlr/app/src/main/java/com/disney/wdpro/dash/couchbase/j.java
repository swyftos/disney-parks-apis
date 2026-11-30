package com.disney.wdpro.dash.couchbase;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public interface j {
    default String getPrivateSessionUrl() {
        return "";
    }

    default String getPrivateSyncGatewayUrl() {
        return "";
    }

    default String getSemiPrivateSyncGatewayPass() {
        return "";
    }

    default String getSemiPrivateSyncGatewayUrl() {
        return "";
    }

    default String getSemiPrivateSyncGatewayUser() {
        return "";
    }

    String getSyncGatewayDBSuffix();

    String getSyncGatewayPass();

    String getSyncGatewayUrl();

    String getSyncGatewayUser();
}
