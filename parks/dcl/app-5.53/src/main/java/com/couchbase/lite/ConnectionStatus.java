package com.couchbase.lite;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ConnectionStatus {
    private final int activeConnections;
    private final int connections;

    public ConnectionStatus(int i, int i2) {
        this.connections = i;
        this.activeConnections = i2;
    }

    public int getConnectionCount() {
        return this.connections;
    }

    public int getActiveConnectionCount() {
        return this.activeConnections;
    }

    public String toString() {
        return "ConnectionStatus{" + this.connections + ", " + this.activeConnections + "}";
    }
}
