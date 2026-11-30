package com.go.disney.disneycruise.chat.presentation.ui.adapters;

import com.go.disney.disneycruise.chat.model.ChatGroupContactDetails;
import com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.ChatGroupContactDetailsDelegate;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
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
