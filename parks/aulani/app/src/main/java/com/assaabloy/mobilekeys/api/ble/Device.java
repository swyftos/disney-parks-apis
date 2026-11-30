package com.assaabloy.mobilekeys.api.ble;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class Device {
    private final String address;
    private String name;

    public Device(String str, String str2) {
        this.address = str;
        this.name = str2;
    }

    public String address() {
        return this.address;
    }

    public String getName() {
        return this.name;
    }

    protected void setName(String str) {
        this.name = str;
    }
}
