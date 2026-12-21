package com.go.disney.disneycruise.chat.presentation.fragments;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import androidx.lifecycle.ViewModelProviders;
import com.go.disney.disneycruise.app.DclDialogFragment;
import com.go.disney.disneycruise.chat.R$array;
import com.go.disney.disneycruise.chat.R$string;
import com.go.disney.disneycruise.chat.di.ChatComponentProvider;
import com.go.disney.disneycruise.chat.model.ChatInboxContact;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatGroupDetailViewModel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatGroupOptionsDialog extends DclDialogFragment {
    public static final String TAG = "ChatGroupOptionsDialog";
    private ChatGroupDetailViewModel chatGroupDetailViewModel;
    private ChatInboxContact chatInboxContact;
    private OnDialogInteractionListener listener;
    private boolean shipConnectivityEnabled;

    public interface OnDialogInteractionListener {
        void onViewGroupDetailClick(ChatInboxContact chatInboxContact);
    }

    public static ChatGroupOptionsDialog newInstance(ChatInboxContact chatInboxContact, boolean shipConnectivityEnabled) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("chatInboxContact", chatInboxContact);
        bundle.putBoolean("shipConnectivityEnabled", shipConnectivityEnabled);
        ChatGroupOptionsDialog chatGroupOptionsDialog = new ChatGroupOptionsDialog();
        chatGroupOptionsDialog.setArguments(bundle);
        return chatGroupOptionsDialog;
    }

    public Dialog onCreateDialog(Bundle savedInstanceState) {
        if (getArguments() != null && getArguments().getSerializable("chatInboxContact") != null) {
            this.chatInboxContact = (ChatInboxContact) getArguments().getSerializable("chatInboxContact");
            this.shipConnectivityEnabled = getArguments().getBoolean("shipConnectivityEnabled");
        }
        if (this.chatInboxContact == null) {
            throw new IllegalStateException("Can't create " + ChatGroupOptionsDialog.class.getSimpleName() + " without a " + ChatInboxContact.class.getSimpleName() + " object");
        }
        ChatGroupDetailViewModel chatGroupDetailViewModel = ViewModelProviders.of(this, ((ChatComponentProvider) getActivity().getApplication()).getChatComponent().provideChatGroupDetailViewModelFactory()).get(ChatGroupDetailViewModel.class);
        this.chatGroupDetailViewModel = chatGroupDetailViewModel;
        chatGroupDetailViewModel.setChatId(this.chatInboxContact.getChatId());
        return buildDialog(this.shipConnectivityEnabled);
    }

    private AlertDialog buildDialog(boolean enabled) {
        int i;
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle(getString(R$string.chat_inbox_group_menu_option_title));
        if (enabled) {
            if (this.chatInboxContact.getChatConversationStatus()) {
                i = R$array.chat_inbox_menu_options_no_block_group;
            } else {
                i = R$array.chat_inbox_menu_options_block_group;
            }
            builder.setItems(i, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatGroupOptionsDialog$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    this.f$0.lambda$buildDialog$0(dialogInterface, i2);
                }
            });
        } else {
            builder.setItems(R$array.chat_inbox_menu_options_group_no_ship_connectivity, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatGroupOptionsDialog$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    this.f$0.lambda$buildDialog$1(dialogInterface, i2);
                }
            });
        }
        return builder.create();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$buildDialog$0(DialogInterface dialogInterface, int i) {
        if (i == 0) {
            OnDialogInteractionListener onDialogInteractionListener = this.listener;
            if (onDialogInteractionListener != null) {
                onDialogInteractionListener.onViewGroupDetailClick(this.chatInboxContact);
                return;
            }
            return;
        }
        if (i != 1) {
            if (i != 2) {
                return;
            }
            showClearMessagesConfirmDialog();
        } else if (this.chatInboxContact.getChatConversationStatus()) {
            showLeaveGroupConfirmDialog();
        } else {
            this.chatGroupDetailViewModel.rejoinGroup();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$buildDialog$1(DialogInterface dialogInterface, int i) {
        if (i != 0) {
            if (i != 1) {
                return;
            }
            showClearMessagesConfirmDialog();
        } else {
            OnDialogInteractionListener onDialogInteractionListener = this.listener;
            if (onDialogInteractionListener != null) {
                onDialogInteractionListener.onViewGroupDetailClick(this.chatInboxContact);
            }
        }
    }

    private void showLeaveGroupConfirmDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle(getString(R$string.chat_inbox_leave_group_dialog_title));
        builder.setMessage(getString(R$string.chat_inbox_leave_group_dialog_message));
        builder.setPositiveButton(R$string.chat_inbox_leave_group_dialog_accept, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatGroupOptionsDialog$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showLeaveGroupConfirmDialog$2(dialogInterface, i);
            }
        });
        builder.setNegativeButton(getString(R$string.chat_inbox_leave_group_dialog_cancel), (DialogInterface.OnClickListener) null);
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showLeaveGroupConfirmDialog$2(DialogInterface dialogInterface, int i) {
        this.chatGroupDetailViewModel.leaveGroup();
    }

    private void showClearMessagesConfirmDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle(getString(R$string.chat_inbox_clear_messages_dialog_title));
        builder.setPositiveButton(R$string.chat_inbox_clear_messages_dialog_accept, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatGroupOptionsDialog$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showClearMessagesConfirmDialog$3(dialogInterface, i);
            }
        });
        builder.setNegativeButton(getString(R$string.chat_inbox_clear_messages_dialog_cancel), (DialogInterface.OnClickListener) null);
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showClearMessagesConfirmDialog$3(DialogInterface dialogInterface, int i) {
        this.chatGroupDetailViewModel.clearMessages();
    }

    public void setListener(OnDialogInteractionListener listener) {
        this.listener = listener;
    }
}
