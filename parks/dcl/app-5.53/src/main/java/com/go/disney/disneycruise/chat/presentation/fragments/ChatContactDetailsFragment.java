package com.go.disney.disneycruise.chat.presentation.fragments;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.res.ResourcesCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.disney.wdpro.support.util.KeyboardUtil;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.chat.R$id;
import com.go.disney.disneycruise.chat.R$layout;
import com.go.disney.disneycruise.chat.R$string;
import com.go.disney.disneycruise.chat.R$style;
import com.go.disney.disneycruise.chat.di.ChatComponentProvider;
import com.go.disney.disneycruise.chat.model.ChatContact;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatContactDetailViewModel;
import com.go.disney.disneycruise.data.model.ReportPrefs;
import com.go.disney.disneycruise.onboard.childpermission.ui.ChildPermissionsActivity;
import com.go.disney.disneycruise.onboard.childpermission.ui.model.ChildPermissionProcessViewState;
import com.go.disney.disneycruise.onboard.data.guest.model.AccountStatus;
import com.go.disney.disneycruise.onboard.util.AccessibilityUtil;
import com.go.disney.disneycruise.vo.Resource;
import com.go.disney.disneycruise.vo.Status;
import com.go.disney.disneycruise.widget.ContentLoadingDialog;
import com.go.disney.disneycruise.widget.IconButton;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatContactDetailsFragment extends DclFragment {
    private AccountStatus accountStatus;
    private Switch blockContactSwitch;
    private ChatContactDetailViewModel chatContactDetailViewModel;
    private Observer<ChatContact> chatContactObserver;
    private TextView childPermissionEnableTextView;
    private ConstraintLayout clearMessagesContainer;
    private Switch deactivateContactSwitch;
    private View detailsContainer;
    private Boolean isChildPermissionsFeatureEnable = Boolean.FALSE;
    private ContentLoadingDialog loadingDialog;
    private FloatLabelTextField nicknameLabel;
    private View pinContainer;
    private TextView pinDescriptionTextView;
    private TextView pinSubDescriptionTextView;
    private TextView pinTextView;
    private Button requestNewPinButton;
    private CompoundButton.OnCheckedChangeListener switchBlockContactListener;
    private CompoundButton.OnCheckedChangeListener switchDeactivateContactListener;

    public static ChatContactDetailsFragment newInstance(String chatId) {
        ChatContactDetailsFragment chatContactDetailsFragment = new ChatContactDetailsFragment();
        Bundle bundle = new Bundle();
        bundle.putString("chatId", chatId);
        chatContactDetailsFragment.setArguments(bundle);
        return chatContactDetailsFragment;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ChatContactDetailViewModel chatContactDetailViewModel = (ChatContactDetailViewModel) ViewModelProviders.of(this, ((ChatComponentProvider) getActivity().getApplication()).getChatComponent().provideChatContactDetailViewModelFactory()).get(ChatContactDetailViewModel.class);
        this.chatContactDetailViewModel = chatContactDetailViewModel;
        chatContactDetailViewModel.getFeatureMinorEnabled();
        this.chatContactObserver = new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatContactDetailsFragment$$ExternalSyntheticLambda7
            public final void onChanged(Object obj) {
                this.f$0.updateViewStatus((ChatContact) obj);
            }
        };
        this.chatContactDetailViewModel.getChatContactLiveData().observe(this, this.chatContactObserver);
        this.chatContactDetailViewModel.getShipConnectivityLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatContactDetailsFragment$$ExternalSyntheticLambda8
            public final void onChanged(Object obj) {
                this.f$0.lambda$onCreate$0((Boolean) obj);
            }
        });
        this.chatContactDetailViewModel.isAbleToDeactivateLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatContactDetailsFragment$$ExternalSyntheticLambda9
            public final void onChanged(Object obj) {
                this.f$0.lambda$onCreate$1((Boolean) obj);
            }
        });
        this.chatContactDetailViewModel.getChatMessagesLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatContactDetailsFragment$$ExternalSyntheticLambda10
            public final void onChanged(Object obj) {
                this.f$0.lambda$onCreate$2((List) obj);
            }
        });
        this.chatContactDetailViewModel.getNewPinLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatContactDetailsFragment$$ExternalSyntheticLambda11
            public final void onChanged(Object obj) {
                this.f$0.lambda$onCreate$3((Resource) obj);
            }
        });
        this.chatContactDetailViewModel.getDeactivateUserLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatContactDetailsFragment$$ExternalSyntheticLambda12
            public final void onChanged(Object obj) {
                this.f$0.lambda$onCreate$4((Resource) obj);
            }
        });
        this.chatContactDetailViewModel.getChatContactListLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatContactDetailsFragment$$ExternalSyntheticLambda13
            public final void onChanged(Object obj) {
                this.f$0.lambda$onCreate$5((List) obj);
            }
        });
        this.chatContactDetailViewModel.setChatId(getArguments().getString("chatId"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(Boolean bool) {
        if (bool != null) {
            this.blockContactSwitch.setEnabled(bool.booleanValue());
            this.deactivateContactSwitch.setEnabled(bool.booleanValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(Boolean bool) {
        if (bool != null) {
            if (this.isChildPermissionsFeatureEnable.booleanValue()) {
                this.childPermissionEnableTextView.setVisibility(bool.booleanValue() ? 0 : 8);
            } else {
                this.deactivateContactSwitch.setVisibility(bool.booleanValue() ? 0 : 8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$2(List list) {
        this.clearMessagesContainer.setVisibility(list.size() != 0 ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$3(Resource resource) {
        if (!Status.SUCCESS.equals(resource.status) || this.isChildPermissionsFeatureEnable.booleanValue()) {
            return;
        }
        showPinPermissionView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$4(Resource resource) {
        if (Status.ERROR.equals(resource.status)) {
            this.deactivateContactSwitch.setChecked(false);
            showGeneralServiceErrorBanner(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$5(List list) {
        this.chatContactDetailViewModel.setContactList(list);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R$layout.fragment_chat_contact_details, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.loadingDialog = new ContentLoadingDialog(getContext());
        this.detailsContainer = view.findViewById(R$id.details_container);
        this.pinContainer = view.findViewById(R$id.pin_container);
        this.pinDescriptionTextView = (TextView) view.findViewById(R$id.pin_description_text_view);
        this.pinSubDescriptionTextView = (TextView) view.findViewById(R$id.sub_description_text_view);
        this.pinTextView = (TextView) view.findViewById(R$id.pin_text_view);
        this.clearMessagesContainer = view.findViewById(R$id.clear_messages_container);
        this.nicknameLabel = view.findViewById(R$id.nickname_floating_label);
        this.blockContactSwitch = (Switch) view.findViewById(R$id.block_contact_toggle);
        this.deactivateContactSwitch = (Switch) view.findViewById(R$id.deactivate_contact_toggle);
        IconButton iconButton = (IconButton) view.findViewById(R$id.clear_messages_button);
        this.requestNewPinButton = (Button) view.findViewById(R$id.button_request_pin);
        this.childPermissionEnableTextView = (TextView) view.findViewById(R$id.child_permission_enable);
        this.switchBlockContactListener = new CompoundButton.OnCheckedChangeListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatContactDetailsFragment$$ExternalSyntheticLambda0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.lambda$onViewCreated$6(compoundButton, z);
            }
        };
        this.switchDeactivateContactListener = new CompoundButton.OnCheckedChangeListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatContactDetailsFragment$$ExternalSyntheticLambda1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.lambda$onViewCreated$7(compoundButton, z);
            }
        };
        iconButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatContactDetailsFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$onViewCreated$8(view2);
            }
        });
        this.requestNewPinButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatContactDetailsFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$onViewCreated$9(view2);
            }
        });
        this.childPermissionEnableTextView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatContactDetailsFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$onViewCreated$10(view2);
            }
        });
        nicknameLabelSetup();
        AccessibilityUtil.requestAccessibilityWindowsFocus(getActivity());
        this.chatContactDetailViewModel.getChildPermissionProcessViewState().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatContactDetailsFragment$$ExternalSyntheticLambda5
            public final void onChanged(Object obj) {
                this.f$0.processViewState((ChildPermissionProcessViewState) obj);
            }
        });
        this.nicknameLabel.getEditText().setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatContactDetailsFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$onViewCreated$11(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$6(CompoundButton compoundButton, boolean z) {
        if (z) {
            this.chatContactDetailViewModel.trackActionForBlockContact();
            showBlockConfirmationDialog();
        } else {
            this.chatContactDetailViewModel.trackActionForUnBlockContact();
            this.chatContactDetailViewModel.unblockContact();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$7(CompoundButton compoundButton, boolean z) {
        if (z) {
            this.chatContactDetailViewModel.trackActionForDeActivateContact();
            showDeactivateConfirmationDialog();
            return;
        }
        this.chatContactDetailViewModel.trackActionForActivateContact();
        if (AccountStatus.findByStatus(((ChatContact) this.chatContactDetailViewModel.getChatContactLiveData().getValue()).getStatus()) == AccountStatus.DEACTIVATED) {
            this.requestNewPinButton.setVisibility(0);
            this.deactivateContactSwitch.setEnabled(false);
        } else {
            this.requestNewPinButton.setVisibility(8);
            this.deactivateContactSwitch.setEnabled(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$8(View view) {
        this.chatContactDetailViewModel.trackActionForClearMessage();
        showClearMessagesConfirmationDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$9(View view) {
        this.chatContactDetailViewModel.trackActionForRequestNewPin();
        this.chatContactDetailViewModel.requestNewGuestPin();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$10(View view) {
        this.chatContactDetailViewModel.getAcceptance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$11(View view) {
        this.chatContactDetailViewModel.trackActionForEditName();
    }

    private void showBlockConfirmationDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        String nickname = ((ChatContact) this.chatContactDetailViewModel.getChatContactLiveData().getValue()).getNickname();
        builder.setTitle(R$string.chat_block_confirmation_dialog_title);
        builder.setMessage(getString(R$string.chat_block_confirmation_dialog_message, new Object[]{nickname.toUpperCase()}));
        builder.setPositiveButton(R$string.chat_block_confirmation_dialog_positive_button, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatContactDetailsFragment$$ExternalSyntheticLambda17
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showBlockConfirmationDialog$12(dialogInterface, i);
            }
        });
        builder.setNegativeButton(com.go.disney.disneycruise.R$string.dialog_cancel_button, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatContactDetailsFragment$$ExternalSyntheticLambda18
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showBlockConfirmationDialog$13(dialogInterface, i);
            }
        });
        builder.setCancelable(false);
        builder.create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showBlockConfirmationDialog$12(DialogInterface dialogInterface, int i) {
        this.chatContactDetailViewModel.trackActionForConfirmBlockContact();
        this.chatContactDetailViewModel.blockContact();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showBlockConfirmationDialog$13(DialogInterface dialogInterface, int i) {
        this.chatContactDetailViewModel.trackActionForCancelBlockContact();
        unregisterSwitchListeners();
        this.blockContactSwitch.setChecked(false);
        registerSwitchListeners();
    }

    private void showDeactivateConfirmationDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        String nickname = ((ChatContact) this.chatContactDetailViewModel.getChatContactLiveData().getValue()).getNickname();
        builder.setTitle(R$string.chat_deactivate_confirmation_dialog_title);
        builder.setMessage(getString(R$string.chat_deactivate_confirmation_dialog_message, new Object[]{nickname.toUpperCase()}));
        builder.setPositiveButton(R$string.chat_deactivate_confirmation_dialog_positive_button, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatContactDetailsFragment$$ExternalSyntheticLambda15
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showDeactivateConfirmationDialog$14(dialogInterface, i);
            }
        });
        builder.setNegativeButton(com.go.disney.disneycruise.R$string.dialog_cancel_button, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatContactDetailsFragment$$ExternalSyntheticLambda16
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showDeactivateConfirmationDialog$15(dialogInterface, i);
            }
        });
        builder.setCancelable(false);
        builder.create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showDeactivateConfirmationDialog$14(DialogInterface dialogInterface, int i) {
        this.chatContactDetailViewModel.trackActionForConfirmDeActivateContact();
        this.chatContactDetailViewModel.deactivateGuest();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showDeactivateConfirmationDialog$15(DialogInterface dialogInterface, int i) {
        this.chatContactDetailViewModel.trackActionForCancelDeActivateContact();
        unregisterSwitchListeners();
        this.deactivateContactSwitch.setChecked(false);
        registerSwitchListeners();
    }

    private void showClearMessagesConfirmationDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle(R$string.chat_clear_confirmation_dialog_title);
        builder.setMessage((CharSequence) null);
        builder.setPositiveButton(R$string.chat_clear_confirmation_dialog_positive_button, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatContactDetailsFragment$$ExternalSyntheticLambda19
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showClearMessagesConfirmationDialog$16(dialogInterface, i);
            }
        });
        builder.setNegativeButton(com.go.disney.disneycruise.R$string.dialog_cancel_button, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatContactDetailsFragment$$ExternalSyntheticLambda20
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showClearMessagesConfirmationDialog$17(dialogInterface, i);
            }
        });
        builder.setCancelable(false);
        builder.create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showClearMessagesConfirmationDialog$16(DialogInterface dialogInterface, int i) {
        this.chatContactDetailViewModel.trackActionForYesClearMessage();
        this.chatContactDetailViewModel.clearMessages();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showClearMessagesConfirmationDialog$17(DialogInterface dialogInterface, int i) {
        this.chatContactDetailViewModel.trackActionForNoClearMessage();
    }

    private void showActivateContactText() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) getString(R$string.chat_to_enable_this_account));
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) spanClickable());
        this.childPermissionEnableTextView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        TextView textView = this.childPermissionEnableTextView;
        textView.setContentDescription(textView.getText());
    }

    private void showDeactivateContactText() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) getString(R$string.chat_to_disable_this_account_message));
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) spanClickable());
        this.childPermissionEnableTextView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        TextView textView = this.childPermissionEnableTextView;
        textView.setContentDescription(textView.getText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateViewStatus(ChatContact chatContact) {
        if (chatContact == null || this.accountStatus == chatContact.getStatusAsAccountStatus()) {
            return;
        }
        if (this.isChildPermissionsFeatureEnable.booleanValue()) {
            if (AccountStatus.NOT_ACTIVATED.equals(this.accountStatus) && AccountStatus.ACTIVE.equals(chatContact.getStatusAsAccountStatus())) {
                getActivity().onBackPressed();
            } else {
                bindContactDetailView(chatContact);
            }
        } else if (AccountStatus.INACTIVE.equals(this.accountStatus) || (AccountStatus.NOT_ACTIVATED.equals(this.accountStatus) && AccountStatus.ACTIVE.equals(chatContact.getStatusAsAccountStatus()))) {
            getActivity().onBackPressed();
        } else {
            bindViews(chatContact);
        }
        this.accountStatus = chatContact.getStatusAsAccountStatus();
    }

    private void showLoader() {
        this.loadingDialog.show();
    }

    private void hideLoader() {
        this.loadingDialog.dismiss();
    }

    private void hideLoaderInstantly() {
        this.loadingDialog.instantDismiss();
    }

    private void bindContactDetailView(ChatContact chatContact) {
        this.pinContainer.setVisibility(8);
        this.detailsContainer.setVisibility(0);
        this.stackListener.updateTitle(getString(R$string.chat_contact_details_header_title));
        unregisterSwitchListeners();
        this.nicknameLabel.getEditText().setText(chatContact.getNickname());
        this.nicknameLabel.getEditText().clearFocus();
        this.blockContactSwitch.setChecked(chatContact.isBlocked());
        if (AccountStatus.NOT_ACTIVATED.equals(chatContact.getStatusAsAccountStatus()) || AccountStatus.DEACTIVATED.equals(chatContact.getStatusAsAccountStatus())) {
            this.childPermissionEnableTextView.setVisibility(0);
            showActivateContactText();
            showServiceErrorBanner((CharSequence) getString(R$string.chat_details_deactivate_minor_banner_message, new Object[]{chatContact.getNickname()}), (CharSequence) getString(R$string.chat_details_deactivate_minor_banner_title), false, new ReportPrefs(true, null));
        } else if (AccountStatus.ACTIVE.equals(chatContact.getStatusAsAccountStatus()) || AccountStatus.INACTIVE.equals(chatContact.getStatusAsAccountStatus())) {
            this.childPermissionEnableTextView.setVisibility(0);
            hideServiceErrorBanner();
            showDeactivateContactText();
        } else {
            this.childPermissionEnableTextView.setVisibility(8);
        }
        registerSwitchListeners();
    }

    private void bindViews(ChatContact chatContact) {
        if (AccountStatus.INACTIVE.equals(chatContact.getStatusAsAccountStatus()) || AccountStatus.NOT_ACTIVATED.equals(chatContact.getStatusAsAccountStatus())) {
            this.stackListener.updateTitle(getString(R$string.chat_permission));
            if (this.chatContactDetailViewModel.getNotificationsSettings().pushNotificationsEnabledByServiceToggle()) {
                this.pinDescriptionTextView.setText(getString(R$string.chat_permission_pin_description, new Object[]{chatContact.getNickname()}));
            } else {
                this.pinDescriptionTextView.setText(getString(R$string.chat_permission_pin_description_pn_toggle_disabled, new Object[]{chatContact.getNickname()}));
                this.pinSubDescriptionTextView.setText(getString(R$string.chat_permission_pin_sub_description_pn_toggle_disabled));
            }
            this.pinTextView.setText(String.valueOf(chatContact.getPin()));
            showPinPermissionView();
            return;
        }
        this.pinContainer.setVisibility(8);
        this.detailsContainer.setVisibility(0);
        this.stackListener.updateTitle(getString(R$string.chat_contact_details_header_title));
        unregisterSwitchListeners();
        this.nicknameLabel.getEditText().setText(chatContact.getNickname());
        this.nicknameLabel.getEditText().clearFocus();
        this.blockContactSwitch.setChecked(chatContact.isBlocked());
        AccountStatus accountStatusFindByStatus = AccountStatus.findByStatus(chatContact.getStatus());
        if (AccountStatus.DEACTIVATED == accountStatusFindByStatus) {
            this.deactivateContactSwitch.setChecked(true);
            this.deactivateContactSwitch.setEnabled(true);
            this.requestNewPinButton.setVisibility(8);
            showServiceErrorBanner((CharSequence) getString(R$string.chat_details_deactivate_minor_banner_message, new Object[]{chatContact.getNickname()}), (CharSequence) getString(R$string.chat_details_deactivate_minor_banner_title), false, new ReportPrefs(true, null));
        } else if (AccountStatus.ACTIVE == accountStatusFindByStatus) {
            this.deactivateContactSwitch.setChecked(false);
            this.deactivateContactSwitch.setEnabled(true);
            this.requestNewPinButton.setVisibility(8);
        } else {
            this.deactivateContactSwitch.setChecked(false);
            this.deactivateContactSwitch.setEnabled(false);
            this.requestNewPinButton.setVisibility(0);
        }
        registerSwitchListeners();
    }

    private SpannableString spanClickable() {
        String string = getString(R$string.chat_child_permission);
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new TextAppearanceSpan(getContext(), R$style.AvenirBookButton), 0, string.length(), 33);
        return spannableString;
    }

    private void showPinPermissionView() {
        this.pinContainer.setVisibility(0);
        this.detailsContainer.setVisibility(8);
        hideServiceErrorBanner();
    }

    private void nicknameLabelSetup() {
        EditText editText = this.nicknameLabel.getEditText();
        editText.setTypeface(ResourcesCompat.getFont(getContext(), R.font.twdc_font_roman));
        editText.setHint(getResources().getString(R$string.chat_contact_details_name_or_username));
        this.nicknameLabel.getEditText().setInputType(524368);
        this.nicknameLabel.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
        this.nicknameLabel.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatContactDetailsFragment$$ExternalSyntheticLambda14
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return this.f$0.lambda$nicknameLabelSetup$18(textView, i, keyEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$nicknameLabelSetup$18(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        String string = this.nicknameLabel.getEditText().getText().toString();
        if (!TextUtils.isEmpty(string)) {
            this.chatContactDetailViewModel.editContactNickname(string);
        }
        this.nicknameLabel.getEditText().clearFocus();
        KeyboardUtil.hideKeyboard(getActivity());
        return true;
    }

    private void unregisterSwitchListeners() {
        this.blockContactSwitch.setOnCheckedChangeListener(null);
        this.deactivateContactSwitch.setOnCheckedChangeListener(null);
    }

    private void registerSwitchListeners() {
        this.blockContactSwitch.setOnCheckedChangeListener(this.switchBlockContactListener);
        this.deactivateContactSwitch.setOnCheckedChangeListener(this.switchDeactivateContactListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processViewState(ChildPermissionProcessViewState processViewState) {
        if (processViewState instanceof ChildPermissionProcessViewState.FeatureEnabled) {
            this.isChildPermissionsFeatureEnable = Boolean.TRUE;
            this.deactivateContactSwitch.setVisibility(8);
            this.requestNewPinButton.setVisibility(8);
        } else {
            if (processViewState instanceof ChildPermissionProcessViewState.FeatureDisabled) {
                this.isChildPermissionsFeatureEnable = Boolean.FALSE;
                return;
            }
            if (processViewState instanceof ChildPermissionProcessViewState.Loading) {
                showLoader();
                return;
            }
            if (processViewState instanceof ChildPermissionProcessViewState.Success) {
                hideLoader();
                Intent intent = new Intent((Context) getActivity(), (Class<?>) ChildPermissionsActivity.class);
                intent.putExtra(ChildPermissionsActivity.ACCEPTED_STATE, this.chatContactDetailViewModel.checkAcceptanceState());
                startSecondLevelActivity(intent);
                return;
            }
            hideLoaderInstantly();
            showGeneralServiceErrorBanner();
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onResume() {
        super.onResume();
        this.chatContactDetailViewModel.trackState();
        ChatContactDetailViewModel chatContactDetailViewModel = this.chatContactDetailViewModel;
        if (chatContactDetailViewModel != null) {
            chatContactDetailViewModel.checkDeactivateGuest();
        }
    }
}
