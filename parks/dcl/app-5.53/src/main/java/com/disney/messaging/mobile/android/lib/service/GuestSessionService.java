package com.disney.messaging.mobile.android.lib.service;

import com.disney.messaging.mobile.android.lib.manager.AutoGuestIdProvider;
import com.disney.messaging.mobile.android.lib.model.guest.Guest;
import com.disney.messaging.mobile.android.lib.webService.session.SessionHolder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class GuestSessionService {
    private AutoGuestIdProvider autoGuestIdProvider;
    private GuestService guestService;
    private SessionHolder sessionHolder;

    public GuestSessionService(GuestService guestService, AutoGuestIdProvider autoGuestIdProvider, SessionHolder sessionHolder) {
        this.guestService = guestService;
        this.autoGuestIdProvider = autoGuestIdProvider;
        this.sessionHolder = sessionHolder;
    }

    public Guest selectGuest(String str) {
        return this.guestService.getGuest(str, false);
    }

    public Guest getGuest() {
        return this.sessionHolder.getGuest();
    }

    public boolean hasSelectedGuest() {
        return this.sessionHolder.hasGuest();
    }
}
