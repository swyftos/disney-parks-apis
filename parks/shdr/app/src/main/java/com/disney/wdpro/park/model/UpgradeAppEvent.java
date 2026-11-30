package com.disney.wdpro.park.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class UpgradeAppEvent {
    public static final int ENTRY_HOMEPAGE = 0;
    public static final int ENTRY_ME = 1;
    public static final String UPGRADE_STICKY_EVENT = "UPGRADE_STICKY_EVENT";
    int entry;

    public int getEntry() {
        return this.entry;
    }

    public void setEntry(int i) {
        this.entry = i;
    }
}
