package com.go.disney.disneycruise.chat.presentation.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.support.widget.ProgressWheel;
import com.go.disney.disneycruise.chat.R$id;
import com.go.disney.disneycruise.chat.R$layout;
import com.go.disney.disneycruise.chat.R$string;
import com.go.disney.disneycruise.chat.model.ChatItemMessage;
import disney.com.stickies.lib.EmoMain;
import java.util.List;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class SentMessageHolder extends RecyclerView.ViewHolder {
    private int contactListCount;
    private SentMessageListener listener;
    private ProgressWheel loader;
    private TextView messageState;
    private TextView messageText;
    private TextView messageWarning;

    public interface SentMessageListener {
        void onFailSentMessageClicked(ChatItemMessage message);
    }

    public SentMessageHolder(ViewGroup parent, int contactListCount, SentMessageListener listener) {
        super(LayoutInflater.from(parent.getContext()).inflate(R$layout.chat_sent_message_view, parent, false));
        this.messageText = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.message_text);
        this.messageState = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.message_state);
        this.messageWarning = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.fail_message_warning);
        this.loader = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.sending_message_loader);
        this.contactListCount = contactListCount;
        this.listener = listener;
    }

    public void bind(final ChatItemMessage item) {
        CharSequence message = item.getMessage();
        if (EmoMain.isInitialized() && EmoMain.hasEmosInCharSequence(item.getMessage())) {
            message = EmoMain.emoCodeToCharSequence(message, 0.7f);
        }
        this.messageText.setText(message);
        this.messageText.setImportantForAccessibility(1);
        this.messageWarning.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.ui.adapters.SentMessageHolder$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$bind$0(item, view);
            }
        });
        fetchMsgStatus(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$bind$0(ChatItemMessage chatItemMessage, View view) {
        this.listener.onFailSentMessageClicked(chatItemMessage);
    }

    private void fetchMsgStatus(ChatItemMessage message) {
        String string = "Delivered".equalsIgnoreCase(message.getMsnStatus()) ? ((RecyclerView.ViewHolder) this).itemView.getResources().getString(R$string.chat_message_status_delivered) : message.getMsnStatus();
        if ("Sending".equalsIgnoreCase(string)) {
            this.loader.setVisibility(0);
            this.messageState.setVisibility(8);
            this.messageWarning.setVisibility(8);
        } else {
            if ("Failed".equalsIgnoreCase(string)) {
                this.loader.setVisibility(8);
                this.messageState.setVisibility(8);
                this.messageWarning.setVisibility(0);
                this.messageText.setImportantForAccessibility(2);
                this.messageWarning.setContentDescription(((RecyclerView.ViewHolder) this).itemView.getResources().getString(R$string.accessibility_message_failed, message.getMessage()));
                return;
            }
            this.loader.setVisibility(8);
            this.messageState.setVisibility(0);
            this.messageWarning.setVisibility(8);
            if (Message.Type.chat.name().equals(message.getChatType())) {
                this.messageState.setText(string);
            } else {
                bindGroupMessageStatus(message);
            }
        }
    }

    private void bindGroupMessageStatus(ChatItemMessage message) {
        if (!CollectionsUtils.isNullOrEmpty(message.getReadByContactList()) && message.getReadByContactList().size() == this.contactListCount) {
            this.messageState.setText(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.chat_message_status_read_by_everyone));
            return;
        }
        if (!CollectionsUtils.isNullOrEmpty(message.getReadByContactList())) {
            this.messageState.setText(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.chat_message_status_read_by_format, buildNameList(message.getReadByContactList())));
            return;
        }
        if (!CollectionsUtils.isNullOrEmpty(message.getReceivedByContactList()) && message.getReceivedByContactList().size() == this.contactListCount) {
            this.messageState.setText(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.chat_message_status_received_by_everyone));
        } else if (!CollectionsUtils.isNullOrEmpty(message.getReceivedByContactList())) {
            this.messageState.setText(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.chat_message_status_received_by_format, buildNameList(message.getReceivedByContactList())));
        } else {
            this.messageState.setText(message.getMsnStatus());
        }
    }

    private String buildNameList(List<String> readByContactList) {
        StringBuilder sb = new StringBuilder();
        if (readByContactList.size() == 1) {
            sb.append(readByContactList.get(0));
        } else {
            for (int i = 0; i < readByContactList.size(); i++) {
                if (i > 0 && i == readByContactList.size() - 1) {
                    sb.append(" and ");
                    sb.append(readByContactList.get(i));
                } else {
                    sb.append(readByContactList.get(i));
                    if (i != readByContactList.size() - 2) {
                        sb.append(", ");
                    }
                }
            }
        }
        return sb.toString();
    }
}
