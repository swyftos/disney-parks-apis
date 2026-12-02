package com.disney.messaging.mobile.android.lib.service;

import com.disney.messaging.mobile.android.lib.manager.AutoGuestIdProvider;
import com.disney.messaging.mobile.android.lib.model.guest.Guest;
import com.disney.messaging.mobile.android.lib.webService.session.SessionHolder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
