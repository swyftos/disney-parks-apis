package com.go.disney.disneycruise.chat.data.remote;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class UserDataValues {
    private final GuestData guestData;
    private final VoyageShipData voyageShipData;

    @Inject
    public UserDataValues(GuestData guestData, VoyageShipData voyageShipData) {
        this.guestData = guestData;
        this.voyageShipData = voyageShipData;
    }

    public String getUserLocalPart() {
        return String.valueOf(this.guestData.getChatNumber());
    }

    public String getOpenfireToken() {
        return this.guestData.getOpenfireToken();
    }

    public long getStateroom() {
        return this.guestData.getStateroom();
    }

    public long getGuestId() {
        return this.guestData.getGuestId();
    }

    public boolean isUserAuthenticated() {
        return this.guestData.isAuthenticated();
    }

    public boolean isUserDeactivated() {
        return this.guestData.isDeactivated();
    }

    public String getVoyageNumber() {
        return this.voyageShipData.getVoyageNumber();
    }

    public boolean isPrimary() {
        return this.guestData.isPrimary();
    }
}
