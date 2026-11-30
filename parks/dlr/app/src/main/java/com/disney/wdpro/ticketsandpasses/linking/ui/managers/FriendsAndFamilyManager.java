package com.disney.wdpro.ticketsandpasses.linking.ui.managers;

import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.service.model.fnf.Friend;
import com.disney.wdpro.ticketsandpasses.linking.data.ResponseEvent;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public interface FriendsAndFamilyManager {

    public static final class RetrieveManagedGuestsEvent extends ResponseEvent<List<Friend>> {
        public RetrieveManagedGuestsEvent() {
        }

        public List<Friend> getManagedGuests() {
            return getPayload();
        }

        public RetrieveManagedGuestsEvent(List<Friend> list) {
            setResult(list);
        }

        public RetrieveManagedGuestsEvent(String str) {
            setException(new Throwable(str));
        }
    }

    @UIEvent
    CreateManagedGuestEvent createManagedGuest(String str, Friend friend);

    RetrieveFriendsAndFamilyEvent retrieveFriendsAndFamily(String str);

    @UIEvent
    RetrieveManagedGuestsEvent retrieveManagedGuests(String str);

    public static final class CreateManagedGuestEvent extends ResponseEvent<Boolean> {
        public CreateManagedGuestEvent(boolean z) {
            setResult(z);
        }

        public boolean isCreationSuccessful() {
            return getPayload().booleanValue();
        }

        public CreateManagedGuestEvent(String str) {
            setException(new Throwable(str));
        }
    }

    public static final class RetrieveFriendsAndFamilyEvent extends ResponseEvent<List<Friend>> {
        public RetrieveFriendsAndFamilyEvent(List<Friend> list) {
            setResult(list);
        }

        public List<Friend> getManagedGuests() {
            return getPayload();
        }

        public RetrieveFriendsAndFamilyEvent(Throwable th) {
            setException(th);
        }
    }
}
