package com.go.disney.disneycruise.chat.presentation.ui.adapters;

import com.go.disney.disneycruise.chat.model.ChatGroupContactDetails;
import com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.ChatGroupContactDetailsDelegate;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatGroupContactDetailsAdapter extends MultiViewTypeAdapter {
    private final ChatGroupContactDetailsDelegate chatGroupContactDetailsDelegate;

    public ChatGroupContactDetailsAdapter() {
        ChatGroupContactDetailsDelegate chatGroupContactDetailsDelegate = new ChatGroupContactDetailsDelegate();
        this.chatGroupContactDetailsDelegate = chatGroupContactDetailsDelegate;
        putDelegate(ViewType.CHAT_GROUP_CONTACT_DETAILS.ordinal(), chatGroupContactDetailsDelegate);
    }

    public void setItems(Set<ChatGroupContactDetails> chatGroupContactDetails) {
        clearItemList();
        this.chatGroupContactDetailsDelegate.setListSize(chatGroupContactDetails.size());
        addItems(ViewType.CHAT_GROUP_CONTACT_DETAILS.ordinal(), new ArrayList(chatGroupContactDetails));
    }
}
