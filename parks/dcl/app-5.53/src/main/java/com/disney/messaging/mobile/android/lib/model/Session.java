package com.disney.messaging.mobile.android.lib.model;

import com.disney.messaging.mobile.android.lib.model.guest.impl.GuestImpl;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
