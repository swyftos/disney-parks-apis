package com.go.disney.disneycruise.chat.data.remote.megalodon;

import com.couchbase.lite.internal.replicator.AbstractCBLWebSocket;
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

/* JADX INFO: loaded from: classes5.dex */
public interface ChatMegalodonService {
    @POST
    Call<List<Contact>> getStateroomGuests(@Url String path, @Header(AbstractCBLWebSocket.HEADER_AUTH) String authorization, @Body GetStateroomGuestsRequestBody requestBody);

    @GET
    Call<Contact> lookupGuest(@Url String path, @Header(AbstractCBLWebSocket.HEADER_AUTH) String authorization);

    @POST
    Call<Void> updateMessagesStatus(@Url String path, @Header(AbstractCBLWebSocket.HEADER_AUTH) String authorization, @Body MessagesStatusBody messagesStatus);
}
