package com.disney.wdpro.popup.events;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class TabSelectedEvent {
    private int newPos;
    private int oldPos;

    public TabSelectedEvent(int i, int i2) {
        this.oldPos = i;
        this.newPos = i2;
    }

    public int getNewPos() {
        return this.newPos;
    }

    public int getOldPos() {
        return this.oldPos;
    }
}
