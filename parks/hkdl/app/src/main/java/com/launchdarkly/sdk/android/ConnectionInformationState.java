package com.launchdarkly.sdk.android;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
class ConnectionInformationState implements ConnectionInformation {
    private ConnectionInformation.ConnectionMode connectionMode;
    private Long lastFailedConnection;
    private LDFailure lastFailure;
    private Long lastSuccessfulConnection;

    ConnectionInformationState() {
    }

    @Override // com.launchdarkly.sdk.android.ConnectionInformation
    public Long a() {
        return this.lastFailedConnection;
    }

    @Override // com.launchdarkly.sdk.android.ConnectionInformation
    public Long b() {
        return this.lastSuccessfulConnection;
    }

    @Override // com.launchdarkly.sdk.android.ConnectionInformation
    public LDFailure c() {
        return this.lastFailure;
    }

    public ConnectionInformation.ConnectionMode d() {
        return this.connectionMode;
    }

    void e(ConnectionInformation.ConnectionMode connectionMode) {
        this.connectionMode = connectionMode;
    }

    void f(Long l) {
        this.lastFailedConnection = l;
    }

    void g(LDFailure lDFailure) {
        this.lastFailure = lDFailure;
    }

    void h(Long l) {
        this.lastSuccessfulConnection = l;
    }
}
