package com.neovisionaries.ws.client;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
class Address {
    private final String mHost;
    private final int mPort;
    private transient String mString;

    Address(String str, int i) {
        this.mHost = str;
        this.mPort = i;
    }

    String getHostname() {
        return this.mHost;
    }

    int getPort() {
        return this.mPort;
    }

    public String toString() {
        if (this.mString == null) {
            this.mString = String.format("%s:%d", this.mHost, Integer.valueOf(this.mPort));
        }
        return this.mString;
    }
}
