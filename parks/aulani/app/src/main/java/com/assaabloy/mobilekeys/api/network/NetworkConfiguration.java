package com.assaabloy.mobilekeys.api.network;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class NetworkConfiguration implements NetworkParameters {
    private static final int DEFAULT_CONNECTION_TIMEOUT = 1000;
    private static final int DEFAULT_PACKET_TIMEOUT = 500;
    private final int connectionTimeout;
    private final int packetTimeout;

    public static class Builder {
        private int connectionTimeout = 1000;
        private int packetTimeout = 500;

        public NetworkConfiguration build() {
            return new NetworkConfiguration(this.connectionTimeout, this.packetTimeout);
        }

        public Builder setConnectionTimeout(int i) {
            this.connectionTimeout = i;
            return this;
        }

        public Builder setPacketTimeout(int i) {
            this.packetTimeout = i;
            return this;
        }
    }

    NetworkConfiguration(int i, int i2) {
        this.connectionTimeout = i;
        this.packetTimeout = i2;
    }

    @Override // com.assaabloy.mobilekeys.api.network.NetworkParameters
    public int connectionTimeout() {
        return this.connectionTimeout;
    }

    @Override // com.assaabloy.mobilekeys.api.network.NetworkParameters
    public int packetTimeout() {
        return this.packetTimeout;
    }
}
