package com.disney.messaging.mobile.android.lib.manager;

import android.location.Location;
import com.disney.messaging.mobile.android.lib.model.guest.Guest;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public interface UmGuestManager {
    void bulkSubscribeDeliveryProfileToLists(String str, ArrayList<String> arrayList, Callback<Void> callback);

    void disableDeliveryProfileMembershipListForGuestId(String str, String str2, Callback<Void> callback);

    void disableProfile(String str, Callback<Void> callback);

    void enableDeliveryProfileMembershipListForGuestId(String str, String str2, Callback<Void> callback);

    void enableProfile(String str, Callback<Void> callback);

    void getGuest(Callback<Guest> callback);

    void registerGuest(Callback<Guest> callback);

    void registerGuestById(String str, Callback<Guest> callback);

    void registerGuestWithSwid(String str, Callback<Guest> callback);

    void selectGuest(String str, Callback<Guest> callback);

    void unsubscribeFromList(String str, Callback<Void> callback);

    void updateDeliveryProfileLocation(String str, Location location, Callback<Void> callback);
}
