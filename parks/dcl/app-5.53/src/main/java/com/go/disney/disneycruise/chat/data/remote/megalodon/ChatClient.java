package com.go.disney.disneycruise.chat.data.remote.megalodon;

import android.text.TextUtils;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.data.database.entities.Contact;
import com.go.disney.disneycruise.chat.presentation.ui.vo.ChatUnreadMessage;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.remote.GetStateroomGuestsRequestBody;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import com.go.disney.disneycruise.onboard.remote.MessageStatus;
import com.go.disney.disneycruise.onboard.remote.MessagesStatusBody;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.remote.RestUtils;
import com.go.disney.disneycruise.util.DateUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatClient {
    private final ConfigBaseProxy configBaseProxy;
    private final GuestData guestData;
    private final RemoteConfig remoteConfig;
    private final RetrofitHelper retrofitHelper;

    @Inject
    public ChatClient(RemoteConfig remoteConfig, ConfigBaseProxy configBaseProxy, RetrofitHelper retrofitHelper, GuestData guestData) {
        this.remoteConfig = remoteConfig;
        this.configBaseProxy = configBaseProxy;
        this.retrofitHelper = retrofitHelper;
        this.guestData = guestData;
    }

    public Response<Contact> lookupGuest(String voyageNumber, String chatNumber) throws IOException {
        if (TextUtils.isDigitsOnly(chatNumber) && chatNumber.length() == this.remoteConfig.getChatNumberLength()) {
            return ((ChatMegalodonService) this.retrofitHelper.createService(this.configBaseProxy.getGuestBaseUrl(), ChatMegalodonService.class)).lookupGuest(String.format(Locale.getDefault(), "%s/%s/%s/data", this.remoteConfig.getChatGuestEndpointPath(), chatNumber, voyageNumber), RestUtils.getAuthorizationHeaderValue(this.guestData.getToken())).execute();
        }
        return Response.error(Constants.STICKY_HEADER_DURATION, ResponseBody.create("{}", (MediaType) null));
    }

    public Response<List<Contact>> getStateroomGuests(String voyageNumber, long guestId, long stateroom) throws IOException {
        return ((ChatMegalodonService) this.retrofitHelper.createService(this.configBaseProxy.getGuestBaseUrl(), ChatMegalodonService.class)).getStateroomGuests(this.remoteConfig.getChatStateroomGuestsEndpointPath(), RestUtils.getAuthorizationHeaderValue(this.guestData.getToken()), new GetStateroomGuestsRequestBody(voyageNumber, stateroom, guestId)).execute();
    }

    public void updateMessagesStatus(ChatUnreadMessage unreadMessage, String status, final MegalodonCallback<Void> callback) {
        ChatMegalodonService chatMegalodonService = (ChatMegalodonService) this.retrofitHelper.createService(this.configBaseProxy.getShipboardSvcBaseUrl(), ChatMegalodonService.class);
        String strReplaceGuestIdPlaceholderWithActualId = RestUtils.replaceGuestIdPlaceholderWithActualId(this.remoteConfig.getUpdateMessagesStatusEndpointPath(), String.valueOf(this.guestData.getGuestId()));
        if (strReplaceGuestIdPlaceholderWithActualId != null) {
            chatMegalodonService.updateMessagesStatus(strReplaceGuestIdPlaceholderWithActualId, RestUtils.getAuthorizationHeaderValue(this.guestData.getToken()), parseMessagesStatusBody(unreadMessage, status)).enqueue(callback);
        } else {
            callback.onFailure(new IllegalStateException("There is no authenticated user"));
        }
    }

    private MessagesStatusBody parseMessagesStatusBody(ChatUnreadMessage chatUnreadMessage, String status) {
        String localDateTimeUTC = DateUtils.formatLocalDateTimeUTC(new Date(chatUnreadMessage.getTimestamp()));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MessageStatus(chatUnreadMessage.getId(), chatUnreadMessage.getChatId(), chatUnreadMessage.getReceiverChatId(), localDateTimeUTC, status));
        return new MessagesStatusBody(arrayList);
    }
}
