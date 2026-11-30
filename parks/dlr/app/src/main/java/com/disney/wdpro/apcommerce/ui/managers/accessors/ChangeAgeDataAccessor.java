package com.disney.wdpro.apcommerce.ui.managers.accessors;

import com.disney.wdpro.apcommerce.ui.model.Guest;
import com.disney.wdpro.midichlorian.annotations.UIEvent;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public interface ChangeAgeDataAccessor {
    Guest getGuestForChangeAge();

    void setNewBirthDate(Guest guest, String str);

    @UIEvent
    void updateFriendsAndFamily(Guest guest);
}
