package com.go.disney.disneycruise.chat.data.remote.megalodon;

import com.go.disney.disneycruise.chat.data.database.entities.Contact;
import com.go.disney.disneycruise.onboard.remote.GetStateroomGuestsRequestBody;
import com.go.disney.disneycruise.onboard.remote.MessagesStatusBody;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public interface ChatMegalodonService {
    @POST
    Call<List<Contact>> getStateroomGuests(@Url String path, @Header("Authorization") String authorization, @Body GetStateroomGuestsRequestBody requestBody);

    @GET
    Call<Contact> lookupGuest(@Url String path, @Header("Authorization") String authorization);

    @POST
    Call<Void> updateMessagesStatus(@Url String path, @Header("Authorization") String authorization, @Body MessagesStatusBody messagesStatus);
}
