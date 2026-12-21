package com.go.disney.disneycruise.chat.data.repository.Sources;

import com.go.disney.disneycruise.chat.data.database.entities.Contact;
import com.go.disney.disneycruise.chat.data.remote.UserDataValues;
import com.go.disney.disneycruise.chat.data.remote.megalodon.ChatClient;
import com.go.disney.disneycruise.onboard.model.MinorStateroomGuestPin;
import com.go.disney.disneycruise.onboard.remote.GuestApiClient;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import java.io.IOException;
import java.util.List;
import javax.inject.Inject;
import retrofit2.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ContactRemoteDataSource {
    private final ChatClient chatClient;
    private final GuestApiClient guestApiClient;
    private final UserDataValues userDataValues;

    @Inject
    public ContactRemoteDataSource(ChatClient chatClient, GuestApiClient guestApiClient, UserDataValues userDataValues) {
        this.chatClient = chatClient;
        this.guestApiClient = guestApiClient;
        this.userDataValues = userDataValues;
    }

    public Response<Contact> searchRemoteContact(String input) throws IOException {
        return this.chatClient.lookupGuest(this.userDataValues.getVoyageNumber(), input);
    }

    public Response<List<Contact>> getStateroomGuests() throws IOException {
        return this.chatClient.getStateroomGuests(this.userDataValues.getVoyageNumber(), this.userDataValues.getGuestId(), this.userDataValues.getStateroom());
    }

    public Response<Contact> lookupGuest(String voyageNumber, String chatNumber) throws IOException {
        return this.chatClient.lookupGuest(voyageNumber, chatNumber);
    }

    public void deactivateGuest(long pinGuestId, MegalodonCallback<MinorStateroomGuestPin> callback) {
        this.guestApiClient.deactivatePermissionPin(this.userDataValues.getVoyageNumber(), this.userDataValues.getGuestId(), String.valueOf(pinGuestId), callback);
    }

    public void requestNewGuestPin(long pinGuestId, MegalodonCallback<MinorStateroomGuestPin> callback) {
        this.guestApiClient.requestPermissionPin(this.userDataValues.getVoyageNumber(), this.userDataValues.getGuestId(), String.valueOf(pinGuestId), callback);
    }

    public void updateNickname(String voyageNumber, long guestId, String nickname, MegalodonCallback<Void> callback) {
        this.guestApiClient.updateGuest(voyageNumber, guestId, nickname, callback);
    }
}
