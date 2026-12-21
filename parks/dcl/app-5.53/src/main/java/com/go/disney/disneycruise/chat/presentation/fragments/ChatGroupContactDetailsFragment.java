package com.go.disney.disneycruise.chat.presentation.fragments;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.chat.R$id;
import com.go.disney.disneycruise.chat.R$layout;
import com.go.disney.disneycruise.chat.R$plurals;
import com.go.disney.disneycruise.chat.R$string;
import com.go.disney.disneycruise.chat.di.ChatComponentProvider;
import com.go.disney.disneycruise.chat.model.ChatGroupContactDetails;
import com.go.disney.disneycruise.chat.presentation.ui.adapters.ChatGroupContactDetailsAdapter;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatGroupDetailViewModel;
import com.go.disney.disneycruise.onboard.util.AccessibilityUtil;
import com.go.disney.disneycruise.widget.IconButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatGroupContactDetailsFragment extends DclFragment {
    private ChatGroupContactDetailsAdapter adapter;
    private ChatGroupDetailViewModel chatGroupDetailViewModel;
    private ConstraintLayout clearMessagesContainer;
    private TextView groupMembersCount;
    private Switch leaveSwitch;
    private CompoundButton.OnCheckedChangeListener switchListener;

    public static ChatGroupContactDetailsFragment newInstance(String chatId) {
        ChatGroupContactDetailsFragment chatGroupContactDetailsFragment = new ChatGroupContactDetailsFragment();
        Bundle bundle = new Bundle();
        bundle.putString("chatId", chatId);
        chatGroupContactDetailsFragment.setArguments(bundle);
        return chatGroupContactDetailsFragment;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ChatGroupDetailViewModel chatGroupDetailViewModel = ViewModelProviders.of(this, ((ChatComponentProvider) getActivity().getApplication()).getChatComponent().provideChatGroupDetailViewModelFactory()).get(ChatGroupDetailViewModel.class);
        this.chatGroupDetailViewModel = chatGroupDetailViewModel;
        chatGroupDetailViewModel.getFullGroupContactDetailListLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatGroupContactDetailsFragment$$ExternalSyntheticLambda0
            public final void onChanged(Object obj) {
                this.f$0.lambda$onCreate$0((List) obj);
            }
        });
        this.chatGroupDetailViewModel.getChatMessagesLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatGroupContactDetailsFragment$$ExternalSyntheticLambda1
            public final void onChanged(Object obj) {
                this.f$0.lambda$onCreate$1((List) obj);
            }
        });
        this.chatGroupDetailViewModel.getShipConnectivityLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatGroupContactDetailsFragment$$ExternalSyntheticLambda2
            public final void onChanged(Object obj) {
                this.f$0.lambda$onCreate$2((Boolean) obj);
            }
        });
        this.chatGroupDetailViewModel.setChatId(getArguments().getString("chatId"));
        this.adapter = new ChatGroupContactDetailsAdapter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(List list) {
        if (list != null) {
            bindViews(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(List list) {
        if (list != null) {
            this.clearMessagesContainer.setVisibility(list.size() == 0 ? 8 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$2(Boolean bool) {
        if (bool != null) {
            this.leaveSwitch.setEnabled(bool.booleanValue());
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R$layout.fragment_chat_group_contact_details, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.groupMembersCount = (TextView) view.findViewById(R$id.chat_group_members_count);
        this.clearMessagesContainer = view.findViewById(R$id.clear_group_messages_container);
        RecyclerView recyclerViewFindViewById = view.findViewById(R$id.recycler_group_chat_members);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerViewFindViewById.setAdapter(this.adapter);
        this.leaveSwitch = (Switch) view.findViewById(R$id.leave_group_toggle);
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatGroupContactDetailsFragment$$ExternalSyntheticLambda3
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.lambda$onViewCreated$3(compoundButton, z);
            }
        };
        this.switchListener = onCheckedChangeListener;
        this.leaveSwitch.setOnCheckedChangeListener(onCheckedChangeListener);
        ((IconButton) view.findViewById(R$id.clear_group_messages_button)).setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatGroupContactDetailsFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$onViewCreated$4(view2);
            }
        });
        AccessibilityUtil.requestAccessibilityWindowsFocus(getActivity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$3(CompoundButton compoundButton, boolean z) {
        if (z) {
            this.chatGroupDetailViewModel.trackActionForLeaveGroup();
            showLeaveConfirmationDialog();
        } else {
            this.chatGroupDetailViewModel.trackActionForRejoinGroup();
            this.chatGroupDetailViewModel.rejoinGroup();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$4(View view) {
        this.chatGroupDetailViewModel.trackActionForClearMessage();
        showClearMessagesConfirmationDialog();
    }

    private void bindViews(List<ChatGroupContactDetails> chatContacts) {
        unregisterSwitchListener();
        int groupListSizeDisplayNumber = getGroupListSizeDisplayNumber(chatContacts);
        this.groupMembersCount.setText(getResources().getQuantityString(R$plurals.chat_group_details_count, groupListSizeDisplayNumber, Integer.valueOf(groupListSizeDisplayNumber)));
        this.adapter.setItems(new LinkedHashSet(chatContacts));
        this.leaveSwitch.setChecked(!chatContacts.get(0).isJoinedGroupStatus());
        this.stackListener.updateTitle(getString(R$string.chat_group_contact_details_header_title));
        registerSwitchListener();
    }

    private int getGroupListSizeDisplayNumber(List<ChatGroupContactDetails> chatContacts) {
        Iterator<ChatGroupContactDetails> it = chatContacts.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().isJoinedGroupStatus()) {
                i++;
            }
        }
        return i;
    }

    private void unregisterSwitchListener() {
        this.leaveSwitch.setOnCheckedChangeListener(null);
    }

    private void registerSwitchListener() {
        this.leaveSwitch.setOnCheckedChangeListener(this.switchListener);
    }

    private void showLeaveConfirmationDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle(R$string.chat_inbox_leave_group_dialog_title);
        builder.setMessage(getString(R$string.chat_inbox_leave_group_dialog_message));
        builder.setPositiveButton(R$string.chat_inbox_leave_group_dialog_accept, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatGroupContactDetailsFragment$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showLeaveConfirmationDialog$5(dialogInterface, i);
            }
        });
        builder.setNegativeButton(com.go.disney.disneycruise.R$string.dialog_cancel_button, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatGroupContactDetailsFragment$$ExternalSyntheticLambda6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showLeaveConfirmationDialog$6(dialogInterface, i);
            }
        });
        builder.setCancelable(false);
        builder.create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showLeaveConfirmationDialog$5(DialogInterface dialogInterface, int i) {
        this.chatGroupDetailViewModel.trackActionForConfirmLeaveGroup();
        this.chatGroupDetailViewModel.leaveGroup();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showLeaveConfirmationDialog$6(DialogInterface dialogInterface, int i) {
        this.chatGroupDetailViewModel.trackActionForCancelLeaveGroup();
        unregisterSwitchListener();
        this.leaveSwitch.setChecked(false);
        registerSwitchListener();
    }

    private void showClearMessagesConfirmationDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle(R$string.chat_clear_confirmation_dialog_title);
        builder.setMessage((CharSequence) null);
        builder.setPositiveButton(R$string.chat_clear_confirmation_dialog_positive_button, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatGroupContactDetailsFragment$$ExternalSyntheticLambda7
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showClearMessagesConfirmationDialog$7(dialogInterface, i);
            }
        });
        builder.setNegativeButton(com.go.disney.disneycruise.R$string.dialog_cancel_button, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatGroupContactDetailsFragment$$ExternalSyntheticLambda8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showClearMessagesConfirmationDialog$8(dialogInterface, i);
            }
        });
        builder.setCancelable(false);
        builder.create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showClearMessagesConfirmationDialog$7(DialogInterface dialogInterface, int i) {
        this.chatGroupDetailViewModel.trackActionForYesClearMessage();
        this.chatGroupDetailViewModel.clearMessages();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showClearMessagesConfirmationDialog$8(DialogInterface dialogInterface, int i) {
        this.chatGroupDetailViewModel.trackActionForNoClearMessage();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onResume() {
        super.onResume();
        this.chatGroupDetailViewModel.trackState();
    }
}
