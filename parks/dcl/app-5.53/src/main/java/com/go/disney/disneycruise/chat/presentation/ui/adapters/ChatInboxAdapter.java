package com.go.disney.disneycruise.chat.presentation.ui.adapters;

import com.go.disney.disneycruise.chat.model.ChatInboxContact;
import com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.ChatInboxContactDelegate;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatInboxAdapter extends MultiViewTypeAdapter {
    public ChatInboxAdapter(ChatInboxContactDelegate.OnConversationClickListener listener, ChatInboxContactDelegate.OnTitleTextViewListener onTitleTextViewListener) {
        putDelegate(ViewType.CHAT_INBOX_CONTACT.ordinal(), new ChatInboxContactDelegate(listener, onTitleTextViewListener));
    }

    public void setItems(List<ChatInboxContact> chatInboxContactList) {
        clearItemList();
        addItems(ViewType.CHAT_INBOX_CONTACT.ordinal(), chatInboxContactList);
    }
}
