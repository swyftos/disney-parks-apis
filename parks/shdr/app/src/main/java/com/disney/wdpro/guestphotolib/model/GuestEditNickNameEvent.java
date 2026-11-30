package com.disney.wdpro.guestphotolib.model;

import com.disney.wdpro.profile_ui.manager.ResponseEvent;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class GuestEditNickNameEvent extends ResponseEvent {
    private boolean isDirtyData;

    public GuestEditNickNameEvent(boolean z) {
        this.isDirtyData = z;
    }

    public boolean isDirtyData() {
        return this.isDirtyData;
    }
}
