package com.go.disney.disneycruise.chat.presentation.fragments;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import androidx.lifecycle.ViewModelProviders;
import com.go.disney.disneycruise.app.DclDialogFragment;
import com.go.disney.disneycruise.chat.R$array;
import com.go.disney.disneycruise.chat.R$string;
import com.go.disney.disneycruise.chat.analytics.ChatAnalytics;
import com.go.disney.disneycruise.chat.di.ChatComponent;
import com.go.disney.disneycruise.chat.di.ChatComponentProvider;
import com.go.disney.disneycruise.chat.model.ChatInboxContact;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatContactDetailViewModel;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatContactDetailViewModelFactory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatContactOptionsDialog extends DclDialogFragment {
    public static final String TAG = "ChatContactOptionsDialog";
    private ChatAnalytics chatAnalytics;
    private ChatContactDetailViewModel chatContactDetailViewModel;
    private ChatInboxContact chatInboxContact;
    private OnDialogInteractionListener listener;
    private boolean shipConnectivityEnabled;

    public interface OnDialogInteractionListener {
        void onViewContactDetailClick(ChatInboxContact chatInboxContact);
    }

    public static ChatContactOptionsDialog newInstance(ChatInboxContact chatInboxContact, boolean shipConnectivityEnabled) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("chatInboxContact", chatInboxContact);
        bundle.putBoolean("shipConnectivityEnabled", shipConnectivityEnabled);
        ChatContactOptionsDialog chatContactOptionsDialog = new ChatContactOptionsDialog();
        chatContactOptionsDialog.setArguments(bundle);
        return chatContactOptionsDialog;
    }

    public Dialog onCreateDialog(Bundle savedInstanceState) {
        if (getArguments() != null && getArguments().getSerializable("chatInboxContact") != null) {
            this.chatInboxContact = (ChatInboxContact) getArguments().getSerializable("chatInboxContact");
            this.shipConnectivityEnabled = getArguments().getBoolean("shipConnectivityEnabled");
        }
        if (this.chatInboxContact == null) {
            throw new IllegalStateException("Can't create " + ChatContactOptionsDialog.class.getSimpleName() + " without a " + ChatInboxContact.class.getSimpleName() + " object");
        }
        ChatComponent chatComponent = ((ChatComponentProvider) getActivity().getApplication()).getChatComponent();
        ChatContactDetailViewModelFactory chatContactDetailViewModelFactoryProvideChatContactDetailViewModelFactory = chatComponent.provideChatContactDetailViewModelFactory();
        this.chatAnalytics = chatComponent.provideChatAnalytics();
        ChatContactDetailViewModel chatContactDetailViewModel = (ChatContactDetailViewModel) ViewModelProviders.of(this, chatContactDetailViewModelFactoryProvideChatContactDetailViewModelFactory).get(ChatContactDetailViewModel.class);
        this.chatContactDetailViewModel = chatContactDetailViewModel;
        chatContactDetailViewModel.setChatId(this.chatInboxContact.getChatId());
        return buildDialog(this.shipConnectivityEnabled);
    }

    private AlertDialog buildDialog(boolean enabled) {
        int i;
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle(getString(R$string.chat_inbox_contact_menu_option_title));
        if (enabled) {
            if (this.chatInboxContact.getContactBlocked()) {
                i = R$array.chat_inbox_menu_options_block_contact;
            } else {
                i = R$array.chat_inbox_menu_options_no_block_contact;
            }
            builder.setItems(i, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatContactOptionsDialog$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    this.f$0.lambda$buildDialog$0(dialogInterface, i2);
                }
            });
        } else {
            builder.setItems(R$array.chat_inbox_menu_options_contact_no_ship_connectivity, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatContactOptionsDialog$$ExternalSyntheticLambda1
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
            if (this.listener != null) {
                this.chatAnalytics.trackContactDetailsAction();
                this.listener.onViewContactDetailClick(this.chatInboxContact);
                return;
            }
            return;
        }
        if (i != 1) {
            if (i != 2) {
                return;
            }
            this.chatAnalytics.trackClearMessagesAction();
            showClearMessagesConfirmDialog();
            return;
        }
        if (this.chatInboxContact.getContactBlocked()) {
            this.chatContactDetailViewModel.unblockContact();
        } else {
            this.chatAnalytics.trackBlockContactAction();
            showBlockContactConfirmDialog(this.chatInboxContact.getContactList().get(0));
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
                onDialogInteractionListener.onViewContactDetailClick(this.chatInboxContact);
            }
        }
    }

    private void showBlockContactConfirmDialog(String contactName) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle(getString(R$string.chat_inbox_block_contact_dialog_title));
        builder.setMessage(getString(R$string.chat_inbox_block_contact_dialog_message, new Object[]{contactName}));
        builder.setPositiveButton(R$string.chat_inbox_block_contact_dialog_accept, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatContactOptionsDialog$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showBlockContactConfirmDialog$2(dialogInterface, i);
            }
        });
        builder.setNegativeButton(getString(R$string.chat_inbox_block_contact_dialog_cancel), (DialogInterface.OnClickListener) null);
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showBlockContactConfirmDialog$2(DialogInterface dialogInterface, int i) {
        this.chatContactDetailViewModel.blockContact();
    }

    private void showClearMessagesConfirmDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle(getString(R$string.chat_inbox_clear_messages_dialog_title));
        builder.setPositiveButton(R$string.chat_inbox_clear_messages_dialog_accept, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatContactOptionsDialog$$ExternalSyntheticLambda2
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
        this.chatContactDetailViewModel.clearMessages();
    }

    public void setListener(OnDialogInteractionListener listener) {
        this.listener = listener;
    }
}
