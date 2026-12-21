package com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.R;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.chat.ChatContactType;
import com.go.disney.disneycruise.chat.R$id;
import com.go.disney.disneycruise.chat.R$layout;
import com.go.disney.disneycruise.chat.R$string;
import com.go.disney.disneycruise.chat.model.ChatInboxContact;
import com.go.disney.disneycruise.chat.model.WorkgroupState;
import com.go.disney.disneycruise.chat.presentation.views.ChatContactEllipsizeTextView;
import com.go.disney.disneycruise.chat.utils.ChatUtils;
import com.go.disney.disneycruise.chat.utils.HtmlHelper;
import com.go.disney.disneycruise.onboard.data.guest.model.AccountStatus;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.DateUtils;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import java.util.Map;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatInboxContactDelegate implements Delegate<ViewHolder, ChatInboxContact> {
    private OnConversationClickListener listener;
    private OnTitleTextViewListener onTitleTextViewListener;

    public interface OnConversationClickListener {
        void onConversationClicked(ChatInboxContact chatInboxContact);

        void onConversationLongClicked(ChatInboxContact chatInboxContact);

        void onUnAuthorizedMinorConversationClicked(ChatInboxContact chatInboxContact);
    }

    public interface OnTitleTextViewListener {
        void onSetTitleTextException(StringIndexOutOfBoundsException exception, Map<String, Object> attributes);
    }

    public ChatInboxContactDelegate(OnConversationClickListener listener, OnTitleTextViewListener onTitleTextViewListener) {
        this.listener = listener;
        this.onTitleTextViewListener = onTitleTextViewListener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, ChatInboxContact chatInboxContact) {
        holder.bind(chatInboxContact);
    }

    public class ViewHolder extends RecyclerView.ViewHolder implements ChatContactEllipsizeTextView.OnChatContactEllipsizeTextViewListener {
        private TextView descriptionTextView;
        private TextView systemMessageIcon;
        private TextView timeTextView;
        private ChatContactEllipsizeTextView titleTextView;
        private ImageView unreadMessagesIcon;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R$layout.view_chat_inbox_contact_delegate, parent, false));
            this.unreadMessagesIcon = (ImageView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.unread_messages_icon);
            this.systemMessageIcon = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.system_message_icon);
            ChatContactEllipsizeTextView chatContactEllipsizeTextView = (ChatContactEllipsizeTextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.title_text_view);
            this.titleTextView = chatContactEllipsizeTextView;
            chatContactEllipsizeTextView.setChatContactEllipsizeTextViewListener(this);
            this.timeTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.time_text_view);
            this.descriptionTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.pin_description_text_view);
        }

        public void bind(final ChatInboxContact chatInboxContact) {
            resetViews();
            if (chatInboxContact.getChatConversationStatus()) {
                if (ChatContactType.SYSTEM.getType().equals(chatInboxContact.getContactType())) {
                    bindSystemConversation(chatInboxContact);
                    return;
                } else if (ChatContactType.GUEST.getType().equals(chatInboxContact.getContactType())) {
                    bindDefaultConversation(chatInboxContact);
                    return;
                } else {
                    if (ChatContactType.HELP_DESK.getType().equals(chatInboxContact.getContactType())) {
                        bindHelpDeskConversation(chatInboxContact);
                        return;
                    }
                    return;
                }
            }
            if (Message.Type.groupchat.name().equals(chatInboxContact.getConversationType())) {
                bindNotInGroupConversation(chatInboxContact);
                return;
            }
            if (chatInboxContact.getContactBlocked()) {
                bindBlockedConversation(chatInboxContact);
            } else if (!chatInboxContact.getCoppaRestricted() || (chatInboxContact.getCoppaRestricted() && !chatInboxContact.getGuestPrimary())) {
                bindNotJoinedToChatConversation(chatInboxContact);
            } else {
                bindNoPermissionGivenConversation(chatInboxContact);
            }
        }

        private void resetViews() {
            this.unreadMessagesIcon.setVisibility(4);
            this.systemMessageIcon.setVisibility(8);
            this.timeTextView.setVisibility(8);
            ChatInboxContactDelegate.this.removeClickListener(((RecyclerView.ViewHolder) this).itemView);
            ChatInboxContactDelegate.this.removeLongClickListener(((RecyclerView.ViewHolder) this).itemView);
        }

        private void bindSystemConversation(ChatInboxContact chatInboxContact) {
            bindTitle(chatInboxContact);
            formatTitleAsSystemMessage();
            bindDescription(chatInboxContact);
            formatDescriptionAsEnabled();
            bindTime(chatInboxContact);
            bindUnreadMessagesIndicator(chatInboxContact);
            ChatInboxContactDelegate.this.addClickListener(((RecyclerView.ViewHolder) this).itemView, chatInboxContact);
            initSystemConversationAccessibility(chatInboxContact);
            ((RecyclerView.ViewHolder) this).itemView.setEnabled(true);
        }

        private void initSystemConversationAccessibility(ChatInboxContact chatInboxContact) {
            String string = chatInboxContact.getContactList().toString();
            View view = ((RecyclerView.ViewHolder) this).itemView;
            view.setContentDescription(view.getContext().getString(R$string.accessibility_chat_inbox_contact_system, string, this.timeTextView.getText(), chatInboxContact.getMessageBody()));
        }

        private void bindDefaultConversation(ChatInboxContact chatInboxContact) {
            bindTitle(chatInboxContact);
            formatTitleAsDefaultEnabled();
            bindDescription(chatInboxContact);
            formatDescriptionAsEnabled();
            bindTime(chatInboxContact);
            bindUnreadMessagesIndicator(chatInboxContact);
            ChatInboxContactDelegate.this.addClickListener(((RecyclerView.ViewHolder) this).itemView, chatInboxContact);
            ChatInboxContactDelegate.this.addLongClickListener(((RecyclerView.ViewHolder) this).itemView, chatInboxContact);
            initDefaultConversationAccessibility(chatInboxContact);
            ((RecyclerView.ViewHolder) this).itemView.setEnabled(true);
        }

        private void initDefaultConversationAccessibility(ChatInboxContact chatInboxContact) {
            String string = chatInboxContact.getContactList().toString();
            if (!hasMessages(chatInboxContact)) {
                View view = ((RecyclerView.ViewHolder) this).itemView;
                view.setContentDescription(view.getContext().getString(R$string.accessibility_chat_inbox_contact_start_chatting, string));
            } else if (lastMessageSendingOrFailed(chatInboxContact)) {
                View view2 = ((RecyclerView.ViewHolder) this).itemView;
                view2.setContentDescription(view2.getContext().getString(R$string.accessibility_chat_inbox_message_not_sent, string, chatInboxContact.getMessageBody(), this.timeTextView.getText()));
            } else if (isGroupChat(chatInboxContact)) {
                View view3 = ((RecyclerView.ViewHolder) this).itemView;
                view3.setContentDescription(view3.getContext().getString(R$string.accessibility_chat_inbox_group, string, chatInboxContact.getMessageBody(), this.timeTextView.getText()));
            } else {
                View view4 = ((RecyclerView.ViewHolder) this).itemView;
                view4.setContentDescription(view4.getContext().getString(R$string.accessibility_chat_inbox_contact, string, chatInboxContact.getMessageBody(), this.timeTextView.getText()));
            }
        }

        private void bindNotInGroupConversation(ChatInboxContact chatInboxContact) {
            bindTitle(chatInboxContact);
            formatTitleAsDefaultDisabled();
            this.descriptionTextView.setText(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.chat_inbox_left_group_message));
            formatDescriptionAsDisabled();
            ChatInboxContactDelegate.this.addClickListener(((RecyclerView.ViewHolder) this).itemView, chatInboxContact);
            ChatInboxContactDelegate.this.addLongClickListener(((RecyclerView.ViewHolder) this).itemView, chatInboxContact);
            initNotInGroupConversationAccessibility(chatInboxContact);
            ((RecyclerView.ViewHolder) this).itemView.setEnabled(true);
        }

        private void initNotInGroupConversationAccessibility(ChatInboxContact chatInboxContact) {
            String string = chatInboxContact.getContactList().toString();
            View view = ((RecyclerView.ViewHolder) this).itemView;
            view.setContentDescription(view.getContext().getString(R$string.accessibility_chat_inbox_group_not_in_group, string, ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.chat_inbox_left_group_message)));
        }

        private void bindNotJoinedToChatConversation(ChatInboxContact chatInboxContact) {
            bindTitle(chatInboxContact);
            formatTitleAsDefaultDisabled();
            this.descriptionTextView.setText(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.chat_inbox_not_joined_contact_message));
            formatDescriptionAsDisabled();
            initNotJoinedToChatConversationAccessibility(chatInboxContact);
            ((RecyclerView.ViewHolder) this).itemView.setEnabled(false);
        }

        private void initNotJoinedToChatConversationAccessibility(ChatInboxContact chatInboxContact) {
            String string = chatInboxContact.getContactList().toString();
            View view = ((RecyclerView.ViewHolder) this).itemView;
            view.setContentDescription(view.getContext().getString(R$string.accessibility_chat_inbox_contact_not_joined_chat, string));
        }

        private void bindNoPermissionGivenConversation(ChatInboxContact chatInboxContact) {
            bindTitle(chatInboxContact);
            formatTitleAsDefaultDisabled();
            this.descriptionTextView.setText(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.chat_inbox_coppa_restricted_inactive_contact_message));
            formatDescriptionAsDisabled();
            if (AccountStatus.NOT_ACTIVATED.getAccountStatus().equals(chatInboxContact.getContactStatus())) {
                ChatInboxContactDelegate.this.addUnAuthorizedMinorClickListener(((RecyclerView.ViewHolder) this).itemView, chatInboxContact);
            } else {
                ChatInboxContactDelegate.this.addClickListener(((RecyclerView.ViewHolder) this).itemView, chatInboxContact);
            }
            initNoPermissionGivenConversationAccessibility(chatInboxContact);
            ((RecyclerView.ViewHolder) this).itemView.setEnabled(true);
        }

        private void initNoPermissionGivenConversationAccessibility(ChatInboxContact chatInboxContact) {
            String string = chatInboxContact.getContactList().toString();
            View view = ((RecyclerView.ViewHolder) this).itemView;
            view.setContentDescription(view.getContext().getString(R$string.accessibility_chat_inbox_contact_no_permission_given, string));
        }

        private void bindBlockedConversation(ChatInboxContact chatInboxContact) {
            bindTitle(chatInboxContact);
            formatTitleAsDefaultDisabled();
            this.descriptionTextView.setText(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.chat_inbox_blocked_contact_message));
            formatDescriptionAsDisabled();
            ChatInboxContactDelegate.this.addClickListener(((RecyclerView.ViewHolder) this).itemView, chatInboxContact);
            ChatInboxContactDelegate.this.addLongClickListener(((RecyclerView.ViewHolder) this).itemView, chatInboxContact);
            ((RecyclerView.ViewHolder) this).itemView.setEnabled(true);
        }

        private void bindHelpDeskConversation(ChatInboxContact chatInboxContact) {
            chatInboxContact.setContactList(chatInboxContact.getContactList().subList(0, 1));
            bindTitle(chatInboxContact);
            formatTitleAsSystemMessage();
            bindDescription(chatInboxContact);
            formatDescriptionAsEnabled();
            bindTime(chatInboxContact);
            bindUnreadMessagesIndicator(chatInboxContact);
            ChatInboxContactDelegate.this.addClickListener(((RecyclerView.ViewHolder) this).itemView, chatInboxContact);
            ((RecyclerView.ViewHolder) this).itemView.setEnabled(true);
        }

        private void formatTitleAsSystemMessage() {
            this.systemMessageIcon.setVisibility(0);
            TextViewCompat.setTextAppearance(this.titleTextView, R$style.TextAppearance_LuxLite_C_4_DB);
        }

        private void formatTitleAsDefaultEnabled() {
            TextViewCompat.setTextAppearance(this.titleTextView, R$style.TextAppearance_LuxLite_C_4_DB);
        }

        private void formatTitleAsDefaultDisabled() {
            TextViewCompat.setTextAppearance(this.titleTextView, R$style.TextAppearance_LuxLite_C_4_IG);
        }

        private void formatDescriptionAsEnabled() {
            this.descriptionTextView.setTextColor(ContextCompat.getColor(((RecyclerView.ViewHolder) this).itemView.getContext(), R.color.snowball_selected_grey));
        }

        private void formatDescriptionAsDisabled() {
            this.descriptionTextView.setTextColor(ContextCompat.getColor(((RecyclerView.ViewHolder) this).itemView.getContext(), R.color.snowball_default_grey));
        }

        private void bindTitle(ChatInboxContact chatInboxContact) {
            this.titleTextView.setContactList(chatInboxContact.getContactList());
        }

        private void bindDescription(ChatInboxContact chatInboxContact) {
            if (WorkgroupState.IN_QUEUE.name() == chatInboxContact.getWorkgroupState()) {
                this.descriptionTextView.setText(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.chat_inbox_workgroup_waiting_in_queue));
            } else {
                if (TextUtils.isEmpty(chatInboxContact.getMessageBody())) {
                    this.descriptionTextView.setText(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.chat_inbox_active_contact_message));
                    return;
                }
                this.descriptionTextView.setText(ChatUtils.parseEmojis(((RecyclerView.ViewHolder) this).itemView.getContext(), HtmlHelper.processHtml(chatInboxContact.getMessageBody())));
            }
        }

        private void bindUnreadMessagesIndicator(ChatInboxContact chatInboxContact) {
            if (TextUtils.isEmpty(chatInboxContact.getMessageBody()) || chatInboxContact.getOwnMessage() || "Read".equalsIgnoreCase(chatInboxContact.getMessageStatus())) {
                return;
            }
            this.unreadMessagesIcon.setVisibility(0);
            TextViewCompat.setTextAppearance(this.titleTextView, R$style.TextAppearance_LuxLite_C_1_DB);
        }

        private void bindTime(ChatInboxContact chatInboxContact) {
            if (WorkgroupState.IN_QUEUE.name() == chatInboxContact.getWorkgroupState()) {
                this.timeTextView.setVisibility(4);
                return;
            }
            if (TextUtils.isEmpty(chatInboxContact.getMessageBody())) {
                return;
            }
            if ("Sending".equalsIgnoreCase(chatInboxContact.getMessageStatus())) {
                this.timeTextView.setText(chatInboxContact.getMessageStatus());
            } else if ("Failed".equalsIgnoreCase(chatInboxContact.getMessageStatus())) {
                this.timeTextView.setText(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.chat_inbox_failed_status));
            } else {
                bindDate(chatInboxContact);
            }
            this.timeTextView.setVisibility(0);
        }

        private void bindDate(ChatInboxContact chatInboxContact) {
            String displayDateTiny;
            if (chatInboxContact.getTimestamp() == null) {
                return;
            }
            Date dateAddTimeToCurrentDate = OnBoardDateUtils.addTimeToCurrentDate(Duration.between(OnBoardDateUtils.getCurrentDate().toInstant(), Instant.ofEpochMilli(chatInboxContact.getTimestamp().longValue())).toMillis());
            if (OnBoardDateUtils.isToday(dateAddTimeToCurrentDate)) {
                displayDateTiny = DateUtils.format12HourTime(dateAddTimeToCurrentDate);
            } else if (OnBoardDateUtils.isSameWeek(dateAddTimeToCurrentDate, OnBoardDateUtils.getCurrentDate())) {
                displayDateTiny = DateUtils.format12HourDayTime(dateAddTimeToCurrentDate);
            } else {
                displayDateTiny = DateUtils.formatDisplayDateTiny(dateAddTimeToCurrentDate);
            }
            this.timeTextView.setText(displayDateTiny);
        }

        private boolean hasMessages(ChatInboxContact chatInboxContact) {
            return !TextUtils.isEmpty(chatInboxContact.getMessageBody());
        }

        private boolean isGroupChat(ChatInboxContact chatInboxContact) {
            return Message.Type.groupchat.name().equals(chatInboxContact.getConversationType());
        }

        private boolean lastMessageSendingOrFailed(ChatInboxContact chatInboxContact) {
            return "Sending".equalsIgnoreCase(chatInboxContact.getMessageStatus()) || "Failed".equalsIgnoreCase(chatInboxContact.getMessageStatus());
        }

        @Override // com.go.disney.disneycruise.chat.presentation.views.ChatContactEllipsizeTextView.OnChatContactEllipsizeTextViewListener
        public void onBuildTextException(StringIndexOutOfBoundsException exception, Map<String, Object> attributes) {
            ChatInboxContactDelegate.this.onTitleTextViewListener.onSetTitleTextException(exception, attributes);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addClickListener(View itemView, final ChatInboxContact chatInboxContact) {
        itemView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.ChatInboxContactDelegate$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$addClickListener$0(chatInboxContact, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addClickListener$0(ChatInboxContact chatInboxContact, View view) {
        OnConversationClickListener onConversationClickListener = this.listener;
        if (onConversationClickListener != null) {
            onConversationClickListener.onConversationClicked(chatInboxContact);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeClickListener(View itemView) {
        itemView.setOnClickListener(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addLongClickListener(View itemView, final ChatInboxContact chatInboxContact) {
        itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.ChatInboxContactDelegate$$ExternalSyntheticLambda2
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return this.f$0.lambda$addLongClickListener$1(chatInboxContact, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$addLongClickListener$1(ChatInboxContact chatInboxContact, View view) {
        OnConversationClickListener onConversationClickListener = this.listener;
        if (onConversationClickListener == null) {
            return true;
        }
        onConversationClickListener.onConversationLongClicked(chatInboxContact);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addUnAuthorizedMinorClickListener(View itemView, final ChatInboxContact chatInboxContact) {
        itemView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.ChatInboxContactDelegate$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$addUnAuthorizedMinorClickListener$2(chatInboxContact, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addUnAuthorizedMinorClickListener$2(ChatInboxContact chatInboxContact, View view) {
        OnConversationClickListener onConversationClickListener = this.listener;
        if (onConversationClickListener != null) {
            onConversationClickListener.onUnAuthorizedMinorConversationClicked(chatInboxContact);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeLongClickListener(View itemView) {
        itemView.setOnLongClickListener(null);
    }
}
