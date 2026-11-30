package com.go.disney.disneycruise.chat.presentation.ui.adapters;

import com.go.disney.disneycruise.chat.model.ChatInboxContact;
import com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.ChatInboxContactDelegate;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ChatInboxAdapter extends MultiViewTypeAdapter {
    public ChatInboxAdapter(ChatInboxContactDelegate.OnConversationClickListener listener, ChatInboxContactDelegate.OnTitleTextViewListener onTitleTextViewListener) {
        putDelegate(ViewType.CHAT_INBOX_CONTACT.ordinal(), new ChatInboxContactDelegate(listener, onTitleTextViewListener));
    }

    public void setItems(List<ChatInboxContact> chatInboxContactList) {
        clearItemList();
        addItems(ViewType.CHAT_INBOX_CONTACT.ordinal(), chatInboxContactList);
    }
}
