package com.go.disney.disneycruise.chat.presentation.ui.adapters;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.chat.model.ChatItemMessage;
import com.go.disney.disneycruise.chat.model.MessageType;
import com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.ComposingDotsMessageHolder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ChatComposeAdapter extends RecyclerView.Adapter {
    private List<ChatItemMessage> chatItemMessages = new ArrayList();
    private int contactListCount;
    private final ChatItemMessage dotsMessage;
    private SentMessageHolder.SentMessageListener listener;

    public ChatComposeAdapter(SentMessageHolder.SentMessageListener listener) {
        this.listener = listener;
        ChatItemMessage chatItemMessage = new ChatItemMessage();
        this.dotsMessage = chatItemMessage;
        chatItemMessage.setEventType(ViewType.CHAT_COMPOSING_DOTS.name());
    }

    public void setContactListCount(int contactListCount) {
        this.contactListCount = contactListCount;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        if (viewType == ViewType.CHAT_OWN_MESSAGE.ordinal()) {
            return new SentMessageHolder(parent, this.contactListCount, this.listener);
        }
        if (viewType == ViewType.CHAT_MESSAGE.ordinal()) {
            return new ReceivedMessageHolder(parent);
        }
        if (viewType == ViewType.CHAT_EVENT.ordinal()) {
            return new EventMessageHolder(parent);
        }
        if (viewType == ViewType.CHAT_COMPOSING_DOTS.ordinal()) {
            return new ComposingDotsMessageHolder(parent);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        ChatItemMessage chatItemMessage = this.chatItemMessages.get(position);
        if (holder.getItemViewType() == ViewType.CHAT_OWN_MESSAGE.ordinal()) {
            ((SentMessageHolder) holder).bind(chatItemMessage);
            return;
        }
        if (holder.getItemViewType() == ViewType.CHAT_MESSAGE.ordinal()) {
            ((ReceivedMessageHolder) holder).bind(chatItemMessage);
        } else if (holder.getItemViewType() == ViewType.CHAT_EVENT.ordinal()) {
            ((EventMessageHolder) holder).bind(chatItemMessage);
        } else if (holder.getItemViewType() == ViewType.CHAT_COMPOSING_DOTS.ordinal()) {
            ((ComposingDotsMessageHolder) holder).bind(chatItemMessage);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        ViewType viewType = ViewType.CHAT_COMPOSING_DOTS;
        if (viewType.name().equals(this.chatItemMessages.get(position).getEventType())) {
            return viewType.ordinal();
        }
        if (MessageType.MESSAGE.name().equals(this.chatItemMessages.get(position).getEventType())) {
            return this.chatItemMessages.get(position).isOwnMsn() ? ViewType.CHAT_OWN_MESSAGE.ordinal() : ViewType.CHAT_MESSAGE.ordinal();
        }
        return ViewType.CHAT_EVENT.ordinal();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.chatItemMessages.size();
    }

    public void setMessages(List<ChatItemMessage> chatItemMessages) {
        this.chatItemMessages = chatItemMessages;
        notifyDataSetChanged();
    }

    public void showComposingDots() {
        if (this.chatItemMessages.indexOf(this.dotsMessage) != -1) {
            return;
        }
        this.chatItemMessages.add(this.dotsMessage);
        notifyItemChanged(this.chatItemMessages.indexOf(this.dotsMessage));
    }

    public void hideComposingDots() {
        int iIndexOf = this.chatItemMessages.indexOf(this.dotsMessage);
        if (iIndexOf != -1) {
            this.chatItemMessages.remove(iIndexOf);
            notifyItemRemoved(iIndexOf);
        }
    }
}
