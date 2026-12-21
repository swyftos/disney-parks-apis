package com.disney.messaging.mobile.android.lib.webService.session;

import com.disney.messaging.mobile.android.lib.model.Session;
import com.disney.messaging.mobile.android.lib.model.guest.impl.GuestImpl;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class SessionHolder {
    private String etag;
    private Session session = new Session();
    public AtomicBoolean etagChanged = new AtomicBoolean(false);
    public long lastUpdate = 0;

    public void holdGuest(GuestImpl guestImpl, String str) {
        markLastUpdate();
        this.etag = str;
        this.session.setGuest(guestImpl);
    }

    public void setEtag(String str) {
        this.etag = str;
    }

    public String getEtag() {
        return this.etag;
    }

    public GuestImpl getGuest() {
        checkIfGuestIsSelected();
        return this.session.getGuest();
    }

    public String getExternalId() {
        checkIfGuestIsSelected();
        return this.session.getExternalId();
    }

    private void checkIfGuestIsSelected() {
        if (!hasGuest()) {
            throw new NoSessionException();
        }
    }

    public boolean hasGuest() {
        return this.session.getGuest() != null;
    }

    public long getLastUpdate() {
        return this.lastUpdate;
    }

    public void markLastUpdate() {
        this.lastUpdate = System.currentTimeMillis();
    }
}
