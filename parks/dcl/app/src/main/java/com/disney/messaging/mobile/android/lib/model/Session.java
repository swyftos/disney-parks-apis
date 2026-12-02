package com.disney.messaging.mobile.android.lib.model;

import com.disney.messaging.mobile.android.lib.model.guest.impl.GuestImpl;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class Session {
    private Map<String, Object> domains = new HashMap();
    private GuestImpl guest;

    public void setGuest(GuestImpl guestImpl) {
        this.guest = guestImpl;
    }

    public GuestImpl getGuest() {
        return this.guest;
    }

    public String getExternalId() {
        return this.guest.getExternalId();
    }
}
