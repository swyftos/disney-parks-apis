package com.couchbase.lite;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class ConnectionStatus {
    private final int activeConnections;
    private final int connections;

    public ConnectionStatus(int i, int i2) {
        this.connections = i;
        this.activeConnections = i2;
    }

    public int getActiveConnectionCount() {
        return this.activeConnections;
    }

    public int getConnectionCount() {
        return this.connections;
    }

    public String toString() {
        return "ConnectionStatus{" + this.connections + ", " + this.activeConnections + "}";
    }
}
